const functions = require('firebase-functions');
const admin = require('firebase-admin');
admin.initializeApp();

const db = admin.firestore();

// 1. Assign Role on User Creation
exports.assignUserRole = functions.auth.user().onCreate(async (user) => {
    // Default to attendee, admin/owner set manually or via specific email domain
    const role = user.email && user.email.endsWith('@venueflow.com') ? 'admin' : 'attendee';
    await admin.auth().setCustomUserClaims(user.uid, { role });
    return db.collection('users').doc(user.uid).set({
        email: user.email,
        role: role,
        createdAt: admin.firestore.FieldValue.serverTimestamp()
    });
});

// 2. Suggest Exit Batch (Called by Admin)
exports.suggestExitBatch = functions.https.onCall(async (data, context) => {
    if (!context.auth || context.auth.token.role !== 'admin') {
        throw new functions.https.HttpsError('permission-denied', 'Only admins can suggest exit batches.');
    }

    const blocks = await db.collection('crowd_density').get();
    const sorted = blocks.docs
        .map(d => ({ id: d.id, ...d.data() }))
        .sort((a, b) => a.attendee_count - b.attendee_count);

    if (sorted.length === 0) return { message: "No data available" };

    return {
        suggestedBlock: sorted[0].id,
        estimatedClearanceMinutes: Math.ceil(sorted[0].attendee_count / 200)
    };
});

// 3. Release Exit Tokens (Called after Admin approval)
exports.releaseExitTokens = functions.https.onCall(async (data, context) => {
    if (!context.auth || context.auth.token.role !== 'admin') {
        throw new functions.https.HttpsError('permission-denied', 'Only admins can release exit tokens.');
    }

    const { blockId, gateId } = data;
    const expiresAt = Date.now() + 15 * 60 * 1000; // 15 minutes

    const attendees = await db.collection('tickets').where('block', '==', blockId).get();
    const batch = db.batch();

    attendees.docs.forEach(doc => {
        const userId = doc.data().userId;
        batch.set(db.collection('exit_tokens').doc(userId), {
            userId,
            blockId,
            gateId,
            releasedAt: Date.now(),
            expiresAt,
            used: false
        });
    });

    await batch.commit();

    // Push notification via FCM
    await admin.messaging().sendToTopic(`block_${blockId}`, {
        notification: {
            title: 'Your exit is ready',
            body: `Proceed to Gate ${gateId}`
        },
        data: {
            type: 'EXIT_TOKEN',
            blockId,
            gateId
        }
    });

    return { success: true, count: attendees.size };
});

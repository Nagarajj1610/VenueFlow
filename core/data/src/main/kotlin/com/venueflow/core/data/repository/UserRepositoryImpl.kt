package com.venueflow.core.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.venueflow.core.domain.model.UserRole
import com.venueflow.core.domain.repository.UserRepository
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepositoryImpl @Inject constructor(
    private val firebaseAuth: FirebaseAuth
) : UserRepository {

    override fun getCurrentUserId(): String? = firebaseAuth.currentUser?.uid

    override fun getUserRole(): Flow<UserRole> = callbackFlow {
        val listener = FirebaseAuth.AuthStateListener { auth ->
            val user = auth.currentUser
            if (user != null) {
                user.getIdTokenResult(true).addOnSuccessListener { result ->
                    val roleStr = result.claims["role"] as? String ?: "attendee"
                    trySend(UserRole.fromString(roleStr))
                }
            } else {
                trySend(UserRole.ATTENDEE)
            }
        }
        firebaseAuth.addAuthStateListener(listener)
        awaitClose { firebaseAuth.removeAuthStateListener(listener) }
    }

    override suspend fun signInWithGoogle(idToken: String): Result<Unit> {
        return try {
            // Firebase Auth login logic would go here
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun signOut() {
        firebaseAuth.signOut()
    }
}

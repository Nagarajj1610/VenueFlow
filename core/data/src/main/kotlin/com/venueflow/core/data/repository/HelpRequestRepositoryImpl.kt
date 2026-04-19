package com.venueflow.core.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.venueflow.core.domain.model.HelpRequest
import com.venueflow.core.domain.model.HelpStatus
import com.venueflow.core.domain.repository.HelpRequestRepository
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class HelpRequestRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore
) : HelpRequestRepository {

    private val collection = firestore.collection("help_requests")

    override fun getHelpRequests(): Flow<List<HelpRequest>> = callbackFlow {
        val subscription = collection.addSnapshotListener { snapshot, error ->
            if (error != null) return@addSnapshotListener
            val requests = snapshot?.toObjects(HelpRequest::class.java) ?: emptyList()
            trySend(requests)
        }
        awaitClose { subscription.remove() }
    }

    override suspend fun submitHelpRequest(request: HelpRequest): Result<Unit> {
        return try {
            collection.document(request.id.ifEmpty { collection.document().id })
                .set(request)
                .await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun updateHelpStatus(requestId: String, status: HelpStatus): Result<Unit> {
        return try {
            collection.document(requestId).update("status", status).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

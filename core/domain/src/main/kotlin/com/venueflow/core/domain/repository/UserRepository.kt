package com.venueflow.core.domain.repository

import com.venueflow.core.domain.model.UserRole
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    fun getCurrentUserId(): String?
    fun getUserRole(): Flow<UserRole>
    suspend fun signInWithGoogle(idToken: String): Result<Unit>
    suspend fun signOut()
}

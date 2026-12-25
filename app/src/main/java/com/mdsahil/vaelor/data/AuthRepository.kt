package com.mdsahil.vaelor.data

interface AuthRepository {
    suspend fun login(email: String,password: String): Result<Unit>
}
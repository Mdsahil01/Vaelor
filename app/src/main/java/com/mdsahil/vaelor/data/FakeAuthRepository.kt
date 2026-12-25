package com.mdsahil.vaelor.data

import kotlinx.coroutines.delay

class FakeAuthRepository : AuthRepository{
    override suspend fun login(email: String, password: String): Result<Unit> {
        delay(1500) // Simulate real network call to Ktor

        return if (email == "test@vaelor.com" && password == "123456") {
            Result.success(Unit)
        } else {
            Result.failure(Exception("Invalid email or password"))
        }
    }
}
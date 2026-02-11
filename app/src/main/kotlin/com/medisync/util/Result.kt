package com.medisync.util

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

sealed class Result<out T> {
    data class Success<T>(val data: T) : Result<T>()
    data class Error<T>(val exception: Exception) : Result<T>()
    object Loading : Result<Nothing>()
}

suspend fun <T> safeCall(apiCall: suspend () -> T): Result<T> {
    return try {
        Result.Success(apiCall())
    } catch (e: Exception) {
        Result.Error(e)
    }
}

fun <T> safeCallFlow(apiCall: suspend () -> T): Flow<Result<T>> = flow {
    emit(Result.Loading)
    val result = safeCall(apiCall)
    emit(result)
}

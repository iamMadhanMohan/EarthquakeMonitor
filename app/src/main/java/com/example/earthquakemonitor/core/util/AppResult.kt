package com.example.earthquakemonitor.core.util

sealed interface AppResult<out T> {
    data class Success<T>(val data: T) : AppResult<T>
    data class Failure(val error: AppError) : AppResult<Nothing>
}

sealed class AppError(open val cause: Throwable? = null) {
    data object Network : AppError()
    data object Timeout : AppError()
    data class Server(val code: Int) : AppError()
    data class Unknown(override val cause: Throwable? = null) : AppError(cause)
}

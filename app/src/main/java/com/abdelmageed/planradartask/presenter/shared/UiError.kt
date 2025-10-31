package com.abdelmageed.planradartask.presenter.shared

import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import com.abdelmageed.planradartask.data.remote.ErrorStatus
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

sealed class UiError {
    data class Message(val text: String) : UiError()
    data class StatusError(val status: ErrorStatus) : UiError()
    data class ActionableError(
        val text: String,
        val actionLabel: String,
        val onAction: () -> Unit
    ) : UiError()
}

class ErrorHandler(
    private val snackbarHostState: SnackbarHostState,
    private val scope: CoroutineScope
) {
    fun handleError(
        error: UiError,
        duration: SnackbarDuration = SnackbarDuration.Short
    ) {
        scope.launch {
            when (error) {
                is UiError.Message -> {
                    snackbarHostState.showSnackbar(
                        message = error.text,
                        duration = duration
                    )
                }

                is UiError.StatusError -> {
                    snackbarHostState.showSnackbar(
                        message = error.status.message,
                        duration = duration
                    )
                }

                is UiError.ActionableError -> {
                    val result = snackbarHostState.showSnackbar(
                        message = error.text,
                        actionLabel = error.actionLabel,
                        duration = duration
                    )
                    if (result == SnackbarResult.ActionPerformed) {
                        error.onAction()
                    }
                }
            }
        }
    }
}
package ui.screens

import androidx.compose.runtime.Composable

@Composable
fun RegisterScreen(
    isLoading: Boolean,
    message: String?,
    error: String?,
    onRegister: (String, String, String) -> Unit,
    onBackToLogin: () -> Unit
) {

}
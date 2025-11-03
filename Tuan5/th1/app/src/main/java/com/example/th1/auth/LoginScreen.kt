package com.example.th1.auth

import android.util.Log
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.credentials.CredentialManager
import androidx.credentials.GetCredentialRequest
import androidx.credentials.exceptions.GetCredentialCancellationException
import androidx.credentials.exceptions.GetCredentialException
import androidx.credentials.exceptions.NoCredentialException
import com.example.th1.R
import com.example.th1.auth.LoginUiState
import com.example.th1.auth.LoginViewModel
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import kotlinx.coroutines.launch


@Composable
fun LoginScreen(onSignedIn: () -> Unit) {
    val vm: LoginViewModel = viewModel()
    val state by vm.ui.collectAsState()
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()

    val snack = remember { SnackbarHostState() }

    // Điều hướng khi thành công
    LaunchedEffect(state) {
        if (state is LoginUiState.Success) {
            snack.showSnackbar("Đăng nhập thành công")
            onSignedIn()
        }
    }

    Scaffold(snackbarHost = { SnackbarHost(snack) }) { inner ->
        Box(Modifier.fillMaxSize().padding(inner)) {
            Column(
                modifier = Modifier.fillMaxSize().padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(Modifier.height(120.dp))
                Text("UTH SmartTasks", style = MaterialTheme.typography.headlineMedium)
                Spacer(Modifier.height(12.dp))
                Text("Welcome! Ready to explore? Log in to get started.")
                Spacer(Modifier.height(32.dp))

                Button(
                    enabled = state !is LoginUiState.Loading,
                    onClick = {
                        vm.startSignIn()
                        scope.launch {
                            try {
                                val cm = CredentialManager.create(ctx)
                                val googleId = GetGoogleIdOption.Builder()
                                    .setServerClientId(ctx.getString(R.string.default_web_client_id))
                                    .setFilterByAuthorizedAccounts(false)
                                    .setAutoSelectEnabled(false)
                                    .build()
                                val req = GetCredentialRequest.Builder()
                                    .addCredentialOption(googleId)
                                    .build()

                                val res = cm.getCredential(ctx, req)
                                val cred = GoogleIdTokenCredential.createFrom(res.credential.data)
                                vm.signInWithIdToken(cred.idToken)
                            } catch (e: GetCredentialCancellationException) {
                                snack.showSnackbar("Đã huỷ đăng nhập")
                                vm.signOut()
                            } catch (e: NoCredentialException) {
                                snack.showSnackbar("Không có tài khoản Google khả dụng")
                                vm.signOut()
                            } catch (e: GetCredentialException) {
                                Log.e("Login", "Credential error", e)
                                snack.showSnackbar("Lỗi đăng nhập: ${e.message}")
                                vm.signOut()
                            } catch (e: Exception) {
                                Log.e("Login", "Unknown error", e)
                                snack.showSnackbar("Lỗi không xác định")
                                vm.signOut()
                            }
                        }
                    }
                ) { Text("SIGN IN WITH GOOGLE") }
            }

            if (state is LoginUiState.Loading) {
                CircularProgressIndicator(Modifier.align(Alignment.Center))
            }
        }
    }
}

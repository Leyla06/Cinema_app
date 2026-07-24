package com.example.android109_jetpackcompose.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.android109_jetpackcompose.ui.theme.Background
import com.example.android109_jetpackcompose.ui.theme.LightGray
import com.example.android109_jetpackcompose.ui.theme.LightGray2
import com.example.android109_jetpackcompose.ui.theme.Orange
import com.example.android109_jetpackcompose.viewmodel.AuthViewModel

@Composable
fun RegisterScreen(
    viewModel: AuthViewModel = viewModel(),
    onRegisterClick: () -> Unit,
    onSignInClick: () -> Unit,
    onForgotPasswordClick: () -> Unit
){
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var isPasswordVisible by remember { mutableStateOf(false) }
    var fullname by remember { mutableStateOf("") }
    val isLoading by viewModel.isLoading.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .padding(24.dp)
            .padding(top = 18.dp)
    ) {
        Text(
            text = "Create account",
            color = Color.White,
            fontSize = 32.sp,
            fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
            letterSpacing = 2.sp
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Join and start watching",
            color = LightGray,
            fontSize = 18.sp
        )
        Spacer(modifier = Modifier.height(32.dp))
        Text(
            text = "FULLNAME",
            color = LightGray,
            fontSize = 16.sp,
            letterSpacing = 1.sp
        )
        OutlinedTextField(
            value = fullname,
            onValueChange = {
                fullname = it
            },
            shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = Orange,
                unfocusedBorderColor = LightGray
            ),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = "EMAIL",
            color = LightGray,
            fontSize = 16.sp,
            letterSpacing = 1.sp
        )
        OutlinedTextField(
            value = email,
            onValueChange = {
                email = it
            },
            shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = Orange,
                unfocusedBorderColor = LightGray
            ),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = "PASSWORD",
            color = LightGray,
            fontSize = 16.sp,
            letterSpacing = 1.sp
        )
        OutlinedTextField(
            value = password,
            onValueChange = {
                password = it
            },
            shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = Orange,
                unfocusedBorderColor = LightGray
            ),
            modifier = Modifier.fillMaxWidth(),
            visualTransformation =
                if (isPasswordVisible)
                    VisualTransformation.None
                else PasswordVisualTransformation(),
            trailingIcon = {
                IconButton(onClick = {
                    isPasswordVisible = !isPasswordVisible
                }) {
                    Icon(
                        imageVector =
                            if (isPasswordVisible)
                                Icons.Default.Visibility
                            else Icons.Default.VisibilityOff,
                        contentDescription = null
                    )
                }
            }
        )
        Spacer(modifier = Modifier.height(16.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = false,
                onCheckedChange = {}
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = "I agree to the Terms and Conditions",
                color = LightGray,
                fontSize = 16.sp
            )
        }
        Spacer(modifier = Modifier.height(32.dp))
        Button(
            onClick = {
                viewModel.register(
                    email = email,
                    password = password,
                    onSuccess = {
                        onRegisterClick()
                    }
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp),
            shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp),
            colors = androidx.compose.material3.ButtonDefaults.buttonColors(containerColor = Orange)
        ) {
            Text(
                text = if (isLoading) "Creating account..." else "Sign Up",
                color = Color.Black,
                fontSize = 18.sp
            )
        }
        if (errorMessage.isNotEmpty()) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = errorMessage,
                color = Color.Red
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Already a member? ",
                color = LightGray,
                fontSize = 16.sp
            )
            Text(
                text = "Sign in",
                color = Orange,
                fontSize = 16.sp,
                fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
            )
        }
    }
}
@Composable
@Preview(
    showBackground = true,
    showSystemUi = true
)
fun RegisterScreenPreview() {
    RegisterScreen(
        onRegisterClick = {},
        onSignInClick = {},
        onForgotPasswordClick = {}
    )
}

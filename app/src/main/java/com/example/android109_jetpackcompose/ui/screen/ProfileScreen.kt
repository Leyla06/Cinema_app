package com.example.android109_jetpackcompose.ui.screen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.android109_jetpackcompose.ui.theme.Background
import com.example.android109_jetpackcompose.ui.theme.LightGray
import com.example.android109_jetpackcompose.ui.theme.Orange
import com.example.android109_jetpackcompose.viewmodel.AuthViewModel
import com.google.firebase.auth.FirebaseAuth

@Composable
fun ProfileScreen(
    viewModel: AuthViewModel = viewModel(),
    onLogout: () -> Unit = {}
){
    val user = FirebaseAuth.getInstance().currentUser
    val email = user?.email ?: "user@example.com"
    val userName = user?.email ?: "User"
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
    ) {
        Spacer(modifier = Modifier.height(40.dp))
        ProfileHeader(
            name = userName,
            email = email
        )
        Spacer(modifier = Modifier.height(28.dp))
        ProfileMenu()
        Spacer(modifier = Modifier.weight(1f))
        LogoutButton {
            viewModel.logout()
            onLogout()
        }
        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
fun ProfileHeader(
    name: String,
    email: String
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(80.dp)
                .clip(CircleShape)
                .background(Background)
                .border(
                    1.dp,
                    Orange,
                    CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = name.firstOrNull()?.uppercase().toString() ?: "U",
                color = Orange,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold
            )
        }
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = name,
            color = Color.White,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = email,
            color = LightGray
        )
        Spacer(modifier = Modifier.height(18.dp))
        Row(
            horizontalArrangement = Arrangement.spacedBy(40.dp)
        ) {
            StatItem("47", "Watched")
            StatItem("12", "Reviews")
            StatItem("3", "Lists")
        }
    }
}

@Composable
fun StatItem(
    number: String,
    title: String
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = number,
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp
        )
        Text(
            text = title,
            color = LightGray,
            fontSize = 13.sp
        )
    }
}

@Composable
fun ProfileMenu() {
    Column {
        ProfileMenuItem("Notifications")
        ProfileMenuItem("Language")
        ProfileMenuItem("Video Quality")
        ProfileMenuItem("Subtitles")
        ProfileMenuItem("Help & Support")
        ProfileMenuItem("About")
    }
}

@Composable
fun ProfileMenuItem(
    title: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { }
            .padding(horizontal = 20.dp, vertical = 18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            color = Color.White,
            modifier = Modifier.weight(1f)
        )
        Icon(
            imageVector = Icons.Default.KeyboardArrowRight,
            contentDescription = null,
            tint = LightGray
        )
    }
    HorizontalDivider(
        color = Color.Gray.copy(alpha = .15f)
    )
}

@Composable
fun LogoutButton(
    onClick: () -> Unit
) {
    OutlinedButton(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .height(54.dp),
        border = BorderStroke(
            1.dp,
            Color.Red
        ),
        shape = RoundedCornerShape(14.dp),
        colors = ButtonDefaults.outlinedButtonColors(
            contentColor = Color.Red
        )
    ) {
        Text(
            "Log Out",
            fontWeight = FontWeight.Bold
        )
    }
}
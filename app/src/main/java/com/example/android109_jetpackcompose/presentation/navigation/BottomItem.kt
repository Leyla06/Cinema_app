package com.example.android109_jetpackcompose.presentation.navigation

import com.example.android109_jetpackcompose.R

sealed class BottomItem(val title: String, val iconId: Int, val route: String){
    object Home: BottomItem("Home", R.drawable.home2, "home")
    object Explore: BottomItem("Explore", R.drawable.explore, "explore")
    object Saved: BottomItem("Saved", R.drawable.heart_svgrepo_com, "saved")
    object Profile: BottomItem("Profile", R.drawable.profile, "profile")
}
package com.angelbeltran.authfirebase

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.angelbeltran.authfirebase.presentation.home.HomeScreen
import com.angelbeltran.authfirebase.presentation.initial.InitialScreen
import com.angelbeltran.authfirebase.presentation.login.LoginScreen
import com.angelbeltran.authfirebase.presentation.signup.SignUpScreen
import com.google.firebase.auth.FirebaseAuth

@Composable
fun NavigationWrapper(
    navHostController: NavHostController,
    auth: FirebaseAuth,
    startDestination: String = "initial"
) {
    NavHost(navController = navHostController, startDestination = startDestination) {
        composable("initial") {
            InitialScreen(
                navigateToLogin = { navHostController.navigate("logIn") },
                navigateToSignUp = { navHostController.navigate("signUp") }
            )
        }
        composable("logIn") {
            LoginScreen(
                auth = auth,
                navigateToHome = {
                    navHostController.navigate("home") {
                        popUpTo("initial") { inclusive = true }
                    }
                },
                navigateBack = { navHostController.popBackStack() }
            )
        }
        composable("signUp") {
            SignUpScreen(
                auth = auth,
                navigateToHome = {
                    navHostController.navigate("home") {
                        popUpTo("initial") { inclusive = true }
                    }
                },
                navigateBack = { navHostController.popBackStack() }
            )
        }
        composable("home") {
            HomeScreen()
        }
    }
}

package com.example.unitconverter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.unitconverter.View.HomeScreen
import com.example.unitconverter.View.ResultScreen
import com.example.unitconverter.View.SplashScreen
import com.example.unitconverter.ui.theme.UnitConverterTheme
import com.google.accompanist.navigation.animation.AnimatedNavHost
import com.google.accompanist.navigation.animation.composable
import androidx.compose.animation.*
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.unitconverter.VeiwModel.ConverterViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UnitConverterTheme {
                val navController = rememberNavController()
                AppNavHost(navController)
            }
        }
    }
}
@OptIn(ExperimentalAnimationApi::class)
@Composable
fun AppNavHost(navController: NavHostController) {
    val viewModel: ConverterViewModel = viewModel()
    AnimatedNavHost(
        navController = navController,
        startDestination = "splash",
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background), // 👈 prevents white flash
        enterTransition = {
            fadeIn(tween(500, easing = FastOutSlowInEasing)) +
                    scaleIn(initialScale = 0.95f, animationSpec = tween(500))
        },
        exitTransition = {
            fadeOut(tween(300)) +
                    scaleOut(targetScale = 1.05f, animationSpec = tween(300))
        },
        popEnterTransition = {
            fadeIn(tween(500)) +
                    scaleIn(initialScale = 0.95f, animationSpec = tween(500))
        },
        popExitTransition = {
            fadeOut(tween(300)) +
                    scaleOut(targetScale = 1.05f, animationSpec = tween(300))
        }
    ) {
        composable("splash") { SplashScreen(navController) }
        composable("Home") {
            
            HomeScreen(navController, viewModel) }   // ✅ pass VM
        composable("result") { ResultScreen(navController, viewModel) } // ✅ pass VM
    }
}

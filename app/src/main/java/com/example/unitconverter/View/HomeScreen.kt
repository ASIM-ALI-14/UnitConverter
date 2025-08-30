package com.example.unitconverter.View

import android.R.attr.visible
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.unitconverter.R
import com.example.unitconverter.VeiwModel.ConverterViewModel
import java.nio.file.WatchEvent


@Composable
fun HomeScreen(navHostController: NavHostController, viewModel: ConverterViewModel) {


    var visible by remember { mutableStateOf(false) }

    // Trigger entrance animation when HomeScreen first appears
    LaunchedEffect(Unit) {
        visible = true
    }

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(
            animationSpec = tween(800, easing = FastOutSlowInEasing)
        ) + scaleIn(
            initialScale = 0.9f,
            animationSpec = tween(800, easing = FastOutSlowInEasing)
        ),
        exit = fadeOut(animationSpec = tween(500)) + scaleOut(
            targetScale = 1.1f,
            animationSpec = tween(500)
        )
    ) {
    val images = listOf(
        R.drawable.mass,
        R.drawable.volume,
        R.drawable.temperature,
        R.drawable.measure,
        R.drawable.speed,
        R.drawable.area,
        R.drawable.time,
        R.drawable.gauge_556856,
        R.drawable.storage,
    )
    val names = listOf(
        "Weight/Mass",
        "Volume",
        "Temperature",
        "Length",
        "Speed",
        "Area",
        "Time",
        "Pressure",
        "Storage",
    )
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(
                top = WindowInsets.statusBars.asPaddingValues().calculateTopPadding(),
                bottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()
            )

    ) {
        Spacer(modifier = Modifier.height(36.dp))
        Text(
            "Select a unit",
            fontSize = 32.sp,
            modifier = Modifier.padding(start = 22.dp),
            color = MaterialTheme.colorScheme.secondary
        )
        Spacer(modifier = Modifier.height(45.dp))
        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(8.dp),
            horizontalArrangement = Arrangement.spacedBy(2.dp),
            verticalArrangement = Arrangement.spacedBy(22.dp)
        ) {
            items(images.size) { index ->
                Unititem(images[index], name = names[index], navController = navHostController,viewModel)
            }
        }
        Spacer(modifier = Modifier.height(83.dp))
        Button(
            onClick = {},
            modifier = Modifier.align(Alignment.CenterHorizontally),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            ),
            elevation = ButtonDefaults.buttonElevation(  // 👈 Add elevation here
                defaultElevation = 2.dp,
                pressedElevation = 4.dp,
                focusedElevation = 2.dp,
                hoveredElevation = 1.dp
            )
        ) {
            Text(
                text = "History", modifier = Modifier.padding(vertical = 5.dp),
                color = MaterialTheme.colorScheme.onSecondary
            )

        }
    }
    }
}
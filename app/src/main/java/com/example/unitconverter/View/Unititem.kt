package com.example.unitconverter.View

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.unitconverter.R
import com.example.unitconverter.VeiwModel.ConverterViewModel


@Composable
fun Unititem(image: Int, name: String,navController: NavHostController, viewModel: ConverterViewModel) {

    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ElevatedCard(
            modifier = Modifier
                .size(100.dp)
                .height(87.dp),
            onClick = {


                viewModel.setCategory(name)   // 👈 store category + units
                navController.navigate("result")


                },


            shape = RoundedCornerShape(12),
            elevation = CardDefaults.elevatedCardElevation(
                defaultElevation = 4.dp        // 👈 sets card shadow elevation
            )
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.primary),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(image),
                    contentDescription = null,
                    modifier = Modifier.size(79.dp)
                )
            }
        }
        Spacer(modifier = Modifier.height(9.dp))
        Text(
            text = name,
            fontSize = 14.sp,
            fontWeight = FontWeight.W400,
            color = MaterialTheme.colorScheme.onSecondary
        )


    }

}
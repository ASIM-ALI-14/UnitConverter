package com.example.unitconverter.View

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth

import androidx.compose.material3.Icon

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow

import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults

import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField

import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate

import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.unitconverter.VeiwModel.ConverterViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResultScreen(
    navHostController: NavHostController,
    viewModel: ConverterViewModel

) {

    val category = viewModel.category.value
    val units = viewModel.units.value
    var selectedFrom by remember { mutableStateOf(units.firstOrNull() ?: "") }
    var selectedTo by remember { mutableStateOf(units.getOrNull(1) ?: "") }

    var expandedFrom by remember { mutableStateOf(false) }


    var expandedTo by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(
                top = WindowInsets.statusBars.asPaddingValues().calculateTopPadding(),
                bottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()
            )
            .padding(start = 25.dp)
    ) {
        Spacer(modifier = Modifier.height(43.dp))
        Text(
            text = category,
            fontSize = 31.sp,
            fontWeight = FontWeight.W500,
            color = MaterialTheme.colorScheme.secondary
        )
        Spacer(modifier = Modifier.height(63.dp))
        Box(
            modifier = Modifier
                .align(alignment = Alignment.CenterHorizontally)
                .size(219.dp, 50.dp)
                .border(
                    3.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(10.dp)
                )
                .padding(horizontal = 1.dp),
            contentAlignment = Alignment.CenterStart // ✅ This centers text both vertically and horizontally
        ) {

            TextField(
                value = viewModel.fromValue.value,
                onValueChange = { newValue ->
                    viewModel.fromValue.value = newValue
                    viewModel.convert(selectedFrom, selectedTo)},

                singleLine = true,
                prefix = { Text("From :", color = MaterialTheme.colorScheme.onSecondary) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    disabledContainerColor = Color.Transparent,
                    errorContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    disabledIndicatorColor = Color.Transparent,
                    errorIndicatorColor = Color.Transparent


                )


            )
        }

        Spacer(modifier = Modifier.height(19.dp))
        ExposedDropdownMenuBox(
            expanded = expandedFrom,
            onExpandedChange = { expandedFrom = true }, // ✅ open only
            modifier = Modifier.align(Alignment.CenterHorizontally)

        ) {
            Row(
                modifier = Modifier
                    .width(150.dp)
                    .menuAnchor()
                    .shadow(
                        elevation = 4.dp,
                        shape = RoundedCornerShape(8.dp),
                        clip = false
                    )
                    .background(MaterialTheme.colorScheme.primary, shape = RoundedCornerShape(12))
                    .padding(horizontal = 10.dp, vertical = 6.dp)
                    .clickable { expandedFrom = true }, // ✅ open on click
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = selectedFrom,
                    fontSize = when {
                        selectedFrom.length > 16 -> 9.sp   // very long
                        selectedFrom.contains(" ") -> 12.sp // two words
                        else -> 17.sp                 // normal
                    },
                    fontWeight = FontWeight.W600,
                    color = MaterialTheme.colorScheme.onSecondary
                )
                if (expandedFrom) {
                    Icon(
                        imageVector = Icons.Filled.PlayArrow, // ✅ correct usage
                        contentDescription = null,
                        tint = Color(0xFF33414E),
                        modifier = Modifier
                            .size(20.dp)
                            .rotate(270f)
                    )
                } else {
                    Icon(
                        imageVector = Icons.Filled.PlayArrow,
                        // ✅ correct usage
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.error,
                        modifier = Modifier
                            .size(20.dp)
                            .rotate(90f)

                    )
                }

            }

            ExposedDropdownMenu(
                expanded = expandedFrom,
                onDismissRequest = { expandedFrom = false },
                modifier = Modifier.background(MaterialTheme.colorScheme.background)


            ) {

                Text(
                    "From",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.W400,
                    color = MaterialTheme.colorScheme.onSecondary,
                    modifier = Modifier.align(
                        Alignment.CenterHorizontally
                    )
                )
                units.forEach { option ->
                    DropdownMenuItem(
                        text = {
                            val FromSelect = {
                                selectedFrom = option
                                expandedFrom = false
                                viewModel.convert(selectedFrom, selectedTo)
                            }
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Start,
                                modifier = Modifier.fillMaxWidth().clickable { FromSelect() }.padding(horizontal = 9.dp)
                            ) {
                                RadioButton(
                                    selected = (option == selectedFrom), // ✅ correct binding
                                    onClick =
                                        null,
                                    colors = RadioButtonDefaults.colors(
                                        selectedColor = MaterialTheme.colorScheme.onError,     // when selected
                                        unselectedColor = MaterialTheme.colorScheme.onError
                                    )
                                )

                                Text(
                                    option,
                                    fontWeight = FontWeight.W400,
                                    fontSize = if (option.contains(" ")) 10.sp else 14.sp,
                                    color = MaterialTheme.colorScheme.secondary,
                                    modifier = Modifier.padding(start = 7.dp)
                                )
                            }
                        },
                        onClick = { },
                        contentPadding = PaddingValues(0.dp)
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(119.dp))
        Box(
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .size(219.dp, 50.dp)
                .border(
                    3.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(12.dp)
                )
                .padding(horizontal = 12.dp),
            contentAlignment = Alignment.CenterStart // ✅ This centers text both vertically and horizontally
        ) {

            val scrollState = rememberScrollState()
            LaunchedEffect(viewModel.result.value) {
                scrollState.scrollTo(scrollState.maxValue)
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,

            ) {
                // Static "To:"
                Text(
                    text = "To:",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.W400,
                    color = MaterialTheme.colorScheme.secondary
                )

                // Scrollable result number
                Text(
                    text = " ${viewModel.result.value}",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.W400,
                    color = MaterialTheme.colorScheme.secondary,
                    maxLines = 1,
                    modifier = Modifier
                        .horizontalScroll(scrollState)
                )
            }
        }
        Spacer(modifier = Modifier.height(19.dp))
        ExposedDropdownMenuBox(
            expanded = expandedTo,
            onExpandedChange = { expandedTo = true }, // ✅ open only
            modifier = Modifier.align(Alignment.CenterHorizontally)

        ) {
            Row(
                modifier = Modifier
                    .width(150.dp)

                    .menuAnchor()
                    .shadow(
                        elevation = 4.dp,
                        shape = RoundedCornerShape(8.dp),
                        clip = false
                    )
                    .background(MaterialTheme.colorScheme.primary, shape = RoundedCornerShape(12))
                    .padding(horizontal = 10.dp, vertical = 6.dp)
                    .clickable { expandedTo = true }, // ✅ open on click
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text =  selectedTo,
                    fontSize = when {
                        selectedTo.length > 16 -> 10.sp   // very long
                        selectedTo.contains(" ") -> 12.sp // two words
                        else -> 17.sp                 // normal
                    },
                    fontWeight = FontWeight.W600,
                    color = MaterialTheme.colorScheme.secondary
                )

                if (expandedTo) {
                    Icon(
                        imageVector = Icons.Filled.PlayArrow, // ✅ correct usage
                        contentDescription = null,
                        tint = Color(0xFF33414E),
                        modifier = Modifier
                            .size(20.dp)
                            .rotate(270f)
                    )
                } else {
                    Icon(
                        imageVector = Icons.Filled.PlayArrow,
                        // ✅ correct usage
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.error,
                        modifier = Modifier
                            .size(20.dp)
                            .rotate(90f)
                    )
                }
            }

            ExposedDropdownMenu(
                expanded = expandedTo,
                onDismissRequest = { expandedTo = false },
                modifier = Modifier.background(MaterialTheme.colorScheme.background)


            ) {
                val scrollState = rememberScrollState()

                Text(
                    text = "To",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.W400,
                    color = MaterialTheme.colorScheme.secondary,

                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)

                )
               units.forEach { option ->
                    DropdownMenuItem(
                        text = {
                            val onSelect = {
                                selectedTo = option
                                expandedTo = false
                                viewModel.convert(selectedFrom, selectedTo)
                            }
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Start,
                                modifier = Modifier.fillMaxWidth().clickable { onSelect() }.padding(horizontal = 9.dp)
                            ) {
                                RadioButton(
                                    selected = (option == selectedTo), // ✅ correct binding
                                    onClick =
                                         null,
                                    colors = RadioButtonDefaults.colors(
                                        selectedColor = MaterialTheme.colorScheme.onError,     // when selected
                                        unselectedColor = MaterialTheme.colorScheme.onError
                                    )
                                )

                                Text(
                                    option,
                                    fontWeight = FontWeight.W400,
                                    fontSize = if (option.contains(" ")) 10.sp else 14.sp,
                                    color = MaterialTheme.colorScheme.secondary,
                                    modifier = Modifier.padding(start = 7.dp)
                                )
                            }
                        },
                        onClick = { },
                        contentPadding = PaddingValues(0.dp)
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(92.dp))
        Text(
            text = "Display math:",
            fontSize = 21.sp,
            fontWeight = FontWeight.W700,
            color = MaterialTheme.colorScheme.onSecondary,
            modifier = Modifier.padding(start = 8.dp)
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = viewModel.mathExpression.value,
            fontSize = 20.sp,
            fontWeight = FontWeight.W400,
            modifier = Modifier
                .padding(horizontal = 10.dp),



            color = MaterialTheme.colorScheme.onSecondary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis

        )
        Spacer(modifier = Modifier.height(23.dp))
        Button(
            onClick = {

                navHostController.popBackStack()
                      },
            modifier = Modifier.align(Alignment.CenterHorizontally),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            ),
            elevation = ButtonDefaults.buttonElevation(  // 👈 Add elevation here
                defaultElevation = 2.dp,
                pressedElevation = 12.dp,
                focusedElevation = 10.dp,
                hoveredElevation = 10.dp
            )
        ) {
            Text(
                text = "Back", modifier = Modifier.padding(vertical = 6.dp),
                color = MaterialTheme.colorScheme.onSecondary, fontSize = 19.sp
            )

        }


    }
}
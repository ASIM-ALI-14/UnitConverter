package com.example.unitconverter.VeiwModel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.unitconverter.Model.*

class ConverterViewModel : ViewModel() {

    val category = mutableStateOf("")
    val units = mutableStateOf<List<String>>(emptyList())

    val fromValue = mutableStateOf("")          // user input
    val result = mutableStateOf("")             // converted result
    val mathExpression = mutableStateOf("")     // show formula

    fun setCategory(name: String) {
        category.value = name
        units.value = when (name) {
            "Temperature" -> Temp
            "Weight/Mass" -> Mass
            "Volume" -> Volume
            "Length" -> Length
            "Speed" -> Speed
            "Area" -> Area
            "Time" -> Time
            "Pressure" -> Pressure
            "Storage" -> Storage
            else -> emptyList()
        }
        fromValue.value = ""
        result.value = ""
        mathExpression.value = ""
    }

    // ✅ Helper function for formatting results
    private fun formatResult(value: Double): String {
        return String.format("%.2f", value) // always show 2 decimal places
    }

    fun convert(fromUnit: String, toUnit: String) {
        val input = fromValue.value.toDoubleOrNull() ?: return

        when (category.value) {

            // ✅ Temperature
            "Temperature" -> {
                when (fromUnit to toUnit) {
                    "Celsius" to "Fahrenheit" -> {
                        val res = (input * 9 / 5) + 32
                        result.value = formatResult(res)
                        mathExpression.value = "($input × 9/5) + 32 = ${formatResult(res)}"
                    }
                    "Fahrenheit" to "Celsius" -> {
                        val res = (input - 32) * 5 / 9
                        result.value = formatResult(res)
                        mathExpression.value = "($input - 32) × 5/9 = ${formatResult(res)}"
                    }
                    "Celsius" to "Kelvin" -> {
                        val res = input + 273.15
                        result.value = formatResult(res)
                        mathExpression.value = "$input + 273.15 = ${formatResult(res)}"
                    }
                    "Kelvin" to "Celsius" -> {
                        val res = input - 273.15
                        result.value = formatResult(res)
                        mathExpression.value = "$input - 273.15 = ${formatResult(res)}"
                    }
                    "Fahrenheit" to "Kelvin" -> {
                        val res = (input - 32) * 5 / 9 + 273.15
                        result.value = formatResult(res)
                        mathExpression.value = "($input - 32) × 5/9 + 273.15 = ${formatResult(res)}"
                    }
                    "Kelvin" to "Fahrenheit" -> {
                        val res = (input - 273.15) * 9 / 5 + 32
                        result.value = formatResult(res)
                        mathExpression.value = "($input - 273.15) × 9/5 + 32 = ${formatResult(res)}"
                    }
                    else -> {
                        result.value = formatResult(input)
                        mathExpression.value = "No conversion applied"
                    }
                }
            }

            // ✅ Mass
            "Weight/Mass" -> {
                when (fromUnit to toUnit) {
                    "Gram" to "Kilogram" -> {
                        val res = input / 1000
                        result.value = formatResult(res)
                        mathExpression.value = "$input ÷ 1000 = ${formatResult(res)}"
                    }
                    "Kilogram" to "Gram" -> {
                        val res = input * 1000
                        result.value = formatResult(res)
                        mathExpression.value = "$input × 1000 = ${formatResult(res)}"
                    }
                    "Gram" to "Pound" -> {
                        val res = input / 453.592
                        result.value = formatResult(res)
                        mathExpression.value = "$input ÷ 453.592 = ${formatResult(res)}"
                    }
                    "Pound" to "Gram" -> {
                        val res = input * 453.592
                        result.value = formatResult(res)
                        mathExpression.value = "$input × 453.592 = ${formatResult(res)}"
                    }
                    "Gram" to "Ounce" -> {
                        val res = input / 28.3495
                        result.value = formatResult(res)
                        mathExpression.value = "$input ÷ 28.3495 = ${formatResult(res)}"
                    }
                    "Ounce" to "Gram" -> {
                        val res = input * 28.3495
                        result.value = formatResult(res)
                        mathExpression.value = "$input × 28.3495 = ${formatResult(res)}"
                    }
                    "Kilogram" to "Pound" -> {
                        val res = input * 2.20462
                        result.value = formatResult(res)
                        mathExpression.value = "$input × 2.20462 = ${formatResult(res)}"
                    }
                    "Pound" to "Kilogram" -> {
                        val res = input / 2.20462
                        result.value = formatResult(res)
                        mathExpression.value = "$input ÷ 2.20462 = ${formatResult(res)}"
                    }
                    "Kilogram" to "Ounce" -> {
                        val res = input * 35.274
                        result.value = formatResult(res)
                        mathExpression.value = "$input × 35.274 = ${formatResult(res)}"
                    }
                    "Ounce" to "Kilogram" -> {
                        val res = input / 35.274
                        result.value = formatResult(res)
                        mathExpression.value = "$input ÷ 35.274 = ${formatResult(res)}"
                    }
                    "Pound" to "Ounce" -> {
                        val res = input * 16
                        result.value = formatResult(res)
                        mathExpression.value = "$input × 16 = ${formatResult(res)}"
                    }
                    "Ounce" to "Pound" -> {
                        val res = input / 16
                        result.value = formatResult(res)
                        mathExpression.value = "$input ÷ 16 = ${formatResult(res)}"
                    }
                    else -> {
                        result.value = formatResult(input)
                        mathExpression.value = "No conversion applied"
                    }
                }
            }

            // ✅ Volume
            "Volume" -> {
                when (fromUnit to toUnit) {
                    "Milliliter" to "Liter" -> {
                        val res = input / 1000
                        result.value = formatResult(res)
                        mathExpression.value = "$input ÷ 1000 = ${formatResult(res)}"
                    }
                    "Liter" to "Milliliter" -> {
                        val res = input * 1000
                        result.value = formatResult(res)
                        mathExpression.value = "$input × 1000 = ${formatResult(res)}"
                    }
                    "Liter" to "Cubic meter" -> {
                        val res = input / 1000
                        result.value = formatResult(res)
                        mathExpression.value = "$input ÷ 1000 = ${formatResult(res)}"
                    }
                    "Cubic meter" to "Liter" -> {
                        val res = input * 1000
                        result.value = formatResult(res)
                        mathExpression.value = "$input × 1000 = ${formatResult(res)}"
                    }
                    "Liter" to "Gallon" -> {
                        val res = input / 3.78541
                        result.value = formatResult(res)
                        mathExpression.value = "$input ÷ 3.78541 = ${formatResult(res)}"
                    }
                    "Gallon" to "Liter" -> {
                        val res = input * 3.78541
                        result.value = formatResult(res)
                        mathExpression.value = "$input × 3.78541 = ${formatResult(res)}"
                    }
                    else -> {
                        result.value = formatResult(input)
                        mathExpression.value = "No conversion applied"
                    }
                }
            }

            // ✅ Length
            "Length" -> {
                when (fromUnit to toUnit) {
                    "Millimeter" to "Centimeter" -> {
                        val res = input / 10
                        result.value = formatResult(res)
                        mathExpression.value = "$input ÷ 10 = ${formatResult(res)}"
                    }
                    "Centimeter" to "Millimeter" -> {
                        val res = input * 10
                        result.value = formatResult(res)
                        mathExpression.value = "$input × 10 = ${formatResult(res)}"
                    }
                    "Centimeter" to "Meter" -> {
                        val res = input / 100
                        result.value = formatResult(res)
                        mathExpression.value = "$input ÷ 100 = ${formatResult(res)}"
                    }
                    "Meter" to "Centimeter" -> {
                        val res = input * 100
                        result.value = formatResult(res)
                        mathExpression.value = "$input × 100 = ${formatResult(res)}"
                    }
                    "Meter" to "Kilometer" -> {
                        val res = input / 1000
                        result.value = formatResult(res)
                        mathExpression.value = "$input ÷ 1000 = ${formatResult(res)}"
                    }
                    "Kilometer" to "Meter" -> {
                        val res = input * 1000
                        result.value = formatResult(res)
                        mathExpression.value = "$input × 1000 = ${formatResult(res)}"
                    }
                    "Inch" to "Centimeter" -> {
                        val res = input * 2.54
                        result.value = formatResult(res)
                        mathExpression.value = "$input × 2.54 = ${formatResult(res)}"
                    }
                    "Centimeter" to "Inch" -> {
                        val res = input / 2.54
                        result.value = formatResult(res)
                        mathExpression.value = "$input ÷ 2.54 = ${formatResult(res)}"
                    }
                    else -> {
                        result.value = formatResult(input)
                        mathExpression.value = "No conversion applied"
                    }
                }
            }

            // ✅ Speed
            "Speed" -> {
                when (fromUnit to toUnit) {
                    "Meters per second" to "Kilometers per hour" -> {
                        val res = input * 3.6
                        result.value = formatResult(res)
                        mathExpression.value = "$input × 3.6 = ${formatResult(res)}"
                    }
                    "Kilometers per hour" to "Meters per second" -> {
                        val res = input / 3.6
                        result.value = formatResult(res)
                        mathExpression.value = "$input ÷ 3.6 = ${formatResult(res)}"
                    }
                    "Miles per hour" to "Kilometers per hour" -> {
                        val res = input * 1.60934
                        result.value = formatResult(res)
                        mathExpression.value = "$input × 1.60934 = ${formatResult(res)}"
                    }
                    "Kilometers per hour" to "Miles per hour" -> {
                        val res = input / 1.60934
                        result.value = formatResult(res)
                        mathExpression.value = "$input ÷ 1.60934 = ${formatResult(res)}"
                    }
                    else -> {
                        result.value = formatResult(input)
                        mathExpression.value = "No conversion applied"
                    }
                }
            }

            // ✅ Area
            "Area" -> {
                when (fromUnit to toUnit) {
                    "Square meter" to "Square kilometer" -> {
                        val res = input / 1_000_000
                        result.value = formatResult(res)
                        mathExpression.value = "$input ÷ 1,000,000 = ${formatResult(res)}"
                    }
                    "Square kilometer" to "Square meter" -> {
                        val res = input * 1_000_000
                        result.value = formatResult(res)
                        mathExpression.value = "$input × 1,000,000 = ${formatResult(res)}"
                    }
                    "Square mile" to "Square kilometer" -> {
                        val res = input * 2.58999
                        result.value = formatResult(res)
                        mathExpression.value = "$input × 2.58999 = ${formatResult(res)}"
                    }
                    "Square kilometer" to "Square mile" -> {
                        val res = input / 2.58999
                        result.value = formatResult(res)
                        mathExpression.value = "$input ÷ 2.58999 = ${formatResult(res)}"
                    }
                    else -> {
                        result.value = formatResult(input)
                        mathExpression.value = "No conversion applied"
                    }
                }
            }

            // ✅ Time
            "Time" -> {
                when (fromUnit to toUnit) {
                    "Second" to "Minute" -> {
                        val res = input / 60
                        result.value = formatResult(res)
                        mathExpression.value = "$input ÷ 60 = ${formatResult(res)}"
                    }
                    "Minute" to "Second" -> {
                        val res = input * 60
                        result.value = formatResult(res)
                        mathExpression.value = "$input × 60 = ${formatResult(res)}"
                    }
                    "Minute" to "Hour" -> {
                        val res = input / 60
                        result.value = formatResult(res)
                        mathExpression.value = "$input ÷ 60 = ${formatResult(res)}"
                    }
                    "Hour" to "Minute" -> {
                        val res = input * 60
                        result.value = formatResult(res)
                        mathExpression.value = "$input × 60 = ${formatResult(res)}"
                    }
                    "Hour" to "Day" -> {
                        val res = input / 24
                        result.value = formatResult(res)
                        mathExpression.value = "$input ÷ 24 = ${formatResult(res)}"
                    }
                    "Day" to "Hour" -> {
                        val res = input * 24
                        result.value = formatResult(res)
                        mathExpression.value = "$input × 24 = ${formatResult(res)}"
                    }
                    else -> {
                        result.value = formatResult(input)
                        mathExpression.value = "No conversion applied"
                    }
                }
            }

            // ✅ Pressure
            "Pressure" -> {
                when (fromUnit to toUnit) {
                    "Pascal" to "Bar" -> {
                        val res = input / 100000
                        result.value = formatResult(res)
                        mathExpression.value = "$input ÷ 100000 = ${formatResult(res)}"
                    }
                    "Bar" to "Pascal" -> {
                        val res = input * 100000
                        result.value = formatResult(res)
                        mathExpression.value = "$input × 100000 = ${formatResult(res)}"
                    }
                    "Pascal" to "Atmosphere" -> {
                        val res = input / 101325
                        result.value = formatResult(res)
                        mathExpression.value = "$input ÷ 101325 = ${formatResult(res)}"
                    }
                    "Atmosphere" to "Pascal" -> {
                        val res = input * 101325
                        result.value = formatResult(res)
                        mathExpression.value = "$input × 101325 = ${formatResult(res)}"
                    }
                    "Bar" to "Atmosphere" -> {
                        val res = input / 1.01325
                        result.value = formatResult(res)
                        mathExpression.value = "$input ÷ 1.01325 = ${formatResult(res)}"
                    }
                    "Atmosphere" to "Bar" -> {
                        val res = input * 1.01325
                        result.value = formatResult(res)
                        mathExpression.value = "$input × 1.01325 = ${formatResult(res)}"
                    }
                    else -> {
                        result.value = formatResult(input)
                        mathExpression.value = "No conversion applied"
                    }
                }
            }

            // ✅ Storage
            "Storage" -> {
                when (fromUnit to toUnit) {
                    "Bit" to "Byte" -> {
                        val res = input / 8
                        result.value = formatResult(res)
                        mathExpression.value = "$input ÷ 8 = ${formatResult(res)}"
                    }
                    "Byte" to "Bit" -> {
                        val res = input * 8
                        result.value = formatResult(res)
                        mathExpression.value = "$input × 8 = ${formatResult(res)}"
                    }
                    "Byte" to "Kilobyte" -> {
                        val res = input / 1024
                        result.value = formatResult(res)
                        mathExpression.value = "$input ÷ 1024 = ${formatResult(res)}"
                    }
                    "Kilobyte" to "Byte" -> {
                        val res = input * 1024
                        result.value = formatResult(res)
                        mathExpression.value = "$input × 1024 = ${formatResult(res)}"
                    }
                    "Kilobyte" to "Megabyte" -> {
                        val res = input / 1024
                        result.value = formatResult(res)
                        mathExpression.value = "$input ÷ 1024 = ${formatResult(res)}"
                    }
                    "Megabyte" to "Kilobyte" -> {
                        val res = input * 1024
                        result.value = formatResult(res)
                        mathExpression.value = "$input × 1024 = ${formatResult(res)}"
                    }
                    "Megabyte" to "Gigabyte" -> {
                        val res = input / 1024
                        result.value = formatResult(res)
                        mathExpression.value = "$input ÷ 1024 = ${formatResult(res)}"
                    }
                    "Gigabyte" to "Megabyte" -> {
                        val res = input * 1024
                        result.value = formatResult(res)
                        mathExpression.value = "$input × 1024 = ${formatResult(res)}"
                    }
                    else -> {
                        result.value = formatResult(input)
                        mathExpression.value = "No conversion applied"
                    }
                }
            }
        }
    }
}

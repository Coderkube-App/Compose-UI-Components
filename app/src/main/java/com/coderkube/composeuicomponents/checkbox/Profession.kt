package com.coderkube.composeuicomponents.checkbox

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf

data class Profession(var text: String, var value: MutableState<Boolean> = mutableStateOf(false))
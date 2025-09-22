// RegistrationScreen.kt
package com.example.cobacompose

import android.app.DatePickerDialog
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.cobacompose.ui.theme.HeaderSection
import com.example.cobacompose.ui.theme.RegistrasiTheme
import java.util.*

@Composable
fun RegistrationScreen() {
    // State untuk menyimpan data form
    var nim by remember { mutableStateOf("") }
    var nama by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var tanggalLahir by remember { mutableStateOf("") }

    val context = LocalContext.current

    // Date picker dialog
    val calendar = Calendar.getInstance()
    val datePickerDialog = DatePickerDialog(
        context,
        { _, year, month, dayOfMonth ->
            tanggalLahir = "$dayOfMonth/${month + 1}/$year"
        },
        calendar.get(Calendar.YEAR),
        calendar.get(Calendar.MONTH),
        calendar.get(Calendar.DAY_OF_MONTH)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Header Component
        HeaderSection()

        // Form Components
        FormRegistration(
            nim = nim,
            onNimChange = { nim = it },
            nama = nama,
            onNamaChange = { nama = it },
            email = email,
            onEmailChange = { email = it },
            tanggalLahir = tanggalLahir,
            onDatePickerClick = { datePickerDialog.show() }
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Button Component
        DaftarButton(
            nim = nim,
            nama = nama,
            email = email,
            tanggalLahir = tanggalLahir,
            context = context
        )
    }
}

@Preview(showBackground = true)
@Composable
fun RegistrationScreenPreview() {
    RegistrasiTheme {
        RegistrationScreen()
    }
}
package com.example.cobacompose

// FormRegistration.kt

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cobacompose.RegistrationScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormRegistration(
    nim: String,
    onNimChange: (String) -> Unit,
    nama: String,
    onNamaChange: (String) -> Unit,
    email: String,
    onEmailChange: (String) -> Unit,
    tanggalLahir: String,
    onDatePickerClick: () -> Unit
) {
    // Judul Form
    Text(
        text = "Form Registrasi",
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(bottom = 24.dp)
    )

    // Input NIM
    OutlinedTextField(
        value = nim,
        onValueChange = onNimChange,
        label = { Text("NIM") },
        modifier = Modifier.fillMaxWidth(),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        singleLine = true
    )

    Spacer(modifier = Modifier.height(16.dp))

    // Input Nama
    OutlinedTextField(
        value = nama,
        onValueChange = onNamaChange,
        label = { Text("Nama Lengkap") },
        modifier = Modifier.fillMaxWidth(),
        singleLine = true
    )

    Spacer(modifier = Modifier.height(16.dp))

    // Input Email
    OutlinedTextField(
        value = email,
        onValueChange = onEmailChange,
        label = { Text("Email") },
        modifier = Modifier.fillMaxWidth(),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
        singleLine = true
    )

    Spacer(modifier = Modifier.height(16.dp))

    // Input Tanggal Lahir
    OutlinedTextField(
        value = tanggalLahir,
        onValueChange = { },
        label = { Text("Tanggal Lahir") },
        modifier = Modifier.fillMaxWidth(),
        readOnly = true,
        trailingIcon = {
            IconButton(onClick = onDatePickerClick) {
                Icon(
                    imageVector = Icons.Default.DateRange,
                    contentDescription = "Pilih Tanggal"
                )
            }
        }
    )
}
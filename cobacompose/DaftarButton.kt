package com.example.cobacompose

// DaftarButton.kt

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DaftarButton(
    nim: String,
    nama: String,
    email: String,
    tanggalLahir: String,
    context: Context
) {
    Button(
        onClick = {
            if (nim.isNotBlank() && nama.isNotBlank() &&
                email.isNotBlank() && tanggalLahir.isNotBlank()) {
                Toast.makeText(
                    context,
                    "Registrasi berhasil!\nNIM: $nim\nNama: $nama\nEmail: $email\nTanggal Lahir: $tanggalLahir",
                    Toast.LENGTH_LONG
                ).show()
            } else {
                Toast.makeText(
                    context,
                    "Harap lengkapi semua field!",
                    Toast.LENGTH_SHORT
                ).show()
            }
        },
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary
        )
    ) {
        Text(
            text = "DAFTAR",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )
    }
}
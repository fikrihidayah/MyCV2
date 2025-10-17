package com.filkom.mycv2.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.filkom.mycv2.data.UserData

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    user: UserData,
    onDaftarLagi: () -> Unit,
    onBackList: () -> Unit
) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Halaman Detail") }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            Text("NIM   : ${user.nim}")
            Text("Nama  : ${user.nama}")
            Text("Email : ${user.email}")
            Text("Alamat: ${user.alamat}")
            Spacer(Modifier.height(16.dp))
            Button(onClick = onDaftarLagi, modifier = Modifier.fillMaxWidth()) { Text("Daftar Lagi") }
            Spacer(Modifier.height(8.dp))
            OutlinedButton(onClick = onBackList, modifier = Modifier.fillMaxWidth()) { Text("Kembali ke List") }
        }
    }
}
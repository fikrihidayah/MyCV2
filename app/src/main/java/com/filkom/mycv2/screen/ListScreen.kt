package com.filkom.mycv2.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.filkom.mycv2.viewmodel.UserViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListScreen(
    viewModel: UserViewModel,
    onAddNew: () -> Unit,
    onOpenDetail: (Int) -> Unit
) {
    val users by viewModel.userList.collectAsState()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Daftar Pengguna") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddNew) { Text("+") }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            contentPadding = PaddingValues(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            itemsIndexed(users) { index, user ->
                UserCard(user = user, onClick = { onOpenDetail(index) })
            }
        }
    }
}
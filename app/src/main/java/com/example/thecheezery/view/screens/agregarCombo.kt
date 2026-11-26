package com.example.thecheezery.view.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.thecheezery.data.database.AppDatabase
import com.example.thecheezery.data.database.repository.CheezeryRepository
import com.example.thecheezery.viewmodel.AgregarComboViewModel

class AgregarComboViewModelFactory(private val context: android.content.Context) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AgregarComboViewModel::class.java)) {
            val database = AppDatabase.getInstance(context)
            val repository = CheezeryRepository(database)
            @Suppress("UNCHECKED_CAST")
            return AgregarComboViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

@Composable
fun agregarCombo(
    onComboAdded: () -> Unit = {},
    modifier: Modifier = Modifier
){
    val context = LocalContext.current
    val viewModel: AgregarComboViewModel = viewModel(
        factory = AgregarComboViewModelFactory(context)
    )
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(uiState.isSaved) {
        if (uiState.isSaved) {
            onComboAdded()
        }
    }

    Column(
        modifier = modifier
            .padding(16.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(50.dp))

        TextField(
            value = uiState.name,
            onValueChange = { viewModel.onNameChange(it) },
            placeholder = { Text(text = "Nombre del combo") },
            modifier = Modifier.fillMaxWidth(),
            isError = uiState.nameError != null
        )
        if (uiState.nameError != null) {
            Text(text = uiState.nameError!!, color = Color.Red)
        }

        Spacer(Modifier.height(20.dp))

        TextField(
            value = uiState.price,
            onValueChange = { viewModel.onPriceChange(it) },
            placeholder = { Text(text = "Precio del combo") },
            modifier = Modifier.fillMaxWidth(),
            isError = uiState.priceError != null
        )
        if (uiState.priceError != null) {
            Text(text = uiState.priceError!!, color = Color.Red)
        }

        Spacer(Modifier.height(50.dp))

        Button(
            onClick = { viewModel.saveCombo() }
        ) {
            Text("Agregar combo")
        }
    }
}

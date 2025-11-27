package com.example.navigationlab2

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun HomeMainScreen(
    onNavigateToDetails: () -> Unit,
    viewModel: HomeViewModel = viewModel()
) {
    var rememberCounter by remember { mutableStateOf(0) }
    var saveableCounter by rememberSaveable { mutableStateOf(0) }

    val viewModelCounter by viewModel.counter
    val viewModelText by viewModel.text

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "🏠 Головний екран",
            style = MaterialTheme.typography.headlineLarge
        )

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "Remember: $rememberCounter",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.error
        )

        Button(
            onClick = { rememberCounter++ },
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .height(56.dp)
        ) {
            Text("Збільшити Remember")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "RememberSaveable: $saveableCounter",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.primary
        )

        Button(
            onClick = { saveableCounter++ },
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .height(56.dp)
        ) {
            Text("Збільшити Saveable")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "ViewModel: $viewModelCounter",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.secondary
        )

        Text(
            text = viewModelText,
            style = MaterialTheme.typography.bodyMedium
        )

        Button(
            onClick = { viewModel.incrementCounter() },
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .height(56.dp)
        ) {
            Text("Збільшити ViewModel")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "↻ Поверніть екран щоб побачити різницю!",
            style = MaterialTheme.typography.labelMedium
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = onNavigateToDetails,
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.tertiary
            )
        ) {
            Text("➜ Перейти до деталей")
        }
    }
}
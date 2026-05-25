package com.example.practica10.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.practica10.data.model.Pokemon
import com.example.practica10.ui.viewmodel.PokemonViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PokemonScreen(viewModel: PokemonViewModel) {
    val pokemons by viewModel.pokemons
    val isLoading by viewModel.isLoading
    var showDialog by remember { mutableStateOf(false) }
    var selectedPokemon by remember { mutableStateOf<Pokemon?>(null) }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Pokemon CRUD") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                selectedPokemon = null
                showDialog = true
            }) {
                Icon(Icons.Default.Add, contentDescription = "Add Pokemon")
            }
        }
    ) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues).fillMaxSize()) {
            if (isLoading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            } else {
                LazyColumn {
                    items(pokemons) { pokemon ->
                        PokemonItem(
                            pokemon = pokemon,
                            onEdit = {
                                selectedPokemon = pokemon
                                showDialog = true
                            },
                            onDelete = {
                                pokemon.id?.let { viewModel.deletePokemon(it) }
                            }
                        )
                    }
                }
            }
        }

        if (showDialog) {
            PokemonDialog(
                pokemon = selectedPokemon,
                onDismiss = { showDialog = false },
                onConfirm = { name, type, imageUrl ->
                    if (selectedPokemon == null) {
                        viewModel.addPokemon(name, type, imageUrl)
                    } else {
                        selectedPokemon?.id?.let { viewModel.updatePokemon(it, name, type, imageUrl) }
                    }
                    showDialog = false
                }
            )
        }
    }
}

@Composable
fun PokemonItem(pokemon: Pokemon, onEdit: () -> Unit, onDelete: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = pokemon.imageUrl,
                contentDescription = pokemon.name,
                modifier = Modifier.size(64.dp),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = pokemon.name, style = MaterialTheme.typography.titleMedium)
                Text(text = pokemon.type, style = MaterialTheme.typography.bodyMedium)
            }
            IconButton(onClick = onEdit) {
                Icon(Icons.Default.Edit, contentDescription = "Edit")
            }
            IconButton(onClick = onDelete) {
                Icon(Icons.Default.Delete, contentDescription = "Delete")
            }
        }
    }
}

@Composable
fun PokemonDialog(
    pokemon: Pokemon?,
    onDismiss: () -> Unit,
    onConfirm: (String, String, String) -> Unit
) {
    var name by remember(pokemon) { mutableStateOf(pokemon?.name ?: "") }
    var type by remember(pokemon) { mutableStateOf(pokemon?.type ?: "") }
    var imageUrl by remember(pokemon) { mutableStateOf(pokemon?.imageUrl ?: "") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (pokemon == null) "Add Pokemon" else "Edit Pokemon") },
        text = {
            Column {
                TextField(value = name, onValueChange = { name = it }, label = { Text("Name") })
                Spacer(modifier = Modifier.height(8.dp))
                TextField(value = type, onValueChange = { type = it }, label = { Text("Type") })
                Spacer(modifier = Modifier.height(8.dp))
                TextField(value = imageUrl, onValueChange = { imageUrl = it }, label = { Text("Image URL") })
            }
        },
        confirmButton = {
            Button(onClick = { onConfirm(name, type, imageUrl) }) {
                Text("Confirm")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}

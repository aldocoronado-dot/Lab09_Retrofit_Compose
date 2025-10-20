package com.example.lab09

import android.util.Log
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.lab09.model.ProductModel
import com.example.lab09.network.ProductApiService

@Composable
fun ScreenProducts(navController: NavHostController, servicio: ProductApiService) {
    var listaProductos: SnapshotStateList<ProductModel> = remember { mutableStateListOf() }

    LaunchedEffect(Unit) {
        val response = servicio.getProducts()
        response.products.forEach { listaProductos.add(it) }
    }

    LazyColumn {
        items(listaProductos) { item ->
            Row(modifier = Modifier.padding(8.dp)) {
                Text(
                    text = item.id.toString(),
                    modifier = Modifier.weight(0.1f),
                    textAlign = TextAlign.End
                )
                Spacer(Modifier.padding(horizontal = 4.dp))
                Text(
                    text = item.title,
                    modifier = Modifier.weight(0.6f)
                )
                IconButton(
                    onClick = {
                        navController.navigate("productsVer/${item.id}")
                        Log.i("PRODUCTS", "ID = ${item.id}")
                    },
                    modifier = Modifier.weight(0.1f)
                ) {
                    Icon(imageVector = Icons.Outlined.Search, contentDescription = "Ver Detalle")
                }
            }
        }
    }
}

@Composable
fun ScreenProductDetail(navController: NavHostController, servicio: ProductApiService, id: Int) {
    var producto by remember { mutableStateOf<ProductModel?>(null) }

    LaunchedEffect(Unit) {
        val response = servicio.getProducts()
        producto = response.products.find { it.id == id }
    }

    Column(
        Modifier
            .padding(8.dp)
            .fillMaxSize()
    ) {
        if (producto != null) {
            OutlinedTextField(
                value = producto!!.id.toString(),
                onValueChange = {},
                label = { Text("ID") },
                readOnly = true
            )
            OutlinedTextField(
                value = producto!!.title,
                onValueChange = {},
                label = { Text("Título") },
                readOnly = true
            )
            OutlinedTextField(
                value = producto!!.description,
                onValueChange = {},
                label = { Text("Descripción") },
                readOnly = true
            )
            OutlinedTextField(
                value = producto!!.price.toString(),
                onValueChange = {},
                label = { Text("Precio") },
                readOnly = true
            )
        }
    }
}

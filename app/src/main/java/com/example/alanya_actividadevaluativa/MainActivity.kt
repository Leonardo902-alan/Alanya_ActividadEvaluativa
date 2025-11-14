package com.example.alanya_actividadevaluativa

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import com.example.alanya_actividadevaluativa.data.local.AppDatabase
import com.example.alanya_actividadevaluativa.data.local.Producto
import com.example.alanya_actividadevaluativa.data.repository.ProductoRepository
import com.example.alanya_actividadevaluativa.ui.ProductoViewModel
import com.example.alanya_actividadevaluativa.ui.screens.FormScreen
import com.example.alanya_actividadevaluativa.ui.screens.ListScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = AppDatabase.getInstance(applicationContext)
        val repo = ProductoRepository(db.productoDao())

        val vmFactory = object : ViewModelProvider.Factory {
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                @Suppress("UNCHECKED_CAST")
                return ProductoViewModel(repo) as T
            }
        }

        val vm = ViewModelProvider(this, vmFactory)[ProductoViewModel::class.java]

        setContent {
            var screen by remember { mutableStateOf("list") }
            var editingProducto by remember { mutableStateOf<Producto?>(null) }
            val snackbarHostState = remember { SnackbarHostState() }

            Scaffold(
                snackbarHost = { SnackbarHost(snackbarHostState) }
            ) { paddingValues ->
                when(screen) {
                    "list" -> ListScreen(
                        viewModel = vm,
                        onAdd = {
                            editingProducto = null
                            screen = "form"
                        },
                        onEdit = { p ->
                            editingProducto = p
                            screen = "form"
                        },
                        modifier = Modifier.padding(paddingValues)
                    )

                    "form" -> FormScreen(
                        viewModel = vm,
                        producto = editingProducto,
                        onDone = {
                            screen = "list"
                        },
                        onCancel = {
                            screen = "list"
                        },
                        snackbarHostState = snackbarHostState,
                        modifier = Modifier.padding(paddingValues)
                    )
                }
            }
        }
    }
}
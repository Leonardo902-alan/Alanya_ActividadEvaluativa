package com.example.alanya_actividadevaluativa.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.alanya_actividadevaluativa.data.local.Producto
import com.example.alanya_actividadevaluativa.data.repository.ProductoRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class ProductoViewModel(private val repository: ProductoRepository) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    val productos: StateFlow<List<Producto>> = _searchQuery
        .flatMapLatest { query ->
            if (query.isEmpty()) {
                repository.getAllProductos()
            } else {
                repository.searchProductos(query)
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun insertProducto(producto: Producto, onSuccess: () -> Unit, onError: (String) -> Unit) {
        viewModelScope.launch {
            try {
                // Validaciones
                if (producto.nombre.isBlank()) {
                    onError("El nombre es obligatorio")
                    return@launch
                }
                if (producto.precio <= 0) {
                    onError("El precio debe ser mayor a 0")
                    return@launch
                }
                if (producto.stock < 0) {
                    onError("El stock no puede ser negativo")
                    return@launch
                }
                if (producto.codigoBarras.length != 13) {
                    onError("El código de barras debe tener 13 caracteres")
                    return@launch
                }

                // Validar código de barras único
                val existing = repository.getProductoByCodigoBarras(producto.codigoBarras)
                if (existing != null && existing.idProducto != producto.idProducto) {
                    onError("El código de barras ya existe")
                    return@launch
                }

                repository.insertProducto(producto)
                onSuccess()
            } catch (e: Exception) {
                onError("Error al guardar: ${e.message}")
            }
        }
    }

    fun updateProducto(producto: Producto, onSuccess: () -> Unit, onError: (String) -> Unit) {
        viewModelScope.launch {
            try {
                // Validaciones
                if (producto.nombre.isBlank()) {
                    onError("El nombre es obligatorio")
                    return@launch
                }
                if (producto.precio <= 0) {
                    onError("El precio debe ser mayor a 0")
                    return@launch
                }
                if (producto.stock < 0) {
                    onError("El stock no puede ser negativo")
                    return@launch
                }
                if (producto.codigoBarras.length != 13) {
                    onError("El código de barras debe tener 13 caracteres")
                    return@launch
                }

                // Validar código de barras único
                val existing = repository.getProductoByCodigoBarras(producto.codigoBarras)
                if (existing != null && existing.idProducto != producto.idProducto) {
                    onError("El código de barras ya existe")
                    return@launch
                }

                repository.updateProducto(producto)
                onSuccess()
            } catch (e: Exception) {
                onError("Error al actualizar: ${e.message}")
            }
        }
    }

    fun deleteProducto(producto: Producto, onSuccess: () -> Unit, onError: (String) -> Unit) {
        viewModelScope.launch {
            try {
                repository.deleteProducto(producto)
                onSuccess()
            } catch (e: Exception) {
                onError("Error al eliminar: ${e.message}")
            }
        }
    }
}
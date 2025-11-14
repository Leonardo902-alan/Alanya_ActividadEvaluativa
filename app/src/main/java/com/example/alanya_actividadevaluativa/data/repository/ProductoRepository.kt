package com.example.alanya_actividadevaluativa.data.repository

import com.example.alanya_actividadevaluativa.data.local.Producto
import com.example.alanya_actividadevaluativa.data.local.ProductoDao
import kotlinx.coroutines.flow.Flow

class ProductoRepository(private val dao: ProductoDao) {

    fun getAllProductos(): Flow<List<Producto>> = dao.getAllProductos()

    fun searchProductos(query: String): Flow<List<Producto>> = dao.searchProductos(query)

    suspend fun getProductoById(id: Int): Producto? = dao.getProductoById(id)

    suspend fun insertProducto(producto: Producto) = dao.insertProducto(producto)

    suspend fun updateProducto(producto: Producto) = dao.updateProducto(producto)

    suspend fun deleteProducto(producto: Producto) = dao.deleteProducto(producto)

    suspend fun getProductoByCodigoBarras(codigo: String): Producto? =
        dao.getProductoByCodigoBarras(codigo)
}
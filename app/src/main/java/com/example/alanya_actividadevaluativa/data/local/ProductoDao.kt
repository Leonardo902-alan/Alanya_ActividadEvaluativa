package com.example.alanya_actividadevaluativa.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductoDao {

    @Query("SELECT * FROM productos")
    fun getAllProductos(): Flow<List<Producto>>

    @Query("SELECT * FROM productos WHERE nombre LIKE '%' || :query || '%' OR categoria LIKE '%' || :query || '%'")
    fun searchProductos(query: String): Flow<List<Producto>>

    @Query("SELECT * FROM productos WHERE idProducto = :id")
    suspend fun getProductoById(id: Int): Producto?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProducto(producto: Producto): Long

    @Update
    suspend fun updateProducto(producto: Producto)

    @Delete
    suspend fun deleteProducto(producto: Producto)

    @Query("SELECT * FROM productos WHERE codigoBarras = :codigo LIMIT 1")
    suspend fun getProductoByCodigoBarras(codigo: String): Producto?
}
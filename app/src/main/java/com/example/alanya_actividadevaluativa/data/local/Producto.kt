package com.example.alanya_actividadevaluativa.data.local

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "productos")
data class Producto(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "idProducto")
    val idProducto: Int = 0,

    @ColumnInfo(name = "nombre")
    val nombre: String,

    @ColumnInfo(name = "categoria")
    val categoria: String,

    @ColumnInfo(name = "precio")
    val precio: Double,

    @ColumnInfo(name = "stock")
    val stock: Int,

    @ColumnInfo(name = "codigoBarras")
    val codigoBarras: String,

    @ColumnInfo(name = "descripcion")
    val descripcion: String
)
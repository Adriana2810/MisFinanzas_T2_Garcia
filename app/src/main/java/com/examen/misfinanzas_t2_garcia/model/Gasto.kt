package com.examen.misfinanzas_t2_garcia.model

@Entity(tableName = "gastos")
data class Gasto(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val monto: Double,
    val descripcion: String?,
    val fecha: String,
    val categoria: String
)

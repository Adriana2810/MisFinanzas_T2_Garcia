package com.examen.misfinanzas_t2_garcia.data

@Dao
interface GastoDao {
    @Insert
    suspend fun insertar(gasto: Gasto)

    @Query("SELECT * FROM gastos ORDER BY fecha DESC")
    suspend fun obtenerTodos(): List<Gasto>

    @Query("DELETE FROM gastos WHERE id = :id")
    suspend fun eliminar(id: Int)

    @Query("SELECT SUM(monto) FROM gastos WHERE categoria = :categoria AND fecha LIKE :mesActual")
    suspend fun totalPorCategoriaMes(categoria: String, mesActual: String): Double
}

package com.examen.misfinanzas_t2_garcia.viewmodel

class GastoViewModel(application: Application) : AndroidViewModel(application) {
    private val db = Room.databaseBuilder(
        application,
        AppDatabase::class.java,
        "misfinanzas_db"
    ).build()

    suspend fun insertar(gasto: Gasto) = db.gastoDao().insertar(gasto)
    suspend fun obtenerTodos() = db.gastoDao().obtenerTodos()
    suspend fun eliminar(id: Int) = db.gastoDao().eliminar(id)
    suspend fun totalPorCategoriaMes(categoria: String, mesActual: String) =
        db.gastoDao().totalPorCategoriaMes(categoria, mesActual)

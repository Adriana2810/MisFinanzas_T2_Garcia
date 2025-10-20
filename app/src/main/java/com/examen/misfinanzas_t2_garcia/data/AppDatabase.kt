package com.examen.misfinanzas_t2_garcia.data

@Database(entities = [Gasto::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun gastoDao(): GastoDao
}

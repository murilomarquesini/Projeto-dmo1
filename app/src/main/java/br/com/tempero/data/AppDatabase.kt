package br.com.tempero.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import br.com.tempero.model.Receita
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(entities = [Receita::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun receitaDao(): ReceitaDao

    companion object {
        @Volatile
        private var instancia: AppDatabase? = null

        fun obter(context: Context): AppDatabase {
            val appContext = context.applicationContext
            return instancia ?: synchronized(this) {
                instancia ?: Room.databaseBuilder(appContext, AppDatabase::class.java, "tempero.db")
                    .addCallback(PopularBanco(appContext))
                    .build()
                    .also { instancia = it }
            }
        }
    }

    private class PopularBanco(private val appContext: Context) : RoomDatabase.Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            CoroutineScope(Dispatchers.IO).launch {
                AppDatabase.obter(appContext).receitaDao().inserirTodas(ReceitasIniciais.lista)
            }
        }
    }
}

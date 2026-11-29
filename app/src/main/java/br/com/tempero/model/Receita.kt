package br.com.tempero.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "receitas")
data class Receita(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nome: String,
    val categoria: String,
    val ingredientes: String,
    val modoPreparo: String,
    val imagemUri: String? = null,
    val linkVideo: String? = null,
    val favorita: Boolean = false
)

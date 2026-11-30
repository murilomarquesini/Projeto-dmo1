package br.com.tempero.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import br.com.tempero.model.Receita
import kotlinx.coroutines.flow.Flow
import androidx.room.OnConflictStrategy

@Dao
interface ReceitaDao {

    @Query("SELECT * FROM receitas ORDER BY nome COLLATE NOCASE ASC")
    fun observarTodas(): Flow<List<Receita>>

    @Query("SELECT * FROM receitas WHERE id = :id")
    fun observarPorId(id: Int): Flow<Receita?>

    @Query("SELECT * FROM receitas WHERE id = :id")
    suspend fun buscarPorId(id: Int): Receita?

    @Insert
    suspend fun inserir(receita: Receita): Long

    @Insert
    suspend fun inserirTodas(receitas: List<Receita>)

    @Update
    suspend fun atualizar(receita: Receita)

    @Delete
    suspend fun excluir(receita: Receita)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun importarReceitas(receitas: List<Receita>)
}

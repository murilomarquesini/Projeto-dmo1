package br.com.tempero.repository

import br.com.tempero.model.Receita
import br.com.tempero.model.ReceitaApiDto
import br.com.tempero.model.Categoria
import br.com.tempero.data.ReceitaDao
import br.com.tempero.data.api.RetrofitClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ReceitaRepository (
    private val receitaDao: ReceitaDao
){
    fun converterReceita(dto: ReceitaApiDto): Receita {

        val categoria = when (dto.categoria?.lowercase()) {
            "doce" -> Categoria.DOCE.name
            "salgado" -> Categoria.SALGADO.name
            else -> Categoria.OUTRA.name
        }
        return Receita(
            id = 0,
            nome = dto.nome,
            categoria = categoria,
            ingredientes = dto.ingredientes.orEmpty(),
            modoPreparo = dto.modoPreparo.orEmpty(),
            imagemUri = dto.imagemUrl,
            linkVideo = null,
            favorita = false,
            apiId = dto.id
        )
    }

    suspend fun importarReceitasDaApi() {
        withContext(Dispatchers.IO) {
            val response = RetrofitClient.api
                .listarReceitas(page = 1, limit = 100)
                .execute()
            if (response.isSuccessful) {
                val receitasApi = response.body()?.items.orEmpty()
                val receitasConvertidas = receitasApi.map {
                    converterReceita(it)
                }
                receitaDao.importarReceitas(receitasConvertidas)
            } else {
                throw Exception("HTTP ${response.code()}")
            }
        }
    }
}
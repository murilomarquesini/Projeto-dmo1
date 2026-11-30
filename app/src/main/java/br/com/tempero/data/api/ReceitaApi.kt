package br.com.tempero.data.api

import br.com.tempero.model.ReceitaResponse
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

interface ReceitaApi {

    @GET("receitas/todas")
    fun listarReceitas(
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 20
    ): Call<ReceitaResponse>
}
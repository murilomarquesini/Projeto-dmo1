package br.com.tempero.model

import com.google.gson.annotations.SerializedName

data class Receita(
    val id: Int,

    @SerializedName("receita") val nome: String,
    @SerializedName("ingredientes") val ingredientes: String?,
    @SerializedName("modo_preparo") val modoPreparo: String?,
    @SerializedName("link_imagem") val imagemUrl: String?,
    @SerializedName("tipo") val categoria: String?,
    @SerializedName("IngredientesBase") val ingredientesBase: List<IngredientesBase>?
)

data class IngredientesBase(
    val id: Int,

    @SerializedName("nomesIngrediente") val nomes: List<String>,
    @SerializedName("receita_id") val receitaId: Int
)

package br.com.tempero.model

data class ResultadoReceita(
    val receita: Receita,
    val compatibilidade: Int,
    val ingredientesEncontrados: List<String>,
    val ingredientesFaltantes: List<String>
)

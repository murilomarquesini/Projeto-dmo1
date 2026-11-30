package br.com.tempero.utils

import java.text.Normalizer
import java.util.Locale
import br.com.tempero.model.Receita
import br.com.tempero.model.ResultadoReceita
import kotlin.math.roundToInt

object IngredienteMatcher {

    fun normalizar(texto: String): String {

        return Normalizer
            .normalize(texto, Normalizer.Form.NFD)
            .replace(Regex("\\p{M}+"), "")
            .lowercase(Locale.ROOT)
            .trim()
            .replace(Regex("\\s+"), " ")
    }

    fun extrairIngredientes(texto: String): List<String> {
        return texto
            .split(Regex("[,;\\n]+"))
            .map { it.trim() }
            .filter { it.isNotBlank() }
            .distinctBy { normalizar(it) }
    }

    fun compararIngrediente(
        necessario: String,
        disponivel: String
    ): Boolean {
        val ingredienteReceita = normalizar(necessario)
        val ingredienteUsuario = normalizar(disponivel)

        if (ingredienteUsuario.isBlank()) return false
        val termo = Regex.escape(ingredienteUsuario)
        val expressao = Regex("\\b${termo}s?\\b")

        return expressao.containsMatchIn(ingredienteReceita)
    }

    fun calcularCompatibilidade(
        receita: Receita,
        disponiveis: List<String>
    ): ResultadoReceita {

        val necessarios = extrairIngredientes(
            receita.ingredientes
        )
        val encontrados = necessarios.filter { necessario ->
            disponiveis.any { disponivel ->
                compararIngrediente(
                    necessario,
                    disponivel
                )
            }
        }

        val faltantes = necessarios.filter {
            it !in encontrados
        }

        val porcentagem = if (necessarios.isEmpty()) {
            0
        } else {
            (encontrados.size.toDouble() /
                    necessarios.size * 100).roundToInt()
        }

        return ResultadoReceita(
            receita = receita,
            compatibilidade = porcentagem,
            ingredientesEncontrados = encontrados,
            ingredientesFaltantes = faltantes
        )
    }

    fun buscarReceitasCompativeis(
        receitas: List<Receita>,
        disponiveis: List<String>
    ): List<ResultadoReceita> {

        return receitas
            .map { receita ->
                calcularCompatibilidade(
                    receita,
                    disponiveis
                )
            }
            .filter {
                it.compatibilidade > 0
            }
            .sortedByDescending {
                it.compatibilidade
            }
    }
}
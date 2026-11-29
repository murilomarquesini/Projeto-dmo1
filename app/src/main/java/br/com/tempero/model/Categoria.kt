package br.com.tempero.model

import androidx.annotation.StringRes
import br.com.tempero.R

enum class Categoria(@StringRes val rotulo: Int) {
    DOCE(R.string.category_sweet),
    SALGADO(R.string.category_savory),
    OUTRA(R.string.category_other);

    companion object {
        fun deNome(nome: String): Categoria =
            entries.firstOrNull { it.name == nome } ?: OUTRA
    }
}

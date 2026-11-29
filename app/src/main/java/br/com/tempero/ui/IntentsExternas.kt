package br.com.tempero.ui

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import br.com.tempero.R
import br.com.tempero.model.Receita

const val URL_CANAL = "https://www.youtube.com/@ReceitasdePai"

fun Context.abrirLink(url: String) {
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
    try {
        startActivity(intent)
    } catch (e: ActivityNotFoundException) {
        Toast.makeText(this, R.string.error_open_link, Toast.LENGTH_SHORT).show()
    }
}

fun Context.compartilharReceita(receita: Receita) {
    val texto = buildString {
        append(getString(R.string.share_message, receita.nome, receita.ingredientes))
        if (!receita.linkVideo.isNullOrBlank()) {
            append("\n\n")
            append(getString(R.string.share_video_line, receita.linkVideo))
        }
    }
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_SUBJECT, receita.nome)
        putExtra(Intent.EXTRA_TEXT, texto)
    }
    startActivity(Intent.createChooser(intent, getString(R.string.share_chooser_title)))
}

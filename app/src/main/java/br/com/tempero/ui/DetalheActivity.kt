package br.com.tempero.ui

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import br.com.tempero.R
import br.com.tempero.data.AppDatabase
import br.com.tempero.data.ReceitaDao
import br.com.tempero.databinding.ActivityDetalheBinding
import br.com.tempero.model.Categoria
import br.com.tempero.model.Receita
import com.bumptech.glide.Glide
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.launch

class DetalheActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetalheBinding
    private lateinit var dao: ReceitaDao

    private var receitaId = Extras.SEM_ID
    private var receitaAtual: Receita? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityDetalheBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.main.aplicarInsetsDoSistema()

        dao = AppDatabase.obter(this).receitaDao()
        receitaId = intent.getIntExtra(Extras.RECEITA_ID, Extras.SEM_ID)

        configurarBotoes()
        observarReceita()
    }

    private fun configurarBotoes() {
        binding.btnWatch.setOnClickListener {
            receitaAtual?.linkVideo?.let { link -> abrirLink(link) }
        }
        binding.btnShare.setOnClickListener {
            receitaAtual?.let { receita -> compartilharReceita(receita) }
        }
        binding.btnFavorite.setOnClickListener { alternarFavorita() }
        binding.btnEdit.setOnClickListener { abrirEdicao() }
        binding.btnDelete.setOnClickListener { confirmarExclusao() }
    }

    private fun observarReceita() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                dao.observarPorId(receitaId).collect { receita ->
                    if (receita == null) {
                        finish()
                    } else {
                        receitaAtual = receita
                        exibir(receita)
                    }
                }
            }
        }
    }

    private fun exibir(receita: Receita) {
        with(binding) {
            tvNome.text = receita.nome
            tvCategoria.setText(Categoria.deNome(receita.categoria).rotulo)
            tvIngredientes.text = receita.ingredientes
            tvPreparo.text = receita.modoPreparo
            btnWatch.visibility =
                if (receita.linkVideo.isNullOrBlank()) View.GONE else View.VISIBLE
            btnFavorite.setText(
                if (receita.favorita) R.string.favorite_remove else R.string.favorite_add
            )
            Glide.with(ivReceita).load(receita.imagemUri).centerCrop().into(ivReceita)
        }
    }

    private fun alternarFavorita() {
        val receita = receitaAtual ?: return
        lifecycleScope.launch {
            dao.atualizar(receita.copy(favorita = !receita.favorita))
        }
    }

    private fun abrirEdicao() {
        val intent = Intent(this, CadastroActivity::class.java)
        intent.putExtra(Extras.RECEITA_ID, receitaId)
        startActivity(intent)
    }

    private fun confirmarExclusao() {
        val receita = receitaAtual ?: return
        MaterialAlertDialogBuilder(this)
            .setTitle(R.string.delete_confirm_title)
            .setMessage(getString(R.string.delete_confirm_message, receita.nome))
            .setNegativeButton(R.string.cancel, null)
            .setPositiveButton(R.string.delete_recipe) { _, _ -> excluir(receita) }
            .show()
    }

    private fun excluir(receita: Receita) {
        lifecycleScope.launch {
            dao.excluir(receita)
            Toast.makeText(this@DetalheActivity, R.string.recipe_deleted, Toast.LENGTH_SHORT).show()
        }
    }
}

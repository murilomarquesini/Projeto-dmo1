package br.com.tempero.ui

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import br.com.tempero.R
import br.com.tempero.data.AppDatabase
import br.com.tempero.data.ReceitaDao
import br.com.tempero.databinding.ActivityCadastroBinding
import br.com.tempero.model.Categoria
import br.com.tempero.model.Receita
import com.bumptech.glide.Glide
import kotlinx.coroutines.launch

class CadastroActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCadastroBinding
    private lateinit var dao: ReceitaDao

    private var receitaId = Extras.SEM_ID
    private var receitaOriginal: Receita? = null
    private var imagemUri: String? = null

    private val seletorDeImagem =
        registerForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
            if (uri != null) {
                try {
                    contentResolver.takePersistableUriPermission(
                        uri, Intent.FLAG_GRANT_READ_URI_PERMISSION
                    )
                } catch (e: SecurityException) {
                    Toast.makeText(this, R.string.error_open_image, Toast.LENGTH_SHORT).show()
                }
                imagemUri = uri.toString()
                mostrarImagem()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityCadastroBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.main.aplicarInsetsDoSistema()

        dao = AppDatabase.obter(this).receitaDao()
        receitaId = intent.getIntExtra(Extras.RECEITA_ID, Extras.SEM_ID)

        if (savedInstanceState != null) {
            imagemUri = savedInstanceState.getString(CHAVE_IMAGEM)
            mostrarImagem()
        }

        configurarBotoes()
        if (receitaId != Extras.SEM_ID) {
            binding.tvTela.setText(R.string.edit_recipe)
            carregarReceita(preencherCampos = savedInstanceState == null)
        } else {
            binding.tvTela.setText(R.string.add_recipe)
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString(CHAVE_IMAGEM, imagemUri)
    }

    private fun configurarBotoes() {
        binding.btnChoosePhoto.setOnClickListener { seletorDeImagem.launch(arrayOf("image/*")) }
        binding.btnSave.setOnClickListener { salvar() }
        binding.btnCancel.setOnClickListener { finish() }
    }

    private fun carregarReceita(preencherCampos: Boolean) {
        lifecycleScope.launch {
            val receita = dao.buscarPorId(receitaId)
            if (receita == null) {
                finish()
                return@launch
            }
            receitaOriginal = receita
            if (preencherCampos) {
                preencher(receita)
            }
        }
    }

    private fun preencher(receita: Receita) {
        with(binding) {
            etNome.setText(receita.nome)
            etIngredientes.setText(receita.ingredientes)
            etPreparo.setText(receita.modoPreparo)
            etLink.setText(receita.linkVideo.orEmpty())
            chipGroupCategoria.check(idDoChip(Categoria.deNome(receita.categoria)))
        }
        imagemUri = receita.imagemUri
        mostrarImagem()
    }

    private fun mostrarImagem() {
        Glide.with(binding.ivPreview)
            .load(imagemUri)
            .centerCrop()
            .into(binding.ivPreview)
    }

    private fun idDoChip(categoria: Categoria): Int = when (categoria) {
        Categoria.DOCE -> R.id.chipDoce
        Categoria.SALGADO -> R.id.chipSalgado
        Categoria.OUTRA -> R.id.chipOutra
    }

    private fun categoriaSelecionada(): Categoria = when (binding.chipGroupCategoria.checkedChipId) {
        R.id.chipDoce -> Categoria.DOCE
        R.id.chipSalgado -> Categoria.SALGADO
        else -> Categoria.OUTRA
    }

    private fun validarCampos(): Boolean {
        val obrigatorio = getString(R.string.error_required)
        val link = binding.etLink.text.toString().trim()
        var valido = true

        binding.tilNome.error = null
        binding.tilIngredientes.error = null
        binding.tilPreparo.error = null
        binding.tilLink.error = null

        if (binding.etNome.text.toString().isBlank()) {
            binding.tilNome.error = obrigatorio
            valido = false
        }
        if (binding.etIngredientes.text.toString().isBlank()) {
            binding.tilIngredientes.error = obrigatorio
            valido = false
        }
        if (binding.etPreparo.text.toString().isBlank()) {
            binding.tilPreparo.error = obrigatorio
            valido = false
        }
        if (link.isNotEmpty() && !Patterns.WEB_URL.matcher(link).matches()) {
            binding.tilLink.error = getString(R.string.error_invalid_link)
            valido = false
        }
        return valido
    }

    private fun salvar() {
        if (!validarCampos()) return

        val link = binding.etLink.text.toString().trim()
        val receita = Receita(
            id = if (receitaId == Extras.SEM_ID) 0 else receitaId,
            nome = binding.etNome.text.toString().trim(),
            categoria = categoriaSelecionada().name,
            ingredientes = binding.etIngredientes.text.toString().trim(),
            modoPreparo = binding.etPreparo.text.toString().trim(),
            imagemUri = imagemUri,
            linkVideo = when {
                link.isEmpty() -> null
                link.startsWith("http", ignoreCase = true) -> link
                else -> "https://$link"
            },
            favorita = receitaOriginal?.favorita ?: false
        )

        lifecycleScope.launch {
            if (receitaId == Extras.SEM_ID) {
                dao.inserir(receita)
            } else {
                dao.atualizar(receita)
            }
            Toast.makeText(this@CadastroActivity, R.string.recipe_saved, Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    companion object {
        private const val CHAVE_IMAGEM = "chave_imagem"
    }
}

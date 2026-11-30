package br.com.tempero.ui.ingredientes

import br.com.tempero.ui.aplicarInsetsDoSistema
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import br.com.tempero.R
import br.com.tempero.adapter.ResultadoReceitaAdapter
import br.com.tempero.data.AppDatabase
import br.com.tempero.databinding.ActivityIngredientesBinding
import br.com.tempero.model.Receita
import br.com.tempero.ui.DetalheActivity
import br.com.tempero.ui.Extras
import br.com.tempero.utils.IngredienteMatcher
import com.google.android.material.chip.Chip
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class IngredientesActivity : AppCompatActivity() {
    private lateinit var binding: ActivityIngredientesBinding
    private lateinit var resultadoAdapter: ResultadoReceitaAdapter
    private val ingredientesDisponiveis = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityIngredientesBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.main.aplicarInsetsDoSistema()
        configurarLista()
        configurarBotoes()
    }

    private fun configurarLista() {
        resultadoAdapter = ResultadoReceitaAdapter { resultado ->
            abrirDetalhes(resultado.receita)
        }
        binding.rvResultados.layoutManager =
            LinearLayoutManager(this)
        binding.rvResultados.adapter = resultadoAdapter
    }

    private fun configurarBotoes() {
        binding.btnAdicionar.setOnClickListener {
            adicionarIngrediente()
        }
        binding.btnBuscar.setOnClickListener {
            buscarReceitas()
        }
        binding.btnLimpar.setOnClickListener {
            limparIngredientes()
        }
    }

    private fun adicionarIngrediente() {

        val ingrediente =
            binding.etIngrediente.text.toString().trim()

        if (ingrediente.isBlank()) return
        val duplicado = ingredientesDisponiveis.any {
            IngredienteMatcher.normalizar(it) ==
                    IngredienteMatcher.normalizar(ingrediente)
        }

        if (duplicado) {
            Toast.makeText(
                this,
                R.string.duplicate_ingredient,
                Toast.LENGTH_SHORT
            ).show()
            return
        }
        ingredientesDisponiveis.add(ingrediente)
        criarChip(ingrediente)
        resultadoAdapter.atualizarResultados(emptyList())
        binding.etIngrediente.text?.clear()
    }

    private fun criarChip(ingrediente: String) {
        val chip = Chip(this)

        chip.text = ingrediente
        chip.isCloseIconVisible = true
        chip.isCheckable = false
        chip.setOnCloseIconClickListener {
            ingredientesDisponiveis.remove(ingrediente)
            binding.chipGroupIngredientes.removeView(chip)
            resultadoAdapter.atualizarResultados(emptyList())
        }
        binding.chipGroupIngredientes.addView(chip)
    }

    private fun buscarReceitas() {
        if (ingredientesDisponiveis.isEmpty()) {
            Toast.makeText(
                this,
                R.string.empty_ingredients,
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        val ingredientes = ingredientesDisponiveis.toList()
        lifecycleScope.launch {
            val dao = AppDatabase.obter(
                this@IngredientesActivity
            ).receitaDao()
            val receitas = dao.observarTodas().first()
            val resultados = withContext(Dispatchers.Default) {
                IngredienteMatcher.buscarReceitasCompativeis(
                    receitas,
                    ingredientes
                )
            }
            if (ingredientes != ingredientesDisponiveis) {
                return@launch
            }
            resultadoAdapter.atualizarResultados(resultados)
            if (resultados.isEmpty()) {
                Toast.makeText(
                    this@IngredientesActivity,
                    R.string.no_compatible_recipes,
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun limparIngredientes() {
        ingredientesDisponiveis.clear()
        binding.chipGroupIngredientes.removeAllViews()
        binding.etIngrediente.text?.clear()
        resultadoAdapter.atualizarResultados(emptyList())
    }

    private fun abrirDetalhes(receita: Receita) {
        val intent = Intent(
            this,
            DetalheActivity::class.java
        )
        intent.putExtra(
            Extras.RECEITA_ID,
            receita.id
        )
        startActivity(intent)
    }
}

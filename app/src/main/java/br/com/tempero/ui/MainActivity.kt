package br.com.tempero.ui

import br.com.tempero.ui.ingredientes.IngredientesActivity
import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.doAfterTextChanged
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import br.com.tempero.R
import br.com.tempero.adapter.ReceitaAdapter
import br.com.tempero.data.AppDatabase
import br.com.tempero.databinding.ActivityMainBinding
import br.com.tempero.model.Receita
import kotlinx.coroutines.launch
import br.com.tempero.repository.ReceitaRepository
import android.widget.Toast
import android.util.Log
import kotlinx.coroutines.CancellationException

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var receitaAdapter: ReceitaAdapter

    private var todasAsReceitas: List<Receita> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.main.aplicarInsetsDoSistema()

        configurarLista()
        configurarBotoes()
        configurarFiltros()
        observarReceitas()
        carregarReceitasApi()
    }

    private fun configurarLista() {
        receitaAdapter = ReceitaAdapter { receita -> abrirDetalhes(receita) }
        binding.rvReceitas.layoutManager = LinearLayoutManager(this)
        binding.rvReceitas.adapter = receitaAdapter
    }

    private fun configurarBotoes() {
        binding.btnAddRecipe.setOnClickListener {
            startActivity(
                Intent(this, CadastroActivity::class.java)
            )
        }
        binding.btnChannel.setOnClickListener {
            abrirLink(URL_CANAL)
        }
        binding.btnIngredientes.setOnClickListener {
            startActivity(
                Intent(this, IngredientesActivity::class.java)
            )
        }
    }

    private fun configurarFiltros() {
        binding.etSearch.doAfterTextChanged { aplicarFiltros() }
        binding.chipFavorites.setOnCheckedChangeListener { _, _ -> aplicarFiltros() }
    }

    private fun observarReceitas() {
        val dao = AppDatabase.obter(this).receitaDao()
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                dao.observarTodas().collect { receitas ->
                    todasAsReceitas = receitas
                    aplicarFiltros()
                }
            }
        }
    }

    private fun aplicarFiltros() {
        val busca = binding.etSearch.text.toString().trim()
        val apenasFavoritas = binding.chipFavorites.isChecked

        val filtradas = todasAsReceitas.filter { receita ->
            receita.nome.contains(busca, ignoreCase = true) &&
                (!apenasFavoritas || receita.favorita)
        }
        receitaAdapter.submitList(filtradas)

        binding.tvEmpty.visibility = if (filtradas.isEmpty()) View.VISIBLE else View.GONE
        binding.tvEmpty.setText(
            if (apenasFavoritas && busca.isEmpty()) R.string.empty_favorites else R.string.no_results
        )
    }

    private fun abrirDetalhes(receita: Receita) {
        val intent = Intent(this, DetalheActivity::class.java)
        intent.putExtra(Extras.RECEITA_ID, receita.id)
        startActivity(intent)
    }
    private fun carregarReceitasApi() {
        val dao = AppDatabase.obter(this).receitaDao()
        val repository = ReceitaRepository(dao)
        lifecycleScope.launch {
            try {
                repository.importarReceitasDaApi()
                Log.d("TEMPERO_API", "Importação concluída")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e("TEMPERO_API", "Erro na importação", e)
                Toast.makeText(
                    this@MainActivity,
                    R.string.error_loading_recipes,
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}

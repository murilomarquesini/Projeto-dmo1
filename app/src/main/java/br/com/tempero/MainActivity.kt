package br.com.tempero

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import br.com.tempero.adapter.ReceitaAdapter
import br.com.tempero.databinding.ActivityMainBinding
import br.com.tempero.model.Receita

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var recipeAdapter: ReceitaAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupViews()
        loadFeaturedRecipes()
    }

    private fun setupViews() {
        recipeAdapter = ReceitaAdapter { recipe ->
            // Temporário: na Fase 4 isto abrirá a tela de detalhes.
            Toast.makeText(this, recipe.nome, Toast.LENGTH_SHORT).show()
        }
        binding.rvFeatured.layoutManager = LinearLayoutManager(this)
        binding.rvFeatured.adapter = recipeAdapter
    }

    private fun loadFeaturedRecipes() {
        // Dados TEMPORÁRIOS para ver se funcionou , logo mais sera trocado pelos dados da API
        val sampleRecipes = listOf(
            Receita(
                id = 1,
                nome = "Frango Agridoce",
                ingredientes = null,
                modoPreparo = null,
                imagemUrl = "https://media-cdn.tripadvisor.com/media/photo-s/1a/c8/90/f6/frango-agri-doce-rodizio.jpg",
                categoria = "agridoce",
                ingredientesBase = null
            ),
            Receita(
                id = 2,
                nome = "Salada Grega",
                ingredientes = null,
                modoPreparo = null,
                imagemUrl = "https://i.ytimg.com/vi/3wJH3dYE8Ng/maxresdefault.jpg",
                categoria = "salgado",
                ingredientesBase = null
            ),
            Receita(
                id = 5,
                nome = "Bolo de Chocolate",
                ingredientes = null,
                modoPreparo = null,
                imagemUrl = "https://i.ytimg.com/vi/QFMxJWh3mqE/maxresdefault.jpg",
                categoria = "doce",
                ingredientesBase = null
            )
        )
        recipeAdapter.updateRecipes(sampleRecipes)
    }
}
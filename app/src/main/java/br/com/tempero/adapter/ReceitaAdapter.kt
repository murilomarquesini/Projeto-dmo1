package br.com.tempero.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import br.com.tempero.databinding.ItemReceitaBinding
import br.com.tempero.model.Receita
import com.bumptech.glide.Glide

class ReceitaAdapter(
    private var recipes: List<Receita> = emptyList(),
    private val onRecipeClick: (Receita) -> Unit
) : RecyclerView.Adapter<ReceitaAdapter.ReceitaViewHolder>() {

    class ReceitaViewHolder(val binding: ItemReceitaBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ReceitaViewHolder {
        val binding = ItemReceitaBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ReceitaViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ReceitaViewHolder, position: Int) {
        val recipe = recipes[position]
        with(holder.binding) {
            tvRecipeName.text = recipe.nome
            tvRecipeCategory.text = recipe.categoria.orEmpty()
            tvRecipeCategory.visibility =
                if (recipe.categoria.isNullOrBlank()) View.GONE else View.VISIBLE
            Glide.with(ivRecipeImage).load(recipe.imagemUrl).centerCrop().into(ivRecipeImage)
        }
        holder.itemView.setOnClickListener { onRecipeClick(recipe) }
    }

    override fun getItemCount(): Int = recipes.size

    fun updateRecipes(newRecipes: List<Receita>) {
        recipes = newRecipes
        notifyDataSetChanged()
    }
}
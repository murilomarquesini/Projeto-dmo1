package br.com.tempero.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import br.com.tempero.databinding.ItemReceitaBinding
import br.com.tempero.model.Categoria
import br.com.tempero.model.Receita
import com.bumptech.glide.Glide

class ReceitaAdapter(
    private val aoClicarNaReceita: (Receita) -> Unit
) : ListAdapter<Receita, ReceitaAdapter.ReceitaViewHolder>(ComparadorReceita) {

    class ReceitaViewHolder(val binding: ItemReceitaBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ReceitaViewHolder {
        val binding = ItemReceitaBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ReceitaViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ReceitaViewHolder, position: Int) {
        val receita = getItem(position)
        val rotuloCategoria = holder.itemView.context.getString(
            Categoria.deNome(receita.categoria).rotulo
        )
        with(holder.binding) {
            tvRecipeName.text = receita.nome
            tvRecipeCategory.text = rotuloCategoria
            tvRecipeCategory.visibility = View.VISIBLE
            Glide.with(ivRecipeImage)
                .load(receita.imagemUri)
                .centerCrop()
                .into(ivRecipeImage)
        }
        holder.itemView.setOnClickListener { aoClicarNaReceita(receita) }
    }

}

private object ComparadorReceita : DiffUtil.ItemCallback<Receita>() {
    override fun areItemsTheSame(antiga: Receita, nova: Receita) = antiga.id == nova.id
    override fun areContentsTheSame(antiga: Receita, nova: Receita) = antiga == nova
}

package br.com.tempero.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import br.com.tempero.R
import br.com.tempero.databinding.ItemReceitaCompatibilidadeBinding
import br.com.tempero.model.ResultadoReceita
import com.bumptech.glide.Glide

class ResultadoReceitaAdapter(
    private val onClick: (ResultadoReceita) -> Unit
) : RecyclerView.Adapter<ResultadoReceitaAdapter.ViewHolder>() {

    private var resultados: List<ResultadoReceita> = emptyList()

    class ViewHolder(
        val binding: ItemReceitaCompatibilidadeBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val binding = ItemReceitaCompatibilidadeBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        val resultado = resultados[position]
        val receita = resultado.receita
        val binding = holder.binding
        val context = binding.root.context

        binding.tvNomeReceita.text = receita.nome
        binding.tvCompatibilidade.text = context.getString(
            R.string.recipe_match,
            resultado.compatibilidade
        )
        binding.progressCompatibilidade.progress =
            resultado.compatibilidade
        binding.tvIngredientesFaltantes.text =
            if (resultado.ingredientesFaltantes.isEmpty()) {
                context.getString(
                    R.string.all_ingredients_available
                )

            } else {
                context.getString(
                    R.string.missing_ingredients,
                    resultado.ingredientesFaltantes.joinToString(", ")
                )
            }
        Glide.with(binding.imgReceita)
            .load(receita.imagemUri)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.ic_menu_gallery)
            .centerCrop()
            .into(binding.imgReceita)

        binding.cardReceita.setOnClickListener {
            onClick(resultado)
        }
    }

    override fun getItemCount(): Int {
        return resultados.size
    }

    fun atualizarResultados(
        novosResultados: List<ResultadoReceita>
    ) {
        resultados = novosResultados
        notifyDataSetChanged()
    }
}

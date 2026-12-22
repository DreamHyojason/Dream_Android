package com.dream.hyoja.presentation.cafe.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.dream.hyoja.presentation.cafe.model.OrderingDrink
import com.dream.hyoja.presentation.databinding.OrderedListItemBinding

class OrderedListAdapter(
    private val items: List<OrderingDrink>,
    private val onQuantityChange: (Int, Int) -> Unit,
    private val onRemove: (Int) -> Unit
) : RecyclerView.Adapter<OrderedListAdapter.ViewHolder>() {

    class ViewHolder(val binding: OrderedListItemBinding) : RecyclerView.ViewHolder(binding.root)

    override fun getItemCount(): Int = items.size

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = OrderedListItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        val holder = ViewHolder(binding)

        fun changeQuantity(delta: Int) {
            val position = holder.bindingAdapterPosition
            if (position == RecyclerView.NO_POSITION) return
            onQuantityChange(position, delta)
            notifyItemChanged(position)
        }

        binding.itemPlus.setOnClickListener { changeQuantity(1) }
        binding.itemMinus.setOnClickListener { changeQuantity(-1) }
        binding.cancelButton.setOnClickListener {
            val position = holder.bindingAdapterPosition
            if (position != RecyclerView.NO_POSITION) {
                onRemove(position)
                notifyItemRemoved(position)
            }
        }
        return holder
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.binding.drinkImage.setImageResource(item.drink.drinkImage)
        holder.binding.itemNum.text = item.drinkCount.toString()
    }
}

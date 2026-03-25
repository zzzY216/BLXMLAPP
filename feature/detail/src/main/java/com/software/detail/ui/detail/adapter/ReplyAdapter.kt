package com.software.detail.ui.detail.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.software.detail.databinding.ItemReplyBinding

class ReplyAdapter : RecyclerView.Adapter<ReplyViewHolder>() {
    private var items: List<Any> = emptyList()
    fun submit(list: List<Any>?) {
        items = list ?: emptyList()
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ReplyViewHolder {
        val binding = ItemReplyBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ReplyViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ReplyViewHolder,
        position: Int
    ) {
        TODO("Not yet implemented")
    }

    override fun getItemCount(): Int {
        return items.size
    }
}

class ReplyViewHolder(
    val binding: ItemReplyBinding
) : RecyclerView.ViewHolder(binding.root)
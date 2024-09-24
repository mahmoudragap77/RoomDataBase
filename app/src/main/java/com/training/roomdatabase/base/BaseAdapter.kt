package com.training.roomdatabase.base

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.databinding.ViewDataBinding
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.training.roomdatabase.BR
import com.training.roomdatabase.ui.DiffeUtilsample


interface BaseInterActionListener
abstract class BaseAdapter<T>(private var items: List<T>, private val listener: BaseInterActionListener, ) : RecyclerView.Adapter<BaseAdapter.BaseViewHolder>() {

    abstract val layoutId: Int

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BaseViewHolder {
        return ItemViewHolder(DataBindingUtil.inflate(LayoutInflater.from(parent.context),layoutId,parent,false))
    }

    override fun onBindViewHolder(holder: BaseViewHolder, position: Int) {
        val currentItems =items[position]
        when(holder){
            is ItemViewHolder -> {
                holder.binding.setVariable(BR.item,currentItems)
                holder.binding.setVariable(BR.listener,listener)
            }
        }
    }
    fun setItems(newItems:List<T>){
        val difResult =DiffUtil.calculateDiff(DiffeUtilsample(items,newItems){
            oldList, newList ->  areItemsSame(oldList,newList)
        })

        items =newItems
        difResult.dispatchUpdatesTo(this)
    }

    open fun areItemsSame(oldList: T, newList: T): Boolean {
        return oldList?.equals(newList) ==true
    }

    fun getItems() =items

    override fun getItemCount() = items.size

    class ItemViewHolder(val binding: ViewDataBinding) :BaseViewHolder(binding)
    abstract class BaseViewHolder(binding: ViewDataBinding) : RecyclerView.ViewHolder(binding.root)
}



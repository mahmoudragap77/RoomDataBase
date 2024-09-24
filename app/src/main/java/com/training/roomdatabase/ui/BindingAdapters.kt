package com.training.roomdatabase.ui

import androidx.databinding.BindingAdapter
import androidx.recyclerview.widget.RecyclerView
import com.training.roomdatabase.base.BaseAdapter

@BindingAdapter(value = ["app:items"])
fun <T>setRecyclerViewItem(view :RecyclerView ,items : List<T>?){
    if (items != null){
        (view.adapter as BaseAdapter<T>?)?.setItems(items)
    }
    else{
        (view.adapter as BaseAdapter<T>?)?.setItems(emptyList())
    }

}
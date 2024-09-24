package com.training.roomdatabase.ui

import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.DiffUtil.DiffResult

class DiffeUtilsample <T>(
    val oldList: List<T>
    , val newList: List<T>,
    val checkItemsameItem :( oldList : T, newList :T) -> Boolean )
    : DiffUtil.Callback() {
    override fun getOldListSize()=oldList.size

    override fun getNewListSize() = newList.size

    override fun areItemsTheSame(oldItemPosition: Int, newItemPosition: Int) =
        checkItemsameItem(oldList[oldItemPosition],newList[newItemPosition])

    override fun areContentsTheSame(oldItemPosition: Int, newItemPosition: Int)= true
}
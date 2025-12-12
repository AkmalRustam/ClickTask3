package com.akmal.clicktask3.util.helper

import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.RecyclerView
import com.akmal.clicktask3.data.local.constant.LocalConstant.DRAG_DIRS

class RecyclerViewItemTouchHelperCallback(
    private val onSwipe: (Int) -> Unit
): ItemTouchHelper.SimpleCallback(
    DRAG_DIRS,
    ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT
) {
    override fun onMove(
        recyclerView: RecyclerView,
        viewHolder: RecyclerView.ViewHolder,
        target: RecyclerView.ViewHolder
    ): Boolean = false

    override fun onSwiped(
        viewHolder: RecyclerView.ViewHolder,
        direction: Int
    ) {
        val itemPosition = viewHolder.adapterPosition
        onSwipe(itemPosition)
    }
}
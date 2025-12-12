package com.akmal.clicktask3.util.extension

import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

fun Fragment.navigateTo(direction: Int) {
    findNavController().navigate(direction)
}
fun Fragment.popBackStack() {
    findNavController().popBackStack()
}
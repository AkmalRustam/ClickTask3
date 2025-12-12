package com.akmal.clicktask3.presentation.ui.main

import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.akmal.clicktask3.databinding.ActivityMainBinding
import com.akmal.clicktask3.presentation.base.BaseActivity
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : BaseActivity<ActivityMainBinding>(ActivityMainBinding::inflate) {

    override fun ActivityMainBinding.setupListeners() {
        setPaddingToSystemBars()
    }

    private fun setPaddingToSystemBars() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.navHostFragment) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
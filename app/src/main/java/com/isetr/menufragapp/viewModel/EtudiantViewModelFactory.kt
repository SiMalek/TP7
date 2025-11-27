package com.isetr.menufragapp.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.isetr.menufragapp.repository.EtudiantRepository

/**
 * Factory pour créer le ViewModel avec le Repository.
 */
class EtudiantViewModelFactory(
    private val repository: EtudiantRepository
) : ViewModelProvider.Factory {
    
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(EtudiantViewModel::class.java)) {
            return EtudiantViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

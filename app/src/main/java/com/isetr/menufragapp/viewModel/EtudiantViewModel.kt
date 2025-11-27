package com.isetr.menufragapp.viewModel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.isetr.menufragapp.data.Etudiant
import com.isetr.menufragapp.repository.EtudiantRepository
import com.isetr.menufragapp.ui.UiState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class EtudiantViewModel(private val repository: EtudiantRepository) : ViewModel() {

    private val _etudiantListState = MutableLiveData<UiState<List<Etudiant>>>()
    val etudiantListState: LiveData<UiState<List<Etudiant>>> = _etudiantListState

    private val _addResult = MutableLiveData<UiState<Etudiant>>()
    val addResult: LiveData<UiState<Etudiant>> = _addResult

    private val _updateResult = MutableLiveData<UiState<Etudiant>>()
    val updateResult: LiveData<UiState<Etudiant>> = _updateResult

    private val _deleteResult = MutableLiveData<UiState<String>>()
    val deleteResult: LiveData<UiState<String>> = _deleteResult

    val etudiantSelectionne = MutableLiveData<Etudiant?>()

    init {
        getAllEtudiants()
    }

    fun getAllEtudiants() {
        _etudiantListState.value = UiState.Loading()
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val response = repository.getAllEtudiants()
                withContext(Dispatchers.Main) {
                    if (response.isSuccessful && response.body() != null) {
                        val etudiants = response.body()!!
                        if (etudiants.isNotEmpty()) {
                            _etudiantListState.value = UiState.Success(etudiants)
                        } else {
                            // If the remote list is empty, provide a default list
                            _etudiantListState.value = UiState.Success(getDefaultEtudiants())
                        }
                    } else {
                        _etudiantListState.value = UiState.Error("Erreur: ${response.message()}")
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    _etudiantListState.value = UiState.Error("Exception: ${e.message}")
                }
            }
        }
    }

    fun addNewEtudiant(etudiant: Etudiant) {
        _addResult.value = UiState.Loading()
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val response = repository.addEtudiant(etudiant)
                withContext(Dispatchers.Main) {
                    if (response.isSuccessful && response.body() != null) {
                        _addResult.value = UiState.Success(response.body()!!)
                        getAllEtudiants() // Refresh the list
                    } else {
                        _addResult.value = UiState.Error("Erreur: ${response.message()}")
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    _addResult.value = UiState.Error("Exception: ${e.message}")
                }
            }
        }
    }

    fun updateEtudiant(cin: String, etudiant: Etudiant) {
        _updateResult.value = UiState.Loading()
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val response = repository.updateEtudiant(cin, etudiant)
                withContext(Dispatchers.Main) {
                    if (response.isSuccessful && response.body() != null) {
                        _updateResult.value = UiState.Success(response.body()!!)
                        getAllEtudiants() // Refresh the list
                    } else {
                        _updateResult.value = UiState.Error("Erreur: ${response.message()}")
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    _updateResult.value = UiState.Error("Exception: ${e.message}")
                }
            }
        }
    }

    fun deleteEtudiant(cin: String) {
        _deleteResult.value = UiState.Loading()
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val response = repository.deleteEtudiant(cin)
                withContext(Dispatchers.Main) {
                    if (response.isSuccessful) {
                        _deleteResult.value = UiState.Success("Etudiant supprimé avec succès")
                        getAllEtudiants() // Refresh the list
                    } else {
                        _deleteResult.value = UiState.Error("Erreur: ${response.message()}")
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    _deleteResult.value = UiState.Error("Exception: ${e.message}")
                }
            }
        }
    }

    fun resetAddResult() {
        _addResult.value = null
    }

    fun resetUpdateResult() {
        _updateResult.value = null
    }

    fun resetDeleteResult() {
        _deleteResult.value = null
    }

    private fun getDefaultEtudiants(): List<Etudiant> {
        return listOf(
            Etudiant("11111111", "John", "Doe", "DSI31", "john.doe@example.com"),
            Etudiant("22222222", "Jane", "Smith", "DSI32", "jane.smith@example.com"),
            Etudiant("33333333", "Peter", "Jones", "DSI31", "peter.jones@example.com")
        )
    }
}


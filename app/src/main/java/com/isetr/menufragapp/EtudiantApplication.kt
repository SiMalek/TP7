package com.isetr.menufragapp

import android.app.Application
import com.isetr.menufragapp.network.RetrofitInstance
import com.isetr.menufragapp.repository.EtudiantRepository

/**
 * Classe Application personnalisée pour initialiser le Repository.
 */
class EtudiantApplication : Application() {
    
    // Instance du repository accessible dans toute l'application
    val repository: EtudiantRepository by lazy {
        EtudiantRepository(RetrofitInstance.api)
    }
}

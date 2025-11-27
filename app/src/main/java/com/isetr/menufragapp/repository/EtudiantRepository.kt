package com.isetr.menufragapp.repository

import com.isetr.menufragapp.data.Etudiant
import com.isetr.menufragapp.network.ApiService
import retrofit2.Response

/**
 * Repository qui gère l'accès aux données des étudiants.
 * Sert d'intermédiaire entre le ViewModel et la couche réseau.
 */
class EtudiantRepository(private val apiService: ApiService) {

    /**
     * Récupère la liste de tous les étudiants depuis l'API.
     */
    suspend fun getAllEtudiants(): Response<List<Etudiant>> {
        return apiService.getEtudiants()
    }

    /**
     * Récupère un étudiant par son CIN.
     */
    suspend fun getEtudiantByCin(cin: String): Response<Etudiant> {
        return apiService.getEtudiantByCin(cin)
    }

    /**
     * Ajoute un nouvel étudiant.
     */
    suspend fun addEtudiant(etudiant: Etudiant): Response<Etudiant> {
        return apiService.addEtudiant(etudiant)
    }

    /**
     * Met à jour un étudiant existant.
     */
    suspend fun updateEtudiant(cin: String, etudiant: Etudiant): Response<Etudiant> {
        return apiService.updateEtudiant(cin, etudiant)
    }

    /**
     * Supprime un étudiant par son CIN.
     */
    suspend fun deleteEtudiant(cin: String): Response<Void> {
        return apiService.deleteEtudiant(cin)
    }
}

package com.isetr.menufragapp.network

import com.isetr.menufragapp.data.Etudiant
import retrofit2.Response
import retrofit2.http.*

/**
 * Interface définissant les endpoints de l'API REST pour la gestion des étudiants.
 */
interface ApiService {
    
    /**
     * Récupère la liste de tous les étudiants.
     * GET /api/etudiants
     */
    @GET("api/etudiants")
    suspend fun getEtudiants(): Response<List<Etudiant>>
    
    /**
     * Récupère un étudiant par son CIN.
     * GET /api/etudiant/{cin}
     */
    @GET("api/etudiant/{cin}")
    suspend fun getEtudiantByCin(@Path("cin") cin: String): Response<Etudiant>
    
    /**
     * Ajoute un nouvel étudiant.
     * POST /api/addEtudiant
     */
    @POST("api/addEtudiant")
    suspend fun addEtudiant(@Body etudiant: Etudiant): Response<Etudiant>
    
    /**
     * Met à jour un étudiant existant.
     * PUT /api/update/{cin}
     */
    @PUT("api/update/{cin}")
    suspend fun updateEtudiant(@Path("cin") cin: String, @Body etudiant: Etudiant): Response<Etudiant>
    
    /**
     * Supprime un étudiant par son CIN.
     * DELETE /api/delete/{cin}
     */
    @DELETE("api/delete/{cin}")
    suspend fun deleteEtudiant(@Path("cin") cin: String): Response<Void>
}

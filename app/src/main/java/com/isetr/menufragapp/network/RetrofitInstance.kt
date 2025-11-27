package com.isetr.menufragapp.network

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

/**
 * Objet Singleton pour configurer et fournir l'instance Retrofit.
 */
object RetrofitInstance {
    
    // Configuration du port de votre API locale (ex: 8081)
    private const val API_PORT = 80
    
    // --- CHOISIR L'ADRESSE EN FONCTION DE VOTRE CIBLE ---
    // 1. Pour l'ÉMULATEUR ANDROID avec XAMPP local
    private const val BASE_URL = "http://10.0.2.2/gestion_etudiants/"
    
    // 2. Pour un APPAREIL PHYSIQUE (assurez-vous que l'IP est correcte)
    // private const val LOCAL_IP = "192.168.1.5"
    // private const val BASE_URL = "http://$LOCAL_IP/gestion_etudiants/"
    
    // 3. Pour l'API distante (commentez les lignes ci-dessus et décommentez celle-ci)
    // private const val BASE_URL = "https://gestion-etudiants-atwo.onrender.com/"
    
    /**
     * Configuration de l'intercepteur de logs pour le débogage.
     * Affiche les détails des requêtes et réponses HTTP.
     */
    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }
    
    /**
     * Configuration du client OkHttp avec l'intercepteur de logs et des timeouts.
     */
    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .build()
    
    /**
     * Instance Retrofit configurée avec l'URL de base et le convertisseur Gson.
     * Utilisation de 'lazy' pour initialisation paresseuse (singleton thread-safe).
     */
    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
    
    /**
     * Instance de l'API service pour effectuer les appels réseau.
     */
    val api: ApiService by lazy {
        retrofit.create(ApiService::class.java)
    }
}

package com.nicos.sampleandroidtvapp.domain.remote.galaxies_service

import com.nicos.sampleandroidtvapp.room_database.galaxies.GalaxiesModel
import retrofit2.http.GET

interface GalaxiesService {

    @GET("NicosNicolaou16/space-json-sample/main/galaxies_response.json")
    suspend fun getGalaxies(): MutableList<GalaxiesModel>
}
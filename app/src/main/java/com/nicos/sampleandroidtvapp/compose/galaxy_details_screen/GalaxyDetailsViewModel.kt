package com.nicos.sampleandroidtvapp.compose.galaxy_details_screen

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nicos.sampleandroidtvapp.room_database.galaxies.GalaxiesModel
import com.nicos.sampleandroidtvapp.data.repositories.galaxy_details_repository.GalaxyDetailsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GalaxyDetailsViewModel @Inject constructor() :
    ViewModel() {

    val galaxyDetails = MutableStateFlow<GalaxiesModel>(GalaxiesModel())
    internal val loading = MutableLiveData<Boolean>()
    internal val error = MutableLiveData<String>()

    @Inject
    internal lateinit var galaxyDetailsRepository: GalaxyDetailsRepository

    fun queryGalaxyById(id: Long) = viewModelScope.launch(Dispatchers.Main) {
        flow {
            val galaxiesModel: GalaxiesModel? = galaxyDetailsRepository.queryGalaxyById(id)
            emit(galaxiesModel)
        }.flowOn(Dispatchers.Default)
            .catch { e ->
                error.value = e.message.toString()
            }.collect {
                if (it != null) {
                    galaxyDetails.value = it
                }
            }
    }
}
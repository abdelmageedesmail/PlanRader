package com.abdelmageed.planradartask.domain.repo

import com.abdelmageed.planradartask.data.remote.BaseResult
import com.abdelmageed.planradartask.data.remote.ErrorStatus
import com.abdelmageed.planradartask.domain.model.City
import kotlinx.coroutines.flow.Flow

interface CityRepository {
    suspend fun observeCities(): Flow<List<City>>
    suspend fun addCity(cityName: String?): Flow<BaseResult<City, ErrorStatus>>

}
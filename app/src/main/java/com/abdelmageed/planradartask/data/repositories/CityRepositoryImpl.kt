package com.abdelmageed.planradartask.data.repositories

import com.abdelmageed.planradartask.data.remote.BaseResult
import com.abdelmageed.planradartask.data.remote.ErrorStatus
import com.abdelmageed.planradartask.data.remote.response.CityResponse
import com.abdelmageed.planradartask.data.remote.response.toCityModel
import com.abdelmageed.planradartask.domain.model.City
import com.abdelmageed.planradartask.domain.repo.CityRepository
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class CityRepositoryImpl @Inject constructor(private val httpClient: HttpClient) : CityRepository {
    override suspend fun observeCities(): Flow<List<City>> {
        TODO("Not yet implemented")
    }

    override suspend fun addCity(cityName: String?): Flow<BaseResult<City, ErrorStatus>> = flow {
        try {
            val response = httpClient.get("data/2.5/weather?q=$cityName")
            when (response.status.value) {
                200 -> emit(BaseResult.Success(response.body<CityResponse>().toCityModel()))
                in 401..403 -> emit(BaseResult.Error(ErrorStatus.UNAUTHORIZED))
                404 -> emit(BaseResult.Error(ErrorStatus.NOT_FOUND))
                in 400..499 -> emit(BaseResult.Error(ErrorStatus.REQUEST_ERROR))
                500 -> emit(BaseResult.Error(ErrorStatus.SERVER_ERROR))
                else -> {
                    emit(BaseResult.Error(ErrorStatus.UNKNOWN_ERROR))
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
            emit(BaseResult.Error(ErrorStatus.GENERAL_ERROR))
        }

    }
}
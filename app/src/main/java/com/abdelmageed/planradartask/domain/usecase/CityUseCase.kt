package com.abdelmageed.planradartask.domain.usecase

import com.abdelmageed.planradartask.domain.model.City
import com.abdelmageed.planradartask.domain.repo.CityRepository
import javax.inject.Inject

class AddCityUseCase @Inject constructor(
    private val repo: CityRepository
) {
    suspend operator fun invoke(cityName: String) =
        repo.addCity(cityName = cityName)

}

class ObserveCitiesUseCase @Inject constructor(
    private val repo: CityRepository
) {
//    operator fun invoke() = repo.observeCities()
}
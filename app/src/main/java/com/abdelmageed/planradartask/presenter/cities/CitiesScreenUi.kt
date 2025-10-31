package com.abdelmageed.planradartask.presenter.cities

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.abdelmageed.planradartask.domain.model.City
import com.abdelmageed.planradartask.presenter.navigation.NavGraphItem
import com.abdelmageed.planradartask.presenter.shared.BottomSheet
import com.abdelmageed.planradartask.presenter.shared.ErrorHandler
import com.abdelmageed.planradartask.presenter.shared.SharedViewModel
import com.abdelmageed.planradartask.presenter.shared.UiError
import com.abdelmageed.planradartask.ui.theme.BlueColor
import com.abdelmageed.planradartask.ui.theme.RoboBold
import com.abdelmageed.planradartask.ui.theme.RoboRegular

val CityListSaver = listSaver<List<City>, Any>(
    save = { cities ->
        cities.map {
            listOf(
                it.name,
                it.lat,
                it.lon,
                it.weatherStatus,
                it.description,
                it.icon,
                it.temp,
                it.humidity,
                it.windSpeed
            )
        }
    },
    restore = { savedList ->
        savedList.map { item ->
            val list = item as List<*>
            City(
                name = list[0] as? String,
                lat = list[1] as? Double,
                lon = list[2] as? Double,
                weatherStatus = list[3] as? String,
                description = list[4] as? String,
                icon = list[5] as? String,
                temp = list[6] as? Double,
                humidity = list[7] as? Double,
                windSpeed = list[8] as? Double
            )
        }
    }
)

@Composable
fun CitiesScreenUi(
    navController: NavController,
    sharedViewModel: SharedViewModel,
    cityViewModel: CityViewModel = hiltViewModel()
) {

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val errorHandler = remember(snackbarHostState, scope) {
        ErrorHandler(snackbarHostState, scope)
    }

    val cityState by cityViewModel.cityState.collectAsStateWithLifecycle()

    var cities by rememberSaveable(stateSaver = CityListSaver) {
        mutableStateOf(emptyList())
    }

    var showAddCitySheet by rememberSaveable { mutableStateOf(false) }

    val onAddCity: (City) -> Unit = { newCity ->
        if (cities.any { it.name.equals(newCity.name, ignoreCase = true) }) {
            showAddCitySheet = false
            errorHandler.handleError(
                UiError.Message("City '${newCity.name}' already exists")
            )
        } else {
            cities = cities + newCity
            showAddCitySheet = false
        }
    }

    LaunchedEffect(Unit) {
        cityViewModel.events.collect { event ->
            when (event) {
                is CityEvent.Error -> {
                    if (event.status.code != 404)
                        errorHandler.handleError(
                            UiError.ActionableError(
                                text = event.status.message,
                                actionLabel = "",
                                onAction = { showAddCitySheet = true }
                            )
                        )
                }
            }
        }
    }

    val onCityClick: (City) -> Unit = {
        sharedViewModel.selectCity(it)
        navController.navigate(NavGraphItem.CityWeatherDetails.route)
    }

    CityManagementContent(
        cities = cities,
        cityState = cityState,
        showAddCitySheet = showAddCitySheet,
        snackbarHostState = snackbarHostState,
        onShowAddCitySheet = { showAddCitySheet = it },
        onSearchCity = { cityName ->
            cityViewModel.searchOnCity(cityName)
        },
        onAddCity = onAddCity,
        onCityCity = onCityClick
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CityManagementContent(
    cities: List<City>,
    cityState: CityState,
    showAddCitySheet: Boolean,
    snackbarHostState: SnackbarHostState,
    onShowAddCitySheet: (Boolean) -> Unit,
    onSearchCity: (String) -> Unit,
    onAddCity: (City) -> Unit,
    onCityCity: (City) -> Unit
) {

    if (showAddCitySheet) {
        BottomSheet(
            onDismiss = {
                onShowAddCitySheet(false)
            }
        ) {
            SearchCitySheetUi(
                city = cityState.data,
                isLoading = cityState.isLoading,
                onNameChange = { name ->
                    if (name.isNotBlank()) {
                        onSearchCity(name)
                    }
                },
                onCityClick = { city ->
                    onAddCity(city)
                }
            )
        }
    }

    Scaffold(
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState) { data ->
                Snackbar(
                    snackbarData = data,
                    containerColor = Color.Black,
                    contentColor = Color.White,
                    actionColor = BlueColor
                )
            }
        },
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Cities",
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = BlueColor,
                    titleContentColor = Color.White
                )
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentAlignment = Alignment.BottomEnd
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                Spacer(Modifier.height(10.dp))

                if (cities.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "No cities added yet",
                                style = MaterialTheme.typography.bodyLarge.copy(
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontFamily = RoboBold
                                )
                            )
                            Text(
                                text = "Try adding a new city",
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontFamily = RoboBold
                                )
                            )
                        }
                    }
                } else {
                    Column(
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Cities",
                                style = MaterialTheme.typography.titleLarge.copy(
                                    color = MaterialTheme.colorScheme.primary,
                                    fontFamily = RoboBold
                                )
                            )
                            Surface(
                                shape = MaterialTheme.shapes.small,
                                color = MaterialTheme.colorScheme.secondaryContainer
                            ) {
                                Text(
                                    text = "${cities.size} ${if (cities.size == 1) "city" else "cities"}",
                                    style = MaterialTheme.typography.labelLarge.copy(
                                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                                        fontFamily = RoboRegular
                                    ),
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }
                        }

                        LazyColumn(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                            contentPadding = androidx.compose.foundation.layout.PaddingValues(
                                vertical = 8.dp
                            )
                        ) {
                            items(items = cities, key = { it.name ?: "" }) { city ->
                                CityItem(
                                    city = city
                                ) {
                                    onCityCity(city)
                                }
                            }
                        }
                    }
                }
            }

            // Floating Add Button
            ElevatedButton(
                onClick = { onShowAddCitySheet(true) },
                colors = ButtonDefaults.elevatedButtonColors(containerColor = BlueColor),
                modifier = Modifier
                    .padding(16.dp)
                    .height(50.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Filled.Add,
                        contentDescription = "addCity",
                        tint = Color.White
                    )
                    Text(
                        "Add City",
                        style = MaterialTheme.typography.labelLarge.copy(
                            color = Color.White,
                            fontFamily = RoboBold,
                            fontSize = 15.sp
                        )
                    )
                }
            }
        }
    }
}

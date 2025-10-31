package com.abdelmageed.planradartask.presenter.cities

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.abdelmageed.planradartask.domain.model.City
import com.abdelmageed.planradartask.ui.theme.BlueColor
import com.abdelmageed.planradartask.ui.theme.NeutralColor200
import com.abdelmageed.planradartask.ui.theme.RoboBold
import com.abdelmageed.planradartask.ui.theme.RoboRegular
import kotlinx.coroutines.delay

@Composable
fun SearchCitySheetUi(
    city: City?,
    modifier: Modifier = Modifier,
    isLoading: Boolean = false,
    onNameChange: (String) -> Unit,
    onCityClick: (City) -> Unit
) {
    var cityName by remember { mutableStateOf("") }
    LaunchedEffect(cityName) {
        if (cityName.isNotBlank()) {
            delay(500)
            onNameChange(cityName)
        }
    }
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        OutlinedTextField(
            value = cityName,
            onValueChange = {
                cityName = it
            },
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = {
                Icon(
                    imageVector = Icons.Filled.Search,
                    tint = BlueColor,
                    contentDescription = "searchIcon"
                )
            },
            label = {
                Text(
                    "Search For Cities",
                    style = MaterialTheme.typography.labelMedium.copy(
                        color = Color.Black,
                        fontFamily = RoboBold,
                        fontSize = 14.sp
                    )
                )
            },
            placeholder = {
                Text(
                    "e.g., London, Vienna, Paris",
                    style = MaterialTheme.typography.labelMedium.copy(
                        fontFamily = RoboRegular,
                        fontSize = 15.sp
                    )
                )
            }
        )

        Spacer(modifier = Modifier.height(10.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp),
            contentAlignment = Alignment.Center
        ) {
            when {
                isLoading -> {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        CircularProgressIndicator(
                            color = BlueColor,
                            modifier = Modifier.size(40.dp)
                        )
                        Text(
                            text = "Searching...",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                fontFamily = RoboBold
                            ),
                        )
                    }
                }

                city != null -> {
                    ClickableCityItem(
                        city = city,
                        onClick = { onCityClick(city) }
                    )
                }

                cityName.isNotBlank() -> {
                    Text(
                        text = "No city found with name \"$cityName\"",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = MaterialTheme.colorScheme.error,
                            fontFamily = RoboBold
                        ),
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}

@Composable
private fun ClickableCityItem(
    city: City,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(
            containerColor = NeutralColor200
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = city.name ?: "",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontFamily = RoboBold
                    ),
                    color = Color.Black
                )
            }

            IconButton(onClick = onClick) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add ${city.name}",
                    tint = BlueColor
                )
            }
        }
    }
}
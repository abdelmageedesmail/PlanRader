package com.abdelmageed.planradartask.presenter.weatherDetails

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.abdelmageed.planradartask.domain.model.City
import com.abdelmageed.planradartask.extension.toCelsiusFromKelvin
import com.abdelmageed.planradartask.extension.toFormattedDateTime
import com.abdelmageed.planradartask.presenter.shared.SharedViewModel
import com.abdelmageed.planradartask.ui.theme.BlueColor
import com.abdelmageed.planradartask.ui.theme.NeutralColor600
import com.abdelmageed.planradartask.ui.theme.RoboBold
import java.util.Date

@Composable
fun WeatherDetailsScreenUi(
    navController: NavController,
    sharedViewModel: SharedViewModel,
    innerPaddingValues: PaddingValues,
    modifier: Modifier = Modifier
) {
    val selectedCityState by sharedViewModel.selectedCity.collectAsState()



    ConstraintLayout(
        modifier = modifier
            .fillMaxSize()
            .padding(innerPaddingValues)
    ) {
        val (topBar, backButton, weatherCard, timestampText) = createRefs()

        val topGuideline = createGuidelineFromTop(0.115f)
        val startGuideline = createGuidelineFromStart(0.089f)
        val endGuideline = createGuidelineFromEnd(0.089f)

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .background(BlueColor)
                .constrainAs(topBar) {
                    top.linkTo(parent.top)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                }
        )

        IconButton(
            onClick = {
                sharedViewModel.clearSelection()
                navController.popBackStack()
            },
            modifier = Modifier.constrainAs(backButton) {
                top.linkTo(parent.top, margin = 10.dp)
                start.linkTo(parent.start, margin = 10.dp)
            }
        ) {
            Icon(
                imageVector = Icons.Filled.ArrowBack,
                contentDescription = "Back",
                tint = Color.White
            )
        }

        Card(
            modifier = Modifier
                .constrainAs(weatherCard) {
                    top.linkTo(topGuideline)
                    start.linkTo(startGuideline)
                    end.linkTo(endGuideline)
                    width = Dimension.fillToConstraints
                }
                .dropShadow(
                    shape = RoundedCornerShape(10.dp),
                    shadow = Shadow(
                        radius = 40.dp,
                        spread = 0.dp,
                        color = Color(0x1A000000),
                        offset = DpOffset(x = 0.dp, y = 4.dp),
                        alpha = 1f
                    )
                ),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(10.dp)
        ) {
            selectedCityState?.let { WeatherContent(city = it) }
        }

        selectedCityState?.let { city ->
            Text(
                text = "Weather information for ${city.name} received on\n${
                    Date().toFormattedDateTime()
                }",
                style = MaterialTheme.typography.bodySmall.copy(
                    color = NeutralColor600,
                    fontSize = 13.sp,
                    fontFamily = RoboBold,
                    textAlign = TextAlign.Center
                ),
                modifier = Modifier.constrainAs(timestampText) {
                    bottom.linkTo(parent.bottom, margin = 16.dp)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                }
            )
        }
    }
}

@Composable
fun WeatherContent(city: City, modifier: Modifier = Modifier) {
    ConstraintLayout(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 26.dp)
    ) {
        val (cityName, weatherIcon, descRow, tempRow, humidityRow, windRow) = createRefs()

        Text(
            text = city.name ?: "",
            style = MaterialTheme.typography.labelLarge.copy(
                color = Color.Black,
                fontFamily = RoboBold,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            ),
            modifier = Modifier.constrainAs(cityName) {
                top.linkTo(parent.top)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
            }
        )

        AsyncImage(
            model = "https://openweathermap.org/img/wn/${city.icon}@2x.png",
            contentDescription = "Weather icon",
            contentScale = ContentScale.FillBounds,
            modifier = Modifier
                .size(70.dp)
                .constrainAs(weatherIcon) {
                    top.linkTo(cityName.bottom, margin = 40.dp)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                }
        )

        WeatherLabelDataRow(
            title = "Description",
            value = city.description,
            modifier = Modifier.constrainAs(descRow) {
                top.linkTo(weatherIcon.bottom, margin = 40.dp)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
                width = Dimension.fillToConstraints
            }
        )

        WeatherLabelDataRow(
            title = "Temperature",
            value = "${city.temp?.toCelsiusFromKelvin()}",
            modifier = Modifier.constrainAs(tempRow) {
                top.linkTo(descRow.bottom, margin = 8.dp)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
                width = Dimension.fillToConstraints
            }
        )

        WeatherLabelDataRow(
            title = "Humidity",
            value = "${city.humidity}%",
            modifier = Modifier.constrainAs(humidityRow) {
                top.linkTo(tempRow.bottom, margin = 8.dp)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
                width = Dimension.fillToConstraints
            }
        )

        WeatherLabelDataRow(
            title = "Wind speed",
            value = "${city.windSpeed} km/h",
            modifier = Modifier.constrainAs(windRow) {
                top.linkTo(humidityRow.bottom, margin = 8.dp)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
                width = Dimension.fillToConstraints
            }
        )
    }
}

@Composable
fun WeatherLabelDataRow(
    title: String,
    value: String?,
    modifier: Modifier = Modifier
) {
    ConstraintLayout(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        val (titleText, valueText) = createRefs()

        Text(
            text = title,
            style = MaterialTheme.typography.labelLarge.copy(
                color = Color.Black,
                fontFamily = RoboBold,
                fontSize = 15.sp
            ),
            modifier = Modifier.constrainAs(titleText) {
                start.linkTo(parent.start)
                top.linkTo(parent.top)
                bottom.linkTo(parent.bottom)
            }
        )

        Text(
            text = value ?: "",
            style = MaterialTheme.typography.labelLarge.copy(
                color = BlueColor,
                fontFamily = RoboBold,
                fontSize = 18.sp
            ),
            modifier = Modifier.constrainAs(valueText) {
                end.linkTo(parent.end)
                top.linkTo(parent.top)
                bottom.linkTo(parent.bottom)
            }
        )
    }
}
package com.abdelmageed.planradartask.presenter.cities

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.abdelmageed.planradartask.R
import com.abdelmageed.planradartask.domain.model.City
import com.abdelmageed.planradartask.ui.theme.BlueColor
import com.abdelmageed.planradartask.ui.theme.RoboBold

@Composable
fun CityItem(
    city: City,
    onCityClick: (City) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onCityClick(city)
            },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_city),
            tint = BlueColor,
            contentDescription = "city"
        )
        Text(
            text = city.name ?: "",
            style = MaterialTheme.typography.bodyLarge.copy(
                color = Color.Black,
                fontFamily = RoboBold
            ),
            modifier = Modifier
                .weight(1f)
                .padding(start = 10.dp)
        )
        Icon(
            painter = painterResource(R.drawable.ic_about),
            contentDescription = "navToWeatherDetails",
            tint = BlueColor
        )
    }
}
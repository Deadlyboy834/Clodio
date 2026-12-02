package app.clodio.alarm

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import app.clodio.Constants
import app.clodio.Constants.AlarmBox
import app.clodio.Constants.AlarmBox.Days
import app.clodio.Constants.AlarmBox.Name
import app.clodio.Constants.AlarmBox.Time
import app.clodio.Constants.Boxes.ROUNDED_BOX
import app.clodio.Constants.Routes.ALARM_EDITOR

@Composable
fun AlarmBox(alarmData : AlarmData, appController: NavController) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(AlarmBox.HEIGHT)
            .clickable {
                appController.navigate(route=ALARM_EDITOR)
            }
            .background(
                color = AlarmBox.COLOR,
                shape = ROUNDED_BOX
            )
    ) {
        // Time
        Text(
            text = alarmData.time.toString(),
            fontSize = Time.FONT_SIZE,
            fontWeight = Time.FONT_WEIGHT,
            color = Constants.PRIMARY_TEXT_COLOR,
            modifier = Modifier
                .align(Alignment.CenterStart)
                .padding(start = Time.PADDING)
        )

        // Enable & Disable
        Switch(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(end = AlarmBox.SWITCH_PADDING),
            checked = alarmData.enabled.value,
            onCheckedChange = {
                alarmData.enabled.value = it
            }
        )

        Text(
            text = alarmData.name,
            fontSize = Name.FONT_SIZE,
            fontWeight = Name.FONT_WEIGHT,
            color = Constants.PRIMARY_TEXT_COLOR,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = Name.PADDING)
        )

        DaysEnabled(
            daysEnabled = alarmData.daysEnabled,
            modifier = Modifier
                .align(Alignment.BottomCenter)
        )
    }
}

@Composable
fun DaysEnabled(
    daysEnabled: MutableList<Boolean>,
    modifier: Modifier
) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(Days.HORIZONTAL_PADDING),
        modifier = modifier,
        contentPadding = PaddingValues(vertical = Days.VERTICAL_PADDING)
    ) {
        items(count=7) { index ->
            val state: Boolean = daysEnabled[index]
            val letter: Char = Days.DAYS[index]

            Text(
                text = letter.toString(),
                fontSize = Days.FONT_SIZE,
                fontWeight = if (state) Days.ENABLED_FONT_WEIGHT else Days.DISABLED_FONT_WEIGHT,
                color = if (state) Days.ENABLED_FONT_COLOR else Days.DISABLED_FONT_COLOR
            )
        }
    }
}
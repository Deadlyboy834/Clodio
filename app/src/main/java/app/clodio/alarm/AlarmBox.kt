package app.clodio.alarm

import androidx.compose.foundation.background

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import app.clodio.Constants.AlarmBox
import app.clodio.Constants.AlarmBox.Name
import app.clodio.Constants.AlarmBox.Time
import app.clodio.Constants.Boxes.ROUNDED_BOX

@Composable
fun AlarmBox(alarmData : AlarmData) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(AlarmBox.HEIGHT)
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
            modifier = Modifier
                .align(Alignment.CenterStart)
                .padding(start = Time.PADDING)
        )

        // Enable & Disable
        Switch(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(end = 30.dp),
            checked = alarmData.enabled.value,
            onCheckedChange = {
                alarmData.enabled.value = it
            }
        )

        Text(
            text = alarmData.name,
            fontSize = Name.FONT_SIZE,
            fontWeight = Name.FONT_WEIGHT,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = Name.PADDING)
        )
    }
}
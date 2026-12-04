package app.clodio.alarm

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.navigation.NavController
import app.clodio.Constants.Boxes.ROUNDED_BOX
import app.clodio.Constants.AlarmList
import app.clodio.Constants.AlarmList.OUTER_MARGIN
import app.clodio.alarm.AlarmData.Companion.getRandomAlarm

@Composable
fun AlarmList(appController: NavController) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(all=OUTER_MARGIN)
            .clip(shape=ROUNDED_BOX)
            .background(
                AlarmList.BACKGROUND_COLOR,
                shape=ROUNDED_BOX
            ),
        verticalArrangement = Arrangement.spacedBy(AlarmList.ITEM_SPACING)
    ) {
        val randomAlarmData: List<AlarmData> = (1..10).map{getRandomAlarm()}

        items(randomAlarmData) { alarm ->
            AlarmBox(alarmData = alarm, appController)
        }
    }
}
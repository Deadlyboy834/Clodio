package app.clodio.alarm

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.navigation.NavController
import app.clodio.Constants.Boxes.ROUNDED_BOX
import app.clodio.Constants.AlarmList
import app.clodio.alarm.AlarmData.Companion.getRandomAlarm

@Composable
fun AlarmList(appController: NavController) {
    LazyColumn(
        modifier = Modifier
            .offset(
                x = with(receiver = LocalDensity.current) {
                    (LocalWindowInfo.current.containerSize.width * AlarmList.HORIZONTAL_OFFSET_FRACTION).toDp()
                },
                y = with(receiver = LocalDensity.current) {
                    (LocalWindowInfo.current.containerSize.height * AlarmList.VERTICAL_OFFSET_FRACTION).toDp()
                })
            .fillMaxWidth(fraction = AlarmList.WIDTH_FRACTION)
            .fillMaxHeight(fraction = AlarmList.HEIGHT_FRACTION)
            .clip(shape=ROUNDED_BOX)
            .navigationBarsPadding()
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
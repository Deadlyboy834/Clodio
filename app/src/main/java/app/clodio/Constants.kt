package app.clodio

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

object Constants {
    object Boxes {
        val ROUNDED_BOX: RoundedCornerShape = RoundedCornerShape(size = 10.dp)
    }

    object Home {
        val COLOR: Color = Color(0xFF000000)
    }

    object AlarmBox {
        val HEIGHT: Dp = 100.dp
        val COLOR: Color = Color(0xFF2C2C2C)
        object Time {
            val FONT_SIZE: TextUnit = 30.sp
            val FONT_WEIGHT: FontWeight = FontWeight(450)
            val PADDING: Dp = 15.dp
        }

        object Name {
            val FONT_SIZE: TextUnit = 20.sp
            val FONT_WEIGHT: FontWeight = FontWeight(400)
            val PADDING: Dp = 15.dp
        }

        object Days {
            val DAYS: List<Char> = listOf('S', 'M', 'T', 'W', 'T', 'F', 'S')

            val FONT_SIZE: TextUnit = 16.sp
            val HORIZONTAL_PADDING: Dp = 10.dp
            val VERTICAL_PADDING: Dp = 15.dp
            val ENABLED_FONT_WEIGHT: FontWeight = FontWeight(600)
            val ENABLED_FONT_COLOR: Color = Color(0xFFFFFFFF)
            val DISABLED_FONT_WEIGHT: FontWeight = FontWeight(400)
            val DISABLED_FONT_COLOR: Color = Color(0xFF000000)
        }

        val SWITCH_PADDING: Dp = 30.dp
    }

    object AlarmList {
        const val WIDTH_FRACTION = 0.95f
        const val HEIGHT_FRACTION = 0.65f
        const val HORIZONTAL_OFFSET_FRACTION = 0.025f
        const val VERTICAL_OFFSET_FRACTION = 0.35f
        val ITEM_SPACING = 20.dp
    }

    object Routes {
        const val HOME: String = "home"
    }
}
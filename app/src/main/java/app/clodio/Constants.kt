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
        val ROUNDED_BOX: RoundedCornerShape = RoundedCornerShape(10.dp)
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
            val FONT_SIZE: TextUnit = 25.sp
            val FONT_WEIGHT: FontWeight = FontWeight(400)
            val PADDING: Dp = 10.dp
        }
    }

    object Routes {
        const val HOME: String = "home"
    }
}
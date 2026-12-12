package com.elitestocks.tvplus.app.ui.design

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathParser
import androidx.compose.ui.unit.dp

/**
 * EliteStocks TV+ icon set. Rounded 24dp line icons with filled variants for primary actions.
 * Drawn black; [androidx.compose.material3.Icon] tints them to the requested colour.
 */
object AppIcons {
    val Star: ImageVector by lazy {
        icon("Star", autoMirror = false) {
        solid("M12 3.4L14.6 8.7L20.4 9.5L16.2 13.6L17.2 19.4L12 16.7L6.8 19.4L7.8 13.6L3.6 9.5L9.4 8.7Z")
        }
    }
    val Close: ImageVector by lazy {
        icon("Close", autoMirror = false) {
        stroke("M6.5 6.5L17.5 17.5M17.5 6.5L6.5 17.5")
        }
    }
    val Settings: ImageVector by lazy {
        icon("Settings", autoMirror = false) {
        stroke("M4 6.5H11.2M16.8 6.5H20M4 12H6.2M11.8 12H20M4 17.5H13.2M18.8 17.5H20")
        stroke("M11.2 6.5a2.8 2.8 0 1 0 5.6 0a2.8 2.8 0 1 0 -5.6 0Z")
        stroke("M6.2 12a2.8 2.8 0 1 0 5.6 0a2.8 2.8 0 1 0 -5.6 0Z")
        stroke("M13.2 17.5a2.8 2.8 0 1 0 5.6 0a2.8 2.8 0 1 0 -5.6 0Z")
        }
    }
    val PlayArrow: ImageVector by lazy {
        icon("PlayArrow", autoMirror = false) {
        solid("M8.2 5.8C8.2 5.1 9 4.7 9.6 5.1L18.4 11.1C18.9 11.5 18.9 12.5 18.4 12.9L9.6 18.9C9 19.3 8.2 18.9 8.2 18.2Z")
        }
    }
    val Pause: ImageVector by lazy {
        icon("Pause", autoMirror = false) {
        solid("M8 5H8.8A1.4 1.4 0 0 1 10.2 6.4V17.6A1.4 1.4 0 0 1 8.8 19H8A1.4 1.4 0 0 1 6.6 17.6V6.4A1.4 1.4 0 0 1 8 5Z")
        solid("M15.2 5H16A1.4 1.4 0 0 1 17.4 6.4V17.6A1.4 1.4 0 0 1 16 19H15.2A1.4 1.4 0 0 1 13.8 17.6V6.4A1.4 1.4 0 0 1 15.2 5Z")
        }
    }
    val Lock: ImageVector by lazy {
        icon("Lock", autoMirror = false) {
        stroke("M7.6 10.8H16.4A2.6 2.6 0 0 1 19 13.4V17.9A2.6 2.6 0 0 1 16.4 20.5H7.6A2.6 2.6 0 0 1 5 17.9V13.4A2.6 2.6 0 0 1 7.6 10.8Z")
        stroke("M8.2 10.8V8.2a3.8 3.8 0 0 1 7.6 0V10.8")
        solid("M10.9 15.6a1.1 1.1 0 1 0 2.2 0a1.1 1.1 0 1 0 -2.2 0Z")
        }
    }
    val Search: ImageVector by lazy {
        icon("Search", autoMirror = false) {
        stroke("M4.2 10.8a6.6 6.6 0 1 0 13.2 0a6.6 6.6 0 1 0 -13.2 0Z")
        stroke("M15.8 15.8L20.4 20.4")
        }
    }
    val SkipNext: ImageVector by lazy {
        icon("SkipNext", autoMirror = false) {
        solid("M6.2 6.4C6.2 5.8 6.9 5.4 7.4 5.8L14.6 11.1C15 11.5 15 12.5 14.6 12.9L7.4 18.2C6.9 18.6 6.2 18.2 6.2 17.6Z")
        stroke("M18.4 6V18")
        }
    }
    val Replay10: ImageVector by lazy {
        icon("Replay10", autoMirror = false) {
        stroke("M6.77 7.97A7.4 7.4 0 1 1 5.29 16.33")
        stroke("M6.47 3.57L6.47 8.27L11.17 8.27")
        stroke("M9.2 11.6L10.8 10.5V15.8")
        stroke("M13 13.2a1.5 2.65 0 1 0 3 0a1.5 2.65 0 1 0 -3 0Z")
        }
    }
    val Forward10: ImageVector by lazy {
        icon("Forward10", autoMirror = false) {
        stroke("M17.23 7.97A7.4 7.4 0 1 0 18.71 16.33")
        stroke("M17.53 3.57L17.53 8.27L12.83 8.27")
        stroke("M9.2 11.6L10.8 10.5V15.8")
        stroke("M13 13.2a1.5 2.65 0 1 0 3 0a1.5 2.65 0 1 0 -3 0Z")
        }
    }
    val Info: ImageVector by lazy {
        icon("Info", autoMirror = false) {
        stroke("M3.4 12a8.6 8.6 0 1 0 17.2 0a8.6 8.6 0 1 0 -17.2 0Z")
        stroke("M12 11V16.2")
        solid("M11.5 7.9a0.5 0.5 0 1 0 1 0a0.5 0.5 0 1 0 -1 0Z")
        }
    }
    val FavoriteBorder: ImageVector by lazy {
        icon("FavoriteBorder", autoMirror = false) {
        stroke("M12 19.6C6.4 15.4 3.6 12.5 3.6 9.2C3.6 6.8 5.4 5 7.8 5C9.5 5 11.1 5.9 12 7.4C12.9 5.9 14.5 5 16.2 5C18.6 5 20.4 6.8 20.4 9.2C20.4 12.5 17.6 15.4 12 19.6Z")
        }
    }
    val Favorite: ImageVector by lazy {
        icon("Favorite", autoMirror = false) {
        solid("M12 19.6C6.4 15.4 3.6 12.5 3.6 9.2C3.6 6.8 5.4 5 7.8 5C9.5 5 11.1 5.9 12 7.4C12.9 5.9 14.5 5 16.2 5C18.6 5 20.4 6.8 20.4 9.2C20.4 12.5 17.6 15.4 12 19.6Z")
        }
    }
    val Add: ImageVector by lazy {
        icon("Add", autoMirror = false) {
        stroke("M12 5.2V18.8M5.2 12H18.8")
        }
    }
    val VolumeUp: ImageVector by lazy {
        icon("VolumeUp", autoMirror = false) {
        solid("M4 9.8H7.4L11.8 6.2V17.8L7.4 14.2H4Z")
        stroke("M15.4 9.4a3.7 3.7 0 0 1 0 5.2M17.9 6.8a7.3 7.3 0 0 1 0 10.4")
        }
    }
    val VolumeOff: ImageVector by lazy {
        icon("VolumeOff", autoMirror = false) {
        solid("M4 9.8H7.4L11.8 6.2V17.8L7.4 14.2H4Z")
        stroke("M15.6 9.6L20.4 14.4M20.4 9.6L15.6 14.4")
        }
    }
    val Subtitles: ImageVector by lazy {
        icon("Subtitles", autoMirror = false) {
        stroke("M6.4 5.2H17.6A3.2 3.2 0 0 1 20.8 8.4V15.6A3.2 3.2 0 0 1 17.6 18.8H6.4A3.2 3.2 0 0 1 3.2 15.6V8.4A3.2 3.2 0 0 1 6.4 5.2Z")
        stroke("M7 11H10M12.6 11H17M7 14.4H12.4M15 14.4H17")
        }
    }
    val MoreHoriz: ImageVector by lazy {
        icon("MoreHoriz", autoMirror = false) {
        solid("M4.3 12a1.7 1.7 0 1 0 3.4 0a1.7 1.7 0 1 0 -3.4 0Z")
        solid("M10.3 12a1.7 1.7 0 1 0 3.4 0a1.7 1.7 0 1 0 -3.4 0Z")
        solid("M16.3 12a1.7 1.7 0 1 0 3.4 0a1.7 1.7 0 1 0 -3.4 0Z")
        }
    }
    val Menu: ImageVector by lazy {
        icon("Menu", autoMirror = false) {
        stroke("M4.5 7H19.5M4.5 12H19.5M4.5 17H13.5")
        }
    }
    val KeyboardArrowUp: ImageVector by lazy {
        icon("KeyboardArrowUp", autoMirror = false) {
        stroke("M6.2 14.8L12 9L17.8 14.8")
        }
    }
    val KeyboardArrowDown: ImageVector by lazy {
        icon("KeyboardArrowDown", autoMirror = false) {
        stroke("M6.2 9.2L12 15L17.8 9.2")
        }
    }
    val Home: ImageVector by lazy {
        icon("Home", autoMirror = false) {
        stroke("M4.2 11.2L11.2 4.9C11.7 4.5 12.3 4.5 12.8 4.9L19.8 11.2V18.4C19.8 19.5 19 20.2 18 20.2H6C5 20.2 4.2 19.5 4.2 18.4Z")
        stroke("M9.8 20.2V14.4H14.2V20.2")
        }
    }
    val HighQuality: ImageVector by lazy {
        icon("HighQuality", autoMirror = false) {
        stroke("M6.4 5.2H17.6A3.2 3.2 0 0 1 20.8 8.4V15.6A3.2 3.2 0 0 1 17.6 18.8H6.4A3.2 3.2 0 0 1 3.2 15.6V8.4A3.2 3.2 0 0 1 6.4 5.2Z")
        stroke("M7.4 9.6V14.4M7.4 12H10.6M10.6 9.6V14.4")
        stroke("M13.4 9.6V14.4H14.4a2.4 2.4 0 0 0 0 -4.8Z")
        }
    }
    val ExitToApp: ImageVector by lazy {
        icon("ExitToApp", autoMirror = true) {
        stroke("M10.2 4.6H6.6A2 2 0 0 0 4.6 6.6V17.4A2 2 0 0 0 6.6 19.4H10.2")
        stroke("M14.6 8L18.6 12L14.6 16M18.4 12H9.4")
        }
    }
    val ArrowBack: ImageVector by lazy {
        icon("ArrowBack", autoMirror = true) {
        stroke("M19 12H5.4M11.4 6L5.4 12L11.4 18")
        }
    }
    val AudioFile: ImageVector by lazy {
        icon("AudioFile", autoMirror = false) {
        stroke("M9.2 17.6V6.4L19 4.4V15.4")
        stroke("M5.1 17.6a2.1 2.1 0 1 0 4.2 0a2.1 2.1 0 1 0 -4.2 0Z")
        stroke("M14.9 15.4a2.1 2.1 0 1 0 4.2 0a2.1 2.1 0 1 0 -4.2 0Z")
        }
    }
    val AspectRatio: ImageVector by lazy {
        icon("AspectRatio", autoMirror = false) {
        stroke("M6.2 5.6H17.8A3 3 0 0 1 20.8 8.6V15.4A3 3 0 0 1 17.8 18.4H6.2A3 3 0 0 1 3.2 15.4V8.6A3 3 0 0 1 6.2 5.6Z")
        stroke("M7.4 13.6V10.4H10.6M16.6 10.4V13.6H13.4")
        }
    }

    private fun icon(name: String, autoMirror: Boolean = false, block: ImageVector.Builder.() -> Unit): ImageVector =
        ImageVector.Builder(
            name = "AppIcons.$name",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
            autoMirror = autoMirror
        ).apply(block).build()

    private fun ImageVector.Builder.stroke(path: String) {
        addPath(
            pathData = PathParser().parsePathString(path).toNodes(),
            fill = null,
            stroke = SolidColor(Color.Black),
            strokeLineWidth = 1.9f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round
        )
    }

    private fun ImageVector.Builder.solid(path: String) {
        addPath(
            pathData = PathParser().parsePathString(path).toNodes(),
            fill = SolidColor(Color.Black),
            stroke = SolidColor(Color.Black),
            strokeLineWidth = 1.2f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round
        )
    }
}

package sa.edu.iau.cshj.lab07

import android.util.Log
import android.widget.RatingBar
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView

data class CourseRatingUiState(val code: String, val stars: Float)

@Composable
fun CourseRatingRoute() {
    var stars by rememberSaveable { mutableFloatStateOf(0f) }
    Scaffold { padding ->
        CourseRatingScreen(
            uiState = CourseRatingUiState("CSC 402", stars),
            onStarsChange = { stars = it },
            onResetClick = { stars = 0f },
            modifier = Modifier.padding(padding)
        )
    }
}

@Composable
fun CourseRatingScreen(
    uiState: CourseRatingUiState,
    onStarsChange: (Float) -> Unit,
    onResetClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Rate ${uiState.code}", style = MaterialTheme.typography.headlineMedium)
        StarRating(uiState.stars, onStarsChange, Modifier.wrapContentWidth())
        Text("You gave ${uiState.stars} stars")
        Button(onClick = onResetClick) { Text("Reset") }
    }
}

@Composable
fun StarRating(stars: Float, onStarsChange: (Float) -> Unit, modifier: Modifier = Modifier) {
    val reportChange by rememberUpdatedState(onStarsChange)
    AndroidView(
        factory = { context ->
            Log.d("Lab07", "factory")
            RatingBar(context).apply {
                numStars = 5
                stepSize = 0.5f
                setOnRatingBarChangeListener { _, rating, fromUser ->
                    if (fromUser) reportChange(rating)
                }
            }
        },
        update = { view ->
            Log.d("Lab07", "update $stars")
            view.rating = stars
        },
        modifier = modifier
    )
}

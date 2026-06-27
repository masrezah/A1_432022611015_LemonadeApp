package com.example.lemonade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lemonade.ui.theme.LemonBorder
import com.example.lemonade.ui.theme.LemonadeTheme

internal const val SELECT_LEMON = 1
internal const val SQUEEZE_LEMON = 2
internal const val DRINK_LEMONADE = 3
internal const val RESTART = 4
internal const val LEMON_IMAGE_TAG = "lemon_image"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LemonadeTheme {
                LemonApp()
            }
        }
    }
}

/**
 * Root composable for the four-state Lemonade state machine.
 *
 * [randomSqueezeCount] is injectable so the random behavior can be tested
 * deterministically while production still uses a fresh value from 2..4.
 */
@Composable
fun LemonApp(
    modifier: Modifier = Modifier,
    randomSqueezeCount: () -> Int = { (2..4).random() }
) {
    var currentStep by rememberSaveable { mutableIntStateOf(SELECT_LEMON) }
    var squeezesRemaining by rememberSaveable { mutableIntStateOf(0) }

    val screen = screenFor(currentStep)

    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        LemonTextAndImage(
            screen = screen,
            onImageClick = {
                when (currentStep) {
                    SELECT_LEMON -> {
                        // A new random target is generated only when a lemon is selected.
                        squeezesRemaining = randomSqueezeCount().coerceIn(2, 4)
                        currentStep = SQUEEZE_LEMON
                    }

                    SQUEEZE_LEMON -> {
                        squeezesRemaining--
                        if (squeezesRemaining <= 0) {
                            squeezesRemaining = 0
                            currentStep = DRINK_LEMONADE
                        }
                    }

                    DRINK_LEMONADE -> currentStep = RESTART

                    RESTART -> {
                        squeezesRemaining = 0
                        currentStep = SELECT_LEMON
                    }
                }
            }
        )
    }
}

private data class LemonScreen(
    @StringRes val instruction: Int,
    @DrawableRes val image: Int,
    @StringRes val contentDescription: Int
)

private fun screenFor(step: Int): LemonScreen = when (step) {
    SELECT_LEMON -> LemonScreen(
        instruction = R.string.lemon_select,
        image = R.drawable.lemon_tree,
        contentDescription = R.string.lemon_tree_content_description
    )

    SQUEEZE_LEMON -> LemonScreen(
        instruction = R.string.lemon_squeeze,
        image = R.drawable.lemon_squeeze,
        contentDescription = R.string.lemon_content_description
    )

    DRINK_LEMONADE -> LemonScreen(
        instruction = R.string.lemon_drink,
        image = R.drawable.lemon_drink,
        contentDescription = R.string.lemonade_content_description
    )

    else -> LemonScreen(
        instruction = R.string.lemon_restart,
        image = R.drawable.lemon_restart,
        contentDescription = R.string.empty_glass_content_description
    )
}

@Composable
private fun LemonTextAndImage(
    screen: LemonScreen,
    onImageClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val imageShape = RoundedCornerShape(4.dp)

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = stringResource(screen.instruction),
            fontSize = 18.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        Image(
            painter = painterResource(screen.image),
            contentDescription = stringResource(screen.contentDescription),
            modifier = Modifier
                .testTag(LEMON_IMAGE_TAG)
                .wrapContentSize()
                .clip(imageShape)
                .clickable(role = Role.Button, onClick = onImageClick)
                .border(
                    width = 2.dp,
                    color = LemonBorder,
                    shape = imageShape
                )
                .padding(16.dp)
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun LemonAppPreview() {
    LemonadeTheme {
        LemonApp()
    }
}

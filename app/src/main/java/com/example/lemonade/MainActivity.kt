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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lemonade.ui.theme.LemonBorder
import com.example.lemonade.ui.theme.LemonadeTheme

private const val SELECT_LEMON = 1
private const val SQUEEZE_LEMON = 2
private const val DRINK_LEMONADE = 3
private const val RESTART = 4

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

@Composable
fun LemonApp(modifier: Modifier = Modifier) {
    var currentStep by rememberSaveable { mutableIntStateOf(SELECT_LEMON) }

    val screen = when (currentStep) {
        SELECT_LEMON -> LemonScreen(
            R.string.lemon_select,
            R.drawable.lemon_tree,
            R.string.lemon_tree_content_description
        )
        SQUEEZE_LEMON -> LemonScreen(
            R.string.lemon_squeeze,
            R.drawable.lemon_squeeze,
            R.string.lemon_content_description
        )
        DRINK_LEMONADE -> LemonScreen(
            R.string.lemon_drink,
            R.drawable.lemon_drink,
            R.string.lemonade_content_description
        )
        else -> LemonScreen(
            R.string.lemon_restart,
            R.drawable.lemon_restart,
            R.string.empty_glass_content_description
        )
    }

    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        LemonTextAndImage(
            screen = screen,
            onImageClick = {
                currentStep = if (currentStep == RESTART) SELECT_LEMON else currentStep + 1
            }
        )
    }
}

private data class LemonScreen(
    @StringRes val instruction: Int,
    @DrawableRes val image: Int,
    @StringRes val contentDescription: Int
)

@Composable
private fun LemonTextAndImage(
    screen: LemonScreen,
    onImageClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(4.dp)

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
                .wrapContentSize()
                .clip(shape)
                .clickable(role = Role.Button, onClick = onImageClick)
                .border(2.dp, LemonBorder, shape)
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

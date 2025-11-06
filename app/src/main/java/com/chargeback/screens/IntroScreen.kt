package com.chargeback.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.chargeback.R
import com.chargeback.ui.theme.BackGroundBlue
import com.chargeback.ui.theme.ChargebackTheme
import com.chargeback.utils.ComposeDimens.INTRO_SCREEN_TOP_PADDING
import com.chargeback.utils.ComposeDimens.TEN_DP
import com.chargeback.utils.ComposeDimens.FIFTY_DP
import com.chargeback.utils.ComposeDimens.ROUND_ARROW_IMAGE_SIZE
import com.chargeback.utils.ComposeDimens.CHARGEBACK_TITLE_SIZE
import com.chargeback.utils.ComposeDimens.EIGHT_DP
import com.chargeback.utils.ComposeDimens.NEXT_BUTTON_HEIGHT
import com.chargeback.utils.ComposeDimens.NEXT_BUTTON_TEXT_SIZE
import com.chargeback.utils.ComposeDimens.SIXTEEN_DP
import com.chargeback.utils.ComposeDimens.THIRTY_FOUR_SP
import com.chargeback.utils.ComposeDimens.THIRTY_SP
import com.chargeback.utils.ComposeDimens.TWELVE_DP
import com.chargeback.utils.ComposeDimens.TWENTY_FOUR_DP
import com.chargeback.utils.ComposeDimens.WHERE_YOUR_MONEY_TEXT_LETTER_SPACING

@Composable
fun IntroScreen(onNextButtonClick: () -> Unit) {
    ChargebackTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(BackGroundBlue)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = INTRO_SCREEN_TOP_PADDING),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                IntroHeader()

                Spacer(modifier = Modifier.height(FIFTY_DP))

                IntroTexts()

                Spacer(modifier = Modifier.height(TWENTY_FOUR_DP))

                IntroBottomSection(
                    onNextButtonClick = onNextButtonClick,
                    modifier = Modifier.weight(1f)
                )

                Spacer(modifier = Modifier.height(SIXTEEN_DP))
            }
        }
    }
}

@Composable
private fun IntroHeader() {
    Row(verticalAlignment = Alignment.CenterVertically) {
        IntroLogoIcon()
        Spacer(modifier = Modifier.width(EIGHT_DP))
        IntroAppName()
    }
}

@Composable
private fun IntroLogoIcon() {
    Image(
        painter = painterResource(id = R.drawable.round_arrow),
        contentDescription = null,
        modifier = Modifier.size(ROUND_ARROW_IMAGE_SIZE)
    )
}

@Composable
private fun IntroAppName() {
    Text(
        text = stringResource(R.string.app_name),
        color = Color.White,
        fontSize = CHARGEBACK_TITLE_SIZE,
        fontWeight = FontWeight.Bold
    )
}


@Composable
private fun IntroTexts() {
    IntroTitle()
    Spacer(modifier = Modifier.height(SIXTEEN_DP))
    IntroSubtitle()
}

@Composable
private fun IntroTitle() {
    Text(
        text = stringResource(R.string.where_your_money_actual_goes),
        color = Color.White,
        fontSize = THIRTY_SP,
        fontWeight = FontWeight.Bold,
        textAlign = TextAlign.Center,
        lineHeight = THIRTY_FOUR_SP,
        letterSpacing = WHERE_YOUR_MONEY_TEXT_LETTER_SPACING,
        modifier = Modifier.padding(horizontal = TEN_DP)
    )
}

@Composable
private fun IntroSubtitle() {
    Text(
        text = stringResource(R.string.chargeback_helps_message),
        color = Color.White.copy(alpha = 0.8f),
        fontSize = 14.sp,
        textAlign = TextAlign.Center,
        modifier = Modifier.padding(horizontal = TEN_DP)
    )
}

@Composable
private fun IntroBottomSection(
    onNextButtonClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.BottomCenter
    ) {
        IntroBackgroundImage()

        IntroNextButton(
            onNextClick = onNextButtonClick,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = SIXTEEN_DP)
                .padding(horizontal = TEN_DP)
        )
    }
}

@Composable
private fun BoxScope.IntroBackgroundImage() {
    Image(
        painter = painterResource(id = R.drawable.background),
        contentDescription = null,
        modifier = Modifier
            .fillMaxSize()
            .align(Alignment.TopCenter),
        contentScale = ContentScale.Fit
    )
}

@Composable
private fun IntroNextButton(
    onNextClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onNextClick,
        modifier = modifier
            .height(NEXT_BUTTON_HEIGHT),
        colors = ButtonDefaults.buttonColors(containerColor = Color.White),
        shape = RoundedCornerShape(TWELVE_DP)
    ) {
        Text(
            text = stringResource(R.string.next),
            color = Color.Black,
            fontSize = NEXT_BUTTON_TEXT_SIZE,
            fontWeight = FontWeight.Bold
        )
    }
}

@Preview
@Composable
fun PreviewIntroScreen() {
    IntroScreen({})
}
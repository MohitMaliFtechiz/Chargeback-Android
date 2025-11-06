package com.chargeback.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.chargeback.R
import com.chargeback.ui.theme.BackGroundBlue
import com.chargeback.utils.ComposeDimens.CHARGEBACK_TITLE_SIZE
import com.chargeback.utils.ComposeDimens.ROUND_ARROW_IMAGE_SIZE
import com.chargeback.utils.ComposeDimens.TEN_DP

@Composable
fun ChargebackIntroScreen(
    onNextClick: () -> Unit = {}
) {
    val white = Color.White

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BackGroundBlue)
            .padding(horizontal = 10.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 80.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ChargeBackTitleWithImage()
            Spacer(modifier = Modifier.height(24.dp))
            WhereYourMoneyActualGoesText()

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Chargeback helps you see, manage, and\ncancel subscriptions with ease.",
                color = white.copy(alpha = 0.8f),
                fontSize = 14.sp,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(40.dp))
            Image(
                painter = painterResource(id = R.drawable.ic_launcher_background),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp),
                contentScale = ContentScale.Fit
            )

            Spacer(modifier = Modifier.weight(1f))
            Button(
                onClick = onNextClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                colors = ButtonDefaults.buttonColors(containerColor = white),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = "Next",
                    color = Color.Black,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
fun WhereYourMoneyActualGoesText() {
    Text(
        text = stringResource(R.string.where_your_money_actual_goes),
        color = Color.White,
        fontSize = 30.sp,
        fontWeight = FontWeight.Bold,
        textAlign = TextAlign.Center,
        lineHeight = 34.sp,
        letterSpacing = 0.05.em,
        modifier = Modifier.padding(horizontal = TEN_DP)
    )
}

@Composable
private fun ChargeBackTitleWithImage() {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Image(
            painter = painterResource(id = R.drawable.round_arrow),
            contentDescription = null,
            modifier = Modifier.size(ROUND_ARROW_IMAGE_SIZE)
        )

        Spacer(modifier = Modifier.width(8.dp))

        Text(
            text = stringResource(R.string.app_name),
            color = Color.White,
            fontSize = CHARGEBACK_TITLE_SIZE,
            fontWeight = FontWeight.Bold
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewChargebackIntro() {
    ChargebackIntroScreen()
}
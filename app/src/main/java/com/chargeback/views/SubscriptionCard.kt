package com.chargeback.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.chargeback.models.Subscription

@Composable
fun SubscriptionCard(
    subscription: Subscription,
) {
    Card(
        modifier = Modifier
            .width(160.dp)
            .height(220.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
        ) {
            // Top colored background section with curved bottom edge
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
                    .background(
                        shape = RoundedCornerShape(16.dp), color = subscription.logoColor
                    )
                    .padding(8.dp),
            ) {
                // "2D" text in top right corner
                Text(
                    text = "2D",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.Black,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp)
                )
            }

            // Offset image/logo overlapping the curved edge
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .align(Alignment.TopCenter)
                    .offset(y = 20.dp),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = subscription.image,
                    contentDescription = null,
                    modifier = Modifier
                        .size(60.dp)
                        .background(
                            shape = CircleShape, color = Color.White
                        ),
                    contentScale = ContentScale.Fit
                )
            }

            // Bottom section with two texts
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 24.dp), horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // First text: Subscription name
                Text(
                    text = subscription.name,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.Black,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 8.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Second text: Price amount
                Text(
                    text = "$${subscription.amount}",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

/*
@Preview(showBackground = true)
@Composable
fun SubscriptionCardPreview() {
    val upcomingBills = listOf(
        Subscription(
            id = "1",
            name = "Paramount+",
            amount = 13.0,
            logoColor = Color(0xFFE3F2FD),
            logoText = "P",
            isUpcoming = false,
            image = painterResource(R.drawable.paramount_logo)
        ),
        Subscription(
            id = "2",
            name = "Disney Plus: Music & Stre...",
            amount = 7.0,
            logoColor = Color(0xFFF5F5F5),
            logoText = "D",
            isUpcoming = false,
            image = painterResource(R.drawable.paramount_logo)
        ),
        Subscription(
            id = "3",
            name = "Netflix",
            amount = 15.0,
            logoColor = Color(0xFFFFEBEE),
            logoText = "N",
            isUpcoming = false, image = painterResource(R.drawable.paramount_logo)),
    )
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(upcomingBills) { subscription ->
            SubscriptionCard(subscription = subscription)
        }
    }
}*/

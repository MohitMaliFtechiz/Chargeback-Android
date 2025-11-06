package com.chargeback.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FabPosition
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.chargeback.R
import com.chargeback.models.Subscription
import com.chargeback.ui.theme.BackGroundBlue
import com.chargeback.views.SpendingGraphCard
import com.chargeback.views.SubscriptionCard
import com.chargeback.views.SummaryCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen() {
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
            image = painterResource(R.drawable.disney_plus_logo)
        ),
        Subscription(
            id = "3",
            name = "Netflix",
            amount = 15.0,
            logoColor = Color(0xFFFFEBEE),
            logoText = "N",
            isUpcoming = false,
            image = painterResource(R.drawable.netflix_logo)
        ),
    )

    val recentlyPaid = listOf(
        Subscription(
            id = "4",
            name = "Netflix",
            amount = 15.0,
            logoColor = Color(0xFFFFEBEE),
            logoText = "N",
            isUpcoming = true,
            image = painterResource(R.drawable.netflix_logo)
        ),
        Subscription(
            id = "5",
            name = "Disney Plus: Music & Stre...",
            amount = 7.0,
            logoColor = Color(0xFFF5F5F5),
            logoText = "D",
            isUpcoming = true,
            image = painterResource(R.drawable.disney_plus_logo)
        ),
        Subscription(
            id = "6",
            name = "Spotify",
            amount = 15.0,
            logoColor = Color(0xFFFFEBEE),
            logoText = "S",
            isUpcoming = true,
            image = painterResource(R.drawable.spotify_logo)
        ),
    )

    Scaffold(containerColor = Color(0xFFF5F5F5), topBar = {
        TopAppBar(
            title = {
            Text(
                text = "Chargeback",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        }, actions = {
            Box(
                modifier = Modifier
                    .padding(end = 16.dp)
                    .size(24.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Notifications,
                    contentDescription = "Notifications",
                    tint = Color.Black,
                    modifier = Modifier.size(24.dp)
                )
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .offset(x = 4.dp, y = (-2).dp)
                        .size(8.dp)
                        .background(Color.Red, CircleShape)
                )
            }
        }, colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color(0xFFF5F5F5)
        )
        )
    }, floatingActionButton = {
        ExtendedFloatingActionButton(
            onClick = { },
            containerColor = BackGroundBlue,
            contentColor = Color.White,
            shape = RoundedCornerShape(100.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = null,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text("Find subscriptions", fontWeight = FontWeight.Medium)
        }
    }, floatingActionButtonPosition = FabPosition.Center, bottomBar = {
        NavigationBar(
            containerColor = Color.White,
        ) {
            NavigationBarItem(
                colors = NavigationBarItemDefaults.colors(
                indicatorColor = Color.Transparent
            ), selected = true, onClick = { }, icon = {
                Icon(
                    imageVector = Icons.Default.Home,
                    contentDescription = "Home",
                    tint = BackGroundBlue
                )
            }, label = {
                Text(
                    "Home", color = BackGroundBlue, fontSize = 12.sp
                )
            })
            NavigationBarItem(selected = false, onClick = { }, icon = {
                Icon(
                    imageVector = Icons.Default.Refresh,
                    contentDescription = "Subscriptions",
                    tint = Color.Gray
                )
            }, label = {
                Text(
                    "Subscriptions", color = Color.Gray, fontSize = 12.sp
                )
            })
            NavigationBarItem(selected = false, onClick = { }, icon = {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = "Concierge",
                    tint = Color.Gray
                )
            }, label = {
                Text(
                    "Concierge", color = Color.Gray, fontSize = 12.sp
                )
            })
            NavigationBarItem(selected = false, onClick = { }, icon = {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Profile",
                    tint = Color.Gray
                )
            }, label = {
                Text(
                    "Profile", color = Color.Gray, fontSize = 12.sp
                )
            })
        }
    }) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF5F5F5))
                .padding(paddingValues),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // Summary Cards
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    SummaryCard(
                        title = "Subscriptions",
                        amount = "$185",
                        painter = painterResource(R.drawable.refresh),
                        iconColor = BackGroundBlue,
                        modifier = Modifier.weight(1f)
                    )
                    SummaryCard(
                        title = "Total Cost",
                        amount = "$185",
                        painter = painterResource(R.drawable.currency_dollar),
                        iconColor = Color(0xFF00BFA5),
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Spending Graph Section
            item {
                SpendingGraphCard()
            }

            // Upcoming Bills Section
            item {
                SectionHeader(title = "Upcoming bills", onSeeAllClick = { })
            }
            item {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(upcomingBills) { subscription ->
                        SubscriptionCard(subscription = subscription)
                    }
                }
            }

            // Recently Paid Section
            item {
                SectionHeader(title = "Recently paid", onSeeAllClick = { })
            }
            item {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(recentlyPaid) { subscription ->
                        SubscriptionCard(subscription = subscription)
                    }
                }
            }

            // Bottom spacing for FAB
            item {
                Spacer(modifier = Modifier.height(80.dp))
            }
        }
    }
}

@Composable
fun SectionHeader(
    title: String, onSeeAllClick: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.Black
        )
        TextButton(onClick = onSeeAllClick) {
            Text(
                text = "See all",
                color = BackGroundBlue,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

/*
@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    HomeScreen()
}*/


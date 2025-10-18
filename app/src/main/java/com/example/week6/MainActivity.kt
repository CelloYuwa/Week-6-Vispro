package com.example.week6

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.week6.ui.theme.Week6Theme
import androidx.compose.ui.tooling.preview.Preview


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Week6Theme {
                MainScreen(
                    onFoodClick = {
                        startActivity(Intent(this, FoodDeliveryActivity::class.java))
                    },
                    onMartClick = {
                        startActivity(Intent(this, PandamartActivity::class.java))
                    }
                )
            }
        }
    }
}

@Composable
fun MainScreen(onFoodClick: () -> Unit, onMartClick: () -> Unit) {
    var selectedTab by remember { mutableStateOf("Restaurant") }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF0F0F0))
            .padding(16.dp)
    ) {
        item {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Taste the world at your Door Step!",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    modifier = Modifier.weight(1f)
                )
                Image(
                    painter = painterResource(id = R.drawable.logo),
                    contentDescription = "Logo",
                    modifier = Modifier.size(60.dp)
                )
            }

            Spacer(modifier = Modifier.height(64.dp))

            // Search Bar
            Row(
                modifier = Modifier
                    .background(Color(0xFFD6748E), shape = RoundedCornerShape(100))
                    .padding(horizontal = 20.dp, vertical = 14.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "What are you craving?",
                    color = Color.White,
                    fontSize = 16.sp,
                    modifier = Modifier.weight(1f)
                )
                Icon(
                    imageVector = Icons.Filled.Search,
                    contentDescription = "Search",
                    tint = Color.White,
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Navigation Bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                val tabs = listOf("Restaurant", "Deals", "Track Order")
                tabs.forEach { tab ->
                    val isSelected = selectedTab == tab
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .padding(horizontal = 4.dp)
                            .background(
                                color = if (isSelected) Color(0xFFD6748E) else Color(0x33D6748E),
                                shape = RoundedCornerShape(100)
                            )
                            .clickable { selectedTab = tab }
                            .padding(vertical = 12.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = tab,
                            color = if (isSelected) Color.White else Color(0xFFD6748E),
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Two Cards (Food Delivery & Pandamart)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .height(200.dp)
                        .clickable { onFoodClick() },
                    shape = RoundedCornerShape(12.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color.White),
                        verticalArrangement = Arrangement.SpaceBetween // 👈 pushes text top, image bottom
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = "Food delivery",
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                            )
                            Text(
                                text = "Delivery from 99$",
                                fontSize = 14.sp
                            )
                        }

                        Image(
                            painter = painterResource(id = R.drawable.food),
                            contentDescription = "Food delivery",
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(100.dp)
                        )
                    }
                }


                Card(
                    modifier = Modifier
                        .weight(1f)
                        .height(200.dp)
                        .clickable { onMartClick() },
                    shape = RoundedCornerShape(12.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .height(200.dp)
                            .background(Color.White),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier
                            .padding(12.dp),

                        ) {
                            Text(
                                text = "Pandamart",
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                            )
                            Text(
                                text = "New users $10 off",
                                fontSize = 14.sp
                            )
                        }
                        Image(
                            painter = painterResource(id = R.drawable.mart),
                            contentDescription = "Pandamart",
                            modifier = Modifier
                                .height(100.dp)
                                .fillMaxWidth()

                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Restaurant Available Now Section
            Text(
                text = "Restaurant Available Now!",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            Image(
                painter = painterResource(id = R.drawable.restaurant),
                contentDescription = "Restaurant List",

                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp)
            )
        }
    }
}
@Preview(showBackground = true)
@Composable
fun RestaurantHomeScreenPreview() {
    Week6Theme {
        MainScreen(
            onFoodClick = {},
            onMartClick = {}
        )
    }
}

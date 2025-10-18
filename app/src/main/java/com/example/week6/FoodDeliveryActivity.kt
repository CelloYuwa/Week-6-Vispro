package com.example.week6

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class FoodDeliveryActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { FoodDeliveryScreen() }
    }
}

@Composable
fun FoodDeliveryScreen() {
    val foodList = listOf("Pizza", "Burger", "Sushi", "Pasta", "Salad", "Steak", "Noodles")

    LazyColumn(modifier = Modifier.padding(16.dp)) {
        items(foodList) { food ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                colors = CardDefaults.cardColors(containerColor = androidx.compose.ui.graphics.Color.White)
            ) {
                Text(
                    text = food,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
}

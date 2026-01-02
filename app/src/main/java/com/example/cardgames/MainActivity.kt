package com.example.cardgames

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.example.cardgames.java.Card
import com.example.cardgames.java.enums.Category
import com.example.cardgames.java.enums.Value
import com.example.cardgames.ui.theme.CardGamesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val hand = listOf(
            Card(Value.EIGHT, Category.CLUB),
            Card(Value.SEVEN, Category.CLUB),
            Card(Value.SIX, Category.CLUB),
            Card(Value.FIVE, Category.CLUB)
        )

        setContent {
            CardGamesTheme {
                Box(contentAlignment = Alignment.BottomCenter, modifier = Modifier.padding(16.dp).fillMaxSize()) {
                    CardHand(hand)
                }
            }
        }
    }
}

@Composable
fun CardUI(card: Card, modifier: Modifier = Modifier) {
    OutlinedCard(elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        border = BorderStroke(1.dp, Color.Black),
        colors = CardDefaults.cardColors(containerColor = Color.Gray),
        shape = RoundedCornerShape(12.dp),
        modifier = modifier.size(80.dp, 150.dp)) {
        Text(card.print())
    }
}

@Composable
fun CardHand(
    cards: List<Card>,
    overlap: Dp = 36.dp
) {
    val totalWidth = (cards.size - 1) * overlap.value

    Box(
        contentAlignment = Alignment.Center
    ) {
        cards.forEachIndexed { index, card ->
            CardUI(
                card = card,
                modifier = Modifier
                    .offset(x = (index * overlap.value - totalWidth / 2).dp)
                    .zIndex(index.toFloat())
            )
        }
    }
}

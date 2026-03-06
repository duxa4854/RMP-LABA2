package com.zaichenko.pixlettertheme

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.zaichenko.pixlettertheme.ui.theme.PixLetterThemeTheme
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PixLetterThemeTheme {
                GreetingText(message = "Royal Decree!\n Dear Denis\n His Majesty the King \n Invites you a grat feast!\nCome to the castle before sunset,\n otherwise, you risk losing your head!",from="From King Arthur")
            }
        }
    }
}
@Preview(showBackground = true)
@Composable
fun RoyalInvitationPreview() {
    PixLetterThemeTheme {
        GreetingText(message = "Royal Decree!\n Dear Denis\n His Majesty the King \n Invites you a grat feast!\nCome to the castle before sunset,\n otherwise, you risk losing your head!",from="From King Arthur")

    }
}
@Composable
fun GreetingText(message: String, from: String, modifier: Modifier = Modifier){
    Column(verticalArrangement = Arrangement.Center,
        modifier = modifier.padding(8.dp)) {
        Text(
            text = message,
            fontSize = 20.sp,
            lineHeight = 40.sp,
            textAlign = TextAlign.Center
        )
        Text(
            text = from,
            fontSize = 36.sp
        )
    }
}
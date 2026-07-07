package com.example.week3jetpackcompose.component

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Shapes
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun BusinessCard(){
    Card(
        border = BorderStroke(
            width = 3.dp,
            color = Color.Black
        ),
        shape = RoundedCornerShape(20.dp)


    ) {
        Column(
            Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            val localContext = LocalContext.current
            Text(
                "Eyad Yehia"
            )

            Text(
                "Software Developer"
            )

            Text(
                "eyadyehiaa7@gmail.com\n+201090421535\nCairo, Egypt"
            )

            Text(
                modifier = Modifier.clickable{
                    val intent = Intent(Intent.ACTION_VIEW,
                        Uri.parse("https://github.com/Eyaadd/AmanTasks")
                        )

                },
                text = "Github: Eyaadd7"
            )
        }

    }

}

@Preview(showBackground = true)
@Composable
fun BusinessCardPreview(){
    BusinessCard()
}
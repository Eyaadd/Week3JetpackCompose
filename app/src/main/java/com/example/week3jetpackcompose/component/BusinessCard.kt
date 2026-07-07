package com.example.week3jetpackcompose.component

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Shapes
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.week3jetpackcompose.R

@Composable
fun BusinessCard() {
    Card(
        border = BorderStroke(
            width = 3.dp,
            color = Color.Black
        ),
        shape = RoundedCornerShape(20.dp)


    ) {
        Column(
            Modifier.padding(18.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
//            val localContext = LocalContext.current
            Image(
                painterResource(R.drawable.eyad),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .clip(CircleShape)
                    .size(80.dp)
            )
            Spacer(Modifier.size(20.dp))
            Text("Eyad Yehia")
            Text("Software Engineer")
            Spacer(Modifier.size(20.dp))
            HorizontalDivider(thickness = 2.dp)
            Spacer(Modifier.size(20.dp))
            ContactInfoLayout(5.dp)
            Spacer(Modifier.size(20.dp))
            HorizontalDivider(thickness = 2.dp)







        }

    }

}
@Composable
fun ContactInfoComponent(icon :Int, content: String){
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.fillMaxWidth()


        ) {
        Icon(
            modifier = Modifier.size(20.dp),
            painter = painterResource(icon),
            contentDescription = null
        )
        Text(content)
    }
}

@Composable
fun ContactInfoLayout(spaceBetween: Dp){
    Column(
        verticalArrangement = Arrangement.spacedBy(spaceBetween)
    ) {
        ContactInfoComponent(R.drawable.ic_email,"eyadyehiaa7@gmail.com")
        ContactInfoComponent(R.drawable.ic_phone,"+20 1090421535")
        ContactInfoComponent(R.drawable.ic_location,"Cairo, Egypt")
    }

}

@Preview(showBackground = false)
@Composable
fun BusinessCardPreview() {
    BusinessCard()
}
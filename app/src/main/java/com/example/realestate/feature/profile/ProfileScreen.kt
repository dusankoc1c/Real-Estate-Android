package com.example.realestate.feature.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.realestate.R
import com.example.realestate.ui.components.OptionRow
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import androidx.compose.material3.Text
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.realestate.ui.components.TopBar
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.blur
import androidx.compose.ui.res.painterResource

@Composable
fun ProfileScreen(navController: NavController) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(color = colorResource(id = R.color.lightGrey)),
        contentPadding = PaddingValues(bottom = 100.dp)
    ) {
        item { TopBar(onBack = { navController.navigateUp() }) }
        item { Spacer(Modifier.height(height = 16.dp)) }
        item {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.profile),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                        .size(size = 100.dp)
                        .height(height = 220.dp)
                        .clip(shape = RoundedCornerShape(size = 30.dp))
                )
            }
        }
        item {
            Spacer(Modifier.height(height = 16.dp))
        }
        item {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Sara Anderson",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = colorResource(id = R.color.black)
                )

                Spacer(Modifier.height(height = 4.dp))

                Text(
                    text = "+12 0123456789",
                    fontSize = 16.sp,
                    color = colorResource(id = R.color.black)
                )

                Text(
                    text = "saraanderson@gmail.com",
                    fontSize = 16.sp,
                    color = colorResource(id = R.color.black)
                )
            }
        }
        item { Spacer(Modifier.height(height = 24.dp)) }

        item { OptionRow(title = "Account Information") }
        item { OptionRow(title = "Security") }
        item { OptionRow(title = "Notification") }
        item { OptionRow(title = "Language") }
        item { OptionRow(title = "Team & Condition") }
        item { OptionRow(title = "Privacy Policy") }

        item { Spacer(Modifier.height(height = 8.dp)) }

    }
}

@Preview(showBackground = true)
@Composable
private fun ProfileScreenPreview() {
    val navController = rememberNavController()

    ProfileScreen(navController = navController)
}
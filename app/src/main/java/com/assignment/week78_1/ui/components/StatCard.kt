package com.assignment.week78_1.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun RowScope.StatCard(
    imageId: Int,
    label: String,
    content: String
) {
    Column(
        modifier = Modifier
            .weight(1f)
            .background(
                color = Color(0xff4b5064),
                shape = RoundedCornerShape(14.dp)
            )
            .padding(
                vertical = 14.dp
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Image(
            painter = painterResource(imageId),
            modifier = Modifier.size(24.dp),
            contentDescription = null
        )

        Text(
            text = label.uppercase(),
            color = Color(0xff8c93a2),
            fontSize = 10.sp
        )

        Text(
            text = content,
            color = Color.White,
            fontSize = 14.sp
        )
    }
}
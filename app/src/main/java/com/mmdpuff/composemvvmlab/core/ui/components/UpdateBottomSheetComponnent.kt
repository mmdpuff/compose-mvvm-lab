package com.mmdpuff.composemvvmlab.core.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.BottomSheetDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Preview
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UpdateBottomSheetComponent(modifier: Modifier = Modifier, onContinue: () -> Unit = {}) {
    ModalBottomSheet(
        onDismissRequest = {}, shape = RoundedCornerShape(
            topStart = 28.dp, topEnd = 28.dp
        ), containerColor = Color(0xff191B23), dragHandle = {
            BottomSheetDefaults.DragHandle()
        }) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "App Update Requied!",
                color = Color(0xffF7F8FC),
                fontSize = 32.sp,
                fontWeight = FontWeight.SemiBold
            )

            Text(
                text = "We have added new features and fix some bugs\n" + "to make your experience seamless.",
                color = Color(0xffA2A5B8),
                fontSize = 14.sp,
                fontWeight = FontWeight.Normal,
                textAlign = TextAlign.Center
            )

            Button(
                onClick = {},
                modifier = Modifier
                    .width(126.dp)
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xffA78BFA), contentColor = Color(0xff101116)
                )
            ) {
                Text("Quick install")
            }
            Button(
                onClick = {
                    onContinue()
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent, contentColor = Color(0xffA2A5B8)
                )
            ) {
                Text("Remind Me Later")
            }
        }
    }
}

package com.example.faithapp.ui.theme.screens.intentscreen

import android.content.Intent
import android.provider.MediaStore
import androidx.compose.foundation.background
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Dialpad
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.SimCard
import androidx.compose.material.icons.filled.Sms
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.net.toUri
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController

@Composable
fun IntentScreen(navController: NavHostController) {
    val mContext = LocalContext.current
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .verticalScroll(scrollState)
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(40.dp))

        Text(
            text = "INTENT EXPLORER",
            fontSize = 35.sp,
            fontFamily = FontFamily.Monospace,
            color = Color.Red,
            fontWeight = FontWeight.ExtraBold
        )

        Text(
            text = "Experience System Actions",
            fontSize = 14.sp,
            color = Color.LightGray,
            letterSpacing = 2.sp
        )

        Spacer(modifier = Modifier.height(40.dp))

        // Intent Buttons
        IntentActionButton(
            label = "SEND SMS",
            icon = Icons.Default.Sms,
            onClick = {
                val smsIntent = Intent(Intent.ACTION_SENDTO)
                smsIntent.data = "smsto:0757036970".toUri()
                smsIntent.putExtra("sms_body", "Hello, how are you?")
                mContext.startActivity(smsIntent)
            }
        )

        IntentActionButton(
            label = "SEND EMAIL",
            icon = Icons.Default.Email,
            onClick = {
                val shareIntent = Intent(Intent.ACTION_SEND)
                shareIntent.type = "text/plain"
                shareIntent.putExtra(Intent.EXTRA_EMAIL, arrayOf("faithchelagat54@gmail.com"))
                shareIntent.putExtra(Intent.EXTRA_SUBJECT, "Subject")
                shareIntent.putExtra(Intent.EXTRA_TEXT, "Hello, this is the body")
                mContext.startActivity(shareIntent)
            }
        )

        IntentActionButton(
            label = "OPEN CAMERA",
            icon = Icons.Default.PhotoCamera,
            onClick = {
                val cameraIntent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
                if (cameraIntent.resolveActivity(mContext.packageManager) != null) {
                    mContext.startActivity(cameraIntent)
                }
            }
        )

        IntentActionButton(
            label = "SHARE CONTENT",
            icon = Icons.Default.Share,
            onClick = {
                val shareIntent = Intent(Intent.ACTION_SEND)
                shareIntent.type = "text/plain"
                shareIntent.putExtra(Intent.EXTRA_TEXT, "Check out this amazing app!")
                mContext.startActivity(Intent.createChooser(shareIntent, "Share via"))
            }
        )

        IntentActionButton(
            label = "DIRECT CALL",
            icon = Icons.Default.Call,
            onClick = {
                val callIntent = Intent(Intent.ACTION_DIAL)
                callIntent.data = "tel:0112569597".toUri()
                mContext.startActivity(callIntent)
            }
        )

        IntentActionButton(
            label = "SIM TOOLKIT",
            icon = Icons.Default.SimCard,
            onClick = {
                val simToolKitLaunchIntent =
                    mContext.packageManager.getLaunchIntentForPackage("com.android.stk")
                simToolKitLaunchIntent?.let { mContext.startActivity(it) }
            }
        )

        IntentActionButton(
            label = "PHONE DIALER",
            icon = Icons.Default.Dialpad,
            onClick = {
                val dialIntent = Intent(Intent.ACTION_DIAL)
                dialIntent.data = "tel:0112569597".toUri()
                mContext.startActivity(dialIntent)
            }
        )
        
        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
fun IntentActionButton(label: String, icon: ImageVector, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .height(60.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.DarkGray.copy(alpha = 0.4f),
            contentColor = Color.White
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = Color.Red,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(20.dp))
            Text(
                text = label,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.SansSerif
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun Intentprev() {
    IntentScreen(rememberNavController())
}

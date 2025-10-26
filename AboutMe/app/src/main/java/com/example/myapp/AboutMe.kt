package com.example.myapp


import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.text.SpanStyle
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
// import androidx.activity.enableEdgeToEdge // Keep if you explicitly use it
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement // Needed for Row
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row // Needed for App Icons
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth // Needed for Cards and Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card // Needed for Name/Fact boxes
import androidx.compose.material3.CardDefaults // Needed for Card elevation
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapp.ui.theme.AboutMeTheme

// The line "// ... in your ProfileScreen Composable ..." is just a comment and can be removed



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AboutMeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFFF0F2F5)
                ) {
                    ProfileScreen() // <<< THIS IS THE IMPORTANT CHANGE
                }
            }
        }
    }
}


@Composable
fun ProfileScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current // Get context for launching intents

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()), // Add if content might exceed screen height
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Title
        Text(
            text = "My Profile",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        // 1. Profile Picture
        Image(
            painter = painterResource(id = R.drawable.ic_profilepicture), // Still hoping this works!
            contentDescription = "My Profile Picture",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(150.dp)
                .clip(CircleShape)
                .background(Color.Gray) // Placeholder background if image fails
        )

        Spacer(modifier = Modifier.height(24.dp))

        // 2. Name Box
        Card( // Or Surface
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Text(
                text = "Hansika Ramineni", // Replace with your name
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier
                    .padding(16.dp)
                    .align(Alignment.CenterHorizontally)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 3. Fun Fact Box
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Text(
                text = buildAnnotatedString {
                    withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                        append("Fun Fact: ")
                    }
                    append("I can solve a sudoku puzzle in under 3 minutes!...") // Replace with your actual fun fact
                },
                fontSize = 16.sp,
                modifier = Modifier
                    .padding(16.dp)
                    .align(Alignment.CenterHorizontally) // Or Alignment.Start if you prefer
            )
        }


        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Favorite Apps",
            fontSize = 18.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        // 4. Clickable App Icons
        // Use FlowRow if you have many and want them to wrap
        // For now, a simple Row for a few apps
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly, // Or Arrangement.Start with Spacers
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Example App 1: Instagram
            AppIcon(
                iconResId = R.drawable.ic_duolingo, // YOU NEED TO ADD THIS ICON TO DRAWABLE
                contentDescription = "Duolingo",
                packageName = "com.duolingo", // Package name for Instagram
                context = context
            )

            // Example App 2: YouTube
            AppIcon(
                iconResId = R.drawable.ic_youtube, // YOU NEED TO ADD THIS ICON TO DRAWABLE
                contentDescription = "YouTube",
                packageName = "com.google.android.youtube", // Package name for YouTube
                context = context
            )

            AppIcon(
                iconResId = R.drawable.ic_netflix, // YOU NEED TO ADD THIS ICON TO DRAWABLE
                contentDescription = "Netflix",
                packageName = "com.netflix.mediaclient", // Package name for YouTube
                context = context
            )

            // Example App 3: Spotify
            AppIcon(
                iconResId = R.drawable.ic_spotify, // YOU NEED TO ADD THIS ICON TO DRAWABLE
                contentDescription = "Spotify",
                packageName = "com.spotify.music", // Package name for Spotify
                context = context
            )
            // Add more AppIcon composables here
        }

        // Add other details if needed (from previous code)
        // ...
    }
}

@Composable
fun AppIcon(
    iconResId: Int,
    contentDescription: String,
    packageName: String,
    context: android.content.Context,
    modifier: Modifier = Modifier
) {
    Image(
        painter = painterResource(id = iconResId),
        contentDescription = contentDescription,
        modifier = modifier
            .size(60.dp) // Adjust size as needed
            .clip(CircleShape) // Or RoundedCornerShape(8.dp) for typical app icon look
            .padding(8.dp) // Padding around the icon inside its clickable area
            .clickable {
                val intent = context.packageManager.getLaunchIntentForPackage(packageName)
                if (intent != null) {
                    // App is installed, launch it
                    context.startActivity(intent)
                } else {
                    // App is not installed, open Play Store page (optional)
                    try {
                        context.startActivity(
                            Intent(
                                Intent.ACTION_VIEW,
                                Uri.parse("market://details?id=$packageName")
                            )
                        )
                    } catch (e: android.content.ActivityNotFoundException) {
                        // Play Store app also not found, open web browser
                        context.startActivity(
                            Intent(
                                Intent.ACTION_VIEW,
                                Uri.parse("https://play.google.com/store/apps/details?id=$packageName")
                            )
                        )
                    }
                }
            }
    )
}




@Preview(showBackground = true)
@Composable
fun ProfileScreenPreview() {
    AboutMeTheme {
        ProfileScreen()
    }
}
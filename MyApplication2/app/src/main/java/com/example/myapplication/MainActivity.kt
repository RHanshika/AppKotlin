package com.example.myapplication


import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.text.SpanStyle
import android.content.Intent
import androidx.activity.viewModels
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.example.myapplication.settings.ThemeViewModel
import android.content.pm.PackageManager
import androidx.compose.material3.Button // For the theme buttons
import androidx.compose.material3.ButtonDefaults // For styling the theme buttons
import com.example.myapplication.settings.ThemeOption
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge // Keep if you explicitly use it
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
import androidx.compose.material3.MaterialTheme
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
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {

    private val themeViewModel: ThemeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // ADD THIS: Collect the current theme option from the ViewModel
            val currentThemeOption by themeViewModel.themeOption.collectAsState()

            // MODIFY THIS: Pass the userThemeOption to your theme
            MyApplicationTheme(userThemeOption = currentThemeOption) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    // MODIFY THIS: Use theme background color
                    color = MaterialTheme.colorScheme.background
                ) {
                    // MODIFY THIS: Pass themeViewModel to ProfileScreen
                    ProfileScreen(themeViewModel = themeViewModel)
                }
            }
        }
    }
}



@Composable
fun ProfileScreen(
    modifier: Modifier = Modifier,
    themeViewModel: ThemeViewModel // <<< ADDED ViewModel parameter
) {
    val context = LocalContext.current // Get context for launching intents

    // ADD THIS: Collect current theme to potentially highlight the active button
    val currentThemeOption by themeViewModel.themeOption.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Title
        Text(
            text = "My Profile",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            // CHANGE: Use theme color
            color = MaterialTheme.colorScheme.onBackground,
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
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            )
        ) {
            Text(
                // Or Alignment.Start if you prefer
                text = "Hansika Ramineni",
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
                // CHANGE: Use theme color
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier
                    .padding(16.dp)
                    .align(Alignment.CenterHorizontally)
            )
        }


        Spacer(modifier = Modifier.height(16.dp))
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            // CHANGE: Use theme colors for card
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            )
        ) {
            Text(
                text = buildAnnotatedString {
                    withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                        append("Fun Fact: ")
                    }
                    append("I can solve a sudoku puzzle in under 3 minutes!...")
                },
                fontSize = 16.sp,
                // CHANGE: Use theme color
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier
                    .padding(16.dp)
                    .align(Alignment.CenterHorizontally)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Favorite Apps",
            fontSize = 18.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly, // Or Arrangement.Start with Spacers
            verticalAlignment = Alignment.CenterVertically
        ) {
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
    Spacer(modifier = Modifier.height(32.dp))

    Text(
        text = "App Theme",
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.onBackground,
        modifier = Modifier.padding(bottom = 8.dp)
    )

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        ThemeButton(
            onClick = { themeViewModel.setThemeOption(ThemeOption.LIGHT) },
            text = "Light",
            isSelected = currentThemeOption == ThemeOption.LIGHT
        )
        ThemeButton(
            onClick = { themeViewModel.setThemeOption(ThemeOption.DARK) },
            text = "Dark",
            isSelected = currentThemeOption == ThemeOption.DARK
        )
        ThemeButton(
            onClick = { themeViewModel.setThemeOption(ThemeOption.SYSTEM) },
            text = "System",
            isSelected = currentThemeOption == ThemeOption.SYSTEM
        )
    }

        // Add other details if needed (from previous code)
        // ...
    }
}

@Composable
fun ThemeButton(
    onClick: () -> Unit,
    text: String,
    isSelected: Boolean
) {
    Button(
        onClick = onClick,
        colors = if (isSelected) {
            ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            )
        } else {
            ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant, // Or tertiaryContainer
                contentColor = MaterialTheme.colorScheme.onSurfaceVariant // Or onTertiaryContainer
            )
        }
    ) {
        Text(text)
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




@Preview(showBackground = true, name = "Profile Screen Light Preview")
@Composable
fun ProfileScreenPreview() { // You can have multiple previews for light/dark
    // For preview, we need to pass a ThemeViewModel. This can be tricky.
    // Simplest approach for a non-interactive preview of the layout:
    // Create a dummy/mock or pass null if your ProfileScreen handles it.
    // The provided ThemeViewModel uses Application context, which is hard in @Preview.

    // Let's create a very basic stub for preview that won't actually change themes
    // but allows the UI to render.
    val dummyThemeViewModel = ThemeViewModel(LocalContext.current.applicationContext as android.app.Application)

    MyApplicationTheme(userThemeOption = ThemeOption.SYSTEM) { // Or ThemeOption.LIGHT
        Surface(color = MaterialTheme.colorScheme.background) {
            ProfileScreen(themeViewModel = dummyThemeViewModel)
        }
    }
}
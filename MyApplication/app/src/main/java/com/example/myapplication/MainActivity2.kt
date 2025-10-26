package com.example.myapplication
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import kotlin.random.Random

class MainActivity2 : AppCompatActivity() {

    private lateinit var tvTitle: TextView
    private lateinit var tvClickCounter: TextView
    private lateinit var btnClickMe: Button
    private lateinit var tvMotivationalText: TextView

    private var clickCount = 0
    private val motivationalMessages = listOf(
        "Come on, you're nailing it!",
        "Go on... keep going!",
        "You've got this!",
        "Push your limits!",
        "Unleash the power!",
        "Every click counts!",
        "Stronger with every tap!",
        "Feel the burn (in your finger)!",
        "Is that all you've got?",
        "Impressive!",
        "You're a clicking machine!",
        "Can you reach 100?",
        "Don't stop now!",
        "Almost there... maybe!",
        "Keep that rhythm!",
        "This is your moment!",
        "Show me what you're made of!",
        "Legendary clicking!",
        "To infinity... and beyond (clicks)!",
        "Wow, such strength!"
    )
    private var lastMessageIndex = -1 // To avoid repeating the same message immediately

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2) // This links to your activity_main2.xml

        // Initialize views
        tvTitle = findViewById(R.id.tvTitle)
        tvClickCounter = findViewById(R.id.tvClickCounter)
        btnClickMe = findViewById(R.id.btnClickMe)
        tvMotivationalText = findViewById(R.id.tvMotivationalText)

        // Set initial counter text
        updateCounterText()

        // Set button click listener
        btnClickMe.setOnClickListener {
            clickCount++
            updateCounterText()
            updateMotivationalText()
        }
    }

    private fun updateCounterText() {
        tvClickCounter.text = "Clicks: $clickCount"
    }

    private fun updateMotivationalText() {
        val triggerInterval = 20 // Show a new message every 20 clicks
        val messageDisplayWindow = 10 // Show it for roughly this many clicks after the trigger

        // Show a new message if clickCount is a multiple of triggerInterval (and not 0)
        if (clickCount > 0 && clickCount % triggerInterval == 0) {
            var randomIndex: Int
            do {
                randomIndex = Random.nextInt(motivationalMessages.size)
            } while (randomIndex == lastMessageIndex && motivationalMessages.size > 1) // Avoid immediate repeat

            tvMotivationalText.text = motivationalMessages[randomIndex]
            lastMessageIndex = randomIndex
        }
        // Clear the message if we are outside the "display window" after a trigger,
        // but not if it's a trigger point itself.
        else if (clickCount % triggerInterval > messageDisplayWindow) {
            tvMotivationalText.text = ""
        }
        // Also clear it on first load (clickCount == 0) if no message was set.
        else if (clickCount == 0 && tvMotivationalText.text.isNotEmpty()) {
            tvMotivationalText.text = ""
        }
    }
}

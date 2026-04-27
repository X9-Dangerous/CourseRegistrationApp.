package com.example.courseregistrationapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ConfirmationActivity : AppCompatActivity() {

    private lateinit var tvConfirmationMessage: TextView
    private lateinit var btnBack: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_confirmation)

        // Initialize views
        tvConfirmationMessage = findViewById(R.id.tvConfirmationMessage)
        btnBack = findViewById(R.id.btnBack)

        // Retrieve intent extras
        val studentId = intent.getStringExtra(EXTRA_STUDENT_ID) ?: ""
        val selectedCourse = intent.getStringExtra(EXTRA_SELECTED_COURSE) ?: ""

        // Display confirmation message using string resource with formatting
        tvConfirmationMessage.text = getString(R.string.confirmation_format, studentId, selectedCourse)

        // Set up back button click listener
        btnBack.setOnClickListener {
            // Navigate back to MainActivity
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
            finish()
        }
    }

    companion object {
        const val EXTRA_STUDENT_ID = "extra_student_id"
        const val EXTRA_SELECTED_COURSE = "extra_selected_course"
    }
}

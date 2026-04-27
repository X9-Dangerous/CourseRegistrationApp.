package com.example.courseregistrationapp

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit
import com.google.android.material.textfield.TextInputLayout

class MainActivity : AppCompatActivity() {

    private lateinit var spinnerCourses: Spinner
    private lateinit var etStudentId: EditText
    private lateinit var studentIdLayout: TextInputLayout
    private lateinit var btnRegister: Button

    private var selectedCourse: String = ""
    private lateinit var sharedPreferences: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize SharedPreferences
        sharedPreferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)

        // Initialize views
        spinnerCourses = findViewById(R.id.spinnerCourses)
        etStudentId = findViewById(R.id.etStudentId)
        studentIdLayout = findViewById(R.id.studentIdLayout)
        btnRegister = findViewById(R.id.btnRegister)

        // Set up Spinner with course options
        setupSpinner()

        // Load saved data if available
        loadSavedData()

        // Set up Register button click listener
        btnRegister.setOnClickListener {
            handleRegistration()
        }
    }

    private fun setupSpinner() {
        // Create an ArrayAdapter using the string array and a default spinner layout
        ArrayAdapter.createFromResource(
            this,
            R.array.course_options,
            android.R.layout.simple_spinner_item
        ).also { adapter ->
            // Specify the layout to use when the list of choices appears
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            // Apply the adapter to the spinner
            spinnerCourses.adapter = adapter
        }

        // Set up item selected listener
        spinnerCourses.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                selectedCourse = parent?.getItemAtPosition(position).toString()
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
                // Do nothing
            }
        }
    }

    private fun handleRegistration() {
        val studentId = etStudentId.text.toString().trim()
        studentIdLayout.error = null

        // Validate Student ID
        if (!isValidStudentId(studentId)) {
            studentIdLayout.error = getString(R.string.invalid_student_id)
            return
        }

        // Validate course selection
        if (selectedCourse.isEmpty()) {
            Toast.makeText(this, getString(R.string.select_course_prompt), Toast.LENGTH_SHORT).show()
            return
        }

        // Save data to SharedPreferences
        saveData(studentId, selectedCourse)

        // Create intent to navigate to ConfirmationActivity
        val intent = Intent(this, ConfirmationActivity::class.java).apply {
            putExtra(ConfirmationActivity.EXTRA_STUDENT_ID, studentId)
            putExtra(ConfirmationActivity.EXTRA_SELECTED_COURSE, selectedCourse)
        }

        startActivity(intent)
    }

    private fun isValidStudentId(studentId: String): Boolean {
        // Validation: Student ID should not be empty and should be at least 3 characters
        return studentId.isNotEmpty() && studentId.length >= 3
    }

    private fun saveData(studentId: String, course: String) {
        sharedPreferences.edit {
            putString(KEY_STUDENT_ID, studentId)
            putString(KEY_COURSE, course)
        }
    }

    private fun loadSavedData() {
        val savedStudentId = sharedPreferences.getString(KEY_STUDENT_ID, "")
        val savedCourse = sharedPreferences.getString(KEY_COURSE, "")

        if (!savedStudentId.isNullOrEmpty()) {
            etStudentId.setText(savedStudentId)
        }

        if (!savedCourse.isNullOrEmpty()) {
            val adapter = spinnerCourses.adapter as? ArrayAdapter<String>
            val position = adapter?.getPosition(savedCourse) ?: -1
            if (position != -1) {
                spinnerCourses.setSelection(position)
            }
        }
    }

    companion object {
        private const val PREFS_NAME = "CourseRegistrationPrefs"
        private const val KEY_STUDENT_ID = "student_id"
        private const val KEY_COURSE = "course"
    }
}

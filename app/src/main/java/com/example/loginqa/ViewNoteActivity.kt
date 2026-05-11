package com.example.loginqa

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ViewNoteActivity : AppCompatActivity() {

    private lateinit var databaseHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_view_note)

        databaseHelper = DatabaseHelper(this)

        val oldNote =
            intent.getStringExtra("note")

        val fullNoteEditText =
            findViewById<EditText>(R.id.fullNoteEditText)

        val updateButton =
            findViewById<Button>(R.id.updateButton)

        fullNoteEditText.setText(oldNote)

        updateButton.setOnClickListener {

            val updatedNote =
                fullNoteEditText.text.toString()

            if (updatedNote.isNotEmpty()) {

                databaseHelper.updateNote(
                    oldNote!!,
                    updatedNote
                )

                Toast.makeText(
                    this,
                    "Nota actualizada",
                    Toast.LENGTH_SHORT
                ).show()

                finish()
            }
        }
    }
}
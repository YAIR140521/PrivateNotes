package com.example.loginqa

import android.content.Intent
import android.os.Bundle
import android.view.WindowManager
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import android.view.Menu
import android.view.MenuItem

class NotesActivity : AppCompatActivity() {

    private lateinit var databaseHelper: DatabaseHelper

    private lateinit var notesListView: ListView

    private lateinit var email: String

    private fun loadNotes() {

        val notes =
            databaseHelper.getAllNotes(email)

        val adapter =
            ArrayAdapter(
                this,
                R.layout.note_item,
                R.id.noteText,
                notes
            )

        notesListView.adapter = adapter
    }

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
/*
        window.setFlags(
            WindowManager.LayoutParams.FLAG_SECURE,
            WindowManager.LayoutParams.FLAG_SECURE
        )

 */

        setContentView(R.layout.activity_notes)

        databaseHelper = DatabaseHelper(this)

        email =
            intent.getStringExtra("email") ?: ""

        val username =
            email.substringBefore("@")

        val userText =
            findViewById<TextView>(R.id.userText)

        val noteEditText =
            findViewById<EditText>(R.id.noteEditText)

        notesListView =
            findViewById(R.id.notesListView)

        val saveNoteButton =
            findViewById<Button>(R.id.saveNoteButton)



        userText.text = "Hola, $username"

        loadNotes()

        notesListView.setOnItemClickListener {

                _, _, position, _ ->

            val selectedNote =
                notesListView.getItemAtPosition(position)
                        as String

            val intent =
                Intent(this, ViewNoteActivity::class.java)

            intent.putExtra(
                "note",
                selectedNote
            )

            startActivity(intent)
        }

        saveNoteButton.setOnClickListener {

            val note =
                noteEditText.text.toString()

            if (note.isNotEmpty()) {

                databaseHelper.saveNote(
                    email,
                    note
                )

                noteEditText.text.clear()

                loadNotes()

                Toast.makeText(
                    this,
                    "Nota guardada",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        notesListView.setOnItemLongClickListener {

                _, _, position, _ ->

            val selectedNote =
                notesListView.getItemAtPosition(position)
                        as String

            val options =
                arrayOf(
                    "Editar",
                    "Eliminar"
                )

            AlertDialog.Builder(this)
                .setTitle("Opciones")

                .setItems(options) {

                        _, which ->

                    when (which) {

                        0 -> {

                            val editText =
                                EditText(this)

                            editText.setText(selectedNote)

                            AlertDialog.Builder(this)
                                .setTitle("Editar nota")
                                .setView(editText)

                                .setPositiveButton("Guardar") {

                                        _, _ ->

                                    val updatedNote =
                                        editText.text.toString()

                                    databaseHelper.updateNote(
                                        selectedNote,
                                        updatedNote
                                    )

                                    loadNotes()

                                    Toast.makeText(
                                        this,
                                        "Nota actualizada",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }

                                .setNegativeButton(
                                    "Cancelar",
                                    null
                                )
                                .show()
                        }

                        1 -> {

                            databaseHelper.deleteNote(
                                selectedNote
                            )

                            loadNotes()

                            Toast.makeText(
                                this,
                                "Nota eliminada",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                }

                .show()

            true
        }


    }

    override fun onResume() {

        super.onResume()

        loadNotes()
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {

        menuInflater.inflate(
            R.menu.top_menu,
            menu
        )

        return true
    }

    override fun onOptionsItemSelected(
        item: MenuItem
    ): Boolean {

        return when (item.itemId) {

            R.id.logoutMenu -> {

                startActivity(
                    Intent(
                        this,
                        MainActivity::class.java
                    )
                )

                finish()

                true
            }

            else -> super.onOptionsItemSelected(item)
        }
    }
}


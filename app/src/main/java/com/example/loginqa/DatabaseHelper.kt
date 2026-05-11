package com.example.loginqa

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) :

    SQLiteOpenHelper(
        context,
        "PrivateNotes.db",
        null,
        1
    ) {

    override fun onCreate(db: SQLiteDatabase) {

        val createUsersTable =

            "CREATE TABLE users (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "username TEXT UNIQUE," +
                    "password TEXT)"

        val createNotesTable =

            "CREATE TABLE notes (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "username TEXT," +
                    "note TEXT)"

        db.execSQL(createUsersTable)

        db.execSQL(createNotesTable)
    }

    override fun onUpgrade(
        db: SQLiteDatabase,
        oldVersion: Int,
        newVersion: Int
    ) {

        db.execSQL("DROP TABLE IF EXISTS users")

        db.execSQL("DROP TABLE IF EXISTS notes")

        onCreate(db)
    }

    fun registerUser(
        username: String,
        password: String
    ): Boolean {

        val db = writableDatabase

        val values = ContentValues()

        values.put("username", username)

        values.put(
            "password",
            HashUtils.hashPassword(password)
        )

        val result =
            db.insert("users", null, values)

        return result != -1L
    }

    fun loginUser(
        username: String,
        password: String
    ): Boolean {

        val db = readableDatabase

        val hashedPassword =
            HashUtils.hashPassword(password)

        val cursor = db.rawQuery(

            "SELECT * FROM users WHERE username=? AND password=?",

            arrayOf(username, hashedPassword)
        )

        val exists = cursor.count > 0

        cursor.close()

        return exists
    }

    fun saveNote(
        username: String,
        note: String
    ) {

        val db = writableDatabase

        val values = ContentValues()

        values.put("username", username)

        values.put(
            "note",
            EncryptionHelper.encrypt(note)
        )

        db.insert("notes", null, values)
    }

    fun getAllNotes(username: String): MutableList<String> {

        val notesList = mutableListOf<String>()

        val db = readableDatabase

        val cursor = db.rawQuery(
            "SELECT note FROM notes WHERE username=?",
            arrayOf(username)
        )

        if (cursor.moveToFirst()) {

            do {

                val encryptedNote =
                    cursor.getString(0)

                val decryptedNote =
                    EncryptionHelper.decrypt(
                        encryptedNote
                    )

                notesList.add(decryptedNote)

            } while (cursor.moveToNext())
        }

        cursor.close()

        return notesList
    }

    fun deleteNote(note: String) {

        val db = writableDatabase

        val encryptedNote =
            EncryptionHelper.encrypt(note)

        db.delete(
            "notes",
            "note=?",
            arrayOf(encryptedNote)
        )
    }

    fun updateNote(
        oldNote: String,
        newNote: String
    ) {

        val db = writableDatabase

        val values = ContentValues()

        values.put(
            "note",
            EncryptionHelper.encrypt(newNote)
        )

        db.update(
            "notes",
            values,
            "note=?",
            arrayOf(
                EncryptionHelper.encrypt(oldNote)
            )
        )
    }
}
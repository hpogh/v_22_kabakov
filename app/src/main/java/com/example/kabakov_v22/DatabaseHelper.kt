package com.example.kabakov_v22

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "kabakov_db"
        private const val DATABASE_VERSION = 1
        private const val TABLE_USERS = "users"
        private const val COL_ID = "id"
        private const val COL_LOGIN = "login"
        private const val COL_PASSWORD = "password"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createTable = """
            CREATE TABLE $TABLE_USERS (
                $COL_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_LOGIN TEXT,
                $COL_PASSWORD TEXT
            )
        """.trimIndent()
        db.execSQL(createTable)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_USERS")
        onCreate(db)
    }

    /**
     * Очищает таблицу и сохраняет нового пользователя.
     * Используется при успешной авторизации.
     */
    fun saveUser(login: String, password: String) {
        val db = writableDatabase
        db.delete(TABLE_USERS, null, null)
        val values = ContentValues().apply {
            put(COL_LOGIN, login)
            put(COL_PASSWORD, password)
        }
        db.insert(TABLE_USERS, null, values)
        // db.close() — намеренно не закрываем для Database Inspector
    }

    /**
     * Возвращает логин сохранённого пользователя.
     * По умолчанию "Username" если таблица пуста.
     */
    fun getLogin(): String {
        val db = readableDatabase
        val cursor = db.query(TABLE_USERS, arrayOf(COL_LOGIN), null, null, null, null, null)
        var login = "Username"
        if (cursor.moveToFirst()) {
            login = cursor.getString(cursor.getColumnIndexOrThrow(COL_LOGIN))
        }
        cursor.close()
        return login
    }
}

package com.example.civilprotection

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, "civil_protection.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {

        db.execSQL("""
            CREATE TABLE user (
                user_id INTEGER PRIMARY KEY AUTOINCREMENT,
                username TEXT,
                city TEXT,
                email TEXT UNIQUE,
                phone INTEGER,
                password TEXT,
                role TEXT DEFAULT 'USER'
            )
        """)

        db.execSQL("""
            CREATE TABLE report (
                report_id INTEGER PRIMARY KEY AUTOINCREMENT,
                user_id INTEGER,
                title TEXT,
                description TEXT,
                status TEXT,
                created_at TEXT
            )
        """)

        db.execSQL("""
            CREATE TABLE feedback (
                feedback_id INTEGER PRIMARY KEY AUTOINCREMENT,
                user_id INTEGER,
                message TEXT,
                created_at TEXT
            )
        """)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {}
}
package com.example.appospitalandroid.data;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.appospitalandroid.model.User;

public class UserRepository {
    private final DatabaseHelper databaseHelper;

    public UserRepository(DatabaseHelper databaseHelper) {
        this.databaseHelper = databaseHelper;
    }

    public User findByEmail(String email) {
        SQLiteDatabase db = databaseHelper.getReadableDatabase();
        Cursor cursor = db.query(
                "users",
                new String[]{"email", "type"},
                "email = ?",
                new String[]{email},
                null,
                null,
                null
        );
        try {
            if (!cursor.moveToFirst()) {
                return null;
            }
            return new User(
                    cursor.getString(0),
                    cursor.getInt(1)
            );
        } finally {
            cursor.close();
        }
    }

    public User authenticate(String email, String password) {
        SQLiteDatabase db = databaseHelper.getReadableDatabase();
        Cursor cursor = db.query(
                "users",
                new String[]{"email", "type"},
                "email = ? AND password = ?",
                new String[]{email, password},
                null,
                null,
                null
        );
        try {
            if (!cursor.moveToFirst()) {
                return null;
            }
            return new User(
                    cursor.getString(0),
                    cursor.getInt(1)
            );
        } finally {
            cursor.close();
        }
    }
}

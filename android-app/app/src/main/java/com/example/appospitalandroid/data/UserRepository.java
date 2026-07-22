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
        Cursor cursor = db.rawQuery("SELECT email, password, type FROM users WHERE email = ?", new String[]{email});
        try {
            if (!cursor.moveToFirst()) {
                return null;
            }
            return new User(
                    cursor.getString(0),
                    cursor.getString(1),
                    cursor.getInt(2)
            );
        } finally {
            cursor.close();
        }
    }

    public boolean checkLogin(String email, String password) {
        User user = findByEmail(email);
        return user != null && user.getPassword().equals(password);
    }
}

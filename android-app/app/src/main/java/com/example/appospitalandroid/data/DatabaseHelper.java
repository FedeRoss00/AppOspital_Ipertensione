package com.example.appospitalandroid.data;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "database.db";
    private static final int DATABASE_VERSION = 1;
    private final Context context;

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
        this.context = context;
        ensureDatabaseCopied();
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Preloaded DB from assets.
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // No-op for this starter port.
    }

    private void ensureDatabaseCopied() {
        File dbFile = context.getDatabasePath(DATABASE_NAME);
        if (dbFile.exists() && isDatabaseValid(dbFile)) {
            return;
        }

        File parent = dbFile.getParentFile();
        if (parent != null && !parent.exists() && !parent.mkdirs()) {
            throw new RuntimeException(
                    "Cannot create database directory: " + parent.getAbsolutePath()
                            + ". Check app storage permissions and free disk space."
            );
        }

        try (InputStream inputStream = context.getAssets().open(DATABASE_NAME);
             OutputStream outputStream = new FileOutputStream(dbFile)) {

            byte[] buffer = new byte[4096];
            int length;
            while ((length = inputStream.read(buffer)) > 0) {
                outputStream.write(buffer, 0, length);
            }
            outputStream.flush();
        } catch (IOException e) {
            throw new RuntimeException("Cannot copy preloaded database", e);
        }
    }

    private boolean isDatabaseValid(File dbFile) {
        try (SQLiteDatabase db = SQLiteDatabase.openDatabase(dbFile.getPath(), null, SQLiteDatabase.OPEN_READONLY)) {
            return db.isDatabaseIntegrityOk();
        } catch (Exception e) {
            return false;
        }
    }
}

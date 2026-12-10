package com.example.smarthub;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

/**
 * DATA SOURCE (internal SQLite database) for the Courses tab.
 * Supports Create / Read / Update / Delete and is filled with sample data the first time.
 */
public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "smarthub.db";
    private static final int DB_VERSION = 1;

    private static final String TABLE = "courses";
    private static final String COL_ID = "_id";
    private static final String COL_NAME = "name";
    private static final String COL_TEACHER = "teacher";
    private static final String COL_CREDITS = "credits";
    private static final String COL_DONE = "done";

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE + " ("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_NAME + " TEXT NOT NULL, "
                + COL_TEACHER + " TEXT, "
                + COL_CREDITS + " INTEGER NOT NULL, "
                + COL_DONE + " INTEGER NOT NULL DEFAULT 0)");

        // sample data so the list is not empty on first launch
        insertSeed(db, "Mobile App Development", "Muhammad Azhar", 3);
        insertSeed(db, "Advanced Database Systems", "", 3);
        insertSeed(db, "Operating Systems", "", 3);
        insertSeed(db, "Theory of Automata", "", 3);
        insertSeed(db, "Programming for AI", "", 3);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE);
        onCreate(db);
    }

    private void insertSeed(SQLiteDatabase db, String name, String teacher, int credits) {
        ContentValues values = new ContentValues();
        values.put(COL_NAME, name);
        values.put(COL_TEACHER, teacher);
        values.put(COL_CREDITS, credits);
        values.put(COL_DONE, 0);
        db.insert(TABLE, null, values);
    }

    /** READ: every course, oldest first. */
    public List<Course> getAllCourses() {
        List<Course> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        try (Cursor c = db.query(TABLE, null, null, null, null, null, COL_ID + " ASC")) {
            while (c.moveToNext()) {
                list.add(new Course(
                        c.getLong(c.getColumnIndexOrThrow(COL_ID)),
                        c.getString(c.getColumnIndexOrThrow(COL_NAME)),
                        c.getString(c.getColumnIndexOrThrow(COL_TEACHER)),
                        c.getInt(c.getColumnIndexOrThrow(COL_CREDITS)),
                        c.getInt(c.getColumnIndexOrThrow(COL_DONE)) == 1));
            }
        }
        return list;
    }

    /** CREATE. */
    public long insertCourse(String name, String teacher, int credits) {
        ContentValues values = new ContentValues();
        values.put(COL_NAME, name);
        values.put(COL_TEACHER, teacher);
        values.put(COL_CREDITS, credits);
        values.put(COL_DONE, 0);
        return getWritableDatabase().insert(TABLE, null, values);
    }

    /** UPDATE the editable fields of one course. */
    public int updateCourse(long id, String name, String teacher, int credits) {
        ContentValues values = new ContentValues();
        values.put(COL_NAME, name);
        values.put(COL_TEACHER, teacher);
        values.put(COL_CREDITS, credits);
        return getWritableDatabase().update(TABLE, values, COL_ID + "=?",
                new String[]{String.valueOf(id)});
    }

    /** UPDATE only the completed flag. */
    public int setDone(long id, boolean done) {
        ContentValues values = new ContentValues();
        values.put(COL_DONE, done ? 1 : 0);
        return getWritableDatabase().update(TABLE, values, COL_ID + "=?",
                new String[]{String.valueOf(id)});
    }

    /** DELETE. */
    public int deleteCourse(long id) {
        return getWritableDatabase().delete(TABLE, COL_ID + "=?",
                new String[]{String.valueOf(id)});
    }
}

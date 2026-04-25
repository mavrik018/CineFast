package com.example.cinefast.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import com.example.cinefast.models.Snack;

import java.util.ArrayList;

public class SnackDBManager {

    public static final String DATABASE_NAME = "CineFastSnacksDB";
    public static final int DATABASE_VERSION = 1;
    public static final String TABLE_NAME = "snacks";
    public static final String COLUMN_ID = "snack_id";
    public static final String COLUMN_EMOJI = "emoji";
    public static final String COLUMN_BG_COLOR = "bg_color";
    public static final String COLUMN_NAME = "name";
    public static final String COLUMN_DESCRIPTION = "description";
    public static final String COLUMN_PRICE = "price";

    Context context;
    DBHelper helper;

    public SnackDBManager(Context context) {
        this.context = context;
    }

    public long addSnack(Snack snack) {
        SQLiteDatabase writeDb = helper.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COLUMN_EMOJI, snack.getEmoji());
        cv.put(COLUMN_BG_COLOR, snack.getBgColor());
        cv.put(COLUMN_NAME, snack.getName());
        cv.put(COLUMN_DESCRIPTION, snack.getDescription());
        cv.put(COLUMN_PRICE, snack.getPrice());
        long count = writeDb.insert(TABLE_NAME, null, cv);
        writeDb.close();
        return count;
    }

    public ArrayList<Snack> getAllSnacks() {
        SQLiteDatabase readDb = helper.getReadableDatabase();
        Cursor cursor = readDb.query(TABLE_NAME, null, null, null, null, null, null);
        ArrayList<Snack> snacks = new ArrayList<>();
        if (cursor != null && cursor.moveToFirst()) {
            int index_id = cursor.getColumnIndex(COLUMN_ID);
            int index_emoji = cursor.getColumnIndex(COLUMN_EMOJI);
            int index_bgColor = cursor.getColumnIndex(COLUMN_BG_COLOR);
            int index_name = cursor.getColumnIndex(COLUMN_NAME);
            int index_desc = cursor.getColumnIndex(COLUMN_DESCRIPTION);
            int index_price = cursor.getColumnIndex(COLUMN_PRICE);

            do {
                Snack snack = new Snack();
                snack.setSnack_id(cursor.getInt(index_id));
                snack.setEmoji(cursor.getString(index_emoji));
                snack.setBgColor(cursor.getInt(index_bgColor));
                snack.setName(cursor.getString(index_name));
                snack.setDescription(cursor.getString(index_desc));
                snack.setPrice(cursor.getDouble(index_price));
                snacks.add(snack);
            } while (cursor.moveToNext());
            cursor.close();
        }
        readDb.close();
        return snacks;
    }

    public void open() {
        helper = new DBHelper(context);
    }

    public void close() {
        if (helper != null) {
            helper.close();
        }
    }

    private class DBHelper extends SQLiteOpenHelper {
        public DBHelper(@Nullable Context context) {
            super(context, DATABASE_NAME, null, DATABASE_VERSION);
        }

        @Override
        public void onCreate(SQLiteDatabase sqLiteDatabase) {
            String query = "CREATE TABLE " + TABLE_NAME + "("
                    + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + COLUMN_EMOJI + " TEXT, "
                    + COLUMN_BG_COLOR + " INTEGER, "
                    + COLUMN_NAME + " TEXT, "
                    + COLUMN_DESCRIPTION + " TEXT, "
                    + COLUMN_PRICE + " REAL)";
            sqLiteDatabase.execSQL(query);
        }

        @Override
        public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
            sqLiteDatabase.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
            onCreate(sqLiteDatabase);
        }
    }
}

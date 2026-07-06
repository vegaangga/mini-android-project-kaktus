package com.example.vega.kaktus;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

public class DataHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "kaktus.db";
    public DataHelper(Context context) {
        super(context, DB_NAME, null, 1);
        // TODO Auto-generated constructor stub
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String sql = "CREATE TABLE IF NOT EXISTS kaktus(no INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "kat text null, namat text null, des text null)";
        Log.d("Data", "onCreate: " + sql);
        db.execSQL(sql);

        ContentValues values = new ContentValues();
        values.put("no", "1"); //0
        values.put("kat", "liar"); //0
        values.put("namat", "liar"); //0
        values.put("des", "kaktus liar ini hmm"); //0
        db.insert("kaktus","no", values);

        values.put("no", "2"); //0
        values.put("kat", "hias"); //0
        values.put("namat", "hias"); //0
        values.put("des", "kaktus hias lalalalala"); //0
        db.insert("kaktus","no", values);

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS kaktus");
                onCreate(db);
    }
}

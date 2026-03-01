package com.emilson.telefono;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "Contactos.db";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_NAME = "contactos";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db)
    {
        db.execSQL("CREATE TABLE " + TABLE_NAME + " " +
                "(_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "pais TEXT, nombre TEXT, telefono TEXT, nota TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int old, int newV) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    public boolean insertar(String p, String nom, String tel, String nota) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("pais", p);
        cv.put("nombre", nom);
        cv.put("telefono", tel);
        cv.put("nota", nota);
        return db.insert(TABLE_NAME, null, cv) != -1;
    }
    public boolean actualizar(int id, String p, String nom, String tel, String nota) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("pais", p);
        cv.put("nombre", nom);
        cv.put("telefono", tel);
        cv.put("nota", nota);
        return db.update(TABLE_NAME, cv, "_id=?", new String[]{String.valueOf(id)}) > 0;
    }
    public Cursor obtenerTodos() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_NAME, null);
    }
    public void eliminar(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_NAME, "_id=?", new String[]{String.valueOf(id)});
    }
}
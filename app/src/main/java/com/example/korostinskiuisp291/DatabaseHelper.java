package com.example.plumbercallapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "PlumberDB";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_ORDERS = "orders";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_NAME = "name";
    private static final String COLUMN_ADDRESS = "address";
    private static final String COLUMN_PROBLEM = "problem";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_TABLE = "CREATE TABLE " + TABLE_ORDERS + "("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_NAME + " TEXT,"
                + COLUMN_ADDRESS + " TEXT,"
                + COLUMN_PROBLEM + " TEXT" + ")";
        db.execSQL(CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ORDERS);
        onCreate(db);
    }

    public long addOrder(com.example.plumbercallapp.Order order) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAME, order.getName());
        values.put(COLUMN_ADDRESS, order.getAddress());
        values.put(COLUMN_PROBLEM, order.getProblem());
        long id = db.insert(TABLE_ORDERS, null, values);
        db.close();
        return id;
    }

    public List<com.example.plumbercallapp.Order> getAllOrders() {
        List<com.example.plumbercallapp.Order> orderList = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_ORDERS;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                com.example.plumbercallapp.Order order = new com.example.plumbercallapp.Order();
                order.setId(cursor.getInt(0));
                order.setName(cursor.getString(1));
                order.setAddress(cursor.getString(2));
                order.setProblem(cursor.getString(3));
                orderList.add(order);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return orderList;
    }

    public com.example.plumbercallapp.Order getOrderById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_ORDERS,
                new String[]{COLUMN_ID, COLUMN_NAME, COLUMN_ADDRESS, COLUMN_PROBLEM},
                COLUMN_ID + "=?",
                new String[]{String.valueOf(id)},
                null, null, null, null);

        com.example.plumbercallapp.Order order = null;
        if (cursor != null && cursor.moveToFirst()) {
            order = new com.example.plumbercallapp.Order();
            order.setId(cursor.getInt(0));
            order.setName(cursor.getString(1));
            order.setAddress(cursor.getString(2));
            order.setProblem(cursor.getString(3));
            cursor.close();
        }
        db.close();
        return order;
    }
}
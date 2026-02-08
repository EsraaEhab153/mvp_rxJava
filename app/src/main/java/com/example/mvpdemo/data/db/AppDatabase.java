package com.example.mvpdemo.data.db;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.mvpdemo.data.product.DataSource.local.ProductDao;
import com.example.mvpdemo.data.product.model.Product;

@Database(entities = {Product.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {
    private static AppDatabase INSTANCE;

    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            AppDatabase db = Room.databaseBuilder(context, AppDatabase.class,
                    "product_database").build();
            INSTANCE = db;

        }
        return INSTANCE;
    }

    public abstract ProductDao productDao();
}



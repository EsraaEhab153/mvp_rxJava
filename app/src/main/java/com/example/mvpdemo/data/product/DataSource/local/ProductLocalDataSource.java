package com.example.mvpdemo.data.product.DataSource.local;

import android.content.Context;

import androidx.lifecycle.LiveData;

import com.example.mvpdemo.data.db.AppDatabase;
import com.example.mvpdemo.data.product.model.Product;

import java.util.List;

public class ProductLocalDataSource {
    private ProductDao productDao;

    public ProductLocalDataSource(Context context){
        this.productDao = AppDatabase.getInstance(context).productDao();
    }

    public void insertProduct(Product product){
        new Thread(new Runnable() {
            @Override
            public void run() {
                productDao.insertProduct(product);
            }
        }).start();

    }
    public void deleteProduct(Product product){
        new Thread(new Runnable() {
            @Override
            public void run() {
                productDao.deleteProduct(product);
            }
        }).start();
    }
    public LiveData<List<Product>> getAllProducts(){
        return productDao.getAllProducts();
    }
}

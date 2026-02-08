package com.example.mvpdemo.presentation.FavoriteProducts.presenter;

import androidx.lifecycle.LiveData;

import com.example.mvpdemo.data.product.model.Product;

import java.util.List;

public interface FavPresenter {
    LiveData<List<Product>> getAllProducts();
    void deleteFavProduct(Product product);
}

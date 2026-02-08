package com.example.mvpdemo.presentation.FavoriteProducts.presenter;

import android.content.Context;

import androidx.lifecycle.LiveData;

import com.example.mvpdemo.data.product.DataSource.local.ProductLocalDataSource;
import com.example.mvpdemo.data.product.ProductRepository;
import com.example.mvpdemo.presentation.FavoriteProducts.view.FavView;
import com.example.mvpdemo.data.product.model.Product;

import java.util.List;

public class FavPresenterImp implements FavPresenter{
    ProductRepository productRepository;
    FavView favView;
    public FavPresenterImp(Context context) {
        this.favView = favView;
        productRepository = new ProductRepository(context);
    }


    @Override
    public LiveData<List<Product>> getAllProducts() {
        return productRepository.getAllFavProducts();
    }

    @Override
    public void deleteFavProduct(Product product) {

        productRepository.deleteProductFromFav(product);
        //favView.onDeletedFromFav();
    }
}

package com.example.mvpdemo.presentation.allProducts.presenter;

import com.example.mvpdemo.data.product.model.Product;

public interface InfAllProductsPresenter {
    void getAllProducts();
    void addProductToFav(Product product);

}

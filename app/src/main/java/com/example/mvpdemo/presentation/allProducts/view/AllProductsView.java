package com.example.mvpdemo.presentation.allProducts.view;

import com.example.mvpdemo.data.product.model.Product;

import java.util.List;

public interface AllProductsView {
    void showProgressBar();
    void hideProgressBar();
    void showErrorText();
    void setProductList(List<Product> products);
    void addProductToFav(Product product);
}

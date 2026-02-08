package com.example.mvpdemo.data.product.DataSource.remote;

import com.example.mvpdemo.data.product.model.Product;

import java.util.List;

public interface ProductNetworkResponse {
    void onSuccess(List<Product> products);
    void onError(String errorMessage);
    void onNetworkFailure(String errorMessage);
}

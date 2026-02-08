package com.example.mvpdemo.presentation.allProducts.presenter;

import android.content.Context;

import com.example.mvpdemo.data.product.DataSource.local.ProductLocalDataSource;
import com.example.mvpdemo.data.product.DataSource.remote.ProductNetworkResponse;
import com.example.mvpdemo.data.product.DataSource.remote.ProductRemoteDataSource;
import com.example.mvpdemo.data.product.ProductRepository;
import com.example.mvpdemo.presentation.allProducts.view.AllProductsView;
import com.example.mvpdemo.data.product.model.Product;

import java.util.List;

import io.reactivex.rxjava3.annotations.NonNull;
import io.reactivex.rxjava3.core.Observer;
import io.reactivex.rxjava3.disposables.Disposable;

public class AllProductsPresenter implements InfAllProductsPresenter {
 AllProductsView allProductsView;
 ProductRepository productRepository;
public AllProductsPresenter (Context context,AllProductsView allProductsView){
    productRepository = new ProductRepository(context);
    this.allProductsView = allProductsView;
}

    public void getAllProducts() {
        allProductsView.showProgressBar();

         productRepository.getAllProducts()
                .subscribe(new Observer<List<Product>>() {
                    @Override
                    public void onSubscribe(@NonNull Disposable d) {
                        }

                    @Override
                    public void onNext(List<Product> products) {
                        allProductsView.setProductList(products);
                        allProductsView.hideProgressBar();
                    }

                    @Override
                    public void onError(Throwable e) {
                        allProductsView.hideProgressBar();
                        allProductsView.showErrorText();
                    }

                    @Override
                    public void onComplete() {
                    }
                });
    }

public void addProductToFav(Product product){
    productRepository.addProductToFav(product);
    allProductsView.addProductToFav(product);
}
}

package com.example.mvpdemo.data.product.DataSource.remote;

import com.example.mvpdemo.data.product.model.Product;
import com.example.mvpdemo.data.product.model.ProductResponse;
import com.example.mvpdemo.data.network.Network;

import java.io.IOException;
import java.util.List;
import java.util.function.Consumer;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.annotations.NonNull;
import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.core.Observer;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.schedulers.Schedulers;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;



public class ProductRemoteDataSource {
    private ProductService productService;

    public ProductRemoteDataSource() {
        this.productService = Network.getInstance().getProductService();
    }

//    public void getAllProducts(ProductNetworkResponse productNetworkResponse) {
//        productService.getAllProducts().enqueue(new Callback<ProductResponse>() {
//
//            @Override
//            public void onResponse(Call<ProductResponse> call, Response<ProductResponse> response) {
//                if(response.code()==200){
//                    productNetworkResponse.onSuccess(response.body().getProducts());
//                }
//                else{
//                   productNetworkResponse.onNetworkFailure("network error please try again");
//                }
//            }
//
//            @Override
//            public void onFailure(Call<ProductResponse> call, Throwable throwable) {
//                if( throwable instanceof IOException){
//                    productNetworkResponse.onError("network failure, please try again");
//
//                }else{
//                    productNetworkResponse.onError("Conversion issue,Big problem");
//                }
//            }
//        });
//    }


//    public Observable<List<Product>> getAllProducts(ProductNetworkResponse productNetworkResponse) {
//        return productService.getAllProducts()
//                .subscribeOn(Schedulers.io())
//                .observeOn(AndroidSchedulers.mainThread())
//                .subscribe(new Observer<ProductResponse>() {
//
//                    @Override
//                    public void onSubscribe(@NonNull Disposable d) {
//
//                    }
//
//                    @Override
//                    public void onNext(ProductResponse response) {
//                        productNetworkResponse.onSuccess(response.getProducts());
//                    }
//
//                    @Override
//                    public void onError(Throwable e) {
//                        if (e instanceof IOException) {
//                            productNetworkResponse.onNetworkFailure("Network error, please try again");
//                        } else {
//                            productNetworkResponse.onError("Conversion issue, Big problem");
//                        }
//                    }
//
//                    @Override
//                    public void onComplete() {
//                    }
//                });
//    }

     public Observable<List<Product>> getAllProducts() {
        return productService.getAllProducts()
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .map(response -> response.getProducts());
    }
}

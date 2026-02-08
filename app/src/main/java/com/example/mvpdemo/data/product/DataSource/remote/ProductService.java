package com.example.mvpdemo.data.product.DataSource.remote;



import com.example.mvpdemo.data.product.model.ProductResponse;

import io.reactivex.rxjava3.core.Observable;
import retrofit2.Call;
import retrofit2.http.GET;

public interface ProductService {
    @GET("products")
    Observable<ProductResponse> getAllProducts();

}

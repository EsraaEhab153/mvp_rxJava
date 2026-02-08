package com.example.mvpdemo.data.product;

import android.content.Context;

import androidx.lifecycle.LiveData;

import com.example.mvpdemo.data.product.DataSource.local.ProductLocalDataSource;
import com.example.mvpdemo.data.product.DataSource.remote.ProductNetworkResponse;
import com.example.mvpdemo.data.product.DataSource.remote.ProductRemoteDataSource;
import com.example.mvpdemo.data.product.model.Product;

import java.util.List;

import io.reactivex.rxjava3.core.Observable;

public class ProductRepository {
    ProductRemoteDataSource productRemoteDataSource;
    ProductLocalDataSource productLocalDataSource;
  public ProductRepository(Context context){
      productRemoteDataSource = new ProductRemoteDataSource();
      productLocalDataSource = new ProductLocalDataSource(context);

  }
  public Observable<List<Product>> getAllProducts(){
      return productRemoteDataSource.getAllProducts();
  }
  public void addProductToFav(Product product){
      productLocalDataSource.insertProduct(product);
  }
  public void deleteProductFromFav(Product product){
      productLocalDataSource.deleteProduct(product);
  }
  public LiveData<List<Product>> getAllFavProducts(){
      return productLocalDataSource.getAllProducts();
  }
}

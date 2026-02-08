package com.example.mvpdemo.presentation.allProducts.view;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.os.Bundle;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mvpdemo.data.product.DataSource.local.ProductLocalDataSource;
import com.example.mvpdemo.data.product.DataSource.remote.ProductRemoteDataSource;
import com.example.mvpdemo.R;
import com.example.mvpdemo.presentation.allProducts.presenter.AllProductsPresenter;
import com.example.mvpdemo.presentation.allProducts.presenter.InfAllProductsPresenter;
import com.example.mvpdemo.data.product.model.Product;
import com.example.mvpdemo.data.network.Network;

import java.util.List;

public class AllProductsActivity extends AppCompatActivity implements ProductOnClickListener, AllProductsView {
    RecyclerView recyclerView;
    ProductAdapter productAdapter;
    Network network;
    ProductRemoteDataSource productRemoteDataSource;
    ProductLocalDataSource productLocalDataSource;
    ProgressBar progressBar;
    InfAllProductsPresenter presenter;
    TextView errorText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_all_products);
        recyclerView = findViewById(R.id.rv_products);
        progressBar = findViewById(R.id.progress_circular);

        errorText = findViewById(R.id.tv_error);
        progressBar.setVisibility(VISIBLE);
        errorText.setVisibility(GONE);

        productAdapter = new ProductAdapter(this);
        recyclerView.setAdapter(productAdapter);

        presenter = new AllProductsPresenter(getApplicationContext(), this);
        presenter.getAllProducts();
    }


    @Override
    public void showProgressBar() {
        progressBar.setVisibility(VISIBLE);
    }

    @Override
    public void hideProgressBar() {
        progressBar.setVisibility(GONE);
    }

    @Override
    public void showErrorText() {
        errorText.setVisibility(VISIBLE);
    }

    @Override
    public void setProductList(List<Product> products) {
        progressBar.setVisibility(GONE);
        productAdapter.setProductList(products);
    }

    public void addProductToFav(Product product) {
        presenter.addProductToFav(product);
        Toast.makeText(this, "added to favorites", Toast.LENGTH_SHORT).show();
    }
}
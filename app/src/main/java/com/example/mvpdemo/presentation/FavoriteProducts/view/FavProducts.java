package com.example.mvpdemo.presentation.FavoriteProducts.view;

import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mvpdemo.presentation.FavoriteProducts.presenter.FavPresenter;
import com.example.mvpdemo.presentation.FavoriteProducts.presenter.FavPresenterImp;
import com.example.mvpdemo.R;
import com.example.mvpdemo.data.product.model.Product;

import java.util.List;

public class FavProducts extends AppCompatActivity implements OnFavoriteClickListener,FavView{
    RecyclerView recyclerView ;
    FavoriteAdapter favoriteAdapter;
    FavPresenter presenter;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fav_products);
        recyclerView = findViewById(R.id.rvFavMovies);
        favoriteAdapter = new FavoriteAdapter(this);
        recyclerView.setAdapter(favoriteAdapter);
        presenter = new FavPresenterImp(getApplicationContext());
        presenter.getAllProducts().observe(this, new Observer<List<Product>>() {
            @Override
            public void onChanged(List<Product> products) {
              favoriteAdapter.setList(products);
            }
        });
    }

    @Override
    public void onClick(Product product) {
        presenter.deleteFavProduct(product);
    }

    @Override
    public void onDeletedFromFav() {

        Toast.makeText(this, "deleted from favorites successfully", Toast.LENGTH_SHORT).show();
    }
}

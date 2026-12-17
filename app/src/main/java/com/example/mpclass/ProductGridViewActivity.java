package com.example.mpclass;

import android.os.Bundle;
import android.widget.GridView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import java.util.ArrayList;

public class ProductGridViewActivity extends AppCompatActivity {
    private Toolbar toolbar;
    private GridView productGridView;
    private ArrayList<Product> productList = new ArrayList<>();
    private ProductListAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_grid_view);

        setData();
        findViews();
        initToolbar();
    }

    private void findViews() {
        toolbar = findViewById(R.id.toolbar);
        productGridView  = findViewById(R.id.productGridView);

        adapter = new ProductListAdapter(productList, ProductGridViewActivity.this);
        productGridView.setAdapter(adapter);
    }


    private void initToolbar() {
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayShowTitleEnabled(true);
        getSupportActionBar().setTitle("MP");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
    }

    private void setData() {
        Product p1 = new Product();
        Product p2 = new Product();
        Product p3 = new Product();
        Product p4 = new Product();
        Product p5 = new Product();

        p1.setProductTitle("Mobile 1");
        p1.setProductDescription("This is mobile 1");
        p1.setProductPrice("$199");
        p1.setProductUnit("Pcs");
        p1.setProductImage(R.drawable.mobile1);


        p2.setProductTitle("Mobile 2");
        p2.setProductDescription("This is mobile 2");
        p2.setProductPrice("$199");
        p2.setProductUnit("Pcs");
        p2.setProductImage(R.drawable.mobile2);

        p3.setProductTitle("Mobile 3");
        p3.setProductDescription("This is mobile 3");
        p3.setProductPrice("$199");
        p3.setProductUnit("Pcs");
        p3.setProductImage(R.drawable.mobil3);

        p4.setProductTitle("Mobile 4");
        p4.setProductDescription("This is mobile 4");
        p4.setProductPrice("$199");
        p4.setProductUnit("Pcs");
        p4.setProductImage(R.drawable.mobile4);

        p5.setProductTitle("Mobile 5");
        p5.setProductDescription("This is mobile 5");
        p5.setProductPrice("$199");
        p5.setProductUnit("Pcs");
        p5.setProductImage(R.drawable.images);

        productList.add(p1);
        productList.add(p2);
        productList.add(p3);
        productList.add(p4);
        productList.add(p5);
    }
}
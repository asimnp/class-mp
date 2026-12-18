package com.example.mpclass;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class ProductRecyclerAdapter extends RecyclerView.Adapter<ProductRecyclerVH> {
    private List<Product> productList = new ArrayList<>();
    private Context mContext;


    public ProductRecyclerAdapter(List<Product> dataList, Context context) {
        productList.clear();
        productList.addAll(dataList);
        mContext = context;
    }

    @NonNull
    @Override
    public ProductRecyclerVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_product_grid_item, parent, false);
        return new ProductRecyclerVH(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductRecyclerVH holder, int position) {
        holder.txtProductTitle.setText(productList.get(position).getProductTitle());
        holder.txtProductDescription.setText(productList.get(position).getProductDescription());
        holder.txtProductUnit.setText(productList.get(position).getProductUnit());
        holder.txtProductPrice.setText(productList.get(position).getProductPrice());
        holder.imgProduct.setImageDrawable(mContext.getResources().getDrawable(productList.get(position).getProductImage()));
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }
}

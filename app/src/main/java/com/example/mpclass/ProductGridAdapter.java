package com.example.mpclass;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

public class ProductGridAdapter extends BaseAdapter {
    private List<Product> productList = new ArrayList<>();
    private Context mContext;

    public ProductGridAdapter(List<Product> dataList, Context context) {
        productList.clear();
        productList.addAll(dataList);
        mContext = context;
    }

    @Override
    public int getCount() {
        return productList.size();
    }

    @Override
    public Object getItem(int position) {
        return productList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup viewGroup) {
        LayoutInflater layoutInflater = LayoutInflater.from(mContext);
        View view = layoutInflater.inflate(R.layout.adapter_product_grid_item, null);
        ProductListVH holder = new ProductListVH(view);
        holder.txtProductTitle.setText(productList.get(position).getProductTitle());
        holder.txtProductDescription.setText(productList.get(position).getProductDescription());
        holder.txtProductUnit.setText(productList.get(position).getProductUnit());
        holder.txtProductPrice.setText(productList.get(position).getProductPrice());
        holder.imgProduct.setImageDrawable(mContext.getResources().getDrawable(productList.get(position).getProductImage()));
        return view;
    }

    public static class ProductListVH {
        TextView txtProductTitle, txtProductDescription, txtProductUnit, txtProductPrice;
        ImageView imgProduct;

        public ProductListVH(View view) {
            txtProductTitle = view.findViewById(R.id.txtProductTitle);
            txtProductDescription = view.findViewById(R.id.txtProductDescription);
            txtProductPrice = view.findViewById(R.id.txtProductPrice);
            txtProductUnit = view.findViewById(R.id.txtProductUnit);
            imgProduct = view.findViewById(R.id.imgProduct);
        }
    }
}

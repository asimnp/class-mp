package com.example.mpclass;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class ProductRecyclerVH extends RecyclerView.ViewHolder {

    TextView txtProductTitle, txtProductDescription, txtProductUnit, txtProductPrice;
    ImageView imgProduct;

    public ProductRecyclerVH(@NonNull View itemView) {
        super(itemView);

        txtProductTitle = itemView.findViewById(R.id.txtProductTitle);
        txtProductDescription = itemView.findViewById(R.id.txtProductDescription);
        txtProductPrice = itemView.findViewById(R.id.txtProductPrice);
        txtProductUnit = itemView.findViewById(R.id.txtProductUnit);
        imgProduct = itemView.findViewById(R.id.imgProduct);
    }
}

package com.example.ventadeherramientas.adapter;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.ventadeherramientas.R;
import com.example.ventadeherramientas.model.CartItem;
import com.example.ventadeherramientas.model.Producto;

import java.util.List;
import java.util.Locale;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.CartViewHolder> {

    public interface OnCartItemChangeListener {
        void onQuantityChanged(CartItem item, int newQuantity);
        void onItemRemoved(CartItem item);
    }

    private final Context context;
    private final List<CartItem> listaCart;
    private final OnCartItemChangeListener listener;

    public CartAdapter(Context context, List<CartItem> listaCart, OnCartItemChangeListener listener) {
        this.context = context;
        this.listaCart = listaCart;
        this.listener = listener;
    }

    @NonNull
    @Override
    public CartViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_cart, parent, false);
        return new CartViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull CartViewHolder holder, int position) {
        CartItem item = listaCart.get(position);
        Producto p = item.getProducto();

        holder.tvName.setText(p.getNombre());
        holder.tvUnitPrice.setText(String.format(Locale.getDefault(), "Precio: S/ %.2f", p.getPrecioVenta()));
        holder.tvSubtotal.setText(String.format(Locale.getDefault(), "Subtotal: S/ %.2f", item.getSubtotal()));
        holder.tvQuantity.setText(String.valueOf(item.getCantidad()));

        if (p.getImagenUri() != null && !p.getImagenUri().trim().isEmpty()) {
            Glide.with(context).load(Uri.parse(p.getImagenUri())).placeholder(p.getDefaultIconResId()).into(holder.imgProduct);
        } else {
            holder.imgProduct.setImageResource(p.getDefaultIconResId());
        }

        holder.btnMinus.setOnClickListener(v -> {
            if (item.getCantidad() > 1) {
                if (listener != null) listener.onQuantityChanged(item, item.getCantidad() - 1);
            } else {
                if (listener != null) listener.onItemRemoved(item);
            }
        });

        holder.btnPlus.setOnClickListener(v -> {
            if (item.getCantidad() < p.getStockActual()) {
                if (listener != null) listener.onQuantityChanged(item, item.getCantidad() + 1);
            }
        });

        holder.btnRemove.setOnClickListener(v -> {
            if (listener != null) listener.onItemRemoved(item);
        });
    }

    @Override
    public int getItemCount() {
        return listaCart.size();
    }

    static class CartViewHolder extends RecyclerView.ViewHolder {
        ImageView imgProduct;
        TextView tvName, tvUnitPrice, tvSubtotal, tvQuantity;
        ImageButton btnMinus, btnPlus, btnRemove;

        public CartViewHolder(@NonNull View itemView) {
            super(itemView);
            imgProduct = itemView.findViewById(R.id.imgCartProduct);
            tvName = itemView.findViewById(R.id.tvCartProductName);
            tvUnitPrice = itemView.findViewById(R.id.tvCartUnitPrice);
            tvSubtotal = itemView.findViewById(R.id.tvCartSubtotal);
            tvQuantity = itemView.findViewById(R.id.tvCartQuantity);
            btnMinus = itemView.findViewById(R.id.btnCartMinus);
            btnPlus = itemView.findViewById(R.id.btnCartPlus);
            btnRemove = itemView.findViewById(R.id.btnCartRemove);
        }
    }
}
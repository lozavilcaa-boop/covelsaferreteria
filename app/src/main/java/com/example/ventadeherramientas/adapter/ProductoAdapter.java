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
import com.example.ventadeherramientas.model.Producto;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ProductoAdapter extends RecyclerView.Adapter<ProductoAdapter.ProductoViewHolder> {

    public interface OnProductoClickListener {
        void onProductoClick(Producto producto);
        void onProductoOptionsClick(Producto producto, View view);
    }

    private final Context context;
    private List<Producto> listaProductos;
    private final OnProductoClickListener listener;

    public ProductoAdapter(Context context, List<Producto> listaProductos, OnProductoClickListener listener) {
        this.context = context;
        this.listaProductos = listaProductos != null ? listaProductos : new ArrayList<>();
        this.listener = listener;
    }

    public void setListaProductos(List<Producto> lista) {
        this.listaProductos = lista != null ? lista : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ProductoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_producto, parent, false);
        return new ProductoViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductoViewHolder holder, int position) {
        Producto p = listaProductos.get(position);

        holder.tvNombre.setText(p.getNombre());
        holder.tvCodigo.setText(p.getCodigo());
        holder.tvCategoria.setText(p.getCategoria());
        holder.tvPrecioVenta.setText(String.format(Locale.getDefault(), "S/ %.2f", p.getPrecioVenta()));
        holder.tvPrecioCompra.setText(String.format(Locale.getDefault(), "(C: S/ %.2f)", p.getPrecioCompra()));
        holder.tvStock.setText(String.format(Locale.getDefault(), "Stock: %d u", p.getStockActual()));

        if (p.isStockBajo()) {
            holder.tvBadgeStock.setVisibility(View.VISIBLE);
            holder.tvStock.setBackgroundResource(R.drawable.bg_badge_low);
            holder.tvStock.setTextColor(context.getResources().getColor(R.color.stock_low));
        } else {
            holder.tvBadgeStock.setVisibility(View.GONE);
            holder.tvStock.setBackgroundResource(R.drawable.bg_badge_ok);
            holder.tvStock.setTextColor(context.getResources().getColor(R.color.stock_ok));
        }

        // Cargar Imagen con Glide o fallback drawable
        if (p.getImagenUri() != null && !p.getImagenUri().trim().isEmpty()) {
            Glide.with(context)
                    .load(Uri.parse(p.getImagenUri()))
                    .placeholder(p.getDefaultIconResId())
                    .error(p.getDefaultIconResId())
                    .into(holder.imgProducto);
        } else {
            holder.imgProducto.setImageResource(p.getDefaultIconResId());
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onProductoClick(p);
        });

        holder.btnOptions.setOnClickListener(v -> {
            if (listener != null) listener.onProductoOptionsClick(p, v);
        });
    }

    @Override
    public int getItemCount() {
        return listaProductos.size();
    }

    static class ProductoViewHolder extends RecyclerView.ViewHolder {
        ImageView imgProducto;
        TextView tvBadgeStock, tvCategoria, tvCodigo, tvNombre, tvPrecioVenta, tvPrecioCompra, tvStock;
        ImageButton btnOptions;

        public ProductoViewHolder(@NonNull View itemView) {
            super(itemView);
            imgProducto = itemView.findViewById(R.id.imgProducto);
            tvBadgeStock = itemView.findViewById(R.id.tvBadgeStock);
            tvCategoria = itemView.findViewById(R.id.tvCategoria);
            tvCodigo = itemView.findViewById(R.id.tvCodigo);
            tvNombre = itemView.findViewById(R.id.tvNombre);
            tvPrecioVenta = itemView.findViewById(R.id.tvPrecioVenta);
            tvPrecioCompra = itemView.findViewById(R.id.tvPrecioCompra);
            tvStock = itemView.findViewById(R.id.tvStock);
            btnOptions = itemView.findViewById(R.id.btnOptions);
        }
    }
}
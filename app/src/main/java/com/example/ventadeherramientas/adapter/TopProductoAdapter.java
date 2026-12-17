package com.example.ventadeherramientas.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ventadeherramientas.R;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class TopProductoAdapter extends RecyclerView.Adapter<TopProductoAdapter.TopViewHolder> {

    public static class TopItem {
        public String nombre;
        public int cantidad;

        public TopItem(String nombre, int cantidad) {
            this.nombre = nombre;
            this.cantidad = cantidad;
        }
    }

    private final Context context;
    private final List<TopItem> listaItems;
    private int maxCantidad = 1;

    public TopProductoAdapter(Context context, Map<String, Integer> mapTop) {
        this.context = context;
        this.listaItems = new ArrayList<>();

        if (mapTop != null) {
            for (Map.Entry<String, Integer> entry : mapTop.entrySet()) {
                listaItems.add(new TopItem(entry.getKey(), entry.getValue()));
                if (entry.getValue() > maxCantidad) {
                    maxCantidad = entry.getValue();
                }
            }
        }
    }

    @NonNull
    @Override
    public TopViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_top_producto, parent, false);
        return new TopViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull TopViewHolder holder, int position) {
        TopItem item = listaItems.get(position);

        holder.tvRank.setText(String.format(Locale.getDefault(), "#%d", position + 1));
        holder.tvNombre.setText(item.nombre);
        holder.tvCantidad.setText(String.format(Locale.getDefault(), "%d u", item.cantidad));

        holder.pbVentas.setMax(maxCantidad);
        holder.pbVentas.setProgress(item.cantidad);
    }

    @Override
    public int getItemCount() {
        return listaItems.size();
    }

    static class TopViewHolder extends RecyclerView.ViewHolder {
        TextView tvRank, tvNombre, tvCantidad;
        ProgressBar pbVentas;

        public TopViewHolder(@NonNull View itemView) {
            super(itemView);
            tvRank = itemView.findViewById(R.id.tvRank);
            tvNombre = itemView.findViewById(R.id.tvTopNombre);
            tvCantidad = itemView.findViewById(R.id.tvTopCantidad);
            pbVentas = itemView.findViewById(R.id.pbTopVentas);
        }
    }
}
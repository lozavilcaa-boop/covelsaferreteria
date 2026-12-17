package com.example.ventadeherramientas.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ventadeherramientas.R;
import com.example.ventadeherramientas.model.MovimientoInventario;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MovimientoAdapter extends RecyclerView.Adapter<MovimientoAdapter.MovimientoViewHolder> {

    private final Context context;
    private List<MovimientoInventario> listaMovimientos;

    public MovimientoAdapter(Context context, List<MovimientoInventario> listaMovimientos) {
        this.context = context;
        this.listaMovimientos = listaMovimientos != null ? listaMovimientos : new ArrayList<>();
    }

    public void setListaMovimientos(List<MovimientoInventario> lista) {
        this.listaMovimientos = lista != null ? lista : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public MovimientoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_movimiento, parent, false);
        return new MovimientoViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull MovimientoViewHolder holder, int position) {
        MovimientoInventario m = listaMovimientos.get(position);

        holder.tvProducto.setText(m.getProductoNombre());
        holder.tvMotivo.setText(m.getMotivoProveedor() != null ? m.getMotivoProveedor() : "Movimiento de stock");
        holder.tvFecha.setText(m.getFecha());
        holder.tvStockResult.setText(String.format(Locale.getDefault(), "Stock Final: %d u", m.getStockResultante()));

        if ("ENTRADA".equalsIgnoreCase(m.getTipo())) {
            holder.tvTipoBadge.setText("ENTRADA");
            holder.tvTipoBadge.setBackgroundResource(R.drawable.bg_badge_ok);
            holder.tvTipoBadge.setTextColor(ContextCompat.getColor(context, R.color.stock_ok));

            holder.tvCantidad.setText(String.format(Locale.getDefault(), "+%d u", m.getCantidad()));
            holder.tvCantidad.setTextColor(ContextCompat.getColor(context, R.color.stock_ok));
        } else {
            holder.tvTipoBadge.setText("SALIDA");
            holder.tvTipoBadge.setBackgroundResource(R.drawable.bg_badge_low);
            holder.tvTipoBadge.setTextColor(ContextCompat.getColor(context, R.color.stock_low));

            holder.tvCantidad.setText(String.format(Locale.getDefault(), "-%d u", m.getCantidad()));
            holder.tvCantidad.setTextColor(ContextCompat.getColor(context, R.color.stock_low));
        }
    }

    @Override
    public int getItemCount() {
        return listaMovimientos.size();
    }

    static class MovimientoViewHolder extends RecyclerView.ViewHolder {
        TextView tvTipoBadge, tvProducto, tvMotivo, tvFecha, tvCantidad, tvStockResult;

        public MovimientoViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTipoBadge = itemView.findViewById(R.id.tvMovTipoBadge);
            tvProducto = itemView.findViewById(R.id.tvMovProducto);
            tvMotivo = itemView.findViewById(R.id.tvMovMotivo);
            tvFecha = itemView.findViewById(R.id.tvMovFecha);
            tvCantidad = itemView.findViewById(R.id.tvMovCantidad);
            tvStockResult = itemView.findViewById(R.id.tvMovStockResult);
        }
    }
}
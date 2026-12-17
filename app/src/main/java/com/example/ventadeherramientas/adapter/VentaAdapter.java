package com.example.ventadeherramientas.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ventadeherramientas.R;
import com.example.ventadeherramientas.model.Venta;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class VentaAdapter extends RecyclerView.Adapter<VentaAdapter.VentaViewHolder> {

    public interface OnVentaClickListener {
        void onVentaClick(Venta venta);
    }

    private final Context context;
    private List<Venta> listaVentas;
    private final OnVentaClickListener listener;

    public VentaAdapter(Context context, List<Venta> listaVentas, OnVentaClickListener listener) {
        this.context = context;
        this.listaVentas = listaVentas != null ? listaVentas : new ArrayList<>();
        this.listener = listener;
    }

    public void setListaVentas(List<Venta> lista) {
        this.listaVentas = lista != null ? lista : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public VentaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_venta, parent, false);
        return new VentaViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VentaViewHolder holder, int position) {
        Venta v = listaVentas.get(position);

        holder.tvCodigo.setText(v.getCodigoVenta());
        holder.tvFecha.setText(v.getFecha());
        holder.tvMetodoPago.setText(v.getMetodoPago() != null ? v.getMetodoPago() : "Efectivo");
        holder.tvCliente.setText("Cliente: " + (v.getClienteNombre() != null ? v.getClienteNombre() : "Cliente General"));
        holder.tvSubtotalIgv.setText(String.format(Locale.getDefault(), "Sub: S/ %.2f | IGV: S/ %.2f", v.getSubtotal(), v.getIgv()));
        holder.tvTotal.setText(String.format(Locale.getDefault(), "S/ %.2f", v.getTotal()));

        holder.itemView.setOnClickListener(view -> {
            if (listener != null) listener.onVentaClick(v);
        });
    }

    @Override
    public int getItemCount() {
        return listaVentas.size();
    }

    static class VentaViewHolder extends RecyclerView.ViewHolder {
        TextView tvCodigo, tvFecha, tvMetodoPago, tvCliente, tvSubtotalIgv, tvTotal;

        public VentaViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCodigo = itemView.findViewById(R.id.tvVentaCodigo);
            tvFecha = itemView.findViewById(R.id.tvVentaFecha);
            tvMetodoPago = itemView.findViewById(R.id.tvVentaMetodoPago);
            tvCliente = itemView.findViewById(R.id.tvVentaCliente);
            tvSubtotalIgv = itemView.findViewById(R.id.tvVentaSubtotalIgv);
            tvTotal = itemView.findViewById(R.id.tvVentaTotal);
        }
    }
}
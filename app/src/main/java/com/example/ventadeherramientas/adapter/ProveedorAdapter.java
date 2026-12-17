package com.example.ventadeherramientas.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ventadeherramientas.R;
import com.example.ventadeherramientas.model.Proveedor;

import java.util.ArrayList;
import java.util.List;

public class ProveedorAdapter extends RecyclerView.Adapter<ProveedorAdapter.ProveedorViewHolder> {

    public interface OnProveedorActionListener {
        void onEditProveedor(Proveedor proveedor);
        void onDeleteProveedor(Proveedor proveedor);
    }

    private final Context context;
    private List<Proveedor> listaProveedores;
    private final OnProveedorActionListener listener;

    public ProveedorAdapter(Context context, List<Proveedor> listaProveedores, OnProveedorActionListener listener) {
        this.context = context;
        this.listaProveedores = listaProveedores != null ? listaProveedores : new ArrayList<>();
        this.listener = listener;
    }

    public void setListaProveedores(List<Proveedor> lista) {
        this.listaProveedores = lista != null ? lista : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ProveedorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_proveedor, parent, false);
        return new ProveedorViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ProveedorViewHolder holder, int position) {
        Proveedor pv = listaProveedores.get(position);

        holder.tvEmpresa.setText(pv.getNombreEmpresa());
        holder.tvRuc.setText("RUC: " + pv.getRuc());
        holder.tvProductos.setText("Suministra: " + pv.getProductosSuministrados());
        holder.tvTelefono.setText("Tel: " + pv.getTelefono());
        holder.tvDireccion.setText(pv.getDireccion());

        holder.btnEdit.setOnClickListener(v -> {
            if (listener != null) listener.onEditProveedor(pv);
        });

        holder.btnDelete.setOnClickListener(v -> {
            if (listener != null) listener.onDeleteProveedor(pv);
        });
    }

    @Override
    public int getItemCount() {
        return listaProveedores.size();
    }

    static class ProveedorViewHolder extends RecyclerView.ViewHolder {
        TextView tvEmpresa, tvRuc, tvProductos, tvTelefono, tvDireccion;
        ImageButton btnEdit, btnDelete;

        public ProveedorViewHolder(@NonNull View itemView) {
            super(itemView);
            tvEmpresa = itemView.findViewById(R.id.tvProvEmpresa);
            tvRuc = itemView.findViewById(R.id.tvProvRuc);
            tvProductos = itemView.findViewById(R.id.tvProvProductos);
            tvTelefono = itemView.findViewById(R.id.tvProvTelefono);
            tvDireccion = itemView.findViewById(R.id.tvProvDireccion);
            btnEdit = itemView.findViewById(R.id.btnEditProv);
            btnDelete = itemView.findViewById(R.id.btnDeleteProv);
        }
    }
}
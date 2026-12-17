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
import com.example.ventadeherramientas.model.Cliente;

import java.util.ArrayList;
import java.util.List;

public class ClienteAdapter extends RecyclerView.Adapter<ClienteAdapter.ClienteViewHolder> {

    public interface OnClienteActionListener {
        void onEditCliente(Cliente cliente);
        void onDeleteCliente(Cliente cliente);
        void onSelectCliente(Cliente cliente);
    }

    private final Context context;
    private List<Cliente> listaClientes;
    private final OnClienteActionListener listener;

    public ClienteAdapter(Context context, List<Cliente> listaClientes, OnClienteActionListener listener) {
        this.context = context;
        this.listaClientes = listaClientes != null ? listaClientes : new ArrayList<>();
        this.listener = listener;
    }

    public void setListaClientes(List<Cliente> lista) {
        this.listaClientes = lista != null ? lista : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ClienteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_cliente, parent, false);
        return new ClienteViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ClienteViewHolder holder, int position) {
        Cliente cli = listaClientes.get(position);

        holder.tvNombre.setText(cli.getNombre());
        holder.tvDniRuc.setText("RUC/DNI: " + cli.getDniRuc());
        holder.tvTelefono.setText("Tel: " + cli.getTelefono());
        holder.tvDireccion.setText(cli.getDireccion());

        holder.btnEdit.setOnClickListener(v -> {
            if (listener != null) listener.onEditCliente(cli);
        });

        holder.btnDelete.setOnClickListener(v -> {
            if (listener != null) listener.onDeleteCliente(cli);
        });

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onSelectCliente(cli);
        });
    }

    @Override
    public int getItemCount() {
        return listaClientes.size();
    }

    static class ClienteViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombre, tvDniRuc, tvTelefono, tvDireccion;
        ImageButton btnEdit, btnDelete;

        public ClienteViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvClienteNombre);
            tvDniRuc = itemView.findViewById(R.id.tvClienteDniRuc);
            tvTelefono = itemView.findViewById(R.id.tvClienteTelefono);
            tvDireccion = itemView.findViewById(R.id.tvClienteDireccion);
            btnEdit = itemView.findViewById(R.id.btnEditCliente);
            btnDelete = itemView.findViewById(R.id.btnDeleteCliente);
        }
    }
}
package com.example.ventadeherramientas.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

import com.example.ventadeherramientas.R;
import com.example.ventadeherramientas.database.DatabaseHelper;
import com.example.ventadeherramientas.model.Cliente;

public class ClienteFormDialog extends DialogFragment {

    public interface OnClienteSavedListener {
        void onClienteSaved(Cliente cliente);
    }

    private DatabaseHelper db;
    private Cliente clienteEditar;
    private OnClienteSavedListener listener;

    private TextView tvTitle;
    private EditText etDniRuc, etNombre, etTelefono, etEmail, etDireccion;

    public static ClienteFormDialog newInstance(@Nullable Cliente cliente, OnClienteSavedListener listener) {
        ClienteFormDialog dialog = new ClienteFormDialog();
        dialog.clienteEditar = cliente;
        dialog.listener = listener;
        return dialog;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(DialogFragment.STYLE_NORMAL, com.google.android.material.R.style.Theme_Material3_DayNight_Dialog_Alert);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.dialog_cliente_form, container, false);
        db = new DatabaseHelper(requireContext());

        tvTitle = view.findViewById(R.id.tvCliTitle);
        etDniRuc = view.findViewById(R.id.etCliDniRuc);
        etNombre = view.findViewById(R.id.etCliNombre);
        etTelefono = view.findViewById(R.id.etCliTelefono);
        etEmail = view.findViewById(R.id.etCliEmail);
        etDireccion = view.findViewById(R.id.etCliDireccion);

        if (clienteEditar != null) {
            tvTitle.setText("✏️ Editar Cliente");
            etDniRuc.setText(clienteEditar.getDniRuc());
            etNombre.setText(clienteEditar.getNombre());
            etTelefono.setText(clienteEditar.getTelefono());
            etEmail.setText(clienteEditar.getEmail());
            etDireccion.setText(clienteEditar.getDireccion());
        } else {
            tvTitle.setText("👤 Registrar Cliente");
        }

        view.findViewById(R.id.btnCliCancel).setOnClickListener(v -> dismiss());
        view.findViewById(R.id.btnCliSave).setOnClickListener(v -> guardarCliente());

        return view;
    }

    private void guardarCliente() {
        String dniRuc = etDniRuc.getText().toString().trim();
        String nombre = etNombre.getText().toString().trim();
        String telefono = etTelefono.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String direccion = etDireccion.getText().toString().trim();

        if (dniRuc.isEmpty() || nombre.isEmpty()) {
            Toast.makeText(requireContext(), "Ingresa al menos DNI/RUC y Nombre", Toast.LENGTH_SHORT).show();
            return;
        }

        if (clienteEditar == null) {
            Cliente cli = new Cliente(0, dniRuc, nombre, telefono, email, direccion);
            long id = db.insertCliente(cli);
            if (id > 0) {
                cli.setId((int) id);
                Toast.makeText(requireContext(), "Cliente guardado con éxito", Toast.LENGTH_SHORT).show();
                if (listener != null) listener.onClienteSaved(cli);
                dismiss();
            } else {
                Toast.makeText(requireContext(), "Error al guardar cliente", Toast.LENGTH_SHORT).show();
            }
        } else {
            clienteEditar.setDniRuc(dniRuc);
            clienteEditar.setNombre(nombre);
            clienteEditar.setTelefono(telefono);
            clienteEditar.setEmail(email);
            clienteEditar.setDireccion(direccion);

            if (db.updateCliente(clienteEditar)) {
                Toast.makeText(requireContext(), "Cliente actualizado con éxito", Toast.LENGTH_SHORT).show();
                if (listener != null) listener.onClienteSaved(clienteEditar);
                dismiss();
            } else {
                Toast.makeText(requireContext(), "Error al actualizar cliente", Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && dialog.getWindow() != null) {
            dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        }
    }
}
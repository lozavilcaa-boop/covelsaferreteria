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
import com.example.ventadeherramientas.model.Proveedor;

public class ProveedorFormDialog extends DialogFragment {

    public interface OnProveedorSavedListener {
        void onProveedorSaved(Proveedor proveedor);
    }

    private DatabaseHelper db;
    private Proveedor proveedorEditar;
    private OnProveedorSavedListener listener;

    private TextView tvTitle;
    private EditText etRuc, etEmpresa, etTelefono, etDireccion, etProductos;

    public static ProveedorFormDialog newInstance(@Nullable Proveedor proveedor, OnProveedorSavedListener listener) {
        ProveedorFormDialog dialog = new ProveedorFormDialog();
        dialog.proveedorEditar = proveedor;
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
        View view = inflater.inflate(R.layout.dialog_proveedor_form, container, false);
        db = new DatabaseHelper(requireContext());

        tvTitle = view.findViewById(R.id.tvProvTitle);
        etRuc = view.findViewById(R.id.etProvRuc);
        etEmpresa = view.findViewById(R.id.etProvEmpresa);
        etTelefono = view.findViewById(R.id.etProvTelefono);
        etDireccion = view.findViewById(R.id.etProvDireccion);
        etProductos = view.findViewById(R.id.etProvProductos);

        if (proveedorEditar != null) {
            tvTitle.setText("✏️ Editar Proveedor");
            etRuc.setText(proveedorEditar.getRuc());
            etEmpresa.setText(proveedorEditar.getNombreEmpresa());
            etTelefono.setText(proveedorEditar.getTelefono());
            etDireccion.setText(proveedorEditar.getDireccion());
            etProductos.setText(proveedorEditar.getProductosSuministrados());
        } else {
            tvTitle.setText("🚚 Registrar Proveedor");
        }

        view.findViewById(R.id.btnProvCancel).setOnClickListener(v -> dismiss());
        view.findViewById(R.id.btnProvSave).setOnClickListener(v -> guardarProveedor());

        return view;
    }

    private void guardarProveedor() {
        String ruc = etRuc.getText().toString().trim();
        String empresa = etEmpresa.getText().toString().trim();
        String telefono = etTelefono.getText().toString().trim();
        String direccion = etDireccion.getText().toString().trim();
        String productos = etProductos.getText().toString().trim();

        if (ruc.isEmpty() || empresa.isEmpty()) {
            Toast.makeText(requireContext(), "Ingresa al menos RUC y Nombre de Empresa", Toast.LENGTH_SHORT).show();
            return;
        }

        if (proveedorEditar == null) {
            Proveedor pv = new Proveedor(0, ruc, empresa, telefono, direccion, productos);
            long id = db.insertProveedor(pv);
            if (id > 0) {
                pv.setId((int) id);
                Toast.makeText(requireContext(), "Proveedor guardado con éxito", Toast.LENGTH_SHORT).show();
                if (listener != null) listener.onProveedorSaved(pv);
                dismiss();
            } else {
                Toast.makeText(requireContext(), "Error al guardar proveedor", Toast.LENGTH_SHORT).show();
            }
        } else {
            proveedorEditar.setRuc(ruc);
            proveedorEditar.setNombreEmpresa(empresa);
            proveedorEditar.setTelefono(telefono);
            proveedorEditar.setDireccion(direccion);
            proveedorEditar.setProductosSuministrados(productos);

            if (db.updateProveedor(proveedorEditar)) {
                Toast.makeText(requireContext(), "Proveedor actualizado con éxito", Toast.LENGTH_SHORT).show();
                if (listener != null) listener.onProveedorSaved(proveedorEditar);
                dismiss();
            } else {
                Toast.makeText(requireContext(), "Error al actualizar proveedor", Toast.LENGTH_SHORT).show();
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
package com.example.ventadeherramientas.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

import com.example.ventadeherramientas.R;
import com.example.ventadeherramientas.database.DatabaseHelper;
import com.example.ventadeherramientas.model.MovimientoInventario;
import com.example.ventadeherramientas.model.Producto;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class MovimientoFormDialog extends DialogFragment {

    public interface OnMovimientoSavedListener {
        void onMovimientoSaved(boolean success);
    }

    private DatabaseHelper db;
    private int preselectProductoId = -1;
    private OnMovimientoSavedListener listener;

    private RadioGroup rgTipo;
    private RadioButton rbEntrada;
    private Spinner spinnerProductos;
    private EditText etCantidad, etMotivo;
    private List<Producto> listaProductos = new ArrayList<>();

    public static MovimientoFormDialog newInstance(int preselectProdId, OnMovimientoSavedListener listener) {
        MovimientoFormDialog dialog = new MovimientoFormDialog();
        dialog.preselectProductoId = preselectProdId;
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
        View view = inflater.inflate(R.layout.dialog_movimiento_form, container, false);
        db = new DatabaseHelper(requireContext());

        rgTipo = view.findViewById(R.id.rgMovTipo);
        rbEntrada = view.findViewById(R.id.rbEntrada);
        spinnerProductos = view.findViewById(R.id.spinnerMovProductos);
        etCantidad = view.findViewById(R.id.etMovCantidad);
        etMotivo = view.findViewById(R.id.etMovMotivo);

        listaProductos = db.getAllProductos();
        List<String> prodNames = new ArrayList<>();
        int selectedIndex = 0;
        for (int i = 0; i < listaProductos.size(); i++) {
            Producto p = listaProductos.get(i);
            prodNames.add(p.getNombre() + " (Stock Actual: " + p.getStockActual() + ")");
            if (p.getId() == preselectProductoId) {
                selectedIndex = i;
            }
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_dropdown_item, prodNames);
        spinnerProductos.setAdapter(adapter);
        if (!listaProductos.isEmpty()) {
            spinnerProductos.setSelection(selectedIndex);
        }

        view.findViewById(R.id.btnMovCancel).setOnClickListener(v -> dismiss());
        view.findViewById(R.id.btnMovSave).setOnClickListener(v -> guardarMovimiento());

        return view;
    }

    private void guardarMovimiento() {
        if (listaProductos.isEmpty()) {
            Toast.makeText(requireContext(), "No hay productos registrados", Toast.LENGTH_SHORT).show();
            return;
        }

        String tipo = rbEntrada.isChecked() ? "ENTRADA" : "SALIDA";
        int pos = spinnerProductos.getSelectedItemPosition();
        Producto p = listaProductos.get(pos);

        String cantStr = etCantidad.getText().toString().trim();
        String motivo = etMotivo.getText().toString().trim();

        if (cantStr.isEmpty()) {
            Toast.makeText(requireContext(), "Ingresa una cantidad válida", Toast.LENGTH_SHORT).show();
            return;
        }

        int cantidad = Integer.parseInt(cantStr);
        if (cantidad <= 0) {
            Toast.makeText(requireContext(), "La cantidad debe ser mayor a 0", Toast.LENGTH_SHORT).show();
            return;
        }

        // VALIDACIÓN EXPRESA: No permitir salidas superiores al stock disponible
        if ("SALIDA".equals(tipo) && cantidad > p.getStockActual()) {
            Toast.makeText(requireContext(), "❌ No se permite una salida de " + cantidad + " u superior al stock disponible (" + p.getStockActual() + " u)", Toast.LENGTH_LONG).show();
            return;
        }

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());
        String fecha = sdf.format(new Date());

        MovimientoInventario mov = new MovimientoInventario(0, tipo, p.getId(), p.getNombre(), cantidad, fecha, motivo.isEmpty() ? (tipo + " de stock") : motivo, 0);

        if (db.registrarMovimiento(mov)) {
            Toast.makeText(requireContext(), "¡Movimiento de stock registrado exitosamente!", Toast.LENGTH_SHORT).show();
            if (listener != null) listener.onMovimientoSaved(true);
            dismiss();
        } else {
            Toast.makeText(requireContext(), "Error al registrar movimiento", Toast.LENGTH_SHORT).show();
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
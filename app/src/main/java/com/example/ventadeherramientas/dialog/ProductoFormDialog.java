package com.example.ventadeherramientas.dialog;

import android.app.Dialog;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

import com.bumptech.glide.Glide;
import com.example.ventadeherramientas.R;
import com.example.ventadeherramientas.database.DatabaseHelper;
import com.example.ventadeherramientas.model.Producto;

import java.util.Locale;

public class ProductoFormDialog extends DialogFragment {

    public interface OnProductoSavedListener {
        void onProductoSaved(Producto producto);
    }

    private DatabaseHelper db;
    private Producto productoEditar;
    private OnProductoSavedListener listener;

    private TextView tvTitle;
    private ImageView imgPreview;
    private EditText etCodigo, etBarras, etNombre, etDescripcion, etPrecioCompra, etPrecioVenta, etStockActual, etStockMinimo;
    private Spinner spinnerCategoria;

    private String selectedImageUri = "";

    private final ActivityResultLauncher<String> imagePickerLauncher = registerForActivityResult(
            new ActivityResultContracts.GetContent(),
            uri -> {
                if (uri != null) {
                    selectedImageUri = uri.toString();
                    Glide.with(requireContext()).load(uri).into(imgPreview);
                }
            }
    );

    public static ProductoFormDialog newInstance(@Nullable Producto producto, OnProductoSavedListener listener) {
        ProductoFormDialog dialog = new ProductoFormDialog();
        dialog.productoEditar = producto;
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
        View view = inflater.inflate(R.layout.dialog_producto_form, container, false);
        db = new DatabaseHelper(requireContext());

        tvTitle = view.findViewById(R.id.tvDialogProdTitle);
        imgPreview = view.findViewById(R.id.imgDialogProdPreview);
        etCodigo = view.findViewById(R.id.etDialogProdCodigo);
        etBarras = view.findViewById(R.id.etDialogProdBarras);
        etNombre = view.findViewById(R.id.etDialogProdNombre);
        etDescripcion = view.findViewById(R.id.etDialogProdDescripcion);
        etPrecioCompra = view.findViewById(R.id.etDialogProdPrecioCompra);
        etPrecioVenta = view.findViewById(R.id.etDialogProdPrecioVenta);
        etStockActual = view.findViewById(R.id.etDialogProdStockActual);
        etStockMinimo = view.findViewById(R.id.etDialogProdStockMinimo);
        spinnerCategoria = view.findViewById(R.id.spinnerDialogProdCategoria);

        String[] cats = {"Herramientas", "Pinturas", "Gasitería/PVC", "Electricidad", "Construcción", "Tornillería"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_dropdown_item, cats);
        spinnerCategoria.setAdapter(adapter);

        view.findViewById(R.id.fabSelectProdImage).setOnClickListener(v -> imagePickerLauncher.launch("image/*"));

        if (productoEditar != null) {
            tvTitle.setText("✏️ Editar Producto");
            etCodigo.setText(productoEditar.getCodigo());
            etBarras.setText(productoEditar.getCodigoBarras());
            etNombre.setText(productoEditar.getNombre());
            etDescripcion.setText(productoEditar.getDescripcion());
            etPrecioCompra.setText(String.format(Locale.US, "%.2f", productoEditar.getPrecioCompra()));
            etPrecioVenta.setText(String.format(Locale.US, "%.2f", productoEditar.getPrecioVenta()));
            etStockActual.setText(String.valueOf(productoEditar.getStockActual()));
            etStockMinimo.setText(String.valueOf(productoEditar.getStockMinimo()));
            selectedImageUri = productoEditar.getImagenUri() != null ? productoEditar.getImagenUri() : "";

            for (int i = 0; i < cats.length; i++) {
                if (cats[i].equalsIgnoreCase(productoEditar.getCategoria())) {
                    spinnerCategoria.setSelection(i);
                    break;
                }
            }

            if (selectedImageUri != null && !selectedImageUri.isEmpty()) {
                Glide.with(requireContext()).load(Uri.parse(selectedImageUri)).into(imgPreview);
            } else {
                imgPreview.setImageResource(productoEditar.getDefaultIconResId());
            }
        } else {
            tvTitle.setText("🛠️ Registrar Nuevo Producto");
            etCodigo.setText(db.generarSiguienteCodigoProducto());
            etStockMinimo.setText("5");
        }

        view.findViewById(R.id.btnDialogProdCancel).setOnClickListener(v -> dismiss());
        view.findViewById(R.id.btnDialogProdSave).setOnClickListener(v -> guardarProducto());

        return view;
    }

    private void guardarProducto() {
        String codigo = etCodigo.getText().toString().trim();
        String barras = etBarras.getText().toString().trim();
        String nombre = etNombre.getText().toString().trim();
        String categoria = spinnerCategoria.getSelectedItem().toString();
        String descripcion = etDescripcion.getText().toString().trim();
        String pCompraStr = etPrecioCompra.getText().toString().trim();
        String pVentaStr = etPrecioVenta.getText().toString().trim();
        String stockStr = etStockActual.getText().toString().trim();
        String stockMinStr = etStockMinimo.getText().toString().trim();

        if (nombre.isEmpty() || pVentaStr.isEmpty() || stockStr.isEmpty()) {
            Toast.makeText(requireContext(), "Por favor completa el nombre, precio de venta y stock", Toast.LENGTH_SHORT).show();
            return;
        }

        double pCompra = pCompraStr.isEmpty() ? 0.0 : Double.parseDouble(pCompraStr);
        double pVenta = Double.parseDouble(pVentaStr);
        int stock = Integer.parseInt(stockStr);
        int stockMin = stockMinStr.isEmpty() ? 5 : Integer.parseInt(stockMinStr);

        if (productoEditar == null) {
            Producto p = new Producto(0, codigo, barras, nombre, categoria, descripcion, pCompra, pVenta, stock, stockMin, selectedImageUri);
            long id = db.insertProducto(p);
            if (id > 0) {
                p.setId((int) id);
                Toast.makeText(requireContext(), "Producto guardado con éxito", Toast.LENGTH_SHORT).show();
                if (listener != null) listener.onProductoSaved(p);
                dismiss();
            } else {
                Toast.makeText(requireContext(), "Error al guardar el producto", Toast.LENGTH_SHORT).show();
            }
        } else {
            productoEditar.setCodigo(codigo);
            productoEditar.setCodigoBarras(barras);
            productoEditar.setNombre(nombre);
            productoEditar.setCategoria(categoria);
            productoEditar.setDescripcion(descripcion);
            productoEditar.setPrecioCompra(pCompra);
            productoEditar.setPrecioVenta(pVenta);
            productoEditar.setStockActual(stock);
            productoEditar.setStockMinimo(stockMin);
            productoEditar.setImagenUri(selectedImageUri);

            if (db.updateProducto(productoEditar)) {
                Toast.makeText(requireContext(), "Producto actualizado con éxito", Toast.LENGTH_SHORT).show();
                if (listener != null) listener.onProductoSaved(productoEditar);
                dismiss();
            } else {
                Toast.makeText(requireContext(), "Error al actualizar producto", Toast.LENGTH_SHORT).show();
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
package com.example.ventadeherramientas.fragment;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.PopupMenu;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ventadeherramientas.R;
import com.example.ventadeherramientas.adapter.ProductoAdapter;
import com.example.ventadeherramientas.database.DatabaseHelper;
import com.example.ventadeherramientas.dialog.MovimientoFormDialog;
import com.example.ventadeherramientas.dialog.ProductoFormDialog;
import com.example.ventadeherramientas.model.Producto;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class InventarioFragment extends Fragment {

    private DatabaseHelper db;
    private EditText etSearch;
    private ChipGroup chipGroupCategorias;
    private RecyclerView rvProductos;
    private ProductoAdapter adapter;
    private FloatingActionButton fabAdd;

    private String selectedCategoria = "Todas";
    private String currentQuery = "";

    private final String[] categorias = {
            "Todas", "Herramientas", "Pinturas", "Gasitería/PVC", "Electricidad", "Construcción", "Tornillería"
    };

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_inventario, container, false);
        db = new DatabaseHelper(requireContext());

        etSearch = view.findViewById(R.id.etSearchInventario);
        chipGroupCategorias = view.findViewById(R.id.chipGroupCategorias);
        rvProductos = view.findViewById(R.id.rvProductos);
        fabAdd = view.findViewById(R.id.fabAddProducto);

        rvProductos.setLayoutManager(new LinearLayoutManager(requireContext()));
        adapter = new ProductoAdapter(requireContext(), null, new ProductoAdapter.OnProductoClickListener() {
            @Override
            public void onProductoClick(Producto producto) {
                showProductoOptions(producto, null);
            }

            @Override
            public void onProductoOptionsClick(Producto producto, View v) {
                showProductoOptions(producto, v);
            }
        });
        rvProductos.setAdapter(adapter);

        // Configurar Chips de Categoría
        setupCategoryChips();

        // Búsqueda en tiempo real
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                currentQuery = s != null ? s.toString() : "";
                loadProductos();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        // FAB Añadir Producto
        fabAdd.setOnClickListener(v -> {
            ProductoFormDialog dialog = ProductoFormDialog.newInstance(null, prod -> loadProductos());
            dialog.show(getParentFragmentManager(), "AddProducto");
        });

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        loadProductos();
    }

    private void setupCategoryChips() {
        chipGroupCategorias.removeAllViews();
        for (String cat : categorias) {
            Chip chip = new Chip(requireContext());
            chip.setText(cat);
            chip.setCheckable(true);
            chip.setClickable(true);
            if (cat.equalsIgnoreCase("Todas")) {
                chip.setChecked(true);
            }

            chip.setOnCheckedChangeListener((buttonView, isChecked) -> {
                if (isChecked) {
                    selectedCategoria = cat;
                    loadProductos();
                }
            });

            chipGroupCategorias.addView(chip);
        }
    }

    public void loadProductos() {
        if (db == null) return;
        List<Producto> lista = db.searchProductos(currentQuery, selectedCategoria);
        adapter.setListaProductos(lista);
    }

    private void showProductoOptions(Producto p, View anchorView) {
        PopupMenu popup = new PopupMenu(requireContext(), anchorView != null ? anchorView : rvProductos);
        popup.getMenu().add("✏️ Editar Producto");
        popup.getMenu().add("📥 Registrar Entrada / Salida");
        popup.getMenu().add("❌ Eliminar Producto");

        popup.setOnMenuItemClickListener(item -> {
            String title = item.getTitle().toString();
            if (title.contains("Editar")) {
                ProductoFormDialog dialog = ProductoFormDialog.newInstance(p, prod -> loadProductos());
                dialog.show(getParentFragmentManager(), "EditProducto");
            } else if (title.contains("Entrada")) {
                MovimientoFormDialog dialog = MovimientoFormDialog.newInstance(p.getId(), success -> loadProductos());
                dialog.show(getParentFragmentManager(), "Movimiento");
            } else if (title.contains("Eliminar")) {
                if (db.deleteProducto(p.getId())) {
                    Toast.makeText(requireContext(), "Producto eliminado", Toast.LENGTH_SHORT).show();
                    loadProductos();
                }
            }
            return true;
        });
        popup.show();
    }
}
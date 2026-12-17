package com.example.ventadeherramientas;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ventadeherramientas.adapter.ProveedorAdapter;
import com.example.ventadeherramientas.database.DatabaseHelper;
import com.example.ventadeherramientas.dialog.ProveedorFormDialog;
import com.example.ventadeherramientas.model.Proveedor;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class ProveedoresActivity extends AppCompatActivity {

    private DatabaseHelper db;
    private EditText etSearch;
    private RecyclerView rvProveedores;
    private ProveedorAdapter adapter;
    private FloatingActionButton fabAdd;

    private String currentQuery = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_proveedores);

        db = new DatabaseHelper(this);

        etSearch = findViewById(R.id.etSearchProveedores);
        rvProveedores = findViewById(R.id.rvProveedores);
        fabAdd = findViewById(R.id.fabAddProveedor);

        findViewById(R.id.btnBackProveedores).setOnClickListener(v -> finish());

        rvProveedores.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ProveedorAdapter(this, null, new ProveedorAdapter.OnProveedorActionListener() {
            @Override
            public void onEditProveedor(Proveedor proveedor) {
                ProveedorFormDialog dialog = ProveedorFormDialog.newInstance(proveedor, pv -> loadProveedores());
                dialog.show(getSupportFragmentManager(), "EditProveedor");
            }

            @Override
            public void onDeleteProveedor(Proveedor proveedor) {
                if (db.deleteProveedor(proveedor.getId())) {
                    Toast.makeText(ProveedoresActivity.this, "Proveedor eliminado con éxito", Toast.LENGTH_SHORT).show();
                    loadProveedores();
                }
            }
        });
        rvProveedores.setAdapter(adapter);

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                currentQuery = s != null ? s.toString() : "";
                loadProveedores();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        fabAdd.setOnClickListener(v -> {
            ProveedorFormDialog dialog = ProveedorFormDialog.newInstance(null, pv -> loadProveedores());
            dialog.show(getSupportFragmentManager(), "AddProveedor");
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadProveedores();
    }

    private void loadProveedores() {
        if (db == null) return;
        List<Proveedor> lista = db.searchProveedores(currentQuery);
        adapter.setListaProveedores(lista);
    }
}
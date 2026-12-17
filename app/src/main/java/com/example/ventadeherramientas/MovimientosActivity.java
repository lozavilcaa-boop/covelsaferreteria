package com.example.ventadeherramientas;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ventadeherramientas.adapter.MovimientoAdapter;
import com.example.ventadeherramientas.database.DatabaseHelper;
import com.example.ventadeherramientas.dialog.MovimientoFormDialog;
import com.example.ventadeherramientas.model.MovimientoInventario;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class MovimientosActivity extends AppCompatActivity {

    private DatabaseHelper db;
    private RecyclerView rvMovimientos;
    private MovimientoAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_movimientos);

        db = new DatabaseHelper(this);

        rvMovimientos = findViewById(R.id.rvMovimientos);
        FloatingActionButton fabAdd = findViewById(R.id.fabAddMovimiento);

        findViewById(R.id.btnBackMovimientos).setOnClickListener(v -> finish());

        rvMovimientos.setLayoutManager(new LinearLayoutManager(this));
        adapter = new MovimientoAdapter(this, null);
        rvMovimientos.setAdapter(adapter);

        fabAdd.setOnClickListener(v -> {
            MovimientoFormDialog dialog = MovimientoFormDialog.newInstance(-1, success -> loadMovimientos());
            dialog.show(getSupportFragmentManager(), "AddMovimiento");
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadMovimientos();
    }

    private void loadMovimientos() {
        if (db == null) return;
        List<MovimientoInventario> lista = db.getAllMovimientos();
        adapter.setListaMovimientos(lista);
    }
}
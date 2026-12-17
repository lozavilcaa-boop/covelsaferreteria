package com.example.ventadeherramientas;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ventadeherramientas.adapter.ClienteAdapter;
import com.example.ventadeherramientas.database.DatabaseHelper;
import com.example.ventadeherramientas.dialog.ClienteFormDialog;
import com.example.ventadeherramientas.model.Cliente;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class ClientesActivity extends AppCompatActivity {

    private DatabaseHelper db;
    private EditText etSearch;
    private RecyclerView rvClientes;
    private ClienteAdapter adapter;
    private FloatingActionButton fabAdd;

    private String currentQuery = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_clientes);

        db = new DatabaseHelper(this);

        etSearch = findViewById(R.id.etSearchClientes);
        rvClientes = findViewById(R.id.rvClientes);
        fabAdd = findViewById(R.id.fabAddCliente);

        findViewById(R.id.btnBackClientes).setOnClickListener(v -> finish());

        rvClientes.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ClienteAdapter(this, null, new ClienteAdapter.OnClienteActionListener() {
            @Override
            public void onEditCliente(Cliente cliente) {
                ClienteFormDialog dialog = ClienteFormDialog.newInstance(cliente, cli -> loadClientes());
                dialog.show(getSupportFragmentManager(), "EditCliente");
            }

            @Override
            public void onDeleteCliente(Cliente cliente) {
                if (db.deleteCliente(cliente.getId())) {
                    Toast.makeText(ClientesActivity.this, "Cliente eliminado con éxito", Toast.LENGTH_SHORT).show();
                    loadClientes();
                }
            }

            @Override
            public void onSelectCliente(Cliente cliente) {
                Toast.makeText(ClientesActivity.this, "Cliente: " + cliente.getNombre(), Toast.LENGTH_SHORT).show();
            }
        });
        rvClientes.setAdapter(adapter);

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                currentQuery = s != null ? s.toString() : "";
                loadClientes();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        fabAdd.setOnClickListener(v -> {
            ClienteFormDialog dialog = ClienteFormDialog.newInstance(null, cli -> loadClientes());
            dialog.show(getSupportFragmentManager(), "AddCliente");
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadClientes();
    }

    private void loadClientes() {
        if (db == null) return;
        List<Cliente> lista = db.searchClientes(currentQuery);
        adapter.setListaClientes(lista);
    }
}
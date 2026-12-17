package com.example.ventadeherramientas.fragment;

import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.ventadeherramientas.ClientesActivity;
import com.example.ventadeherramientas.MovimientosActivity;
import com.example.ventadeherramientas.ProveedoresActivity;
import com.example.ventadeherramientas.R;
import com.example.ventadeherramientas.database.DatabaseHelper;

public class PerfilFragment extends Fragment {

    private DatabaseHelper db;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_perfil, container, false);
        db = new DatabaseHelper(requireContext());

        view.findViewById(R.id.cardModuloClientes).setOnClickListener(v -> {
            startActivity(new Intent(requireContext(), ClientesActivity.class));
        });

        view.findViewById(R.id.cardModuloProveedores).setOnClickListener(v -> {
            startActivity(new Intent(requireContext(), ProveedoresActivity.class));
        });

        view.findViewById(R.id.cardModuloMovimientos).setOnClickListener(v -> {
            startActivity(new Intent(requireContext(), MovimientosActivity.class));
        });

        view.findViewById(R.id.btnResetDatabase).setOnClickListener(v -> {
            SQLiteDatabase sqlite = db.getWritableDatabase();
            db.onUpgrade(sqlite, 1, 1);
            Toast.makeText(requireContext(), "Base de datos y datos de prueba restablecidos", Toast.LENGTH_LONG).show();
        });

        return view;
    }
}
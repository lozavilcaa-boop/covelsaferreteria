package com.example.ventadeherramientas.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ventadeherramientas.R;
import com.example.ventadeherramientas.adapter.MovimientoAdapter;
import com.example.ventadeherramientas.adapter.TopProductoAdapter;
import com.example.ventadeherramientas.database.DatabaseHelper;
import com.example.ventadeherramientas.model.MovimientoInventario;

import java.util.List;
import java.util.Locale;
import java.util.Map;

public class ReportesFragment extends Fragment {

    private DatabaseHelper db;
    private TextView tvVentasMes, tvGanancias;
    private RecyclerView rvTopProductos, rvMovimientos;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_reportes, container, false);
        db = new DatabaseHelper(requireContext());

        tvVentasMes = view.findViewById(R.id.tvReporteVentasMes);
        tvGanancias = view.findViewById(R.id.tvReporteGanancias);
        rvTopProductos = view.findViewById(R.id.rvReporteTopProductos);
        rvMovimientos = view.findViewById(R.id.rvReporteMovimientos);

        rvTopProductos.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvMovimientos.setLayoutManager(new LinearLayoutManager(requireContext()));

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        loadReportes();
    }

    private void loadReportes() {
        if (db == null) return;
        double ventasMes = db.getVentasMesTotal();
        double ganancias = db.getGananciasEstimadas();

        tvVentasMes.setText(String.format(Locale.getDefault(), "S/ %.2f", ventasMes));
        tvGanancias.setText(String.format(Locale.getDefault(), "S/ %.2f", ganancias));

        // Top Productos
        Map<String, Integer> topMap = db.getTopProductosVendidos();
        TopProductoAdapter topAdapter = new TopProductoAdapter(requireContext(), topMap);
        rvTopProductos.setAdapter(topAdapter);

        // Historial de Movimientos
        List<MovimientoInventario> movimientos = db.getAllMovimientos();
        MovimientoAdapter movAdapter = new MovimientoAdapter(requireContext(), movimientos);
        rvMovimientos.setAdapter(movAdapter);
    }
}
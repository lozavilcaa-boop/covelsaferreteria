package com.example.ventadeherramientas.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ventadeherramientas.MainActivity;
import com.example.ventadeherramientas.ClientesActivity;
import com.example.ventadeherramientas.MovimientosActivity;
import com.example.ventadeherramientas.R;
import com.example.ventadeherramientas.adapter.ProductoAdapter;
import com.example.ventadeherramientas.database.DatabaseHelper;
import com.example.ventadeherramientas.dialog.MovimientoFormDialog;
import com.example.ventadeherramientas.dialog.ProductoFormDialog;
import com.example.ventadeherramientas.model.Producto;
import com.google.android.material.card.MaterialCardView;

import java.util.List;
import java.util.Locale;

public class DashboardFragment extends Fragment {

    private DatabaseHelper db;
    private TextView tvTotalProductos, tvStockBajo, tvVentasHoy, tvValorInventario;
    private RecyclerView rvLowStock;
    private ProductoAdapter adapter;
    private MaterialCardView cardStockBajoKpi;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_dashboard, container, false);
        db = new DatabaseHelper(requireContext());

        tvTotalProductos = view.findViewById(R.id.tvKpiTotalProductos);
        tvStockBajo = view.findViewById(R.id.tvKpiStockBajo);
        tvVentasHoy = view.findViewById(R.id.tvKpiVentasHoy);
        tvValorInventario = view.findViewById(R.id.tvKpiValorInventario);
        rvLowStock = view.findViewById(R.id.rvDashboardLowStock);
        cardStockBajoKpi = view.findViewById(R.id.cardStockBajoKpi);

        rvLowStock.setLayoutManager(new LinearLayoutManager(requireContext()));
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
        rvLowStock.setAdapter(adapter);

        // Quick Access Buttons
        view.findViewById(R.id.btnQuickNuevaVenta).setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).selectTab(R.id.nav_ventas);
            }
        });

        view.findViewById(R.id.btnQuickAddProducto).setOnClickListener(v -> {
            ProductoFormDialog dialog = ProductoFormDialog.newInstance(null, prod -> loadDashboardData());
            dialog.show(getParentFragmentManager(), "AddProducto");
        });

        view.findViewById(R.id.btnQuickMovimientos).setOnClickListener(v -> {
            startActivity(new Intent(requireContext(), MovimientosActivity.class));
        });

        view.findViewById(R.id.btnQuickClientes).setOnClickListener(v -> {
            startActivity(new Intent(requireContext(), ClientesActivity.class));
        });

        View.OnClickListener goToInventario = v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).selectTab(R.id.nav_inventario);
            }
        };

        cardStockBajoKpi.setOnClickListener(goToInventario);
        view.findViewById(R.id.tvVerTodoStockBajo).setOnClickListener(goToInventario);

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        loadDashboardData();
    }

    public void loadDashboardData() {
        if (db == null) return;
        int totalProds = db.getProductosCount();
        int lowStockCount = db.getLowStockCount();
        double ventasHoy = db.getVentasHoyTotal();
        double valorInventario = db.getTotalInventoryValue();

        tvTotalProductos.setText(String.valueOf(totalProds));
        tvStockBajo.setText(String.valueOf(lowStockCount));
        tvVentasHoy.setText(String.format(Locale.getDefault(), "S/ %.2f", ventasHoy));
        tvValorInventario.setText(String.format(Locale.getDefault(), "S/ %.2f", valorInventario));

        List<Producto> lowStockList = db.getProductosLowStock();
        adapter.setListaProductos(lowStockList);
    }

    private void showProductoOptions(Producto p, View anchorView) {
        PopupMenu popup = new PopupMenu(requireContext(), anchorView != null ? anchorView : rvLowStock);
        popup.getMenu().add("✏️ Editar Producto");
        popup.getMenu().add("📥 Registrar Entrada / Salida");
        popup.getMenu().add("❌ Eliminar Producto");

        popup.setOnMenuItemClickListener(item -> {
            String title = item.getTitle().toString();
            if (title.contains("Editar")) {
                ProductoFormDialog dialog = ProductoFormDialog.newInstance(p, prod -> loadDashboardData());
                dialog.show(getParentFragmentManager(), "EditProducto");
            } else if (title.contains("Entrada")) {
                MovimientoFormDialog dialog = MovimientoFormDialog.newInstance(p.getId(), success -> loadDashboardData());
                dialog.show(getParentFragmentManager(), "Movimiento");
            } else if (title.contains("Eliminar")) {
                if (db.deleteProducto(p.getId())) {
                    Toast.makeText(requireContext(), "Producto eliminado con éxito", Toast.LENGTH_SHORT).show();
                    loadDashboardData();
                }
            }
            return true;
        });
        popup.show();
    }
}
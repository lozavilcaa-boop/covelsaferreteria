package com.example.ventadeherramientas.fragment;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ventadeherramientas.R;
import com.example.ventadeherramientas.adapter.CartAdapter;
import com.example.ventadeherramientas.database.DatabaseHelper;
import com.example.ventadeherramientas.dialog.ClienteFormDialog;
import com.example.ventadeherramientas.dialog.ComprobanteDialog;
import com.example.ventadeherramientas.model.CartItem;
import com.example.ventadeherramientas.model.Cliente;
import com.example.ventadeherramientas.model.Producto;
import com.example.ventadeherramientas.model.Venta;
import com.google.android.material.button.MaterialButton;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class VentasFragment extends Fragment {

    private DatabaseHelper db;
    private TextView tvCodigoVenta, tvSubtotal, tvIgv, tvTotal, tvEmptyCart;
    private AutoCompleteTextView actvSearchProduct;
    private Spinner spinnerClientes;
    private RadioGroup rgMetodoPago;
    private RadioButton rbEfectivo, rbTarjeta, rbYape;
    private RecyclerView rvCart;
    private CartAdapter cartAdapter;
    private MaterialButton btnConfirmarVenta;

    private final List<CartItem> cartList = new ArrayList<>();
    private List<Producto> allProductos = new ArrayList<>();
    private List<Cliente> allClientes = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_ventas, container, false);
        db = new DatabaseHelper(requireContext());

        tvCodigoVenta = view.findViewById(R.id.tvPosCodigoVenta);
        tvSubtotal = view.findViewById(R.id.tvPosSubtotal);
        tvIgv = view.findViewById(R.id.tvPosIgv);
        tvTotal = view.findViewById(R.id.tvPosTotal);
        tvEmptyCart = view.findViewById(R.id.tvPosEmptyCart);

        actvSearchProduct = view.findViewById(R.id.actvPosSearchProduct);
        spinnerClientes = view.findViewById(R.id.spinnerPosClientes);
        rgMetodoPago = view.findViewById(R.id.rgPosMetodoPago);
        rbEfectivo = view.findViewById(R.id.rbEfectivo);
        rbTarjeta = view.findViewById(R.id.rbTarjeta);
        rbYape = view.findViewById(R.id.rbYape);

        rvCart = view.findViewById(R.id.rvPosCart);
        btnConfirmarVenta = view.findViewById(R.id.btnPosConfirmarVenta);

        rvCart.setLayoutManager(new LinearLayoutManager(requireContext()));
        cartAdapter = new CartAdapter(requireContext(), cartList, new CartAdapter.OnCartItemChangeListener() {
            @Override
            public void onQuantityChanged(CartItem item, int newQuantity) {
                if (newQuantity > item.getProducto().getStockActual()) {
                    Toast.makeText(requireContext(), "No hay suficiente stock disponible (" + item.getProducto().getStockActual() + " u max)", Toast.LENGTH_SHORT).show();
                    return;
                }
                item.setCantidad(newQuantity);
                updateCartTotals();
            }

            @Override
            public void onItemRemoved(CartItem item) {
                cartList.remove(item);
                updateCartTotals();
            }
        });
        rvCart.setAdapter(cartAdapter);

        // Nuevo Cliente Quick Action
        view.findViewById(R.id.btnQuickAddClientPos).setOnClickListener(v -> {
            ClienteFormDialog dialog = ClienteFormDialog.newInstance(null, cli -> loadClientesSpinner());
            dialog.show(getParentFragmentManager(), "AddClientePos");
        });

        // Botón Confirmar Venta
        btnConfirmarVenta.setOnClickListener(v -> procesarVenta());

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        loadInitialData();
    }

    private void loadInitialData() {
        if (db == null) return;
        tvCodigoVenta.setText(db.generarSiguienteCodigoVenta());
        loadClientesSpinner();
        loadProductosAutocomplete();
        updateCartTotals();
    }

    private void loadClientesSpinner() {
        allClientes = db.getAllClientes();
        List<String> nombres = new ArrayList<>();
        nombres.add("Cliente General (Venta Mostrador)");
        for (Cliente c : allClientes) {
            nombres.add(c.getNombre() + " (" + c.getDniRuc() + ")");
        }
        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_dropdown_item, nombres);
        spinnerClientes.setAdapter(adapter);
    }

    private void loadProductosAutocomplete() {
        allProductos = db.getAllProductos();
        List<String> prodNames = new ArrayList<>();
        for (Producto p : allProductos) {
            prodNames.add(p.getNombre() + " - S/ " + String.format(Locale.getDefault(), "%.2f", p.getPrecioVenta()) + " (Stock: " + p.getStockActual() + ")");
        }

        ArrayAdapter<String> autoAdapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_dropdown_item_1line, prodNames);
        actvSearchProduct.setAdapter(autoAdapter);

        actvSearchProduct.setOnItemClickListener((parent, view, position, id) -> {
            String selectedStr = (String) parent.getItemAtPosition(position);
            for (Producto p : allProductos) {
                if (selectedStr.startsWith(p.getNombre())) {
                    addToCart(p);
                    break;
                }
            }
            actvSearchProduct.setText("");
        });
    }

    private void addToCart(Producto producto) {
        if (producto.getStockActual() <= 0) {
            Toast.makeText(requireContext(), "⚠️ Producto sin stock disponible", Toast.LENGTH_SHORT).show();
            return;
        }

        for (CartItem item : cartList) {
            if (item.getProducto().getId() == producto.getId()) {
                if (item.getCantidad() + 1 > producto.getStockActual()) {
                    Toast.makeText(requireContext(), "Supera el stock disponible (" + producto.getStockActual() + " u)", Toast.LENGTH_SHORT).show();
                    return;
                }
                item.setCantidad(item.getCantidad() + 1);
                updateCartTotals();
                return;
            }
        }

        cartList.add(new CartItem(producto, 1));
        updateCartTotals();
    }

    private void updateCartTotals() {
        cartAdapter.notifyDataSetChanged();
        if (cartList.isEmpty()) {
            tvEmptyCart.setVisibility(View.VISIBLE);
            rvCart.setVisibility(View.GONE);
            tvSubtotal.setText("S/ 0.00");
            tvIgv.setText("S/ 0.00");
            tvTotal.setText("S/ 0.00");
            return;
        }

        tvEmptyCart.setVisibility(View.GONE);
        rvCart.setVisibility(View.VISIBLE);

        double totalVenta = 0;
        for (CartItem item : cartList) {
            totalVenta += item.getSubtotal();
        }

        double subtotal = totalVenta / 1.18;
        double igv = totalVenta - subtotal;

        tvSubtotal.setText(String.format(Locale.getDefault(), "S/ %.2f", subtotal));
        tvIgv.setText(String.format(Locale.getDefault(), "S/ %.2f", igv));
        tvTotal.setText(String.format(Locale.getDefault(), "S/ %.2f", totalVenta));
    }

    private void procesarVenta() {
        if (cartList.isEmpty()) {
            Toast.makeText(requireContext(), "El carrito está vacío. Agrega productos.", Toast.LENGTH_SHORT).show();
            return;
        }

        // Determinar Cliente
        int selectedPos = spinnerClientes.getSelectedItemPosition();
        int idCliente = 0;
        String clienteNombre = "Cliente General";
        if (selectedPos > 0 && selectedPos - 1 < allClientes.size()) {
            Cliente c = allClientes.get(selectedPos - 1);
            idCliente = c.getId();
            clienteNombre = c.getNombre();
        }

        // Determinar Método de Pago
        String metodoPago = "Efectivo";
        int checkedId = rgMetodoPago.getCheckedRadioButtonId();
        if (checkedId == R.id.rbTarjeta) {
            metodoPago = "Tarjeta de Crédito/Débito";
        } else if (checkedId == R.id.rbYape) {
            metodoPago = "Yape / Plin";
        }

        // Calcular Totales
        double totalVenta = 0;
        for (CartItem item : cartList) {
            totalVenta += item.getSubtotal();
        }
        double subtotal = totalVenta / 1.18;
        double igv = totalVenta - subtotal;

        String codigoVenta = db.generarSiguienteCodigoVenta();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());
        String fecha = sdf.format(new Date());

        Venta venta = new Venta(0, codigoVenta, fecha, idCliente, clienteNombre, subtotal, igv, totalVenta, metodoPago, "COMPLETADA");

        long idVentaInsertada = db.registrarVenta(venta, cartList);
        if (idVentaInsertada > 0) {
            Toast.makeText(requireContext(), "¡Venta " + codigoVenta + " registrada exitosamente!", Toast.LENGTH_LONG).show();

            // Abrir Comprobante Dialog
            ComprobanteDialog dialog = ComprobanteDialog.newInstance((int) idVentaInsertada);
            dialog.show(getParentFragmentManager(), "Comprobante");

            // Limpiar Carrito y Recargar
            cartList.clear();
            loadInitialData();
        } else {
            Toast.makeText(requireContext(), "Error al procesar la venta", Toast.LENGTH_SHORT).show();
        }
    }
}
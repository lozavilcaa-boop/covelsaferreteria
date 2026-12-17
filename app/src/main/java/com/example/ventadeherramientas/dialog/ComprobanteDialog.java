package com.example.ventadeherramientas.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

import com.example.ventadeherramientas.R;
import com.example.ventadeherramientas.database.DatabaseHelper;
import com.example.ventadeherramientas.model.DetalleVenta;
import com.example.ventadeherramientas.model.Venta;

import java.util.List;
import java.util.Locale;

public class ComprobanteDialog extends DialogFragment {

    private int idVenta;

    public static ComprobanteDialog newInstance(int idVenta) {
        ComprobanteDialog dialog = new ComprobanteDialog();
        dialog.idVenta = idVenta;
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
        View view = inflater.inflate(R.layout.dialog_comprobante_venta, container, false);
        DatabaseHelper db = new DatabaseHelper(requireContext());

        TextView tvCodigo = view.findViewById(R.id.tvTicketCodigoVenta);
        TextView tvFecha = view.findViewById(R.id.tvTicketFecha);
        TextView tvCliente = view.findViewById(R.id.tvTicketCliente);
        TextView tvMetodoPago = view.findViewById(R.id.tvTicketMetodoPago);
        TextView tvSubtotal = view.findViewById(R.id.tvTicketSubtotal);
        TextView tvIgv = view.findViewById(R.id.tvTicketIgv);
        TextView tvTotal = view.findViewById(R.id.tvTicketTotal);
        LinearLayout containerItems = view.findViewById(R.id.llTicketItemsContainer);

        List<Venta> todasVentas = db.getAllVentas();
        Venta ventaSelected = null;
        for (Venta v : todasVentas) {
            if (v.getId() == idVenta) {
                ventaSelected = v;
                break;
            }
        }

        if (ventaSelected != null) {
            tvCodigo.setText("N° " + ventaSelected.getCodigoVenta());
            tvFecha.setText("Fecha: " + ventaSelected.getFecha());
            tvCliente.setText("Cliente: " + (ventaSelected.getClienteNombre() != null ? ventaSelected.getClienteNombre() : "Cliente General"));
            tvMetodoPago.setText("Método de Pago: " + (ventaSelected.getMetodoPago() != null ? ventaSelected.getMetodoPago() : "Efectivo"));
            tvSubtotal.setText(String.format(Locale.getDefault(), "S/ %.2f", ventaSelected.getSubtotal()));
            tvIgv.setText(String.format(Locale.getDefault(), "S/ %.2f", ventaSelected.getIgv()));
            tvTotal.setText(String.format(Locale.getDefault(), "S/ %.2f", ventaSelected.getTotal()));

            List<DetalleVenta> detalles = db.getDetallesVenta(idVenta);
            containerItems.removeAllViews();
            for (DetalleVenta det : detalles) {
                LinearLayout row = new LinearLayout(requireContext());
                row.setOrientation(LinearLayout.HORIZONTAL);
                row.setPadding(0, 6, 0, 6);

                TextView tvProd = new TextView(requireContext());
                tvProd.setLayoutParams(new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1.0f));
                tvProd.setText(det.getCantidad() + "x " + det.getProductoNombre());
                tvProd.setTextColor(getResources().getColor(R.color.text_primary));
                tvProd.setTextSize(12);

                TextView tvSub = new TextView(requireContext());
                tvSub.setText(String.format(Locale.getDefault(), "S/ %.2f", det.getSubtotal()));
                tvSub.setTextColor(getResources().getColor(R.color.text_primary));
                tvSub.setTextSize(12);

                row.addView(tvProd);
                row.addView(tvSub);
                containerItems.addView(row);
            }
        }

        view.findViewById(R.id.btnTicketCerrar).setOnClickListener(v -> dismiss());

        return view;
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
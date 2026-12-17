package com.example.ventadeherramientas;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.example.ventadeherramientas.fragment.DashboardFragment;
import com.example.ventadeherramientas.fragment.InventarioFragment;
import com.example.ventadeherramientas.fragment.PerfilFragment;
import com.example.ventadeherramientas.fragment.ReportesFragment;
import com.example.ventadeherramientas.fragment.VentasFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private BottomNavigationView bottomNavigationView;

    private DashboardFragment dashboardFragment;
    private InventarioFragment inventarioFragment;
    private VentasFragment ventasFragment;
    private ReportesFragment reportesFragment;
    private PerfilFragment perfilFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bottomNavigationView = findViewById(R.id.bottom_navigation);

        dashboardFragment = new DashboardFragment();
        inventarioFragment = new InventarioFragment();
        ventasFragment = new VentasFragment();
        reportesFragment = new ReportesFragment();
        perfilFragment = new PerfilFragment();

        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_inicio) {
                replaceFragment(dashboardFragment);
                return true;
            } else if (itemId == R.id.nav_inventario) {
                replaceFragment(inventarioFragment);
                return true;
            } else if (itemId == R.id.nav_ventas) {
                replaceFragment(ventasFragment);
                return true;
            } else if (itemId == R.id.nav_reportes) {
                replaceFragment(reportesFragment);
                return true;
            } else if (itemId == R.id.nav_perfil) {
                replaceFragment(perfilFragment);
                return true;
            }
            return false;
        });

        // Cargar Dashboard por defecto
        if (savedInstanceState == null) {
            bottomNavigationView.setSelectedItemId(R.id.nav_inicio);
        }
    }

    public void selectTab(int menuId) {
        if (bottomNavigationView != null) {
            bottomNavigationView.setSelectedItemId(menuId);
        }
    }

    private void replaceFragment(Fragment fragment) {
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        fragmentTransaction.setCustomAnimations(android.R.anim.fade_in, android.R.anim.fade_out);
        fragmentTransaction.replace(R.id.fragment_container, fragment);
        fragmentTransaction.commit();
    }
}
package com.example.examenmacia;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.example.examenmacia.fragments.DetailFragment;
import com.example.examenmacia.fragments.ListFragment;
import com.example.examenmacia.model.Entrenamiento;
import com.example.examenmacia.utils.Data;

public class MainActivity extends AppCompatActivity
        implements ListFragment.OnEntrenamientoSelectedListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        setTitle("Gestor de Entrenamientos");

        // Cargar los fragments según la orientación
        cargarFragmentsSegunOrientacion();
    }

    private void cargarFragmentsSegunOrientacion() {
        // Verificar si estamos en LANDSCAPE (tiene dos paneles)
        View detalleContainer = findViewById(R.id.fragment_detalle_container);

        if (detalleContainer != null) {
            // MODO LANDSCAPE - DOS PANELES
            cargarModoLandscape();
        } else {
            // MODO PORTRAIT - UN PANEL
            cargarModoPortrait();
        }
    }

    private void cargarModoLandscape() {
        FragmentManager fm = getSupportFragmentManager();

        // 1. Panel IZQUIERDO: Cargar LISTA
        Fragment listaFragment = fm.findFragmentById(R.id.fragment_lista_container);
        if (listaFragment == null) {
            listaFragment = new ListFragment();
            fm.beginTransaction()
                    .replace(R.id.fragment_lista_container, listaFragment)
                    .commit();
        }

        // 2. Panel DERECHO: Cargar DETALLES (primer entrenamiento por defecto)
        Fragment detalleFragment = fm.findFragmentById(R.id.fragment_detalle_container);
        if (detalleFragment == null) {
            if (!Data.getInstance().getEntrenamientos().isEmpty()) {
                Entrenamiento primerEntrenamiento = Data.getInstance().getEntrenamientos().get(0);
                detalleFragment = DetailFragment.newInstance(primerEntrenamiento);
                fm.beginTransaction()
                        .replace(R.id.fragment_detalle_container, detalleFragment)
                        .commit();
            }
        }
    }

    private void cargarModoPortrait() {
        FragmentManager fm = getSupportFragmentManager();

        // Solo cargar la LISTA al inicio
        Fragment listaFragment = fm.findFragmentById(R.id.fragment_container);
        if (listaFragment == null) {
            listaFragment = new ListFragment();
            fm.beginTransaction()
                    .replace(R.id.fragment_container, listaFragment)
                    .commit();
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_add) {
            mostrarDialogoNuevoEntrenamiento();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void mostrarDialogoNuevoEntrenamiento() {
        android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(this);
        builder.setTitle("Nuevo Entrenamiento")
                .setMessage("Funcionalidad para añadir nuevos entrenamientos")
                .setPositiveButton("OK", null)
                .show();

        Toast.makeText(this, "Botón Añadir presionado", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onEntrenamientoSelected(Entrenamiento entrenamiento) {
        // Verificar si estamos en landscape (tiene panel de detalles)
        View detalleContainer = findViewById(R.id.fragment_detalle_container);

        if (detalleContainer != null) {
            // LANDSCAPE: Actualizar panel DERECHO
            actualizarPanelDerecho(entrenamiento);
        } else {
            // PORTRAIT: Navegar a fragment de detalles
            navegarADetalles(entrenamiento);
        }
    }

    private void actualizarPanelDerecho(Entrenamiento entrenamiento) {
        DetailFragment detalleFragment = DetailFragment.newInstance(entrenamiento);

        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_detalle_container, detalleFragment)
                .commit();
    }

    private void navegarADetalles(Entrenamiento entrenamiento) {
        DetailFragment detalleFragment = DetailFragment.newInstance(entrenamiento);

        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.fragment_container, detalleFragment);
        transaction.addToBackStack("lista");
        transaction.commit();
    }

    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);

        // Cuando cambia la orientación, recargar los fragments
        FragmentManager fm = getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();

        // Remover fragments existentes
        for (Fragment fragment : fm.getFragments()) {
            if (fragment != null) {
                ft.remove(fragment);
            }
        }
        ft.commit();
        fm.executePendingTransactions();

        // Volver a cargar según nueva orientación
        cargarFragmentsSegunOrientacion();
    }

    @Override
    public void onBackPressed() {
        // Solo manejar back stack en portrait
        View detalleContainer = findViewById(R.id.fragment_detalle_container);
        if (detalleContainer == null) {
            // PORTRAIT: usar back stack
            FragmentManager fm = getSupportFragmentManager();
            if (fm.getBackStackEntryCount() > 0) {
                fm.popBackStack();
            } else {
                super.onBackPressed();
            }
        } else {
            // LANDSCAPE: no hay back stack
            super.onBackPressed();
        }
    }
}
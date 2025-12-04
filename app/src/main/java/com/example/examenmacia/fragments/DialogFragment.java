package com.example.examenmacia.fragments;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import com.example.examenmacia.R;
import com.example.examenmacia.model.Entrenamiento;
import com.example.examenmacia.utils.Data;

public class DialogFragment extends Fragment {

    private EditText editTextNombre;
    private EditText editTextDescripcion;
    private EditText editTextDetalles;
    private OnEntrenamientoGuardadoListener listener;

    public void show(FragmentManager supportFragmentManager, String nuevoEntrenamiento) {
    }

    public interface OnEntrenamientoGuardadoListener {
        void onEntrenamientoGuardado();
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        try {
            listener = (OnEntrenamientoGuardadoListener) context;
        } catch (ClassCastException e) {
            throw new ClassCastException(context.toString() +
                    " debe implementar OnEntrenamientoGuardadoListener");
        }
    }

    @NonNull
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireActivity());
        LayoutInflater inflater = requireActivity().getLayoutInflater();
        View view = inflater.inflate(R.layout.fragment_dialog, null);

        editTextNombre = view.findViewById(R.id.editTextNombre);
        editTextDescripcion = view.findViewById(R.id.editTextDescripcion);
        editTextDetalles = view.findViewById(R.id.editTextDetalles);

        builder.setView(view)
                .setTitle("Nuevo Entrenamiento")
                .setPositiveButton("GUARDAR", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        guardarEntrenamiento();
                    }
                })
                .setNegativeButton("CANCELAR", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                });

        return builder.create();
    }

    private void guardarEntrenamiento() {
        String nombre = editTextNombre.getText().toString().trim();
        String descripcion = editTextDescripcion.getText().toString().trim();
        String detalles = editTextDetalles.getText().toString().trim();

        // Validación
        if (nombre.isEmpty() || descripcion.isEmpty() || detalles.isEmpty()) {
            Toast.makeText(requireContext(),
                    "Todos los campos son obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        // Crear nuevo entrenamiento
        Entrenamiento nuevo = new Entrenamiento(
                0, // ID será asignado por DataManager
                nombre,
                descripcion,
                R.drawable.ic_launcher_foreground,
                detalles
        );

        // Guardar en DataManager
        Data.getInstance().agregarEntrenamiento(nuevo);

        // Notificar al listener
        if (listener != null) {
            listener.onEntrenamientoGuardado();
        }

        Toast.makeText(requireContext(),
                "Entrenamiento guardado", Toast.LENGTH_SHORT).show();

    }
}
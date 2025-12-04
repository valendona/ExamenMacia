package com.example.examenmacia.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.examenmacia.R;
import com.example.examenmacia.model.Entrenamiento;

public class DetailFragment extends Fragment {

    private static final String ARG_ENTRENAMIENTO = "entrenamiento";
    private Entrenamiento entrenamiento;

    private ImageView imageViewDetalle;
    private TextView textViewNombre;
    private TextView textViewDescripcion;
    private TextView textViewDetalles;

    public static DetailFragment newInstance(Entrenamiento entrenamiento) {
        DetailFragment fragment = new DetailFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_ENTRENAMIENTO, entrenamiento);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            entrenamiento = (Entrenamiento) getArguments().getSerializable(ARG_ENTRENAMIENTO);
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_detail, container, false);

        imageViewDetalle = view.findViewById(R.id.imageViewDetalle);
        textViewNombre = view.findViewById(R.id.textViewNombreDetalle);
        textViewDescripcion = view.findViewById(R.id.textViewDescripcionDetalle);
        textViewDetalles = view.findViewById(R.id.textViewDetallesCompletos);

        if (entrenamiento != null) {
            mostrarEntrenamiento(entrenamiento);
        }

        return view;
    }

    public void mostrarEntrenamiento(Entrenamiento entrenamiento) {
        this.entrenamiento = entrenamiento;
        if (getView() != null && entrenamiento != null) {
            try {
                imageViewDetalle.setImageResource(entrenamiento.getImagenId());
            } catch (Exception e) {
                // Si falla la imagen, usar una por defecto
                imageViewDetalle.setImageResource(android.R.drawable.ic_menu_info_details);
            }
            textViewNombre.setText(entrenamiento.getNombre());
            textViewDescripcion.setText(entrenamiento.getDescripcion());
            textViewDetalles.setText(entrenamiento.getDetalles());
        }
    }
}
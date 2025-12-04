package com.example.examenmacia.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.examenmacia.R;
import com.example.examenmacia.adapter.EntrenamientoAdapter;
import com.example.examenmacia.model.Entrenamiento;
import com.example.examenmacia.utils.Data;

import java.util.List;

public class ListFragment extends Fragment {

    private ListView listView;
    private OnEntrenamientoSelectedListener listener;

    public interface OnEntrenamientoSelectedListener {
        void onEntrenamientoSelected(Entrenamiento entrenamiento);
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        try {
            listener = (OnEntrenamientoSelectedListener) context;
        } catch (ClassCastException e) {
            throw new ClassCastException(context.toString() +
                    " debe implementar OnEntrenamientoSelectedListener");
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        listView = view.findViewById(R.id.listViewEntrenamientos);

        // Cargar datos
        List<Entrenamiento> entrenamientos = Data.getInstance().getEntrenamientos();

        // Crear adapter
        EntrenamientoAdapter adapter = new EntrenamientoAdapter(
                requireContext(),
                R.layout.item_exercise,
                entrenamientos
        );

        listView.setAdapter(adapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Entrenamiento seleccionado = (Entrenamiento) parent.getItemAtPosition(position);
                if (listener != null) {
                    listener.onEntrenamientoSelected(seleccionado);
                }
            }
        });
    }
}
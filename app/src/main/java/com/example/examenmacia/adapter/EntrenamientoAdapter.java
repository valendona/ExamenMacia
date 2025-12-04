package com.example.examenmacia.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.example.examenmacia.model.Entrenamiento;
import com.example.examenmacia.R;
import java.util.List;

public class EntrenamientoAdapter extends ArrayAdapter<Entrenamiento> {
    private Context context;
    private int resource;

    public EntrenamientoAdapter(Context context, int resource, List<Entrenamiento> objects) {
        super(context, resource, objects);
        this.context = context;
        this.resource = resource;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            LayoutInflater inflater = LayoutInflater.from(context);
            convertView = inflater.inflate(resource, parent, false);
        }

        Entrenamiento entrenamiento = getItem(position);

        ImageView imageView = convertView.findViewById(R.id.imageViewEntrenamiento);
        TextView textViewNombre = convertView.findViewById(R.id.textViewNombre);
        TextView textViewDescripcion = convertView.findViewById(R.id.textViewDescripcion);

        imageView.setImageResource(entrenamiento.getImagenId());
        textViewNombre.setText(entrenamiento.getNombre());
        textViewDescripcion.setText(entrenamiento.getDescripcion());

        return convertView;
    }
}
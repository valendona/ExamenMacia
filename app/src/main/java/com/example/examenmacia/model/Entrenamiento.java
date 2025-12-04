package com.example.examenmacia.model;

import java.io.Serializable;

public class Entrenamiento implements Serializable {
    private int id;
    private String nombre;
    private String descripcion;
    private int imagenId;
    private String detalles;

    // Constructor
    public Entrenamiento(int id, String nombre, String descripcion, int imagenId, String detalles) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.imagenId = imagenId;
        this.detalles = detalles;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public int getImagenId() { return imagenId; }
    public void setImagenId(int imagenId) { this.imagenId = imagenId; }

    public String getDetalles() { return detalles; }
    public void setDetalles(String detalles) { this.detalles = detalles; }
}

package com.tgs.fotos;

public class Foto {

    private final long id;
    private final String nombre;
    private final String descripcion;
    private final String ruta;

    public Foto(long id, String nombre, String descripcion, String ruta) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.ruta = ruta;
    }

    public long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public String getRuta() { return ruta; }

    // Lo que se verá en cada fila del listado
    @Override
    public String toString() {
        return nombre;
    }
}
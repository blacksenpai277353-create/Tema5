package com.example.listamarcelo;

public class PokemonLegendario {

    private final String nombre;
    private final String descripcion;
    private final String imagen;

    public PokemonLegendario(String nombre, String descripcion, String imagen) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.imagen = imagen;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getImagen() {
        return imagen;
    }
}

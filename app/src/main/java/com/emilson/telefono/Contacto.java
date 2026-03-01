package com.emilson.telefono;

public class Contacto {
    private int id;
    private String pais, nombre, telefono, nota;
    public Contacto(int id, String pais, String nombre, String telefono, String nota) {
        this.id = id; this.pais = pais; this.nombre = nombre;
        this.telefono = telefono; this.nota = nota;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getTelefono() { return telefono; }
    public String getPais() { return pais; }
    public String getNota() { return nota; }

}
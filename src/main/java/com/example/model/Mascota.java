package com.example.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Mascota {
    private int id;
    private String nombre;
    private String tipo; // Perro o Gato
    private String raza;
    private String genero; // Masculino o Femenino
    private int edad;
    private boolean vacunado;
    private String estado; // DISPONIBLE, VENDIDA
    private BigDecimal precio;
    private LocalDate fechaRegistro;
    private String imagen;
    
    public Mascota() {
        this.estado = "DISPONIBLE";
        this.fechaRegistro = LocalDate.now();
    }
    
    public Mascota(String nombre, String tipo, String raza, String genero, int edad, boolean vacunado, BigDecimal precio) {
        this();
        this.nombre = nombre;
        this.tipo = tipo;
        this.raza = raza;
        this.genero = genero;
        this.edad = edad;
        this.vacunado = vacunado;
        this.precio = precio;
    }
    
    // Getters y Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getTipo() {
        return tipo;
    }
    
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    
    public String getRaza() {
        return raza;
    }
    
    public void setRaza(String raza) {
        this.raza = raza;
    }
    
    public String getGenero() {
        return genero;
    }
    
    public void setGenero(String genero) {
        this.genero = genero;
    }
    
    public int getEdad() {
        return edad;
    }
    
    public void setEdad(int edad) {
        this.edad = edad;
    }
    
    public boolean isVacunado() {
        return vacunado;
    }
    
    public void setVacunado(boolean vacunado) {
        this.vacunado = vacunado;
    }
    
    public String getEstado() {
        return estado;
    }
    
    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    public BigDecimal getPrecio() {
        return precio;
    }
    
    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }
    
    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }
    
    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
    
    public String getImagen() {
        return imagen;
    }
    
    public void setImagen(String imagen) {
        this.imagen = imagen;
    }
}


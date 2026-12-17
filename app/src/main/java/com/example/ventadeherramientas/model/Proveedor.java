package com.example.ventadeherramientas.model;

public class Proveedor {
    private int id;
    private String ruc;
    private String nombreEmpresa;
    private String telefono;
    private String direccion;
    private String productosSuministrados;

    public Proveedor() {
    }

    public Proveedor(int id, String ruc, String nombreEmpresa, String telefono, String direccion, String productosSuministrados) {
        this.id = id;
        this.ruc = ruc;
        this.nombreEmpresa = nombreEmpresa;
        this.telefono = telefono;
        this.direccion = direccion;
        this.productosSuministrados = productosSuministrados;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRuc() {
        return ruc;
    }

    public void setRuc(String ruc) {
        this.ruc = ruc;
    }

    public String getNombreEmpresa() {
        return nombreEmpresa;
    }

    public void setNombreEmpresa(String nombreEmpresa) {
        this.nombreEmpresa = nombreEmpresa;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getProductosSuministrados() {
        return productosSuministrados;
    }

    public void setProductosSuministrados(String productosSuministrados) {
        this.productosSuministrados = productosSuministrados;
    }

    @Override
    public String toString() {
        return nombreEmpresa + " (RUC: " + ruc + ")";
    }
}
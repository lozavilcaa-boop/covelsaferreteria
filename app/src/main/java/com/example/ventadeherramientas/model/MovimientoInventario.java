package com.example.ventadeherramientas.model;

public class MovimientoInventario {
    private int id;
    private String tipo; // "ENTRADA" o "SALIDA"
    private int idProducto;
    private String productoNombre;
    private int cantidad;
    private String fecha;
    private String motivoProveedor;
    private int stockResultante;

    public MovimientoInventario() {
    }

    public MovimientoInventario(int id, String tipo, int idProducto, String productoNombre, int cantidad, String fecha, String motivoProveedor, int stockResultante) {
        this.id = id;
        this.tipo = tipo;
        this.idProducto = idProducto;
        this.productoNombre = productoNombre;
        this.cantidad = cantidad;
        this.fecha = fecha;
        this.motivoProveedor = motivoProveedor;
        this.stockResultante = stockResultante;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public String getProductoNombre() {
        return productoNombre;
    }

    public void setProductoNombre(String productoNombre) {
        this.productoNombre = productoNombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getMotivoProveedor() {
        return motivoProveedor;
    }

    public void setMotivoProveedor(String motivoProveedor) {
        this.motivoProveedor = motivoProveedor;
    }

    public int getStockResultante() {
        return stockResultante;
    }

    public void setStockResultante(int stockResultante) {
        this.stockResultante = stockResultante;
    }
}
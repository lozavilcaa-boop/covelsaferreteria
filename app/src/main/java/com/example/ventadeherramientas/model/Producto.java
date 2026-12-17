package com.example.ventadeherramientas.model;

import com.example.ventadeherramientas.R;

public class Producto {
    private int id;
    private String codigo;
    private String codigoBarras;
    private String nombre;
    private String categoria;
    private String descripcion;
    private double precioCompra;
    private double precioVenta;
    private int stockActual;
    private int stockMinimo;
    private String imagenUri;

    public Producto() {
    }

    public Producto(int id, String codigo, String codigoBarras, String nombre, String categoria,
                    String descripcion, double precioCompra, double precioVenta,
                    int stockActual, int stockMinimo, String imagenUri) {
        this.id = id;
        this.codigo = codigo;
        this.codigoBarras = codigoBarras;
        this.nombre = nombre;
        this.categoria = categoria;
        this.descripcion = descripcion;
        this.precioCompra = precioCompra;
        this.precioVenta = precioVenta;
        this.stockActual = stockActual;
        this.stockMinimo = stockMinimo;
        this.imagenUri = imagenUri;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getCodigoBarras() {
        return codigoBarras;
    }

    public void setCodigoBarras(String codigoBarras) {
        this.codigoBarras = codigoBarras;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getPrecioCompra() {
        return precioCompra;
    }

    public void setPrecioCompra(double precioCompra) {
        this.precioCompra = precioCompra;
    }

    public double getPrecioVenta() {
        return precioVenta;
    }

    public void setPrecioVenta(double precioVenta) {
        this.precioVenta = precioVenta;
    }

    public int getStockActual() {
        return stockActual;
    }

    public void setStockActual(int stockActual) {
        this.stockActual = stockActual;
    }

    public int getStockMinimo() {
        return stockMinimo;
    }

    public void setStockMinimo(int stockMinimo) {
        this.stockMinimo = stockMinimo;
    }

    public String getImagenUri() {
        return imagenUri;
    }

    public void setImagenUri(String imagenUri) {
        this.imagenUri = imagenUri;
    }

    public boolean isStockBajo() {
        return stockActual <= stockMinimo;
    }

    public int getDefaultIconResId() {
        if (categoria == null) return R.drawable.ic_box;
        String catLower = categoria.toLowerCase();
        String nameLower = nombre != null ? nombre.toLowerCase() : "";

        if (catLower.contains("herramienta") || nameLower.contains("martillo")) {
            if (nameLower.contains("taladro")) return R.drawable.ic_tool_drill;
            if (nameLower.contains("llave")) return R.drawable.ic_tool_wrench;
            if (nameLower.contains("cinta") || nameLower.contains("flexómetro")) return R.drawable.ic_tool_tape;
            return R.drawable.ic_tool_hammer;
        } else if (catLower.contains("pintura")) {
            return R.drawable.ic_tool_paint;
        } else if (catLower.contains("gasitería") || catLower.contains("pvc") || nameLower.contains("tubo")) {
            return R.drawable.ic_tool_pipe;
        } else if (catLower.contains("electricidad") || nameLower.contains("cable")) {
            return R.drawable.ic_tool_electric;
        } else if (catLower.contains("construcción") || nameLower.contains("cemento")) {
            return R.drawable.ic_tool_cement;
        } else if (catLower.contains("tornillería") || nameLower.contains("tornillo") || nameLower.contains("disco")) {
            if (nameLower.contains("disco")) return R.drawable.ic_tool_discs;
            return R.drawable.ic_tool_screw;
        }
        return R.drawable.ic_box;
    }
}
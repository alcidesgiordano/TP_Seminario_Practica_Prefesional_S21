package com.despensa.modelo;

public class Producto {
    private int idProducto;
    private String nombre;
    private String descripcion;
    private String codigoBarras;
    private double precioUnitario;
    private int cantidadStock;
    private int cantidadMinima;
    private String categoria;
    private String proveedor;
    private boolean activo;

    public Producto() {
    }

    public Producto(String nombre, String descripcion, String codigoBarras, 
                    double precioUnitario, int cantidadStock, int cantidadMinima,
                    String categoria, String proveedor) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.codigoBarras = codigoBarras;
        this.precioUnitario = precioUnitario;
        this.cantidadStock = cantidadStock;
        this.cantidadMinima = cantidadMinima;
        this.categoria = categoria;
        this.proveedor = proveedor;
        this.activo = true;
    }

    public Producto(int idProducto, String nombre, String descripcion, String codigoBarras,
                    double precioUnitario, int cantidadStock, int cantidadMinima,
                    String categoria, String proveedor, boolean activo) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.codigoBarras = codigoBarras;
        this.precioUnitario = precioUnitario;
        this.cantidadStock = cantidadStock;
        this.cantidadMinima = cantidadMinima;
        this.categoria = categoria;
        this.proveedor = proveedor;
        this.activo = activo;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getCodigoBarras() {
        return codigoBarras;
    }

    public void setCodigoBarras(String codigoBarras) {
        this.codigoBarras = codigoBarras;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public int getCantidadStock() {
        return cantidadStock;
    }

    public void setCantidadStock(int cantidadStock) {
        this.cantidadStock = cantidadStock;
    }

    public int getCantidadMinima() {
        return cantidadMinima;
    }

    public void setCantidadMinima(int cantidadMinima) {
        this.cantidadMinima = cantidadMinima;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getProveedor() {
        return proveedor;
    }

    public void setProveedor(String proveedor) {
        this.proveedor = proveedor;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public void aumentarStock(int cantidad) {
        if (cantidad > 0) {
            this.cantidadStock += cantidad;
        }
    }

    public boolean disminuirStock(int cantidad) {
        if (cantidad > 0 && cantidad <= this.cantidadStock) {
            this.cantidadStock -= cantidad;
            return true;
        }
        return false;
    }

    public boolean necesitaReorden() {
        return this.cantidadStock <= this.cantidadMinima;
    }

    public double calcularValorTotal() {
        return this.cantidadStock * this.precioUnitario;
    }

    @Override
    public String toString() {
        return "Producto{" +
                "idProducto=" + idProducto +
                ", nombre='" + nombre + '\'' +
                ", codigoBarras='" + codigoBarras + '\'' +
                ", precioUnitario=" + precioUnitario +
                ", cantidadStock=" + cantidadStock +
                ", categoria='" + categoria + '\'' +
                ", activo=" + activo +
                '}';
    }
}

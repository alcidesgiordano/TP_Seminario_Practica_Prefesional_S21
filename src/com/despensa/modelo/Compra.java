package com.despensa.modelo;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Compra {
    private int idCompra;
    private int idProveedor;
    private int idUsuario;
    private LocalDateTime fechaCompra;
    private List<DetalleCompra> detalles;
    private double montoTotal;
    private String estado;
    private String numeroFactura;

    public Compra() {
        this.detalles = new ArrayList<>();
        this.fechaCompra = LocalDateTime.now();
        this.estado = "PENDIENTE";
    }

    public Compra(int idProveedor, int idUsuario) {
        this.idProveedor = idProveedor;
        this.idUsuario = idUsuario;
        this.detalles = new ArrayList<>();
        this.fechaCompra = LocalDateTime.now();
        this.montoTotal = 0.0;
        this.estado = "PENDIENTE";
    }

    public Compra(int idCompra, int idProveedor, int idUsuario, LocalDateTime fechaCompra,
                  double montoTotal, String estado, String numeroFactura) {
        this.idCompra = idCompra;
        this.idProveedor = idProveedor;
        this.idUsuario = idUsuario;
        this.fechaCompra = fechaCompra;
        this.detalles = new ArrayList<>();
        this.montoTotal = montoTotal;
        this.estado = estado;
        this.numeroFactura = numeroFactura;
    }

    public int getIdCompra() {
        return idCompra;
    }

    public void setIdCompra(int idCompra) {
        this.idCompra = idCompra;
    }

    public int getIdProveedor() {
        return idProveedor;
    }

    public void setIdProveedor(int idProveedor) {
        this.idProveedor = idProveedor;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public LocalDateTime getFechaCompra() {
        return fechaCompra;
    }

    public void setFechaCompra(LocalDateTime fechaCompra) {
        this.fechaCompra = fechaCompra;
    }

    public List<DetalleCompra> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetalleCompra> detalles) {
        this.detalles = detalles;
    }

    public double getMontoTotal() {
        return montoTotal;
    }

    public void setMontoTotal(double montoTotal) {
        this.montoTotal = montoTotal;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getNumeroFactura() {
        return numeroFactura;
    }

    public void setNumeroFactura(String numeroFactura) {
        this.numeroFactura = numeroFactura;
    }

    public void agregarDetalle(DetalleCompra detalle) {
        this.detalles.add(detalle);
        recalcularTotal();
    }

    public void removerDetalle(int indice) {
        if (indice >= 0 && indice < this.detalles.size()) {
            this.detalles.remove(indice);
            recalcularTotal();
        }
    }

    public void recalcularTotal() {
        this.montoTotal = 0.0;
        for (DetalleCompra detalle : this.detalles) {
            this.montoTotal += detalle.getSubtotal();
        }
    }

    public void finalizarCompra() {
        this.estado = "COMPLETADA";
    }

    @Override
    public String toString() {
        return "Compra{" +
                "idCompra=" + idCompra +
                ", idProveedor=" + idProveedor +
                ", fechaCompra=" + fechaCompra +
                ", montoTotal=" + montoTotal +
                ", estado='" + estado + '\'' +
                '}';
    }
}

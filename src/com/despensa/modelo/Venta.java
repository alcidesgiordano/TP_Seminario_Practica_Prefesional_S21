package com.despensa.modelo;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Venta {
    private int idVenta;
    private int idCliente;
    private int idUsuario;
    private LocalDateTime fechaVenta;
    private List<DetalleVenta> detalles;
    private double montoTotal;
    private double montoEfectivo;
    private double montoCredito;
    private String estado;

    public Venta() {
        this.detalles = new ArrayList<>();
        this.fechaVenta = LocalDateTime.now();
        this.estado = "PENDIENTE";
    }

    public Venta(int idCliente, int idUsuario) {
        this.idCliente = idCliente;
        this.idUsuario = idUsuario;
        this.detalles = new ArrayList<>();
        this.fechaVenta = LocalDateTime.now();
        this.montoTotal = 0.0;
        this.montoEfectivo = 0.0;
        this.montoCredito = 0.0;
        this.estado = "PENDIENTE";
    }

    public Venta(int idVenta, int idCliente, int idUsuario, LocalDateTime fechaVenta,
                 double montoTotal, double montoEfectivo, double montoCredito, String estado) {
        this.idVenta = idVenta;
        this.idCliente = idCliente;
        this.idUsuario = idUsuario;
        this.fechaVenta = fechaVenta;
        this.detalles = new ArrayList<>();
        this.montoTotal = montoTotal;
        this.montoEfectivo = montoEfectivo;
        this.montoCredito = montoCredito;
        this.estado = estado;
    }

    public int getIdVenta() {
        return idVenta;
    }

    public void setIdVenta(int idVenta) {
        this.idVenta = idVenta;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public LocalDateTime getFechaVenta() {
        return fechaVenta;
    }

    public void setFechaVenta(LocalDateTime fechaVenta) {
        this.fechaVenta = fechaVenta;
    }

    public List<DetalleVenta> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetalleVenta> detalles) {
        this.detalles = detalles;
    }

    public double getMontoTotal() {
        return montoTotal;
    }

    public void setMontoTotal(double montoTotal) {
        this.montoTotal = montoTotal;
    }

    public double getMontoEfectivo() {
        return montoEfectivo;
    }

    public void setMontoEfectivo(double montoEfectivo) {
        this.montoEfectivo = montoEfectivo;
    }

    public double getMontoCredito() {
        return montoCredito;
    }

    public void setMontoCredito(double montoCredito) {
        this.montoCredito = montoCredito;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void agregarDetalle(DetalleVenta detalle) {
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
        for (DetalleVenta detalle : this.detalles) {
            this.montoTotal += detalle.getSubtotal();
        }
    }

    public void registrarPago(double monto, String tipo) {
        if ("EFECTIVO".equalsIgnoreCase(tipo)) {
            this.montoEfectivo += monto;
        } else if ("CREDITO".equalsIgnoreCase(tipo)) {
            this.montoCredito += monto;
        }
    }

    public boolean estaCompleta() {
        return (this.montoEfectivo + this.montoCredito) >= this.montoTotal;
    }

    public void finalizarVenta() {
        if (estaCompleta()) {
            this.estado = "COMPLETADA";
        }
    }

    @Override
    public String toString() {
        return "Venta{" +
                "idVenta=" + idVenta +
                ", idCliente=" + idCliente +
                ", fechaVenta=" + fechaVenta +
                ", montoTotal=" + montoTotal +
                ", estado='" + estado + '\'' +
                '}';
    }
}

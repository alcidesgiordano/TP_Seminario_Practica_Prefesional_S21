package com.despensa.modelo;

import java.time.LocalDate;

public class Deuda {
    private int idDeuda;
    private int idCliente;
    private int idVenta;
    private double montoOriginal;
    private double montoPendiente;
    private LocalDate fechaCreacion;
    private LocalDate fechaVencimiento;
    private String estado;

    public Deuda() {
    }

    public Deuda(int idCliente, int idVenta, double monto, LocalDate fechaVencimiento) {
        this.idCliente = idCliente;
        this.idVenta = idVenta;
        this.montoOriginal = monto;
        this.montoPendiente = monto;
        this.fechaCreacion = LocalDate.now();
        this.fechaVencimiento = fechaVencimiento;
        this.estado = "PENDIENTE";
    }

    public Deuda(int idDeuda, int idCliente, int idVenta, double montoOriginal,
                 double montoPendiente, LocalDate fechaCreacion, LocalDate fechaVencimiento, String estado) {
        this.idDeuda = idDeuda;
        this.idCliente = idCliente;
        this.idVenta = idVenta;
        this.montoOriginal = montoOriginal;
        this.montoPendiente = montoPendiente;
        this.fechaCreacion = fechaCreacion;
        this.fechaVencimiento = fechaVencimiento;
        this.estado = estado;
    }

    public int getIdDeuda() {
        return idDeuda;
    }

    public void setIdDeuda(int idDeuda) {
        this.idDeuda = idDeuda;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public int getIdVenta() {
        return idVenta;
    }

    public void setIdVenta(int idVenta) {
        this.idVenta = idVenta;
    }

    public double getMontoOriginal() {
        return montoOriginal;
    }

    public void setMontoOriginal(double montoOriginal) {
        this.montoOriginal = montoOriginal;
    }

    public double getMontoPendiente() {
        return montoPendiente;
    }

    public void setMontoPendiente(double montoPendiente) {
        this.montoPendiente = montoPendiente;
    }

    public LocalDate getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDate fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public LocalDate getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(LocalDate fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void registrarPago(double monto) {
        if (monto > 0 && monto <= this.montoPendiente) {
            this.montoPendiente -= monto;
            if (this.montoPendiente == 0) {
                this.estado = "PAGADA";
            }
        }
    }

    public boolean estaVencida() {
        return LocalDate.now().isAfter(this.fechaVencimiento) && "PENDIENTE".equals(this.estado);
    }

    public double calcularInteres(double tasaDiaria) {
        if (estaVencida()) {
            long diasVencidos = java.time.temporal.ChronoUnit.DAYS.between(this.fechaVencimiento, LocalDate.now());
            return this.montoPendiente * tasaDiaria * diasVencidos;
        }
        return 0.0;
    }

    @Override
    public String toString() {
        return "Deuda{" +
                "idDeuda=" + idDeuda +
                ", idCliente=" + idCliente +
                ", montoOriginal=" + montoOriginal +
                ", montoPendiente=" + montoPendiente +
                ", estado='" + estado + '\'' +
                '}';
    }
}

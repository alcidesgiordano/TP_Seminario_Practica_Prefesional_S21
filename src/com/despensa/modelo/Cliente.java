package com.despensa.modelo;

import java.time.LocalDate;

public class Cliente extends Persona {
    private int idCliente;
    private String direccion;
    private String ciudad;
    private String codigoPostal;
    private LocalDate fechaRegistro;
    private double deudaTotal;
    private boolean activo;

    public Cliente() {
    }

    public Cliente(String nombre, String apellido, String email, String telefono,
                   String direccion, String ciudad, String codigoPostal) {
        super(nombre, apellido, email, telefono);
        this.direccion = direccion;
        this.ciudad = ciudad;
        this.codigoPostal = codigoPostal;
        this.fechaRegistro = LocalDate.now();
        this.deudaTotal = 0.0;
        this.activo = true;
    }

    public Cliente(int idCliente, String nombre, String apellido, String email,
                   String telefono, String direccion, String ciudad, String codigoPostal,
                   LocalDate fechaRegistro, double deudaTotal, boolean activo) {
        super(nombre, apellido, email, telefono);
        this.idCliente = idCliente;
        this.direccion = direccion;
        this.ciudad = ciudad;
        this.codigoPostal = codigoPostal;
        this.fechaRegistro = fechaRegistro;
        this.deudaTotal = deudaTotal;
        this.activo = activo;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getCodigoPostal() {
        return codigoPostal;
    }

    public void setCodigoPostal(String codigoPostal) {
        this.codigoPostal = codigoPostal;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public double getDeudaTotal() {
        return deudaTotal;
    }

    public void setDeudaTotal(double deudaTotal) {
        this.deudaTotal = deudaTotal;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public void agregarDeuda(double monto) {
        if (monto > 0) {
            this.deudaTotal += monto;
        }
    }

    public void pagarDeuda(double monto) {
        if (monto > 0 && monto <= this.deudaTotal) {
            this.deudaTotal -= monto;
        }
    }

    public boolean tieneDeuda() {
        return this.deudaTotal > 0;
    }

    @Override
    public String getTipoEntidad() {
        return "Cliente";
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "idCliente=" + idCliente +
                ", nombre='" + getNombre() + '\'' +
                ", apellido='" + getApellido() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", telefono='" + getTelefono() + '\'' +
                ", ciudad='" + ciudad + '\'' +
                ", deudaTotal=" + deudaTotal +
                ", activo=" + activo +
                '}';
    }
}

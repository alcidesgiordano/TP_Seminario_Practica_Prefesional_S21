package com.despensa.servicio;

import com.despensa.modelo.Deuda;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class GestorDeudas {
    private List<Deuda> deudas;
    private int proximoId;

    public GestorDeudas() {
        this.deudas = new ArrayList<>();
        this.proximoId = 1;
    }

    public void registrarDeuda(Deuda deuda) {
        if (deuda == null) {
            throw new IllegalArgumentException("La deuda no puede ser nula");
        }
        deuda.setIdDeuda(proximoId++);
        this.deudas.add(deuda);
    }

    public Deuda obtenerDeuda(int idDeuda) {
        for (Deuda d : this.deudas) {
            if (d.getIdDeuda() == idDeuda) {
                return d;
            }
        }
        return null;
    }

    public List<Deuda> obtenerDeudasPorCliente(int idCliente) {
        List<Deuda> resultado = new ArrayList<>();
        for (Deuda d : this.deudas) {
            if (d.getIdCliente() == idCliente) {
                resultado.add(d);
            }
        }
        return resultado;
    }

    public List<Deuda> obtenerDeudasPendientes() {
        List<Deuda> resultado = new ArrayList<>();
        for (Deuda d : this.deudas) {
            if ("PENDIENTE".equals(d.getEstado())) {
                resultado.add(d);
            }
        }
        return resultado;
    }

    public List<Deuda> obtenerDeudasVencidas() {
        List<Deuda> resultado = new ArrayList<>();
        for (Deuda d : this.deudas) {
            if (d.estaVencida()) {
                resultado.add(d);
            }
        }
        return resultado;
    }

    public List<Deuda> obtenerDeudasPorEstado(String estado) {
        List<Deuda> resultado = new ArrayList<>();
        for (Deuda d : this.deudas) {
            if (d.getEstado().equalsIgnoreCase(estado)) {
                resultado.add(d);
            }
        }
        return resultado;
    }

    public void registrarPago(int idDeuda, double monto) {
        Deuda d = obtenerDeuda(idDeuda);
        if (d != null) {
            d.registrarPago(monto);
        }
    }

    public int obtenerCantidadDeudas() {
        return this.deudas.size();
    }

    public double obtenerMontoTotalDeudas() {
        double total = 0.0;
        for (Deuda d : this.deudas) {
            if ("PENDIENTE".equals(d.getEstado())) {
                total += d.getMontoPendiente();
            }
        }
        return total;
    }

    public double obtenerMontoTotalDeudasVencidas() {
        double total = 0.0;
        for (Deuda d : this.deudas) {
            if (d.estaVencida()) {
                total += d.getMontoPendiente();
            }
        }
        return total;
    }

    public List<Deuda> obtenerTodasDeudas() {
        return new ArrayList<>(this.deudas);
    }
}

package com.despensa.servicio;

import com.despensa.modelo.Venta;
import com.despensa.modelo.DetalleVenta;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class GestorVentas {
    private List<Venta> ventas;
    private int proximoId;

    public GestorVentas() {
        this.ventas = new ArrayList<>();
        this.proximoId = 1;
    }

    public void registrarVenta(Venta venta) {
        if (venta == null) {
            throw new IllegalArgumentException("La venta no puede ser nula");
        }
        venta.setIdVenta(proximoId++);
        this.ventas.add(venta);
    }

    public Venta obtenerVenta(int idVenta) {
        for (Venta v : this.ventas) {
            if (v.getIdVenta() == idVenta) {
                return v;
            }
        }
        return null;
    }

    public List<Venta> obtenerVentasPorCliente(int idCliente) {
        List<Venta> resultado = new ArrayList<>();
        for (Venta v : this.ventas) {
            if (v.getIdCliente() == idCliente) {
                resultado.add(v);
            }
        }
        return resultado;
    }

    public List<Venta> obtenerVentasPorEstado(String estado) {
        List<Venta> resultado = new ArrayList<>();
        for (Venta v : this.ventas) {
            if (v.getEstado().equalsIgnoreCase(estado)) {
                resultado.add(v);
            }
        }
        return resultado;
    }

    public List<Venta> obtenerVentasEntreFechas(LocalDateTime fechaInicio, LocalDateTime fechaFin) {
        List<Venta> resultado = new ArrayList<>();
        for (Venta v : this.ventas) {
            if (v.getFechaVenta().isAfter(fechaInicio) && v.getFechaVenta().isBefore(fechaFin)) {
                resultado.add(v);
            }
        }
        return resultado;
    }

    public void agregarDetalleVenta(int idVenta, DetalleVenta detalle) {
        Venta v = obtenerVenta(idVenta);
        if (v != null) {
            v.agregarDetalle(detalle);
        }
    }

    public void finalizarVenta(int idVenta) {
        Venta v = obtenerVenta(idVenta);
        if (v != null) {
            v.finalizarVenta();
        }
    }

    public int obtenerCantidadVentas() {
        return this.ventas.size();
    }

    public double obtenerMontoTotalVentas() {
        double total = 0.0;
        for (Venta v : this.ventas) {
            if ("COMPLETADA".equals(v.getEstado())) {
                total += v.getMontoTotal();
            }
        }
        return total;
    }

    public double obtenerMontoTotalVentasEfectivo() {
        double total = 0.0;
        for (Venta v : this.ventas) {
            if ("COMPLETADA".equals(v.getEstado())) {
                total += v.getMontoEfectivo();
            }
        }
        return total;
    }

    public double obtenerMontoTotalVentasCredito() {
        double total = 0.0;
        for (Venta v : this.ventas) {
            if ("COMPLETADA".equals(v.getEstado())) {
                total += v.getMontoCredito();
            }
        }
        return total;
    }

    public List<Venta> obtenerTodasVentas() {
        return new ArrayList<>(this.ventas);
    }
}

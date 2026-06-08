package com.despensa.servicio;

import com.despensa.modelo.Producto;
import java.util.ArrayList;
import java.util.List;

public class GestorProductos {
    private List<Producto> productos;
    private int proximoId;

    public GestorProductos() {
        this.productos = new ArrayList<>();
        this.proximoId = 1;
    }

    public void agregarProducto(Producto producto) {
        if (producto == null) {
            throw new IllegalArgumentException("El producto no puede ser nulo");
        }
        if (existeProducto(producto.getCodigoBarras())) {
            throw new IllegalArgumentException("Ya existe un producto con ese código de barras");
        }
        producto.setIdProducto(proximoId++);
        this.productos.add(producto);
    }

    public Producto obtenerProducto(int idProducto) {
        for (Producto p : this.productos) {
            if (p.getIdProducto() == idProducto) {
                return p;
            }
        }
        return null;
    }

    public Producto obtenerProductoPorCodigo(String codigoBarras) {
        for (Producto p : this.productos) {
            if (p.getCodigoBarras().equals(codigoBarras)) {
                return p;
            }
        }
        return null;
    }

    public List<Producto> obtenerProductosPorCategoria(String categoria) {
        List<Producto> resultado = new ArrayList<>();
        for (Producto p : this.productos) {
            if (p.getCategoria().equalsIgnoreCase(categoria) && p.isActivo()) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    public List<Producto> obtenerProductosActivos() {
        List<Producto> resultado = new ArrayList<>();
        for (Producto p : this.productos) {
            if (p.isActivo()) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    public List<Producto> obtenerProductosConBajoStock() {
        List<Producto> resultado = new ArrayList<>();
        for (Producto p : this.productos) {
            if (p.necesitaReorden() && p.isActivo()) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    public void actualizarProducto(Producto producto) {
        for (int i = 0; i < this.productos.size(); i++) {
            if (this.productos.get(i).getIdProducto() == producto.getIdProducto()) {
                this.productos.set(i, producto);
                return;
            }
        }
    }

    public void desactivarProducto(int idProducto) {
        Producto p = obtenerProducto(idProducto);
        if (p != null) {
            p.setActivo(false);
        }
    }

    public boolean existeProducto(String codigoBarras) {
        return obtenerProductoPorCodigo(codigoBarras) != null;
    }

    public int obtenerCantidadProductos() {
        return this.productos.size();
    }

    public double obtenerValorTotalInventario() {
        double total = 0.0;
        for (Producto p : this.productos) {
            if (p.isActivo()) {
                total += p.calcularValorTotal();
            }
        }
        return total;
    }

    public List<Producto> obtenerTodosProductos() {
        return new ArrayList<>(this.productos);
    }
}

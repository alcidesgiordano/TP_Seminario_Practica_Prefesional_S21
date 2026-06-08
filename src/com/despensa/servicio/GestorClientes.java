package com.despensa.servicio;

import com.despensa.modelo.Cliente;
import java.util.ArrayList;
import java.util.List;

public class GestorClientes {
    private List<Cliente> clientes;
    private int proximoId;

    public GestorClientes() {
        this.clientes = new ArrayList<>();
        this.proximoId = 1;
    }

    public void agregarCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("El cliente no puede ser nulo");
        }
        if (existeCliente(cliente.getEmail())) {
            throw new IllegalArgumentException("Ya existe un cliente con ese email");
        }
        cliente.setIdCliente(proximoId++);
        this.clientes.add(cliente);
    }

    public Cliente obtenerCliente(int idCliente) {
        for (Cliente c : this.clientes) {
            if (c.getIdCliente() == idCliente) {
                return c;
            }
        }
        return null;
    }

    public Cliente obtenerClientePorEmail(String email) {
        for (Cliente c : this.clientes) {
            if (c.getEmail().equalsIgnoreCase(email)) {
                return c;
            }
        }
        return null;
    }

    public List<Cliente> obtenerClientesActivos() {
        List<Cliente> resultado = new ArrayList<>();
        for (Cliente c : this.clientes) {
            if (c.isActivo()) {
                resultado.add(c);
            }
        }
        return resultado;
    }

    public List<Cliente> obtenerClientesConDeuda() {
        List<Cliente> resultado = new ArrayList<>();
        for (Cliente c : this.clientes) {
            if (c.tieneDeuda() && c.isActivo()) {
                resultado.add(c);
            }
        }
        return resultado;
    }

    public List<Cliente> obtenerClientesPorCiudad(String ciudad) {
        List<Cliente> resultado = new ArrayList<>();
        for (Cliente c : this.clientes) {
            if (c.getCiudad().equalsIgnoreCase(ciudad) && c.isActivo()) {
                resultado.add(c);
            }
        }
        return resultado;
    }

    public void actualizarCliente(Cliente cliente) {
        for (int i = 0; i < this.clientes.size(); i++) {
            if (this.clientes.get(i).getIdCliente() == cliente.getIdCliente()) {
                this.clientes.set(i, cliente);
                return;
            }
        }
    }

    public void desactivarCliente(int idCliente) {
        Cliente c = obtenerCliente(idCliente);
        if (c != null) {
            c.setActivo(false);
        }
    }

    public boolean existeCliente(String email) {
        return obtenerClientePorEmail(email) != null;
    }

    public int obtenerCantidadClientes() {
        return this.clientes.size();
    }

    public double obtenerDeudaTotalClientes() {
        double total = 0.0;
        for (Cliente c : this.clientes) {
            if (c.isActivo()) {
                total += c.getDeudaTotal();
            }
        }
        return total;
    }

    public List<Cliente> obtenerTodosClientes() {
        return new ArrayList<>(this.clientes);
    }
}

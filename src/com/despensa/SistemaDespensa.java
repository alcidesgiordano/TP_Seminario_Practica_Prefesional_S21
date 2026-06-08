package com.despensa;

import com.despensa.modelo.*;
import com.despensa.servicio.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SistemaDespensa {
    private GestorProductos gestorProductos;
    private GestorClientes gestorClientes;
    private GestorVentas gestorVentas;
    private GestorDeudas gestorDeudas;
    private Usuario usuarioSistema;

    public SistemaDespensa() {
        this.gestorProductos = new GestorProductos();
        this.gestorClientes = new GestorClientes();
        this.gestorVentas = new GestorVentas();
        this.gestorDeudas = new GestorDeudas();
        this.usuarioSistema = new Usuario("Admin", "Sistema", "admin@despensa.com", "0000000000", "admin", "admin", "GERENTE");
    }

    public void inicializarDatos() {
        System.out.println("=== Inicializando Sistema de Despensa Punto y Aparte ===\n");

        agregarProductosEjemplo();
        agregarClientesEjemplo();
        realizarVentasEjemplo();
        registrarDeudasEjemplo();
    }

    private void agregarProductosEjemplo() {
        System.out.println("--- Agregando Productos ---");

        Producto p1 = new Producto("Leche Descremada", "Leche descremada 1L", "7790000000001",
                                   85.50, 50, 10, "Lácteos", "Lácteos SA");
        Producto p2 = new Producto("Pan Integral", "Pan integral 500g", "7790000000002",
                                   45.00, 30, 5, "Panadería", "Panadería Local");
        Producto p3 = new Producto("Queso Fresco", "Queso fresco 250g", "7790000000003",
                                   120.00, 20, 5, "Lácteos", "Lácteos SA");
        Producto p4 = new Producto("Aceite de Oliva", "Aceite de oliva 500ml", "7790000000004",
                                   250.00, 15, 3, "Aceites", "Importadora");
        Producto p5 = new Producto("Arroz Blanco", "Arroz blanco 1kg", "7790000000005",
                                   65.00, 100, 20, "Granos", "Distribuidora Nacional");

        gestorProductos.agregarProducto(p1);
        gestorProductos.agregarProducto(p2);
        gestorProductos.agregarProducto(p3);
        gestorProductos.agregarProducto(p4);
        gestorProductos.agregarProducto(p5);

        System.out.println("✓ " + gestorProductos.obtenerCantidadProductos() + " productos agregados\n");
    }

    private void agregarClientesEjemplo() {
        System.out.println("--- Agregando Clientes ---");

        Cliente c1 = new Cliente("Juan", "García", "juan.garcia@email.com", "3512345678",
                                 "Calle Principal 123", "Salsipuedes", "5000");
        Cliente c2 = new Cliente("María", "López", "maria.lopez@email.com", "3512345679",
                                 "Avenida Central 456", "Salsipuedes", "5000");
        Cliente c3 = new Cliente("Carlos", "Martínez", "carlos.martinez@email.com", "3512345680",
                                 "Calle Secundaria 789", "Salsipuedes", "5000");

        gestorClientes.agregarCliente(c1);
        gestorClientes.agregarCliente(c2);
        gestorClientes.agregarCliente(c3);

        System.out.println("✓ " + gestorClientes.obtenerCantidadClientes() + " clientes agregados\n");
    }

    private void realizarVentasEjemplo() {
        System.out.println("--- Realizando Ventas ---");

        Venta v1 = new Venta(1, 1);
        v1.agregarDetalle(new DetalleVenta(1, 2, 85.50));
        v1.agregarDetalle(new DetalleVenta(2, 1, 45.00));
        v1.registrarPago(216.00, "EFECTIVO");
        v1.finalizarVenta();
        gestorVentas.registrarVenta(v1);

        Venta v2 = new Venta(2, 1);
        v2.agregarDetalle(new DetalleVenta(3, 1, 120.00));
        v2.agregarDetalle(new DetalleVenta(5, 2, 65.00));
        v2.registrarPago(250.00, "CREDITO");
        v2.finalizarVenta();
        gestorVentas.registrarVenta(v2);

        System.out.println("✓ " + gestorVentas.obtenerCantidadVentas() + " ventas registradas");
        System.out.println("✓ Monto total en efectivo: $" + gestorVentas.obtenerMontoTotalVentasEfectivo());
        System.out.println("✓ Monto total en crédito: $" + gestorVentas.obtenerMontoTotalVentasCredito() + "\n");
    }

    private void registrarDeudasEjemplo() {
        System.out.println("--- Registrando Deudas ---");

        Deuda d1 = new Deuda(2, 2, 250.00, LocalDate.now().plusDays(30));
        gestorDeudas.registrarDeuda(d1);

        System.out.println("✓ " + gestorDeudas.obtenerCantidadDeudas() + " deuda(s) registrada(s)");
        System.out.println("✓ Monto total de deudas: $" + gestorDeudas.obtenerMontoTotalDeudas() + "\n");
    }

    public void mostrarReporte() {
        System.out.println("\n=== REPORTE DEL SISTEMA ===\n");

        System.out.println("--- INVENTARIO ---");
        System.out.println("Total de productos: " + gestorProductos.obtenerCantidadProductos());
        System.out.println("Valor total del inventario: $" + gestorProductos.obtenerValorTotalInventario());
        System.out.println("Productos con bajo stock: " + gestorProductos.obtenerProductosConBajoStock().size());

        System.out.println("\n--- CLIENTES ---");
        System.out.println("Total de clientes: " + gestorClientes.obtenerCantidadClientes());
        System.out.println("Clientes con deuda: " + gestorClientes.obtenerClientesConDeuda().size());

        System.out.println("\n--- VENTAS ---");
        System.out.println("Total de ventas: " + gestorVentas.obtenerCantidadVentas());
        System.out.println("Monto total vendido: $" + gestorVentas.obtenerMontoTotalVentas());
        System.out.println("Ventas en efectivo: $" + gestorVentas.obtenerMontoTotalVentasEfectivo());
        System.out.println("Ventas en crédito: $" + gestorVentas.obtenerMontoTotalVentasCredito());

        System.out.println("\n--- DEUDAS ---");
        System.out.println("Total de deudas: " + gestorDeudas.obtenerCantidadDeudas());
        System.out.println("Monto total de deudas: $" + gestorDeudas.obtenerMontoTotalDeudas());
        System.out.println("Deudas vencidas: " + gestorDeudas.obtenerDeudasVencidas().size());

        System.out.println("\n=== FIN DEL REPORTE ===\n");
    }

    public void mostrarPersonasSistema() {
        List<Persona> personas = new ArrayList<>();
        personas.add(usuarioSistema);
        personas.addAll(gestorClientes.obtenerTodosClientes());

        System.out.println("\n=== PERSONAS DEL SISTEMA ===");
        for (Persona persona : personas) {
            System.out.println(persona.getTipoEntidad() + " - " + persona.getNombreCompleto() + " - " + persona.getEmail());
        }
        System.out.println();
    }

    public void buscarProductoPorCodigo(Scanner scanner) {
        System.out.print("Ingrese código de barras: ");
        String codigo = scanner.nextLine();
        Producto producto = gestorProductos.obtenerProductoPorCodigo(codigo);
        if (producto != null) {
            System.out.println("Producto encontrado: " + producto);
        } else {
            System.out.println("No se encontró producto con ese código.");
        }
        System.out.println();
    }

    private int leerOpcion(Scanner scanner) {
        if (!scanner.hasNextLine()) {
            return -2;
        }
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Debe ingresar un número entero válido.");
            return -1;
        }
    }

    private void mostrarMenu() {
        System.out.println("=== MENÚ SISTEMA DESPENSA ===");
        System.out.println("1. Inicializar datos de ejemplo");
        System.out.println("2. Mostrar reporte");
        System.out.println("3. Mostrar personas del sistema (polimorfismo)");
        System.out.println("4. Buscar producto por código");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");
    }

    public void ejecutar() {
        Scanner scanner = new Scanner(System.in);
        boolean continuar = true;

        while (continuar) {
            mostrarMenu();
            int opcion = leerOpcion(scanner);

            try {
                switch (opcion) {
                    case 1:
                        inicializarDatos();
                        break;
                    case 2:
                        mostrarReporte();
                        break;
                    case 3:
                        mostrarPersonasSistema();
                        break;
                    case 4:
                        buscarProductoPorCodigo(scanner);
                        break;
                    case 0:
                        continuar = false;
                        System.out.println("Saliendo del sistema...");
                        break;
                    case -2:
                        continuar = false;
                        System.out.println("No hay entrada disponible. Cerrando el sistema...");
                        break;
                    default:
                        System.out.println("Opción inválida. Intente nuevamente.");
                        break;
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Error de validación: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error inesperado: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        SistemaDespensa sistema = new SistemaDespensa();
        sistema.ejecutar();
    }
}

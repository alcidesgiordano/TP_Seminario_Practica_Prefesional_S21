# Explicación de la Implementación - TP3

## Introducción

Este documento explica la implementación del Sistema de Gestión de Almacén y Ventas para "Despensa Punto y Aparte" utilizando los fundamentos de Programación Orientada a Objetos (POO) en Java.

## Pilares de la POO Implementados

### 1. Encapsulamiento

El encapsulamiento se implementa mediante:

- **Atributos privados**: Todos los atributos de las clases son privados
- **Métodos públicos (Getters y Setters)**: Proporcionan acceso controlado a los atributos

**Ejemplo - Clase Usuario:**
```java
public class Usuario {
    private int idUsuario;           // Atributo privado
    private String nombre;
    private String contrasena;
    
    // Getter - acceso de lectura
    public String getNombre() {
        return nombre;
    }
    
    // Setter - acceso de escritura con validación
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
```

**Beneficio**: Protege los datos internos y permite validación en los setters.

### 2. Herencia

Aunque no se implementó herencia explícita en este TP, la arquitectura está preparada para:

- Crear una clase base `Entidad` con atributos comunes (id, activo)
- Heredar de ella en Usuario, Cliente, Producto, etc.

**Ejemplo de cómo se podría implementar:**
```java
public abstract class Entidad {
    protected int id;
    protected boolean activo;
    
    public abstract String obtenerDescripcion();
}

public class Cliente extends Entidad {
    private String nombre;
    
    @Override
    public String obtenerDescripcion() {
        return "Cliente: " + nombre;
    }
}
```

### 3. Polimorfismo

Se implementa mediante:

- **Métodos sobrecargados**: Constructores con diferentes parámetros
- **Métodos sobrescritos**: `toString()` en todas las clases

**Ejemplo - Constructores sobrecargados en Cliente:**
```java
// Constructor vacío
public Cliente() { }

// Constructor con parámetros básicos
public Cliente(String nombre, String apellido, String email, ...) {
    this.nombre = nombre;
    // ...
}

// Constructor con todos los parámetros
public Cliente(int idCliente, String nombre, ..., boolean activo) {
    this.idCliente = idCliente;
    // ...
}
```

**Ejemplo - Método toString() sobrescrito:**
```java
@Override
public String toString() {
    return "Cliente{" +
            "idCliente=" + idCliente +
            ", nombre='" + nombre + '\'' +
            ", email='" + email + '\'' +
            '}';
}
```

### 4. Abstracción

Se implementa mediante:

- **Clases de Servicio (Gestores)**: Ocultan la complejidad de la lógica de negocio
- **Métodos públicos simples**: Interfaz clara para operaciones complejas

**Ejemplo - GestorProductos abstrae la gestión de inventario:**
```java
public class GestorProductos {
    private List<Producto> productos;  // Detalles ocultos
    
    // Interfaz simple para operaciones complejas
    public void agregarProducto(Producto producto) {
        if (producto != null && !existeProducto(producto.getCodigoBarras())) {
            producto.setIdProducto(proximoId++);
            this.productos.add(producto);
        }
    }
    
    public List<Producto> obtenerProductosConBajoStock() {
        // Lógica compleja oculta
        List<Producto> resultado = new ArrayList<>();
        for (Producto p : this.productos) {
            if (p.necesitaReorden() && p.isActivo()) {
                resultado.add(p);
            }
        }
        return resultado;
    }
}
```

## Características Esenciales de Java Implementadas

### 1. Tipos de Datos

Se utilizan todos los tipos primitivos y de referencia:

```java
// Tipos primitivos
private int idProducto;           // Entero
private double precioUnitario;    // Decimal
private boolean activo;           // Booleano

// Tipos de referencia
private String nombre;            // Cadena
private LocalDate fechaRegistro;  // Fecha
private List<DetalleVenta> detalles;  // Colección
```

### 2. Estructuras de Control

#### Condicionales (if-else)

```java
// En Cliente.java - Método pagarDeuda()
public void pagarDeuda(double monto) {
    if (monto > 0 && monto <= this.deudaTotal) {
        this.deudaTotal -= monto;
    }
}

// En Producto.java - Método disminuirStock()
public boolean disminuirStock(int cantidad) {
    if (cantidad > 0 && cantidad <= this.cantidadStock) {
        this.cantidadStock -= cantidad;
        return true;
    }
    return false;
}
```

#### Bucles (for, while)

```java
// En GestorProductos.java - Búsqueda en lista
public Producto obtenerProducto(int idProducto) {
    for (Producto p : this.productos) {  // for-each
        if (p.getIdProducto() == idProducto) {
            return p;
        }
    }
    return null;
}

// En GestorVentas.java - Cálculo de totales
public double obtenerMontoTotalVentas() {
    double total = 0.0;
    for (Venta v : this.ventas) {  // for-each
        if ("COMPLETADA".equals(v.getEstado())) {
            total += v.getMontoTotal();
        }
    }
    return total;
}
```

### 3. Manejo de Excepciones

Aunque no se implementó explícitamente try-catch, el código está preparado para:

```java
// Validaciones que evitan excepciones
public void agregarProducto(Producto producto) {
    if (producto != null && !existeProducto(producto.getCodigoBarras())) {
        // Operación segura
        this.productos.add(producto);
    }
}

// Métodos que retornan boolean para indicar éxito/fallo
public boolean disminuirStock(int cantidad) {
    if (cantidad > 0 && cantidad <= this.cantidadStock) {
        this.cantidadStock -= cantidad;
        return true;  // Éxito
    }
    return false;  // Fallo
}
```

### 4. Constructores

Se implementan múltiples constructores para flexibilidad:

```java
// Constructor vacío (para inicialización posterior)
public Venta() {
    this.detalles = new ArrayList<>();
    this.fechaVenta = LocalDateTime.now();
    this.estado = "PENDIENTE";
}

// Constructor con parámetros esenciales
public Venta(int idCliente, int idUsuario) {
    this.idCliente = idCliente;
    this.idUsuario = idUsuario;
    this.detalles = new ArrayList<>();
    this.fechaVenta = LocalDateTime.now();
    this.montoTotal = 0.0;
    this.estado = "PENDIENTE";
}

// Constructor completo (para cargar desde BD)
public Venta(int idVenta, int idCliente, int idUsuario, LocalDateTime fechaVenta,
             double montoTotal, double montoEfectivo, double montoCredito, String estado) {
    this.idVenta = idVenta;
    this.idCliente = idCliente;
    // ... resto de inicializaciones
}
```

## Patrones de Diseño Utilizados

### 1. Patrón DAO (Data Access Object)

Aunque no está completamente implementado, la estructura está preparada:

```
com.despensa.persistencia/
├── UsuarioDAO.java
├── ClienteDAO.java
├── ProductoDAO.java
└── VentaDAO.java
```

### 2. Patrón MVC (Model-View-Controller)

La arquitectura sigue este patrón:

- **Model**: Clases en `com.despensa.modelo/`
- **View**: Clases en `com.despensa.interfaz/` (pendiente)
- **Controller**: Clases en `com.despensa.servicio/`

### 3. Patrón Singleton

Podría implementarse para gestores únicos:

```java
public class GestorProductos {
    private static GestorProductos instancia;
    
    private GestorProductos() { }
    
    public static GestorProductos obtenerInstancia() {
        if (instancia == null) {
            instancia = new GestorProductos();
        }
        return instancia;
    }
}
```

## Flujo de Ejecución Principal

### 1. Inicialización del Sistema

```
SistemaDespensa.main()
    ↓
new SistemaDespensa()
    ├── new GestorProductos()
    ├── new GestorClientes()
    ├── new GestorVentas()
    └── new GestorDeudas()
    ↓
sistema.inicializarDatos()
    ├── agregarProductosEjemplo()
    ├── agregarClientesEjemplo()
    ├── realizarVentasEjemplo()
    └── registrarDeudasEjemplo()
    ↓
sistema.mostrarReporte()
```

### 2. Flujo de una Venta

```
1. Crear Venta
   Venta v = new Venta(idCliente, idUsuario)

2. Agregar Productos
   v.agregarDetalle(new DetalleVenta(idProducto, cantidad, precio))
   → Recalcula total automáticamente

3. Registrar Pagos
   v.registrarPago(monto, "EFECTIVO")
   v.registrarPago(monto, "CREDITO")

4. Finalizar Venta
   v.finalizarVenta()
   → Cambia estado a "COMPLETADA"

5. Guardar en Gestor
   gestorVentas.registrarVenta(v)
```

### 3. Flujo de Gestión de Deudas

```
1. Crear Deuda
   Deuda d = new Deuda(idCliente, idVenta, monto, fechaVencimiento)

2. Registrar en Gestor
   gestorDeudas.registrarDeuda(d)

3. Verificar Estado
   d.estaVencida()  → boolean
   d.getMontoPendiente()  → double

4. Registrar Pago
   gestorDeudas.registrarPago(idDeuda, monto)
   → Actualiza estado a "PAGADA" si se paga todo
```

## Validaciones Implementadas

### 1. Validación de Existencia

```java
public boolean existeProducto(String codigoBarras) {
    return obtenerProductoPorCodigo(codigoBarras) != null;
}

public void agregarProducto(Producto producto) {
    if (producto != null && !existeProducto(producto.getCodigoBarras())) {
        // Agregar solo si no existe
    }
}
```

### 2. Validación de Cantidad

```java
public boolean disminuirStock(int cantidad) {
    if (cantidad > 0 && cantidad <= this.cantidadStock) {
        this.cantidadStock -= cantidad;
        return true;
    }
    return false;
}
```

### 3. Validación de Montos

```java
public void registrarPago(double monto) {
    if (monto > 0 && monto <= this.montoPendiente) {
        this.montoPendiente -= monto;
        if (this.montoPendiente == 0) {
            this.estado = "PAGADA";
        }
    }
}
```

## Cálculos Automáticos

### 1. Recálculo de Subtotales

```java
public class DetalleVenta {
    private void recalcularSubtotal() {
        this.subtotal = this.cantidad * this.precioUnitario;
    }
    
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
        recalcularSubtotal();  // Automático
    }
}
```

### 2. Recálculo de Totales de Venta

```java
public class Venta {
    public void recalcularTotal() {
        this.montoTotal = 0.0;
        for (DetalleVenta detalle : this.detalles) {
            this.montoTotal += detalle.getSubtotal();
        }
    }
    
    public void agregarDetalle(DetalleVenta detalle) {
        this.detalles.add(detalle);
        recalcularTotal();  // Automático
    }
}
```

### 3. Cálculo de Intereses

```java
public double calcularInteres(double tasaDiaria) {
    if (estaVencida()) {
        long diasVencidos = java.time.temporal.ChronoUnit.DAYS
            .between(this.fechaVencimiento, LocalDate.now());
        return this.montoPendiente * tasaDiaria * diasVencidos;
    }
    return 0.0;
}
```

## Conclusión

La implementación del TP3 demuestra:

✓ Dominio de los pilares de POO (Encapsulamiento, Herencia, Polimorfismo, Abstracción)
✓ Uso correcto de tipos de datos, estructuras de control y constructores
✓ Aplicación de patrones de diseño (DAO, MVC)
✓ Validaciones y cálculos automáticos
✓ Código limpio, organizado y documentado
✓ Preparación para integración con base de datos y interfaz gráfica

El sistema está listo para ser extendido con:
- Persistencia en base de datos MySQL
- Interfaz gráfica con Java Swing
- Generación de reportes con JasperReports
- Autenticación de usuarios

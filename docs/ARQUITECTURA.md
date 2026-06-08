# Arquitectura del Sistema - Despensa Punto y Aparte

## Visión General

El sistema sigue una arquitectura de **tres capas** (3-Tier Architecture) con separación clara de responsabilidades:

```
┌─────────────────────────────────────────────────────────┐
│                  CAPA DE PRESENTACIÓN                    │
│  (Interfaz Gráfica - Java Swing / Web)                  │
│  com.despensa.interfaz.*                                │
└─────────────────────────────────────────────────────────┘
                          ↓
┌─────────────────────────────────────────────────────────┐
│              CAPA DE LÓGICA DE NEGOCIO                   │
│  (Gestores y Servicios)                                 │
│  com.despensa.servicio.*                                │
└─────────────────────────────────────────────────────────┘
                          ↓
┌─────────────────────────────────────────────────────────┐
│                  CAPA DE DATOS                           │
│  (Persistencia - DAO y Base de Datos)                   │
│  com.despensa.persistencia.* + MySQL                    │
└─────────────────────────────────────────────────────────┘
```

## Estructura de Paquetes

```
com.despensa/
├── modelo/                    # Clases de dominio (Entidades)
│   ├── Usuario.java
│   ├── Cliente.java
│   ├── Producto.java
│   ├── Venta.java
│   ├── DetalleVenta.java
│   ├── Deuda.java
│   ├── Proveedor.java
│   ├── Compra.java
│   └── DetalleCompra.java
│
├── servicio/                  # Clases de lógica de negocio
│   ├── GestorProductos.java
│   ├── GestorClientes.java
│   ├── GestorVentas.java
│   ├── GestorDeudas.java
│   └── GestorProveedores.java (próximo)
│
├── persistencia/              # Clases de acceso a datos (DAO)
│   ├── UsuarioDAO.java
│   ├── ClienteDAO.java
│   ├── ProductoDAO.java
│   ├── VentaDAO.java
│   ├── DeudaDAO.java
│   └── ConexionBD.java
│
├── interfaz/                  # Clases de interfaz gráfica
│   ├── VentanaPrincipal.java
│   ├── PanelVentas.java
│   ├── PanelInventario.java
│   ├── PanelClientes.java
│   └── PanelReportes.java
│
├── utilidad/                  # Clases utilitarias
│   ├── Validador.java
│   ├── Formateador.java
│   ├── Generador.java
│   └── Constantes.java
│
└── SistemaDespensa.java       # Clase principal
```

## Capa de Modelo (Dominio)

### Responsabilidades
- Representar entidades del negocio
- Encapsular datos y comportamiento relacionado
- Validar reglas de negocio simples

### Clases Principales

**Entidades Principales:**
- `Usuario`: Usuarios del sistema
- `Cliente`: Clientes de la despensa
- `Producto`: Productos del inventario
- `Proveedor`: Proveedores de productos

**Entidades de Transacciones:**
- `Venta`: Transacciones de venta
- `DetalleVenta`: Líneas de venta
- `Compra`: Compras a proveedores
- `DetalleCompra`: Líneas de compra

**Entidades de Crédito:**
- `Deuda`: Deudas de clientes
- `PagoDeuda`: Pagos de deudas

### Relaciones

```
Usuario (1) ──────────── (N) Venta
Usuario (1) ──────────── (N) Compra

Cliente (1) ──────────── (N) Venta
Cliente (1) ──────────── (N) Deuda

Producto (1) ──────────── (N) DetalleVenta
Producto (1) ──────────── (N) DetalleCompra

Venta (1) ──────────── (N) DetalleVenta
Venta (1) ──────────── (N) Deuda

Compra (1) ──────────── (N) DetalleCompra

Proveedor (1) ──────────── (N) Compra
Proveedor (1) ──────────── (N) Producto

Deuda (1) ──────────── (N) PagoDeuda
```

## Capa de Servicio (Lógica de Negocio)

### Responsabilidades
- Implementar reglas de negocio complejas
- Coordinar operaciones entre múltiples entidades
- Gestionar transacciones
- Validar datos antes de persistir

### Gestores Principales

**GestorProductos**
```
Responsabilidades:
- CRUD de productos
- Búsqueda por código, categoría
- Gestión de stock
- Cálculo de valor total del inventario
- Identificación de productos con bajo stock
```

**GestorClientes**
```
Responsabilidades:
- CRUD de clientes
- Búsqueda por email, ciudad
- Gestión de deudas de clientes
- Cálculo de deuda total
- Identificación de clientes con deuda
```

**GestorVentas**
```
Responsabilidades:
- Registro de ventas
- Búsqueda de ventas por cliente, fecha, estado
- Cálculo de totales de ventas
- Separación de ventas en efectivo/crédito
- Finalización de ventas
```

**GestorDeudas**
```
Responsabilidades:
- Registro de deudas
- Búsqueda de deudas por cliente, estado
- Registro de pagos
- Cálculo de intereses
- Identificación de deudas vencidas
```

## Capa de Persistencia (Datos)

### Responsabilidades
- Acceso a la base de datos
- Mapeo objeto-relacional
- Transacciones con la BD
- Caché de datos (próximo)

### Patrón DAO

Cada entidad tendrá su DAO:

```java
public interface DAO<T> {
    void crear(T entidad);
    T obtener(int id);
    List<T> obtenerTodos();
    void actualizar(T entidad);
    void eliminar(int id);
}

public class ClienteDAO implements DAO<Cliente> {
    // Implementación específica para Cliente
}
```

### Conexión a Base de Datos

```java
public class ConexionBD {
    private static Connection conexion;
    
    public static Connection obtenerConexion() {
        // Implementar patrón Singleton
    }
    
    public static void cerrarConexion() {
        // Cerrar conexión
    }
}
```

## Capa de Presentación (Interfaz)

### Responsabilidades
- Mostrar datos al usuario
- Capturar entrada del usuario
- Validar entrada en cliente
- Llamar a servicios de negocio

### Componentes Principales

**VentanaPrincipal**
- Menú principal
- Navegación entre módulos
- Gestión de sesión

**PanelVentas**
- Crear venta
- Agregar productos
- Registrar pagos
- Finalizar venta

**PanelInventario**
- Consultar productos
- Actualizar stock
- Crear compras
- Ver productos con bajo stock

**PanelClientes**
- CRUD de clientes
- Consultar deudas
- Registrar pagos

**PanelReportes**
- Generar reportes
- Filtrar por fechas
- Exportar datos

## Flujo de Datos

### Ejemplo: Realizar una Venta

```
1. Usuario (Presentación)
   └─> Ingresa datos de venta
   
2. VentanaPrincipal (Presentación)
   └─> Valida entrada
   └─> Llama a GestorVentas.registrarVenta()
   
3. GestorVentas (Servicio)
   └─> Valida reglas de negocio
   └─> Calcula totales
   └─> Llama a VentaDAO.crear()
   └─> Llama a ProductoDAO.actualizar() (stock)
   └─> Llama a ClienteDAO.actualizar() (deuda)
   
4. DAO (Persistencia)
   └─> Ejecuta SQL INSERT/UPDATE
   └─> Retorna resultado
   
5. GestorVentas (Servicio)
   └─> Retorna venta creada
   
6. VentanaPrincipal (Presentación)
   └─> Muestra confirmación
```

## Patrones de Diseño

### 1. Patrón DAO (Data Access Object)
- Abstrae acceso a datos
- Facilita cambio de BD
- Centraliza lógica SQL

### 2. Patrón MVC (Model-View-Controller)
- Separación de responsabilidades
- Facilita testing
- Mejora mantenibilidad

### 3. Patrón Singleton
- Instancia única de gestores
- Acceso global controlado
- Ejemplo: ConexionBD

### 4. Patrón Factory
- Creación de objetos complejos
- Ejemplo: Generador de reportes

### 5. Patrón Observer
- Notificación de cambios
- Ejemplo: Actualización de vistas

## Dependencias

```
Presentación
    ↓
Servicio
    ↓
Modelo
    ↓
Persistencia
    ↓
Base de Datos
```

**Regla**: Las capas superiores dependen de las inferiores, nunca al revés.

## Seguridad

### Validaciones
- Entrada de usuario validada en presentación
- Validaciones de negocio en servicio
- Validaciones de BD en persistencia

### Autenticación
- Login de usuario
- Roles (VENDEDOR, GERENTE)
- Control de acceso por rol

### Encriptación
- Contraseñas encriptadas en BD
- Comunicación segura (HTTPS próximo)

## Escalabilidad

### Preparado para:
- Múltiples usuarios concurrentes
- Grandes volúmenes de datos
- Integración con otros sistemas
- Migración a arquitectura distribuida

### Mejoras Futuras:
- Caché de datos
- Índices en BD
- Paginación de resultados
- API REST
- Microservicios

## Testing

### Estructura de Tests

```
test/
├── modelo/
│   ├── ClienteTest.java
│   ├── ProductoTest.java
│   └── VentaTest.java
├── servicio/
│   ├── GestorProductosTest.java
│   ├── GestorClientesTest.java
│   └── GestorVentasTest.java
└── persistencia/
    ├── ClienteDAOTest.java
    └── ProductoDAOTest.java
```

### Ejemplo de Test

```java
@Test
public void testAgregarProducto() {
    GestorProductos gestor = new GestorProductos();
    Producto p = new Producto("Test", "Desc", "001", 100, 10, 5, "Cat", "Prov");
    
    gestor.agregarProducto(p);
    
    assertEquals(1, gestor.obtenerCantidadProductos());
    assertNotNull(gestor.obtenerProducto(1));
}
```

## Conclusión

La arquitectura de tres capas proporciona:
- ✓ Separación clara de responsabilidades
- ✓ Facilidad de mantenimiento
- ✓ Escalabilidad
- ✓ Testabilidad
- ✓ Reutilización de código
- ✓ Flexibilidad para cambios

# Sistema de Gestión de Almacén y Ventas - Despensa Punto y Aparte

## Descripción General

Sistema integral de gestión para "Despensa Punto y Aparte", un almacén minorista ubicado en Salsipuedes, Córdoba, Argentina. El sistema automatiza procesos clave como gestión de inventario, ventas, deudas de clientes y generación de reportes.

## Estructura del Proyecto

```
TP3/
├── src/
│   └── com/despensa/
│       ├── modelo/              # Clases de dominio
│       │   ├── Usuario.java
│       │   ├── Cliente.java
│       │   ├── Producto.java
│       │   ├── Venta.java
│       │   ├── DetalleVenta.java
│       │   ├── Deuda.java
│       │   ├── Proveedor.java
│       │   ├── Compra.java
│       │   └── DetalleCompra.java
│       ├── servicio/            # Clases de lógica de negocio
│       │   ├── GestorProductos.java
│       │   ├── GestorClientes.java
│       │   ├── GestorVentas.java
│       │   └── GestorDeudas.java
│       ├── persistencia/        # Clases de acceso a datos (DAO)
│       ├── interfaz/            # Clases de interfaz gráfica
│       ├── utilidad/            # Clases utilitarias
│       └── SistemaDespensa.java # Clase principal
├── docs/                        # Documentación
├── diagramas/                   # Diagramas UML
├── base_datos/                  # Scripts SQL
└── README.md
```

## Clases de Dominio (Modelo)

### Usuario
Representa un usuario del sistema con roles de Vendedor o Gerente.

**Atributos:**
- `idUsuario`: Identificador único
- `nombre`, `apellido`: Datos personales
- `email`, `telefono`: Contacto
- `usuario`, `contrasena`: Credenciales
- `rol`: Rol en el sistema (VENDEDOR, GERENTE)
- `activo`: Estado del usuario

**Métodos principales:**
- `getNombreCompleto()`: Retorna nombre y apellido
- Getters y setters para todos los atributos

### Cliente
Representa un cliente de la despensa.

**Atributos:**
- `idCliente`: Identificador único
- `nombre`, `apellido`: Datos personales
- `email`, `telefono`: Contacto
- `direccion`, `ciudad`, `codigoPostal`: Ubicación
- `fechaRegistro`: Fecha de registro en el sistema
- `deudaTotal`: Monto total adeudado
- `activo`: Estado del cliente

**Métodos principales:**
- `agregarDeuda(double monto)`: Incrementa la deuda
- `pagarDeuda(double monto)`: Reduce la deuda
- `tieneDeuda()`: Verifica si tiene deuda pendiente
- `getNombreCompleto()`: Retorna nombre completo

### Producto
Representa un producto del inventario.

**Atributos:**
- `idProducto`: Identificador único
- `nombre`, `descripcion`: Información del producto
- `codigoBarras`: Código de barras único
- `precioUnitario`: Precio de venta
- `cantidadStock`: Cantidad disponible
- `cantidadMinima`: Cantidad mínima para reorden
- `categoria`: Categoría del producto
- `proveedor`: Proveedor del producto
- `activo`: Estado del producto

**Métodos principales:**
- `aumentarStock(int cantidad)`: Incrementa el stock
- `disminuirStock(int cantidad)`: Decrementa el stock
- `necesitaReorden()`: Verifica si necesita reorden
- `calcularValorTotal()`: Calcula valor total en stock

### Venta
Representa una transacción de venta.

**Atributos:**
- `idVenta`: Identificador único
- `idCliente`: Cliente que realiza la compra
- `idUsuario`: Usuario que registra la venta
- `fechaVenta`: Fecha y hora de la venta
- `detalles`: Lista de DetalleVenta
- `montoTotal`: Monto total de la venta
- `montoEfectivo`: Monto pagado en efectivo
- `montoCredito`: Monto pagado en crédito
- `estado`: Estado de la venta (PENDIENTE, COMPLETADA)

**Métodos principales:**
- `agregarDetalle(DetalleVenta detalle)`: Agrega un producto a la venta
- `removerDetalle(int indice)`: Remueve un producto
- `recalcularTotal()`: Recalcula el monto total
- `registrarPago(double monto, String tipo)`: Registra un pago
- `estaCompleta()`: Verifica si la venta está pagada
- `finalizarVenta()`: Marca la venta como completada

### DetalleVenta
Representa un producto dentro de una venta.

**Atributos:**
- `idDetalleVenta`: Identificador único
- `idVenta`: Venta a la que pertenece
- `idProducto`: Producto vendido
- `cantidad`: Cantidad vendida
- `precioUnitario`: Precio unitario en el momento de la venta
- `subtotal`: Cantidad × Precio

**Métodos principales:**
- `recalcularSubtotal()`: Recalcula el subtotal automáticamente

### Deuda
Representa una deuda de un cliente.

**Atributos:**
- `idDeuda`: Identificador único
- `idCliente`: Cliente que debe
- `idVenta`: Venta asociada
- `montoOriginal`: Monto original de la deuda
- `montoPendiente`: Monto aún no pagado
- `fechaCreacion`: Fecha de creación
- `fechaVencimiento`: Fecha de vencimiento
- `estado`: Estado (PENDIENTE, PAGADA)

**Métodos principales:**
- `registrarPago(double monto)`: Registra un pago
- `estaVencida()`: Verifica si está vencida
- `calcularInteres(double tasaDiaria)`: Calcula intereses

### Proveedor
Representa un proveedor de productos.

**Atributos:**
- `idProveedor`: Identificador único
- `nombre`: Nombre del proveedor
- `contacto`: Persona de contacto
- `email`, `telefono`: Contacto
- `direccion`, `ciudad`, `codigoPostal`: Ubicación
- `cuit`: CUIT del proveedor
- `activo`: Estado

### Compra
Representa una compra a un proveedor.

**Atributos:**
- `idCompra`: Identificador único
- `idProveedor`: Proveedor
- `idUsuario`: Usuario que registra
- `fechaCompra`: Fecha de la compra
- `detalles`: Lista de DetalleCompra
- `montoTotal`: Monto total
- `estado`: Estado (PENDIENTE, COMPLETADA)
- `numeroFactura`: Número de factura

### DetalleCompra
Representa un producto dentro de una compra.

**Atributos:**
- `idDetalleCompra`: Identificador único
- `idCompra`: Compra a la que pertenece
- `idProducto`: Producto comprado
- `cantidad`: Cantidad comprada
- `precioUnitario`: Precio unitario
- `subtotal`: Cantidad × Precio

## Clases de Servicio (Lógica de Negocio)

### GestorProductos
Gestiona todas las operaciones relacionadas con productos.

**Métodos principales:**
- `agregarProducto(Producto producto)`: Agrega un nuevo producto
- `obtenerProducto(int idProducto)`: Obtiene un producto por ID
- `obtenerProductoPorCodigo(String codigoBarras)`: Busca por código de barras
- `obtenerProductosPorCategoria(String categoria)`: Filtra por categoría
- `obtenerProductosActivos()`: Obtiene solo productos activos
- `obtenerProductosConBajoStock()`: Obtiene productos que necesitan reorden
- `actualizarProducto(Producto producto)`: Actualiza un producto
- `desactivarProducto(int idProducto)`: Desactiva un producto
- `obtenerValorTotalInventario()`: Calcula el valor total del inventario

### GestorClientes
Gestiona todas las operaciones relacionadas con clientes.

**Métodos principales:**
- `agregarCliente(Cliente cliente)`: Agrega un nuevo cliente
- `obtenerCliente(int idCliente)`: Obtiene un cliente por ID
- `obtenerClientePorEmail(String email)`: Busca por email
- `obtenerClientesActivos()`: Obtiene clientes activos
- `obtenerClientesConDeuda()`: Obtiene clientes con deuda pendiente
- `obtenerClientesPorCiudad(String ciudad)`: Filtra por ciudad
- `actualizarCliente(Cliente cliente)`: Actualiza un cliente
- `desactivarCliente(int idCliente)`: Desactiva un cliente
- `obtenerDeudaTotalClientes()`: Calcula deuda total

### GestorVentas
Gestiona todas las operaciones relacionadas con ventas.

**Métodos principales:**
- `registrarVenta(Venta venta)`: Registra una nueva venta
- `obtenerVenta(int idVenta)`: Obtiene una venta por ID
- `obtenerVentasPorCliente(int idCliente)`: Obtiene ventas de un cliente
- `obtenerVentasPorEstado(String estado)`: Filtra por estado
- `obtenerVentasEntreFechas(LocalDateTime, LocalDateTime)`: Filtra por rango de fechas
- `agregarDetalleVenta(int idVenta, DetalleVenta detalle)`: Agrega producto a venta
- `finalizarVenta(int idVenta)`: Finaliza una venta
- `obtenerMontoTotalVentas()`: Calcula total de ventas
- `obtenerMontoTotalVentasEfectivo()`: Calcula total en efectivo
- `obtenerMontoTotalVentasCredito()`: Calcula total en crédito

### GestorDeudas
Gestiona todas las operaciones relacionadas con deudas.

**Métodos principales:**
- `registrarDeuda(Deuda deuda)`: Registra una nueva deuda
- `obtenerDeuda(int idDeuda)`: Obtiene una deuda por ID
- `obtenerDeudasPorCliente(int idCliente)`: Obtiene deudas de un cliente
- `obtenerDeudasPendientes()`: Obtiene deudas sin pagar
- `obtenerDeudasVencidas()`: Obtiene deudas vencidas
- `obtenerDeudasPorEstado(String estado)`: Filtra por estado
- `registrarPago(int idDeuda, double monto)`: Registra un pago
- `obtenerMontoTotalDeudas()`: Calcula total de deudas
- `obtenerMontoTotalDeudasVencidas()`: Calcula total de deudas vencidas

## Clase Principal - SistemaDespensa

Clase que integra todos los gestores y proporciona funcionalidad completa del sistema.

**Métodos principales:**
- `inicializarDatos()`: Carga datos de ejemplo
- `mostrarReporte()`: Genera un reporte completo del sistema
- `main(String[] args)`: Punto de entrada de la aplicación

## Cómo Compilar y Ejecutar

### Compilación
```bash
javac -d bin src/com/despensa/**/*.java
```

### Ejecución
```bash
java -cp bin com.despensa.SistemaDespensa
```

## Ejemplo de Uso

```java
// Crear instancia del sistema
SistemaDespensa sistema = new SistemaDespensa();

// Inicializar con datos de ejemplo
sistema.inicializarDatos();

// Mostrar reporte
sistema.mostrarReporte();
```

## Características Implementadas

✓ Gestión completa de productos (CRUD)
✓ Gestión de clientes con seguimiento de deudas
✓ Registro de ventas con detalles
✓ Gestión de deudas con cálculo de intereses
✓ Gestión de compras a proveedores
✓ Reportes de inventario, ventas y deudas
✓ Búsquedas y filtros avanzados
✓ Validaciones de datos
✓ Cálculos automáticos de totales

## Requisitos

- Java 8 o superior
- IDE: Eclipse, IntelliJ IDEA o NetBeans (opcional)

## Autor

Alcides Giordano Ramírez

## Materia

Seminario de Práctica Profesional - Licenciatura en Informática
Universidad Siglo 21 - Córdoba, Argentina

## Fecha

Junio 2026

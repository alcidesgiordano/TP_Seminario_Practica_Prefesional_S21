# Diagramas de Secuencia - TP2 y TP3

## Diagrama de Secuencia 1: Realizar Venta

```
Vendedor          Sistema          GestorVentas      GestorProductos      Cliente
   |                 |                  |                   |                |
   |--Iniciar Venta->|                  |                   |                |
   |                 |--Crear Venta---->|                   |                |
   |                 |                  |                   |                |
   |--Agregar Producto->|               |                   |                |
   |                 |--Buscar Producto-|------------------>|                |
   |                 |<--Retorna Producto--|                |                |
   |                 |--Agregar Detalle--->|                |                |
   |                 |                  |--Recalcular Total->|                |
   |                 |                  |                   |                |
   |--Registrar Pago->|                 |                   |                |
   |                 |--Registrar Pago-->|                   |                |
   |                 |                  |                   |                |
   |--Finalizar Venta->|                |                   |                |
   |                 |--Finalizar Venta->|                   |                |
   |                 |                  |--Actualizar Stock->|                |
   |                 |                  |                   |                |
   |<--Confirmación--|                  |                   |                |
   |                 |                  |                   |--Registrar Deuda->|
   |                 |                  |                   |                |
```

## Diagrama de Secuencia 2: Gestionar Stock

```
Gerente           Sistema          GestorProductos      BD
   |                 |                  |                |
   |--Consultar Stock->|                |                |
   |                 |--Obtener Productos->|              |
   |                 |                  |--Consultar BD-->|
   |                 |                  |<--Retorna Datos--|
   |                 |<--Retorna Lista--|                |
   |<--Mostrar Stock--|                 |                |
   |                 |                  |                |
   |--Actualizar Stock->|               |                |
   |                 |--Aumentar Stock-->|                |
   |                 |                  |--Actualizar BD->|
   |                 |                  |<--Confirmación--|
   |<--Confirmación--|                  |                |
   |                 |                  |                |
   |--Verificar Bajo Stock->|           |                |
   |                 |--Obtener Bajo Stock->|            |
   |                 |                  |--Consultar BD-->|
   |                 |                  |<--Retorna Lista--|
   |<--Mostrar Alerta--|                |                |
```

## Diagrama de Secuencia 3: Registrar Compra

```
Gerente           Sistema          GestorVentas      GestorProductos      Proveedor
   |                 |                  |                   |                |
   |--Crear Compra-->|                  |                   |                |
   |                 |--Nueva Compra---->|                   |                |
   |                 |                  |                   |                |
   |--Agregar Producto->|               |                   |                |
   |                 |--Buscar Producto-|------------------>|                |
   |                 |<--Retorna Producto--|                |                |
   |                 |--Agregar Detalle--->|                |                |
   |                 |                  |--Recalcular Total->|                |
   |                 |                  |                   |                |
   |--Finalizar Compra->|               |                   |                |
   |                 |--Finalizar Compra->|                 |                |
   |                 |                  |--Aumentar Stock--->|                |
   |                 |                  |                   |                |
   |<--Confirmación--|                  |                   |                |
   |                 |                  |                   |--Generar Factura->|
   |                 |                  |                   |                |
```

## Diagrama de Secuencia 4: Generar Reportes

```
Gerente           Sistema          GestorVentas      GestorProductos      GestorDeudas
   |                 |                  |                   |                |
   |--Solicitar Reporte->|              |                   |                |
   |                 |--Obtener Ventas-->|                   |                |
   |                 |<--Retorna Ventas--|                   |                |
   |                 |                  |                   |                |
   |                 |--Obtener Inventario->|               |                |
   |                 |<--Retorna Inventario--|               |                |
   |                 |                  |                   |                |
   |                 |--Obtener Deudas-->|                   |                |
   |                 |<--Retorna Deudas--|                   |                |
   |                 |                  |                   |                |
   |                 |--Calcular Totales->|                 |                |
   |                 |<--Retorna Totales--|                 |                |
   |                 |                  |                   |                |
   |<--Mostrar Reporte--|               |                   |                |
```

## Diagrama de Secuencia 5: Gestionar Clientes

```
Gerente           Sistema          GestorClientes      BD
   |                 |                  |                |
   |--Crear Cliente-->|                 |                |
   |                 |--Agregar Cliente->|                |
   |                 |                  |--Validar Email-->|
   |                 |                  |<--Disponible-----|
   |                 |                  |--Insertar BD---->|
   |                 |                  |<--ID Generado----|
   |<--Confirmación--|                  |                |
   |                 |                  |                |
   |--Actualizar Cliente->|             |                |
   |                 |--Actualizar Cliente->|             |
   |                 |                  |--Actualizar BD->|
   |                 |                  |<--Confirmación--|
   |<--Confirmación--|                  |                |
   |                 |                  |                |
   |--Consultar Clientes->|             |                |
   |                 |--Obtener Clientes->|              |
   |                 |                  |--Consultar BD-->|
   |                 |                  |<--Retorna Lista--|
   |<--Mostrar Clientes--|              |                |
```

## Diagrama de Secuencia 6: Gestionar Deudas

```
Gerente           Sistema          GestorDeudas      GestorClientes      BD
   |                 |                  |                   |                |
   |--Crear Deuda-->|                  |                   |                |
   |                 |--Registrar Deuda->|                  |                |
   |                 |                  |--Obtener Cliente-->|                |
   |                 |                  |<--Retorna Cliente--|                |
   |                 |                  |--Insertar BD----->|                |
   |                 |                  |<--ID Generado-----|                |
   |<--Confirmación--|                  |                   |                |
   |                 |                  |                   |                |
   |--Registrar Pago->|                 |                   |                |
   |                 |--Registrar Pago-->|                  |                |
   |                 |                  |--Actualizar Deuda->|                |
   |                 |                  |--Actualizar Cliente->|              |
   |                 |                  |<--Confirmación-----|                |
   |                 |                  |--Actualizar BD---->|                |
   |                 |                  |<--Confirmación-----|                |
   |<--Confirmación--|                  |                   |                |
   |                 |                  |                   |                |
   |--Consultar Deudas->|               |                   |                |
   |                 |--Obtener Deudas-->|                  |                |
   |                 |                  |--Consultar BD---->|                |
   |                 |                  |<--Retorna Lista----|                |
   |<--Mostrar Deudas--|                |                   |                |
```

## Notas sobre los Diagramas

### Actores
- **Vendedor**: Usuario con rol de vendedor
- **Gerente**: Usuario con rol de gerente
- **Sistema**: Aplicación principal
- **Gestores**: Clases de servicio (GestorVentas, GestorProductos, etc.)
- **BD**: Base de datos MySQL

### Flujos Principales

1. **Realizar Venta**: El vendedor crea una venta, agrega productos, registra pagos y finaliza
2. **Gestionar Stock**: El gerente consulta y actualiza el inventario
3. **Registrar Compra**: El gerente registra compras a proveedores
4. **Generar Reportes**: El gerente obtiene reportes de ventas, inventario y deudas
5. **Gestionar Clientes**: El gerente crea, actualiza y consulta clientes
6. **Gestionar Deudas**: El gerente registra deudas, pagos y consulta estado

### Validaciones Incluidas
- Verificación de disponibilidad de productos
- Validación de emails únicos
- Cálculo automático de totales
- Actualización de estado de deudas
- Auditoría de movimientos

### Transacciones
Todas las operaciones que modifican datos deben ser transaccionales para garantizar consistencia:
- Crear venta + Actualizar stock
- Registrar pago + Actualizar deuda
- Crear compra + Aumentar stock

# Inicio Rápido - TP3

## En 5 Minutos

### 1. Compilar
```bash
# Linux/macOS
./compilar.sh

# Windows
compilar.bat
```

### 2. Ejecutar
```bash
java -cp bin com.despensa.SistemaDespensa
```

### 3. Ver Resultado
```
=== Inicializando Sistema de Despensa Punto y Aparte ===

--- Agregando Productos ---
✓ 5 productos agregados

--- Agregando Clientes ---
✓ 3 clientes agregados

--- Realizando Ventas ---
✓ 2 ventas registradas
✓ Monto total en efectivo: $216.0
✓ Monto total en crédito: $250.0

--- Registrando Deudas ---
✓ 1 deuda(s) registrada(s)
✓ Monto total de deudas: $250.0

=== REPORTE DEL SISTEMA ===

--- INVENTARIO ---
Total de productos: 5
Valor total del inventario: $5,537.5
Productos con bajo stock: 0

--- CLIENTES ---
Total de clientes: 3
Clientes con deuda: 1

--- VENTAS ---
Total de ventas: 2
Monto total vendido: $466.0
Ventas en efectivo: $216.0
Ventas en crédito: $250.0

--- DEUDAS ---
Total de deudas: 1
Monto total de deudas: $250.0
Deudas vencidas: 0

=== FIN DEL REPORTE ===
```

## Estructura del Proyecto

```
TP3/
├── src/                    # Código fuente (14 clases Java)
├── docs/                   # Documentación (8 documentos)
├── base_datos/             # Scripts SQL
├── README.md               # Descripción general
└── compilar.sh/bat         # Scripts de compilación
```

## Documentos Principales

| Documento | Para Qué |
|-----------|----------|
| `README.md` | Descripción general |
| `docs/INSTALACION.md` | Cómo instalar |
| `docs/GUIA_USO.md` | Cómo usar |
| `docs/ARQUITECTURA.md` | Cómo está diseñado |
| `docs/EXPLICACION_IMPLEMENTACION.md` | Cómo funciona |
| `docs/DIAGRAMAS_SECUENCIA.md` | Flujos de interacción |
| `docs/CORRECCIONES_TP2.md` | Qué se corrigió |

## Clases Principales

### Modelo (Entidades)
- `Usuario` - Usuarios del sistema
- `Cliente` - Clientes
- `Producto` - Productos
- `Venta` - Ventas
- `Deuda` - Deudas

### Servicio (Lógica)
- `GestorProductos` - Gestión de productos
- `GestorClientes` - Gestión de clientes
- `GestorVentas` - Gestión de ventas
- `GestorDeudas` - Gestión de deudas

### Principal
- `SistemaDespensa` - Integración y demostración

## Ejemplos Rápidos

### Crear un Cliente
```java
Cliente c = new Cliente("Juan", "García", "juan@email.com", 
                        "3512345678", "Calle 123", "Salsipuedes", "5000");
gestorClientes.agregarCliente(c);
```

### Crear una Venta
```java
Venta v = new Venta(1, 1);  // Cliente 1, Usuario 1
v.agregarDetalle(new DetalleVenta(1, 2, 85.50));  // 2 productos
v.registrarPago(171.00, "EFECTIVO");
v.finalizarVenta();
gestorVentas.registrarVenta(v);
```

### Registrar una Deuda
```java
Deuda d = new Deuda(1, 1, 500.00, LocalDate.now().plusDays(30));
gestorDeudas.registrarDeuda(d);
```

## Próximos Pasos

1. **Leer documentación**
   - Empezar con `README.md`
   - Luego `docs/GUIA_USO.md`

2. **Explorar código**
   - Revisar `src/com/despensa/modelo/`
   - Estudiar `src/com/despensa/servicio/`

3. **Extender funcionalidad**
   - Implementar DAO (persistencia)
   - Crear interfaz gráfica
   - Conectar a base de datos

## Requisitos

- Java 8+
- MySQL 5.7+ (para persistencia)
- Editor de texto o IDE

## Soporte

- Revisar `docs/INSTALACION.md` para problemas
- Consultar `docs/GUIA_USO.md` para ejemplos
- Leer `docs/EXPLICACION_IMPLEMENTACION.md` para conceptos

---

**¡Listo para comenzar!** 🚀

# Guía de Uso del Sistema - Despensa Punto y Aparte

## Tabla de Contenidos
1. [Instalación](#instalación)
2. [Compilación](#compilación)
3. [Ejecución](#ejecución)
4. [Ejemplos de Uso](#ejemplos-de-uso)
5. [Casos de Uso Principales](#casos-de-uso-principales)
6. [Troubleshooting](#troubleshooting)

## Instalación

### Requisitos Previos
- Java Development Kit (JDK) 8 o superior
- MySQL 5.7 o superior (para persistencia)
- IDE recomendado: Eclipse, IntelliJ IDEA o NetBeans

### Pasos de Instalación

1. **Descargar el proyecto**
```bash
git clone <url-del-repositorio>
cd TP3
```

2. **Crear la base de datos**
```bash
mysql -u root -p < base_datos/despensa_punto_aparte.sql
```

3. **Configurar conexión a BD** (próximas versiones)
Crear archivo `config.properties`:
```properties
db.host=localhost
db.port=3306
db.name=despensa_punto_aparte
db.user=root
db.password=tu_contraseña
```

## Compilación

### Compilar todo el proyecto
```bash
javac -d bin src/com/despensa/**/*.java
```

### Compilar un archivo específico
```bash
javac -d bin src/com/despensa/modelo/Cliente.java
```

### Compilar con opciones de depuración
```bash
javac -g -d bin src/com/despensa/**/*.java
```

## Ejecución

### Ejecutar la aplicación principal
```bash
java -cp bin com.despensa.SistemaDespensa
```

### Ejecutar con salida detallada
```bash
java -cp bin -Xmx512m com.despensa.SistemaDespensa
```

## Ejemplos de Uso

### Ejemplo 1: Crear un Producto

```java
import com.despensa.modelo.Producto;
import com.despensa.servicio.GestorProductos;

public class EjemploProducto {
    public static void main(String[] args) {
        // Crear gestor
        GestorProductos gestor = new GestorProductos();
        
        // Crear producto
        Producto p = new Producto(
            "Leche Descremada",
            "Leche descremada 1L",
            "7790000000001",
            85.50,
            50,
            10,
            "Lácteos",
            "Lácteos SA"
        );
        
        // Agregar al gestor
        gestor.agregarProducto(p);
        
        // Consultar
        Producto recuperado = gestor.obtenerProducto(1);
        System.out.println(recuperado);
    }
}
```

### Ejemplo 2: Crear un Cliente

```java
import com.despensa.modelo.Cliente;
import com.despensa.servicio.GestorClientes;

public class EjemploCliente {
    public static void main(String[] args) {
        GestorClientes gestor = new GestorClientes();
        
        // Crear cliente
        Cliente c = new Cliente(
            "Juan",
            "García",
            "juan@email.com",
            "3512345678",
            "Calle Principal 123",
            "Salsipuedes",
            "5000"
        );
        
        // Agregar al gestor
        gestor.agregarCliente(c);
        
        // Consultar
        Cliente recuperado = gestor.obtenerCliente(1);
        System.out.println(recuperado);
        
        // Agregar deuda
        recuperado.agregarDeuda(500.00);
        System.out.println("Deuda total: $" + recuperado.getDeudaTotal());
    }
}
```

### Ejemplo 3: Realizar una Venta

```java
import com.despensa.modelo.*;
import com.despensa.servicio.*;

public class EjemploVenta {
    public static void main(String[] args) {
        // Crear gestores
        GestorProductos gestorProductos = new GestorProductos();
        GestorVentas gestorVentas = new GestorVentas();
        
        // Crear y agregar producto
        Producto p = new Producto("Pan", "Pan integral", "001", 45.00, 30, 5, "Panadería", "Local");
        gestorProductos.agregarProducto(p);
        
        // Crear venta
        Venta v = new Venta(1, 1);  // Cliente 1, Usuario 1
        
        // Agregar productos a la venta
        v.agregarDetalle(new DetalleVenta(1, 2, 45.00));  // 2 panes a $45
        
        // Registrar pagos
        v.registrarPago(90.00, "EFECTIVO");
        
        // Finalizar venta
        v.finalizarVenta();
        
        // Guardar en gestor
        gestorVentas.registrarVenta(v);
        
        // Consultar
        System.out.println("Venta registrada: " + v);
        System.out.println("Monto total: $" + v.getMontoTotal());
        System.out.println("Estado: " + v.getEstado());
    }
}
```

### Ejemplo 4: Gestionar Deudas

```java
import com.despensa.modelo.*;
import com.despensa.servicio.*;
import java.time.LocalDate;

public class EjemploDeuda {
    public static void main(String[] args) {
        GestorDeudas gestor = new GestorDeudas();
        
        // Crear deuda
        Deuda d = new Deuda(
            1,  // Cliente 1
            1,  // Venta 1
            500.00,  // Monto
            LocalDate.now().plusDays(30)  // Vencimiento en 30 días
        );
        
        // Registrar deuda
        gestor.registrarDeuda(d);
        
        // Consultar deudas pendientes
        System.out.println("Deudas pendientes: " + gestor.obtenerDeudasPendientes().size());
        
        // Registrar pago parcial
        gestor.registrarPago(1, 200.00);
        
        // Consultar estado
        Deuda recuperada = gestor.obtenerDeuda(1);
        System.out.println("Monto pendiente: $" + recuperada.getMontoPendiente());
        System.out.println("Estado: " + recuperada.getEstado());
        
        // Registrar pago final
        gestor.registrarPago(1, 300.00);
        System.out.println("Estado final: " + recuperada.getEstado());
    }
}
```

### Ejemplo 5: Generar Reportes

```java
import com.despensa.servicio.*;

public class EjemploReportes {
    public static void main(String[] args) {
        GestorProductos gestorProductos = new GestorProductos();
        GestorClientes gestorClientes = new GestorClientes();
        GestorVentas gestorVentas = new GestorVentas();
        GestorDeudas gestorDeudas = new GestorDeudas();
        
        // ... (agregar datos)
        
        // Reportes de Productos
        System.out.println("=== REPORTE DE PRODUCTOS ===");
        System.out.println("Total de productos: " + gestorProductos.obtenerCantidadProductos());
        System.out.println("Valor total inventario: $" + gestorProductos.obtenerValorTotalInventario());
        System.out.println("Productos con bajo stock: " + gestorProductos.obtenerProductosConBajoStock().size());
        
        // Reportes de Clientes
        System.out.println("\n=== REPORTE DE CLIENTES ===");
        System.out.println("Total de clientes: " + gestorClientes.obtenerCantidadClientes());
        System.out.println("Clientes con deuda: " + gestorClientes.obtenerClientesConDeuda().size());
        System.out.println("Deuda total: $" + gestorClientes.obtenerDeudaTotalClientes());
        
        // Reportes de Ventas
        System.out.println("\n=== REPORTE DE VENTAS ===");
        System.out.println("Total de ventas: " + gestorVentas.obtenerCantidadVentas());
        System.out.println("Monto total vendido: $" + gestorVentas.obtenerMontoTotalVentas());
        System.out.println("Ventas en efectivo: $" + gestorVentas.obtenerMontoTotalVentasEfectivo());
        System.out.println("Ventas en crédito: $" + gestorVentas.obtenerMontoTotalVentasCredito());
        
        // Reportes de Deudas
        System.out.println("\n=== REPORTE DE DEUDAS ===");
        System.out.println("Total de deudas: " + gestorDeudas.obtenerCantidadDeudas());
        System.out.println("Monto total de deudas: $" + gestorDeudas.obtenerMontoTotalDeudas());
        System.out.println("Deudas vencidas: " + gestorDeudas.obtenerDeudasVencidas().size());
    }
}
```

## Casos de Uso Principales

### Caso de Uso 1: Realizar una Venta Completa

```
1. Vendedor inicia sesión
2. Selecciona cliente (o crea uno nuevo)
3. Agrega productos a la venta
4. Sistema calcula total automáticamente
5. Vendedor registra pago (efectivo/crédito)
6. Sistema finaliza venta
7. Si es crédito, se registra deuda automáticamente
8. Se genera comprobante
```

### Caso de Uso 2: Gestionar Inventario

```
1. Gerente accede a módulo de inventario
2. Consulta productos con bajo stock
3. Registra compra a proveedor
4. Sistema actualiza stock automáticamente
5. Genera alerta si hay productos vencidos
6. Genera reporte de valor total del inventario
```

### Caso de Uso 3: Cobrar Deudas

```
1. Gerente consulta clientes con deuda
2. Selecciona cliente
3. Visualiza deudas pendientes
4. Registra pago (parcial o total)
5. Sistema actualiza estado de deuda
6. Genera recibo de pago
7. Actualiza deuda total del cliente
```

### Caso de Uso 4: Generar Reportes

```
1. Gerente selecciona tipo de reporte
2. Define rango de fechas (si aplica)
3. Sistema genera reporte con:
   - Totales de ventas
   - Deudas pendientes
   - Inventario
   - Productos con bajo stock
4. Exporta a PDF/Excel (próximas versiones)
```

## Troubleshooting

### Problema: "No se encuentra la clase"
**Solución**: Verificar que la compilación fue correcta
```bash
javac -d bin src/com/despensa/**/*.java
java -cp bin com.despensa.SistemaDespensa
```

### Problema: "NullPointerException"
**Solución**: Verificar que los objetos fueron inicializados correctamente
```java
if (cliente != null) {
    // Usar cliente
}
```

### Problema: "Conexión a BD rechazada"
**Solución**: Verificar credenciales en config.properties
```bash
mysql -u root -p
mysql> SHOW DATABASES;
mysql> USE despensa_punto_aparte;
mysql> SHOW TABLES;
```

### Problema: "Producto no encontrado"
**Solución**: Verificar que el producto fue agregado antes de buscarlo
```java
gestorProductos.agregarProducto(producto);
Producto p = gestorProductos.obtenerProducto(1);  // Ahora existe
```

## Mejoras Futuras

- [ ] Interfaz gráfica con Java Swing
- [ ] Persistencia en base de datos MySQL
- [ ] Generación de reportes en PDF
- [ ] Autenticación de usuarios
- [ ] Auditoría de operaciones
- [ ] Integración con sistemas de pago
- [ ] API REST para acceso remoto
- [ ] Aplicación móvil

## Soporte

Para reportar problemas o sugerencias:
- Email: alcides.giordano@email.com
- GitHub: [URL del repositorio]

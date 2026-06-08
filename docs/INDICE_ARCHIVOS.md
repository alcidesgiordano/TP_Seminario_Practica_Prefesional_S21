# Índice de Archivos - TP3

## Estructura Completa del Proyecto

```
TP3/
│
├── 📄 README.md                          # Descripción general del proyecto
├── 📄 config.properties                  # Configuración de base de datos
├── 📄 .gitignore                         # Archivos a ignorar en Git
├── 🔧 compilar.sh                        # Script compilación (Linux/macOS)
├── 🔧 compilar.bat                       # Script compilación (Windows)
│
├── 📁 src/                               # Código fuente
│   └── com/despensa/
│       │
│       ├── 📁 modelo/                    # Clases de dominio (Entidades)
│       │   ├── Usuario.java              # Usuarios del sistema
│       │   ├── Cliente.java              # Clientes de la despensa
│       │   ├── Producto.java             # Productos del inventario
│       │   ├── Venta.java                # Transacciones de venta
│       │   ├── DetalleVenta.java         # Líneas de venta
│       │   ├── Deuda.java                # Deudas de clientes
│       │   ├── Proveedor.java            # Proveedores
│       │   ├── Compra.java               # Compras a proveedores
│       │   └── DetalleCompra.java        # Líneas de compra
│       │
│       ├── 📁 servicio/                  # Clases de lógica de negocio
│       │   ├── GestorProductos.java      # Gestión de productos
│       │   ├── GestorClientes.java       # Gestión de clientes
│       │   ├── GestorVentas.java         # Gestión de ventas
│       │   └── GestorDeudas.java         # Gestión de deudas
│       │
│       ├── 📁 persistencia/              # Clases de acceso a datos (próximo)
│       │   └── (vacío - para DAO)
│       │
│       ├── 📁 interfaz/                  # Clases de interfaz gráfica (próximo)
│       │   └── (vacío - para GUI)
│       │
│       ├── 📁 utilidad/                  # Clases utilitarias (próximo)
│       │   └── (vacío - para utilidades)
│       │
│       └── SistemaDespensa.java          # Clase principal de la aplicación
│
├── 📁 bin/                               # Archivos compilados (generado)
│   └── (archivos .class)
│
├── 📁 docs/                              # Documentación completa
│   ├── 📄 RESUMEN_EJECUTIVO.md           # Resumen del proyecto
│   ├── 📄 EXPLICACION_IMPLEMENTACION.md  # Explicación detallada del código
│   ├── 📄 DIAGRAMAS_SECUENCIA.md         # 6 diagramas de secuencia UML
│   ├── 📄 ARQUITECTURA.md                # Descripción de arquitectura
│   ├── 📄 GUIA_USO.md                    # Guía de uso con ejemplos
│   ├── 📄 INSTALACION.md                 # Instrucciones de instalación
│   └── 📄 INDICE_ARCHIVOS.md             # Este archivo
│
├── 📁 base_datos/                        # Scripts SQL
│   └── 📄 despensa_punto_aparte.sql      # Script completo de BD
│
└── 📁 diagramas/                         # Diagramas UML (próximo)
    └── (vacío - para diagramas gráficos)
```

## Descripción de Archivos

### Archivos Raíz

| Archivo | Descripción |
|---------|-------------|
| `README.md` | Descripción general, estructura y características del proyecto |
| `config.properties` | Configuración de conexión a base de datos |
| `.gitignore` | Archivos a ignorar en control de versiones |
| `compilar.sh` | Script para compilar en Linux/macOS |
| `compilar.bat` | Script para compilar en Windows |

### Código Fuente (src/com/despensa/)

#### Paquete modelo/
Contiene las clases de dominio que representan las entidades del negocio.

| Clase | Líneas | Descripción |
|-------|--------|-------------|
| `Usuario.java` | ~120 | Usuarios del sistema (Vendedor, Gerente) |
| `Cliente.java` | ~150 | Clientes de la despensa |
| `Producto.java` | ~140 | Productos del inventario |
| `Venta.java` | ~160 | Transacciones de venta |
| `DetalleVenta.java` | ~90 | Líneas de venta |
| `Deuda.java` | ~130 | Deudas de clientes |
| `Proveedor.java` | ~110 | Proveedores de productos |
| `Compra.java` | ~150 | Compras a proveedores |
| `DetalleCompra.java` | ~90 | Líneas de compra |

#### Paquete servicio/
Contiene la lógica de negocio y gestión de datos en memoria.

| Clase | Líneas | Descripción |
|-------|--------|-------------|
| `GestorProductos.java` | ~180 | CRUD y búsquedas de productos |
| `GestorClientes.java` | ~170 | CRUD y búsquedas de clientes |
| `GestorVentas.java` | ~160 | Registro y consulta de ventas |
| `GestorDeudas.java` | ~150 | Registro y gestión de deudas |

#### Clase Principal
| Clase | Líneas | Descripción |
|-------|--------|-------------|
| `SistemaDespensa.java` | ~200 | Integración de gestores y demostración |

### Documentación (docs/)

| Documento | Páginas | Contenido |
|-----------|---------|----------|
| `RESUMEN_EJECUTIVO.md` | 3 | Resumen del proyecto, objetivos, entregables |
| `EXPLICACION_IMPLEMENTACION.md` | 8 | Explicación detallada de POO, patrones, flujos |
| `DIAGRAMAS_SECUENCIA.md` | 5 | 6 diagramas de secuencia UML |
| `ARQUITECTURA.md` | 6 | Descripción de arquitectura 3 capas |
| `GUIA_USO.md` | 7 | Ejemplos de uso y casos de uso |
| `INSTALACION.md` | 6 | Instrucciones paso a paso |
| `INDICE_ARCHIVOS.md` | Este | Índice y descripción de archivos |

### Base de Datos (base_datos/)

| Archivo | Descripción |
|---------|-------------|
| `despensa_punto_aparte.sql` | Script SQL con 13 tablas, índices y vistas |

## Cómo Navegar el Proyecto

### Para Entender la Arquitectura
1. Leer `README.md`
2. Revisar `docs/ARQUITECTURA.md`
3. Estudiar `docs/EXPLICACION_IMPLEMENTACION.md`

### Para Usar el Sistema
1. Seguir `docs/INSTALACION.md`
2. Leer `docs/GUIA_USO.md`
3. Ejecutar ejemplos

### Para Entender el Flujo
1. Revisar `docs/DIAGRAMAS_SECUENCIA.md`
2. Analizar código en `src/com/despensa/`
3. Ejecutar `SistemaDespensa.java`

### Para Extender el Proyecto
1. Estudiar `docs/ARQUITECTURA.md`
2. Revisar estructura de paquetes
3. Implementar DAO en `persistencia/`
4. Crear GUI en `interfaz/`

## Estadísticas del Proyecto

### Código Fuente
- **Total de clases**: 14
- **Total de líneas**: ~2,500
- **Total de métodos**: ~150
- **Documentación**: 100%

### Documentación
- **Documentos**: 7
- **Diagramas**: 10+
- **Ejemplos**: 5
- **Páginas**: 35+

### Base de Datos
- **Tablas**: 13
- **Vistas**: 3
- **Índices**: 15+
- **Relaciones**: 10+

## Flujo de Lectura Recomendado

### Principiante
1. `README.md` - Visión general
2. `docs/INSTALACION.md` - Configuración
3. `docs/GUIA_USO.md` - Ejemplos básicos
4. `src/com/despensa/modelo/Cliente.java` - Clase simple

### Intermedio
1. `docs/ARQUITECTURA.md` - Estructura
2. `docs/EXPLICACION_IMPLEMENTACION.md` - Conceptos
3. `src/com/despensa/servicio/GestorClientes.java` - Lógica
4. `docs/DIAGRAMAS_SECUENCIA.md` - Flujos

### Avanzado
1. `docs/EXPLICACION_IMPLEMENTACION.md` - Patrones
2. `src/com/despensa/` - Código completo
3. `base_datos/despensa_punto_aparte.sql` - BD
4. Planificar extensiones

## Checklist de Revisión

### Código
- [ ] Revisar todas las clases de modelo
- [ ] Entender gestores
- [ ] Analizar flujos principales
- [ ] Verificar validaciones

### Documentación
- [ ] Leer README.md
- [ ] Revisar arquitectura
- [ ] Estudiar diagramas
- [ ] Seguir guía de uso

### Base de Datos
- [ ] Crear base de datos
- [ ] Verificar tablas
- [ ] Revisar relaciones
- [ ] Probar vistas

### Ejecución
- [ ] Compilar código
- [ ] Ejecutar aplicación
- [ ] Revisar salida
- [ ] Probar funcionalidades

## Próximos Pasos

### Corto Plazo
1. Compilar y ejecutar
2. Revisar salida en consola
3. Explorar código fuente
4. Leer documentación

### Mediano Plazo
1. Implementar DAO
2. Conectar a BD
3. Crear interfaz gráfica
4. Agregar autenticación

### Largo Plazo
1. Generar reportes
2. Crear API REST
3. Desarrollar aplicación web
4. Integrar sistemas de pago

## Contacto y Soporte

**Alumno**: Alcides Giordano Ramírez
**Email**: alcides.giordano@email.com
**Materia**: Seminario de Práctica Profesional
**Universidad**: Siglo 21 - Córdoba, Argentina

---

**Última actualización**: Junio 2026
**Versión**: 1.0.0
**Estado**: Completado ✓

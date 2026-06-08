# Guía de Carga a GitHub - TP3

## Estructura Recomendada para GitHub

```
TP3/
├── src/
│   └── com/despensa/
│       ├── modelo/
│       │   ├── Usuario.java
│       │   ├── Cliente.java
│       │   ├── Producto.java
│       │   ├── Venta.java
│       │   ├── DetalleVenta.java
│       │   ├── Compra.java
│       │   ├── DetalleCompra.java
│       │   ├── Proveedor.java
│       │   └── Deuda.java
│       ├── servicio/
│       │   ├── GestorProductos.java
│       │   ├── GestorClientes.java
│       │   ├── GestorVentas.java
│       │   └── GestorDeudas.java
│       └── SistemaDespensa.java
├── base_datos/
│   └── despensa_punto_aparte.sql
├── docs/
│   ├── RESUMEN_EJECUTIVO.md
│   ├── EXPLICACION_IMPLEMENTACION.md
│   ├── DIAGRAMAS_SECUENCIA.md
│   ├── ARQUITECTURA.md
│   ├── GUIA_USO.md
│   ├── INSTALACION.md
│   ├── CORRECCIONES_TP2.md
│   └── INDICE_ARCHIVOS.md
├── README.md
├── INICIO_RAPIDO.md
├── TP3_COMPLETO_APA.docx
├── compilar.sh
├── compilar.bat
├── config.properties
└── .gitignore
```

## Archivos a Subir a GitHub

### ✅ OBLIGATORIO - Código Fuente
- **src/** - Toda la carpeta con las clases Java
  - Incluye todas las clases de modelo y servicio
  - Mantiene la estructura de paquetes com.despensa

### ✅ OBLIGATORIO - Base de Datos
- **base_datos/despensa_punto_aparte.sql**
  - Script SQL completo para crear la base de datos
  - Incluye todas las tablas, índices y vistas

### ✅ OBLIGATORIO - Documentación
- **docs/** - Toda la carpeta con documentación
  - RESUMEN_EJECUTIVO.md
  - EXPLICACION_IMPLEMENTACION.md
  - DIAGRAMAS_SECUENCIA.md
  - ARQUITECTURA.md
  - GUIA_USO.md
  - INSTALACION.md
  - CORRECCIONES_TP2.md
  - INDICE_ARCHIVOS.md

### ✅ OBLIGATORIO - Archivos Raíz
- **README.md** - Descripción general del proyecto
- **INICIO_RAPIDO.md** - Guía rápida de inicio
- **TP3_COMPLETO_APA.docx** - Documento Word con todo el TP3 en formato APA

### ✅ RECOMENDADO - Scripts de Compilación
- **compilar.sh** - Script para compilar en Linux/macOS
- **compilar.bat** - Script para compilar en Windows
- **config.properties** - Archivo de configuración

### ✅ RECOMENDADO - Configuración
- **.gitignore** - Archivo para ignorar archivos innecesarios

## Archivos a NO Subir a GitHub

### ❌ NO SUBIR
- **COMPLETADO.txt** - Archivo de control local
- **Archivos compilados (.class)** - Se generan automáticamente
- **Archivos temporales** - Archivos del sistema operativo
- **Credenciales o contraseñas** - Nunca subir información sensible

## Pasos para Subir a GitHub

### 1. Crear Repositorio en GitHub
```bash
# Ir a https://github.com/new
# Crear repositorio: TP3
# Descripción: "Sistema de Gestión de Despensa - TP3 Seminario Práctica Profesional"
# Seleccionar: Public (para que el profesor pueda verlo)
# NO inicializar con README (ya lo tienes)
```

### 2. Inicializar Git Localmente
```bash
cd /workspace/TP3
git init
git add .
git commit -m "Initial commit: TP3 Sistema de Gestión de Despensa"
```

### 3. Conectar con GitHub
```bash
git remote add origin https://github.com/[tu-usuario]/TP3.git
git branch -M main
git push -u origin main
```

### 4. Verificar en GitHub
- Visita https://github.com/[tu-usuario]/TP3
- Verifica que todos los archivos estén presentes
- Comprueba que el README.md se muestre correctamente

## Estructura de Carpetas en GitHub

```
TP3/
├── src/com/despensa/
│   ├── modelo/          (9 clases de dominio)
│   ├── servicio/        (4 clases de servicio)
│   └── SistemaDespensa.java (clase principal)
├── base_datos/          (script SQL)
├── docs/                (8 documentos markdown)
├── README.md            (descripción general)
├── INICIO_RAPIDO.md     (guía rápida)
├── TP3_COMPLETO_APA.docx (documento Word)
├── compilar.sh          (script Linux/macOS)
├── compilar.bat         (script Windows)
├── config.properties    (configuración)
└── .gitignore           (archivos a ignorar)
```

## URLs de Referencia para el Documento Word

Después de subir a GitHub, reemplaza `[usuario]` con tu nombre de usuario de GitHub:

- **Código fuente general**: https://github.com/[usuario]/TP3/tree/main/src/com/despensa
- **Clase Cliente**: https://github.com/[usuario]/TP3/blob/main/src/com/despensa/modelo/Cliente.java
- **Clase GestorProductos**: https://github.com/[usuario]/TP3/blob/main/src/com/despensa/servicio/GestorProductos.java
- **Diagramas de Secuencia**: https://github.com/[usuario]/TP3/blob/main/docs/DIAGRAMAS_SECUENCIA.md
- **Script SQL**: https://github.com/[usuario]/TP3/blob/main/base_datos/despensa_punto_aparte.sql
- **Documentación**: https://github.com/[usuario]/TP3/tree/main/docs

## Checklist Final

- [ ] Repositorio creado en GitHub
- [ ] Todos los archivos .java están en src/com/despensa/
- [ ] Script SQL está en base_datos/
- [ ] Documentación está en docs/
- [ ] README.md y INICIO_RAPIDO.md están en la raíz
- [ ] TP3_COMPLETO_APA.docx está en la raíz
- [ ] .gitignore está configurado
- [ ] Primer commit realizado
- [ ] Push a GitHub completado
- [ ] URLs de GitHub actualizadas en el documento Word

## Notas Importantes

1. **Visibilidad**: Asegúrate de que el repositorio sea **público** para que el profesor pueda acceder
2. **Descripción**: Añade una descripción clara del proyecto en la página principal del repositorio
3. **README**: El README.md debe ser claro y explicar cómo compilar y ejecutar el proyecto
4. **Documentación**: Todos los archivos markdown deben estar bien formateados
5. **Código**: El código debe estar bien comentado y seguir convenciones de nombres


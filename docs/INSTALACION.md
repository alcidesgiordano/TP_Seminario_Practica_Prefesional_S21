# Instalación y Configuración - Despensa Punto y Aparte

## Requisitos del Sistema

### Software Requerido
- **Java Development Kit (JDK)**: Versión 8 o superior
- **MySQL**: Versión 5.7 o superior (para persistencia)
- **Git**: Para clonar el repositorio (opcional)

### Requisitos de Hardware
- **RAM**: Mínimo 512 MB
- **Espacio en disco**: Mínimo 100 MB
- **Procesador**: Cualquier procesador moderno

## Instalación de Java

### Windows

1. Descargar JDK desde [oracle.com](https://www.oracle.com/java/technologies/downloads/)
2. Ejecutar el instalador
3. Seguir las instrucciones del asistente
4. Agregar Java al PATH:
   - Abrir "Variables de entorno"
   - Agregar `C:\Program Files\Java\jdk-XX\bin` al PATH

### Linux (Ubuntu/Debian)

```bash
sudo apt update
sudo apt install openjdk-11-jdk
```

### macOS

```bash
brew install openjdk@11
```

## Instalación de MySQL

### Windows

1. Descargar desde [mysql.com](https://www.mysql.com/downloads/)
2. Ejecutar el instalador
3. Seguir las instrucciones
4. Configurar puerto (por defecto 3306)
5. Crear usuario root con contraseña

### Linux (Ubuntu/Debian)

```bash
sudo apt update
sudo apt install mysql-server
sudo mysql_secure_installation
```

### macOS

```bash
brew install mysql
brew services start mysql
mysql_secure_installation
```

## Instalación del Proyecto

### 1. Clonar el Repositorio

```bash
git clone <url-del-repositorio>
cd TP3
```

O descargar como ZIP y extraer.

### 2. Crear la Base de Datos

```bash
# Conectarse a MySQL
mysql -u root -p

# Ejecutar el script SQL
mysql -u root -p < base_datos/despensa_punto_aparte.sql
```

O ejecutar manualmente:

```bash
mysql -u root -p
mysql> source base_datos/despensa_punto_aparte.sql;
mysql> exit;
```

### 3. Configurar la Conexión a BD

Editar `config.properties`:

```properties
db.host=localhost
db.port=3306
db.name=despensa_punto_aparte
db.user=root
db.password=tu_contraseña
```

## Compilación

### Opción 1: Usar Script (Recomendado)

**En Linux/macOS:**
```bash
chmod +x compilar.sh
./compilar.sh
```

**En Windows:**
```bash
compilar.bat
```

### Opción 2: Compilar Manualmente

```bash
mkdir -p bin
javac -d bin -encoding UTF-8 src/com/despensa/**/*.java
```

## Ejecución

### Ejecutar la Aplicación

```bash
java -cp bin com.despensa.SistemaDespensa
```

### Ejecutar con Más Memoria

```bash
java -Xmx512m -cp bin com.despensa.SistemaDespensa
```

### Ejecutar con Depuración

```bash
java -agentlib:jdwp=transport=dt_socket,server=y,suspend=n,address=5005 -cp bin com.despensa.SistemaDespensa
```

## Verificación de Instalación

### Verificar Java

```bash
java -version
javac -version
```

Debe mostrar versión 8 o superior.

### Verificar MySQL

```bash
mysql -u root -p -e "SELECT VERSION();"
```

### Verificar Base de Datos

```bash
mysql -u root -p -e "USE despensa_punto_aparte; SHOW TABLES;"
```

Debe mostrar las 13 tablas creadas.

## Estructura de Directorios

```
TP3/
├── src/                          # Código fuente
│   └── com/despensa/
│       ├── modelo/               # Clases de dominio
│       ├── servicio/             # Lógica de negocio
│       ├── persistencia/         # Acceso a datos (próximo)
│       ├── interfaz/             # GUI (próximo)
│       ├── utilidad/             # Utilidades (próximo)
│       └── SistemaDespensa.java  # Clase principal
│
├── bin/                          # Archivos compilados (generado)
│
├── docs/                         # Documentación
│   ├── EXPLICACION_IMPLEMENTACION.md
│   ├── DIAGRAMAS_SECUENCIA.md
│   ├── GUIA_USO.md
│   ├── ARQUITECTURA.md
│   └── INSTALACION.md
│
├── base_datos/                   # Scripts SQL
│   └── despensa_punto_aparte.sql
│
├── diagramas/                    # Diagramas UML (próximo)
│
├── README.md                     # Descripción del proyecto
├── config.properties             # Configuración
├── .gitignore                    # Archivos a ignorar en Git
├── compilar.sh                   # Script de compilación (Linux/macOS)
└── compilar.bat                  # Script de compilación (Windows)
```

## Solución de Problemas

### Error: "javac: command not found"

**Causa**: Java no está instalado o no está en el PATH

**Solución**:
1. Instalar JDK
2. Agregar Java al PATH
3. Reiniciar terminal

### Error: "Access denied for user 'root'@'localhost'"

**Causa**: Contraseña incorrecta de MySQL

**Solución**:
1. Verificar contraseña en config.properties
2. Resetear contraseña de MySQL:
   ```bash
   mysql -u root
   ALTER USER 'root'@'localhost' IDENTIFIED BY 'nueva_contraseña';
   FLUSH PRIVILEGES;
   ```

### Error: "Unknown database 'despensa_punto_aparte'"

**Causa**: Base de datos no creada

**Solución**:
```bash
mysql -u root -p < base_datos/despensa_punto_aparte.sql
```

### Error: "Class not found: com.despensa.SistemaDespensa"

**Causa**: Compilación fallida o archivos no en bin/

**Solución**:
1. Verificar que bin/ existe
2. Recompilar:
   ```bash
   rm -rf bin
   mkdir bin
   javac -d bin src/com/despensa/**/*.java
   ```

### Error: "OutOfMemoryError"

**Causa**: Memoria insuficiente

**Solución**:
```bash
java -Xmx1024m -cp bin com.despensa.SistemaDespensa
```

## Próximos Pasos

1. **Revisar documentación**:
   - Leer README.md
   - Revisar GUIA_USO.md
   - Estudiar ARQUITECTURA.md

2. **Explorar el código**:
   - Revisar clases en src/com/despensa/modelo/
   - Estudiar gestores en src/com/despensa/servicio/
   - Entender flujos en docs/DIAGRAMAS_SECUENCIA.md

3. **Ejecutar ejemplos**:
   - Ejecutar SistemaDespensa.java
   - Revisar salida en consola
   - Consultar BD con MySQL

4. **Extender funcionalidad**:
   - Implementar DAO (persistencia)
   - Crear interfaz gráfica
   - Agregar más validaciones

## Soporte

Para problemas o preguntas:
- Revisar documentación en docs/
- Consultar ejemplos en GUIA_USO.md
- Revisar código fuente con comentarios

## Licencia

Este proyecto es parte del Seminario de Práctica Profesional
Universidad Siglo 21 - Córdoba, Argentina

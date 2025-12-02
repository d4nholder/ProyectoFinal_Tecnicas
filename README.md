# Sistema de Ventas de Mascotas

Sistema web desarrollado con Java, Servlets, MariaDB y Nicepage para la gestión de ventas de mascotas.

## Características

1. **Ingresar mascota**: Formulario completo para registrar nuevas mascotas con toda su información
2. **Consultar por raza**: Búsqueda de mascotas disponibles filtradas por raza
3. **Listar mascotas**: Visualización de todas las mascotas registradas
4. **Actualizar estado**: Cambio automático del estado de mascota a "VENDIDA" cuando se realiza una venta
5. **Facturación**: Sistema completo de facturación con datos del cliente
6. **Generar PDF**: Impresión de facturas en formato PDF

## Requisitos Previos

- Java JDK 11 o superior
- Apache Maven 3.6+
- Apache Tomcat 9.0+
- MariaDB 10.5+ o MySQL 8.0+

## Instalación y Configuración

### 1. Base de Datos

Ejecuta el script SQL para crear la base de datos y las tablas:

```bash
mysql -u root -p < database.sql
```

O ejecuta el contenido del archivo `database.sql` en tu cliente de MariaDB/MySQL.

### 2. Configuración de Conexión

Edita el archivo `src/main/java/com/example/util/ConexionDB.java` y ajusta las credenciales de conexión:

```java
private static final String URL = "jdbc:mariadb://localhost:3306/mascotas_db";
private static final String USER = "root";
private static final String PASSWORD = "tu_contraseña";
```

### 3. Compilar el Proyecto

```bash
cd ProyectoFinal
mvn clean package
```

Esto generará un archivo WAR en `target/ProyectoFinal.war`

### 4. Desplegar en Tomcat

1. Copia el archivo `target/ProyectoFinal.war` a la carpeta `webapps` de tu instalación de Tomcat
2. Inicia Tomcat
3. El proyecto estará disponible en: `http://localhost:8080/ProyectoFinal/`

## Estructura del Proyecto

```
ProyectoFinal/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/
│   │   │       ├── model/          # Modelos de datos (Mascota, Factura)
│   │   │       ├── dao/            # Acceso a datos (MascotaDAO, FacturaDAO)
│   │   │       ├── servlets/      # Servlets para las operaciones
│   │   │       └── util/          # Utilidades (ConexionDB)
│   │   └── webapp/
│   │       ├── WEB-INF/
│   │       │   └── web.xml        # Configuración de servlets
│   │       ├── index.html        # Página principal
│   │       ├── Registro.html     # Formulario de registro
│   │       ├── Ventas.html       # Listado y venta de mascotas
│   │       └── ...
│   └── test/
├── database.sql                   # Script de creación de BD
├── pom.xml                        # Configuración Maven
└── README.md                      # Este archivo
```

## Endpoints del Sistema

- `GET /listar-mascotas` - Obtiene todas las mascotas en formato JSON
- `GET /consultar-por-raza?raza=X` - Busca mascotas por raza
- `POST /registrar-mascota` - Registra una nueva mascota
- `POST /actualizar-estado` - Actualiza el estado de una mascota
- `POST /facturar` - Crea una factura y actualiza el estado de la mascota
- `GET /generar-pdf?id=X` - Genera el PDF de una factura

## Uso del Sistema

### Registrar una Mascota

1. Navega a "Registrar mascota" desde el menú
2. Completa el formulario con todos los datos
3. Haz clic en "Registrar Mascota"
4. Serás redirigido a la página de ventas

### Consultar Mascotas por Raza

1. En la página de ventas, escribe el nombre de la raza en el campo de búsqueda
2. Haz clic en "Buscar"
3. Se mostrarán solo las mascotas disponibles de esa raza

### Vender una Mascota

1. En la página de ventas, encuentra la mascota que deseas vender
2. Haz clic en el botón "Comprar"
3. Completa el formulario con los datos del cliente
4. Haz clic en "Facturar"
5. Se generará automáticamente el PDF de la factura

## Tecnologías Utilizadas

- **Backend**: Java 11, Servlets, JSP
- **Base de Datos**: MariaDB
- **Frontend**: HTML5, CSS3, JavaScript, Nicepage
- **Librerías**:
  - MariaDB Connector para conexión a BD
  - Gson para procesamiento JSON
  - iText 7 para generación de PDFs

## Notas Importantes

- Asegúrate de que MariaDB esté corriendo antes de iniciar la aplicación
- Las imágenes de las mascotas se almacenan como rutas. Asegúrate de tener las imágenes en la carpeta `images/`
- El IVA se calcula automáticamente al 19% sobre el precio de la mascota
- El estado de las mascotas se actualiza automáticamente a "VENDIDA" cuando se realiza una facturación

## Solución de Problemas

### Error de conexión a la base de datos
- Verifica que MariaDB esté corriendo
- Revisa las credenciales en `ConexionDB.java`
- Asegúrate de que la base de datos `mascotas_db` exista

### Error 404 en los servlets
- Verifica que el archivo `web.xml` esté correctamente configurado
- Asegúrate de que el proyecto se haya compilado correctamente
- Revisa los logs de Tomcat para más detalles

### PDF no se genera
- Verifica que la factura exista en la base de datos
- Revisa los logs del servidor para errores de iText

## Autor

Desarrollado como proyecto final de curso.


# Biblioteca-BDII
César Poza González

Aplicacion de escritorio para gestion de biblioteca, desarrollada en Java (Swing) con acceso a PostgreSQL mediante JDBC.

## Contexto de desarrollo

- El proyecto fue creado y ejecutado en una maquina virtual Ubuntu.
- Herramientas usadas en el desarrollo original: NetBeans y DBeaver.

## Que se ha hecho en el proyecto

- Diseno de una arquitectura por capas:
	- `aplicacion`: logica de negocio y fachada principal.
	- `baseDatos`: acceso a datos (DAO) y conexion JDBC.
	- `gui`: interfaz grafica Swing.
- Implementacion de funcionalidades principales:
	- Autentificacion de usuarios.
	- Gestion de libros, autores, categorias y ejemplares.
	- Gestion de usuarios (alta, consulta, actualizacion y borrado controlado).
	- Registro de prestamos.
- Definicion de esquema relacional en PostgreSQL con tablas, claves, restricciones, funciones y triggers.
- Carga de datos de ejemplo para facilitar pruebas iniciales.

## Requisitos para ejecutar

- Java JDK 11 o superior (el proyecto esta configurado con source/target 11).
- PostgreSQL en ejecucion.
- Driver JDBC de PostgreSQL (`postgresql.jar`) disponible en el proyecto.
- NetBeans (recomendado, entorno original) o Apache Ant para compilar por linea de comandos.

## Configuracion de base de datos

Archivo de configuracion: `Biblioteca/baseDatos.properties`

Propiedades definidas:

- gestor=postgresql
- servidor=localhost
- puerto=5432
- baseDatos=Biblioteca
- usuario=alumnogreibd
- clave=greibd2021

Si tu entorno usa otros valores, modifica este archivo antes de ejecutar.

## Preparacion de la base de datos

1. Crear una base de datos llamada `Biblioteca` (o cambiar el nombre en `baseDatos.properties`).
2. Ejecutar el script `create.sql` para crear tablas, funciones y triggers.
3. Ejecutar el script `insert.sql` para cargar datos iniciales.

Puedes lanzar estos scripts desde DBeaver o con `psql`.

## Ejecucion del proyecto

### Opcion recomendada (NetBeans)

1. Abrir la carpeta `Biblioteca` como proyecto Java Ant.
2. Verificar que la libreria `postgresql.jar` esta en el classpath.
3. Ejecutar la clase principal configurada: `aplicacion.FachadaAplicacion`.

### Opcion con JAR generado

Si ya existe la carpeta `Biblioteca/dist` con build previo:

1. Entrar en `Biblioteca/dist`.
2. Ejecutar:

```bash
java -jar Biblioteca.jar
```

Nota: el JAR depende de `dist/lib/postgresql.jar`.

### Opcion con Ant

Si tienes Ant instalado:

```bash
cd Biblioteca
ant clean jar
```

Despues puedes ejecutar el JAR desde `Biblioteca/dist`.

## Estructura de archivos relevantes

### SQL (raiz del repositorio)

- `create.sql`: definicion de esquema, funciones y triggers.
- `insert.sql`: insercion de datos de ejemplo.

### Java en `Biblioteca/src/aplicacion`

- `Categoria.java`
- `Ejemplar.java`
- `FachadaAplicacion.java`
- `GesionLibros.java`
- `GestionCategorias.java`
- `GestionPrestamos.java`
- `GestionUsuarios.java`
- `Libro.java`
- `TipoUsuario.java`
- `Usuario.java`

### Java en `Biblioteca/src/baseDatos`

- `AbstractDAO.java`
- `DAOCategorias.java`
- `DAOLibros.java`
- `DAOPrestamos.java`
- `DAOUsuarios.java`
- `FachadaBaseDatos.java`

### Java en `Biblioteca/src/gui`

- `FachadaGui.java`
- `ModeloListaStrings.java`
- `ModeloTablaCategorias.java`
- `ModeloTablaEjemplares.java`
- `ModeloTablaLibros.java`
- `ModeloTablaUsuarios.java`
- `VAutentificacion.java`
- `VAviso.java`
- `VCategorias.java`
- `VLibro.java`
- `VPrestamos.java`
- `VPrincipal.java`
- `VUsuarios.java`

## Notas

- En este workspace hay tambien codigo compilado en `Biblioteca/build/classes`; para mantenimiento y cambios, trabajar siempre sobre `Biblioteca/src`.
- La ejecucion correcta depende de tener PostgreSQL accesible y la configuracion de `baseDatos.properties` alineada con tu entorno.
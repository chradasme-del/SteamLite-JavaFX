# SteamLite - Sistema de Gestión de Catálogo Digital

Aplicación de escritorio desarrollada en **JavaFX** con conexión a **MySQL** para administrar un catálogo de videojuegos y contenidos descargables (DLC).

## Estructura del Proyecto
- `src/main/java/com/example/steamlite/modelo`: Entidades del dominio (`ProductoDigital`, `Juego`, `DLC`, `Desarrollador`) e interfaz `IVendible`.
- `src/main/java/com/example/steamlite/dao`: Conexión JDBC (`ConexionBD`) y acceso a datos (`IProductoDAO`, `ProductoDAOImpl`).
- `src/main/java/com/example/steamlite/repository`: Capa de repositorio (`ProductoRepository`).
- `src/main/java/com/example/steamlite/controlador`: Controladores de vistas JavaFX (`MainController`, `FormularioController`).
- `src/main/resources/com/example/steamlite`: Vistas `.fxml` y hoja de estilos `estilos.css`.
- `script/steamlite_bd.sql`: Script SQL para crear la base de datos, tablas y registros iniciales.

## Requisitos y Ejecución
1. **Base de datos:** Ejecutar `script/steamlite_bd.sql` en MySQL Workbench o consola MySQL.
2. **Credenciales:** Verificar usuario y contraseña en `ConexionBD.java`.
3. **Compilación y ejecución:** Abrir el proyecto con Maven en IntelliJ IDEA y ejecutar la clase `Launcher.java`.
## Integrantes del Equipo
- **Christian adasme** — [@chradasme-del](https://github.com/chradasme-del)
- **Vicente Collin** — [@pashamama](https://github.com/pashamama)
- **Matias Vega**   — [@matiasvega31](https://github.com/matiasvega31)

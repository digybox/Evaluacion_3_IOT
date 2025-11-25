# Proyecto Android - Evaluación 2

Esta aplicación fue creada para la segunda evaluación sumativa. Cubre las funciones básicas de una app con registro de usuarios, inicio de sesión y recuperación de la cuenta.

## Funcionalidades

- **Pantalla de Carga (Splash Screen):** Un inicio simple que muestra el nombre de la app.
- **Sistema de Cuentas:**
  - Login
  - Registro
  - Recuperar Contraseña
- **Interfaz Mejorada:** Usé componentes de Material Design para que se viera más moderna.
- **Navegación:** Se puede navegar sin problemas entre todas las pantallas.

## Apartado de Seguridad (ISO 27400)

Para cumplir con la pauta, la aplicación sigue el principio de **mínima exposición**, que es clave en la norma ISO 27400 para IoT.

- **Permisos:** La app no pide permisos que no necesita. El único que se añade es el de Bluetooth para la funcionalidad extra del bonus, pero no es un permiso peligroso.
- **Datos en el Código:** No hay contraseñas ni datos de usuario escritos directamente en el código (hardcoding).
- **Conexiones:** Las validaciones de usuario son simuladas, por lo que no hay envío de datos reales a través de una red.

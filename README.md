# SAPP

### Vulnerabilidades arregladas:
- [ ] Librerias vulnerables.
- [ ] ~~Seguridad baja a la hora de cambiar contraseña en caso de olvidar.~~
- [ ] ~~Caducidad token cambiar contraseña.~~
- [ ] ~~Cookie persistente funcional después de cerrar sesión.~~
- [X] Path Traversal.
- [X] No verifica propietario (carrito y órdenes).
- [X] SQL Injection
- [X] JavaScript Injection
- [X] Exposición de información sensible en mensajes de error.
- [X] Cookie en la URL.
- [X] CSRF.
- [X] Cookies sin atributos seguros (HttpOnly, Secure y SameSite).
- [X] Tiempo excesivo de duración de la cookie persistente.
- [X] URL recuperar contraseña caracteres especiales.
- [X] No se validan datos introducidos por el usuario en el lado del servidor.
- [X] Carga de archivos sin restricciones.
- [X] Deserialización insegura.
- [X] Redirección URL no controlada.
- [X] Al cambiar la contraseña se puede seguir usando la cookie de sesión.
- [X] SALT fijo.
- [X] Clickjacking.
- [X] Mostrar trazado de error.
- [X] No se verifica que compró el producto para hacer comentario.
- [X] Uso de HTTP.
- [X] Información sensible en logs.
- [X] Permitir apagar el servidor.
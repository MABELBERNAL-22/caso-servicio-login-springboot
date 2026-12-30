# Caso servicio web - registro y login (GA7-220501096-AA5-EV01)

Este es el caso que pide la guia 7 antes de hacerlo con el proyecto real.
Es un servicio web con Spring Boot que tiene dos endpoints:

- `POST /api/registro`: recibe un usuario y una contrasena y los guarda.
- `POST /api/login`: recibe un usuario y una contrasena y responde si la
  autenticacion fue correcta o no.

No usamos base de datos aqui porque es solo el caso de prueba, los usuarios
se guardan en memoria mientras la aplicacion este corriendo (se borran si
se reinicia). Por eso tampoco se encripta la contrasena, en el caso real
si tocaria hacerlo.

## Como probarlo

Con la app corriendo (puerto 8081), se puede probar con Postman o curl:

```
POST http://localhost:8081/api/registro
Content-Type: application/json

{
  "usuario": "mabel",
  "contrasena": "1234"
}
```

```
POST http://localhost:8081/api/login
Content-Type: application/json

{
  "usuario": "mabel",
  "contrasena": "1234"
}
```

Si el usuario y la contrasena coinciden con lo que se registro, responde
"Autenticación satisfactoria". Si no, responde "Error en la autenticación".

package com.caso.login.controller;

import com.caso.login.model.Usuario;
import com.caso.login.service.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador con los dos servicios web que pide la guia:
 * un registro y un inicio de sesion.
 */
@RestController
@RequestMapping("/api")
public class AuthController {

    private final UsuarioService usuarioService;

    public AuthController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    /**
     * Servicio de registro. Recibe usuario y contrasena y los guarda
     * si no existian todavia.
     */
    @PostMapping("/registro")
    public ResponseEntity<String> registro(@RequestBody Usuario datos) {
        // primero se valida que no llegue vacio nada
        if (datos.getUsuario() == null || datos.getUsuario().isBlank()
                || datos.getContrasena() == null || datos.getContrasena().isBlank()) {
            return ResponseEntity.badRequest().body("Usuario y contrasena son obligatorios");
        }

        boolean registrado = usuarioService.registrar(datos.getUsuario(), datos.getContrasena());

        if (registrado) {
            return ResponseEntity.ok("Usuario registrado correctamente");
        } else {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Ese usuario ya existe");
        }
    }

    /**
     * Servicio de login. Recibe usuario y contrasena y dice si la
     * autenticacion fue correcta o no, como lo pide la guia.
     */
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody Usuario datos) {
        boolean valido = usuarioService.validarLogin(datos.getUsuario(), datos.getContrasena());

        if (valido) {
            return ResponseEntity.ok("Autenticación satisfactoria");
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Error en la autenticación");
        }
    }
}

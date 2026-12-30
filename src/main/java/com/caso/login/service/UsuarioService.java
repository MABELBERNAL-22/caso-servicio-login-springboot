package com.caso.login.service;

import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Esta clase maneja el registro y el login de los usuarios.
 * Como este es solo un caso de prueba (no el proyecto real), no se usa
 * base de datos: se guardan los usuarios en un mapa en memoria mientras
 * la aplicacion esta corriendo. Por eso tampoco se encripta la contrasena,
 * seria lo correcto en un caso real pero aqui no es necesario.
 */
@Service
public class UsuarioService {

    // Guarda usuario -> contrasena mientras la app esta prendida
    private final Map<String, String> usuarios = new ConcurrentHashMap<>();

    /**
     * Registra un usuario nuevo.
     * Si el usuario ya existe no deja registrarlo de nuevo.
     * Devuelve true si se pudo registrar, false si ya existia.
     */
    public boolean registrar(String usuario, String contrasena) {
        if (usuarios.containsKey(usuario)) {
            return false;
        }
        usuarios.put(usuario, contrasena);
        return true;
    }

    /**
     * Valida el login: revisa que el usuario exista y que la contrasena
     * que mandaron sea igual a la que se guardo en el registro.
     */
    public boolean validarLogin(String usuario, String contrasena) {
        String contrasenaGuardada = usuarios.get(usuario);
        return contrasenaGuardada != null && contrasenaGuardada.equals(contrasena);
    }
}

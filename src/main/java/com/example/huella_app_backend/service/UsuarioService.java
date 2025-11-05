package com.example.huella_app_backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.huella_app_backend.dto.UsuarioResponse;
import com.example.huella_app_backend.model.Usuario;
import com.example.huella_app_backend.repository.UsuarioRepository;
import com.example.huella_app_backend.util.Util;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;


    public ResponseEntity<?> crearUsuario(Usuario usuario) {
        Util util = new Util();
        UsuarioResponse response = new UsuarioResponse();

        Usuario validacion = usuarioRepository.findByEmail(usuario.getEmail());

        if ( validacion == null) {
            usuario.setId(util.generarID());


            usuarioRepository.save(usuario);


            response.setEstado("Ok");
            response.setMensaje("Usuario" + usuario.getNombre() + "creado correctamente");
            response.setUsuario(usuario);

            return ResponseEntity.ok(response);
        } else {
            response.setEstado("ERROR");
            response.setMensaje("El email" + usuario.getEmail() + "ya esta registrado");
            response.setUsuario(new Usuario());

            return ResponseEntity.ok(response);
        }            


    }

    
}

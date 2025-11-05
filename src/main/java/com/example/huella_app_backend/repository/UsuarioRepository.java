package com.example.huella_app_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.huella_app_backend.model.Usuario;



public interface UsuarioRepository extends JpaRepository<Usuario, String>{

    public Usuario findByEmail(String email);
}


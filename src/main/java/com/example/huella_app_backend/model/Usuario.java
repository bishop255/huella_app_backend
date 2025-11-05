package com.example.huella_app_backend.model;

import jakarta.persistence.Entity;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class Usuario {
    @Id
    private String email;
    private String password;
    private String nombre;
    private String telefono;
    private String rol;
    private String fotoPerfil;

    OneToOne
    private PerfilDueno perfilDueno;

    public Usuario() {
        this.email = "";
        this.password = "";
        this.nombre = "";
        this.telefono = "";
        this.rol = "";
        this.fotoPerfil = "";



    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getFotoPerfil() {
        return fotoPerfil;
    }

    public void setFotoPerfil(String fotoPerfil) {
        this.fotoPerfil = fotoPerfil;
    }

    public PerfilDueno getPerfilDueno() {
        return perfilDueno;
    }

    public void setPerfilDueno(PerfilDueno perfilDueno) {
        this.perfilDueno = perfilDueno;
    }

    

    
}

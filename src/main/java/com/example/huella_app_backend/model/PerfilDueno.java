package com.example.huella_app_backend.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class PerfilDueno {
    @Id
    private String rut;
    private String direccion;
    private String contacto;

    private Usuario usuario;

    public PerfilDueno() {
        this.rut = "";
        this.direccion = "";
        this.contacto = "";

    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getContacto() {
        return contacto;
    }

    public void setContacto(String contacto) {
        this.contacto = contacto;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    

    

}

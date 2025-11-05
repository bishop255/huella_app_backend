package com.example.huella_app_backend.dto;

import com.example.huella_app_backend.model.Usuario;

public class UsuarioResponse {
    private String estado;
    private String mensaje;
    private Usuario usuario;

    
    public UsuarioResponse() {
        this.estado = "";
        this.mensaje = "";
        this.usuario = new Usuario();
    }


    public String getEstado() {
        return estado;
    }


    public void setEstado(String estado) {
        this.estado = estado;
    }


    public String getMensaje() {
        return mensaje;
    }


    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }


    public Usuario getUsuario() {
        return usuario;
    }


    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

}

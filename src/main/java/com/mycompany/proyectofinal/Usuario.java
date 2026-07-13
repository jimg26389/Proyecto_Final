/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectofinal;

/**
 *
 * @author munojuan
 */
public class Usuario {
    
    private String codigo;
    private String nombreCompleto;
    private String usuario;
    private String clave;
    private EstadoUsuario estado;
    private Rol rol;
    
    // Constructor de la clase Usuario
    
    public Usuario(String codigo, String nombreCompleto, String usuario, String clave, EstadoUsuario estado, Rol rol) {
        
        this.codigo = codigo;
        this.nombreCompleto = nombreCompleto;
        this.usuario = usuario;
        this.clave = clave;
        this.estado = estado;
        this.rol = rol;
    }
    
    public String getCodigo() {
        
        return codigo;
    }
    
    public String getNombreCompleto() {
        
        return nombreCompleto;
    }
    
    public String getUsuario() {
     
        return usuario;
    }
    
    public String getClave() {
        
        return clave;
    }
    
    public EstadoUsuario getEstado() {
        
        return estado;
    }

    public Rol getRol() {
        
        return rol;
    }

    public void setCodigo(String codigo) {
        
        this.codigo = codigo;
    }

    public void setNombreCompleto(String nombreCompleto) {
        
        this.nombreCompleto = nombreCompleto;
    }

    public void setUsuario(String usuario) {
        
        this.usuario = usuario;
    }

    public void setClave(String clave) {
        
        this.clave = clave;
    }

    public void setEstado(EstadoUsuario estado) {
        
        this.estado = estado;
    }

    public void setRol(Rol rol) {
        
        this.rol = rol;
    }
    
    
    public String ocultarClave() {
        
        String texto = "";
        
        for (int i = 0; i < clave.length(); i++) {
            texto += "*";
        }
        
        return texto;
    }
    
    
    // Muestra la información del usuario y la clave se muestra oculta con asteriscos.
    
    public String mostrarInformacion() {
        
        return "Código: " + codigo 
                + "\nNombre completo: "  + nombreCompleto 
                + "\nUsuario: " + usuario 
                + "\nClave: " + ocultarClave() 
                + "\nEstado: " + estado 
                + "\nRol: " + rol;
    }
    
}

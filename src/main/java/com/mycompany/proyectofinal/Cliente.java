/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectofinal;

/**
 *
 * @author munojuan
 */
public class Cliente {
    
    private String id;
    private String nombreCompleto;
    private String telefono;
    private String correo;
    private TipoCliente tipoCliente;
    
    // Relación entre Cliente y OrdenServicio y cada cliente puede tener máximo 4 órdenes
    
    private OrdenServicio orden1;
    private OrdenServicio orden2;
    private OrdenServicio orden3;
    private OrdenServicio orden4;

    private int cantidadOrdenes;
    
    public Cliente(String id, String nombreCompleto, String telefono, String correo, TipoCliente tipoCliente) {
        
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.telefono = telefono;
        this.correo = correo;
        this.tipoCliente = tipoCliente;
        
        this.orden1 = null;
        this.orden2 = null;
        this.orden3 = null;
        this.orden4 = null;

        this.cantidadOrdenes = 0;
    }
    
    public String getId() {
        return id;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public TipoCliente getTipoCliente() {
        return tipoCliente;
    }

    public OrdenServicio getOrden1() {
        return orden1;
    }

    public OrdenServicio getOrden2() {
        return orden2;
    }

    public OrdenServicio getOrden3() {
        return orden3;
    }

    public OrdenServicio getOrden4() {
        return orden4;
    }

    public int getCantidadOrdenes() {
        return cantidadOrdenes;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void setTipoCliente(TipoCliente tipoCliente) {
        this.tipoCliente = tipoCliente;
    }
    
    // Deja planteada la relación Cliente - OrdenServicio.

    public boolean agregarOrden(OrdenServicio orden) {
        if (orden1 == null) {
            orden1 = orden;
            cantidadOrdenes++;
            return true;
        } else if (orden2 == null) {
            orden2 = orden;
            cantidadOrdenes++;
            return true;
        } else if (orden3 == null) {
            orden3 = orden;
            cantidadOrdenes++;
            return true;
        } else if (orden4 == null) {
            orden4 = orden;
            cantidadOrdenes++;
            return true;
        } else {
            return false;
        }
    }
    
    public String mostrarInformacion() {
        
        return "ID: " + id 
                + "\nNombre completo: " + nombreCompleto 
                + "\nTeléfono: " + telefono 
                + "\nCorreo: " + correo 
                + "\nTipo de cliente: " + tipoCliente 
                + "\nCantidad de órdenes: " + cantidadOrdenes;
    }
    
}

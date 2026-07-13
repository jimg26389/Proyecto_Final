/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectofinal;

// Se hace el import del Date para usar la clase Date de Java
import java.util.Date;

/**
 *
 * @author munojuan
 */
public class OrdenServicio {
    
    private int numeroOrden;

    // Relaciones entre clases. Una orden pertenece a un cliente y está asignada a un técnico.
    
    private Cliente cliente;
    private Usuario tecnico;

    private TipoDispositivo tipoDispositivo;
    private String marca;
    private String modelo;
    private String problema;
    private EstadoOrden estado;
    private Date fechaIngreso;

    private String solucion;
    private double costo;
    private double precioFinal;

    public OrdenServicio(int numeroOrden, Cliente cliente, Usuario tecnico, TipoDispositivo tipoDispositivo, String marca, String modelo, String problema) {
        
        this.numeroOrden = numeroOrden;
        this.cliente = cliente;
        this.tecnico = tecnico;
        this.tipoDispositivo = tipoDispositivo;
        this.marca = marca;
        this.modelo = modelo;
        this.problema = problema;
        
        // Toda orden nueva inicia como asignada.
        
        this.estado = EstadoOrden.ASIGNADA;

        // La fecha se genera automáticamente.
        
        this.fechaIngreso = new Date();

        this.solucion = "";
        this.costo = 0;
        this.precioFinal = 0;
    }
    
    public int getNumeroOrden() {
        
        return numeroOrden;
    }

    public Cliente getCliente() {
        
        return cliente;
    }

    public Usuario getTecnico() {
        
        return tecnico;
    }

    public TipoDispositivo getTipoDispositivo() {
        
        return tipoDispositivo;
    }

    public String getMarca() {
        
        return marca;
    }

    public String getModelo() {
        
        return modelo;
    }

    public String getProblema() {
        
        return problema;
    }

    public EstadoOrden getEstado() {
        
        return estado;
    }

    public Date getFechaIngreso() {
        
        return fechaIngreso;
    }

    public String getSolucion() {
        
        return solucion;
    }

    public double getCosto() {
        
        return costo;
    }

    public double getPrecioFinal() {
        
        return precioFinal;
    }

    public void setNumeroOrden(int numeroOrden) {
        
        this.numeroOrden = numeroOrden;
    }

    public void setCliente(Cliente cliente) {
        
        this.cliente = cliente;
    }

    public void setTecnico(Usuario tecnico) {
        
        
        this.tecnico = tecnico;
    }

    public void setTipoDispositivo(TipoDispositivo tipoDispositivo) {
        
        this.tipoDispositivo = tipoDispositivo;
    }

    public void setMarca(String marca) {
        
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        
        this.modelo = modelo;
    }

    public void setProblema(String problema) {
        
        this.problema = problema;
    }

    public void setEstado(EstadoOrden estado) {
        
        this.estado = estado;
    }

    public void setSolucion(String solucion) {
        
        this.solucion = solucion;
    }

    public void setCosto(double costo) {
        
        this.costo = costo;
    }

    public void setPrecioFinal(double precioFinal) {
        
        this.precioFinal = precioFinal;
    }
                         
    public String mostrarInformacion() {
        
        return "Número de orden: " + numeroOrden 
                + "\nCliente: " + cliente.getNombreCompleto() 
                + "\nTécnico: " + tecnico.getNombreCompleto() 
                + "\nTipo de dispositivo: " + tipoDispositivo 
                + "\nMarca: " + marca  
                + "\nModelo: " + modelo 
                + "\nProblema: " + problema 
                + "\nEstado: " + estado 
                + "\nFecha de ingreso: " + fechaIngreso 
                + "\nSolución: " + solucion 
                + "\nCosto: " + costo 
                + "\nPrecio final: " + precioFinal;      
    }
    
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.oscarmartin_tarea23.modelo;

/**
 *
 * @author Alumno
 */
public class Acreditacion {
    
    //Statico para que pertenezca a la clase y se comparta entre todas las acreditaciones
    private static int contadorId = 0;
    
    //Identificador unico de cada acreditacion
    private int id=0;
    private String nombreYApellido;
    private String empresaCentro;
    private Categoria categoria;
    private int tamanioNombre;
    private boolean accesoPrensa;

    public Acreditacion(String nombreYApellido, String empresaCentro, Categoria categoria, int tamanioNombre, boolean accesoPrensa) {
        this.nombreYApellido = nombreYApellido;
        this.empresaCentro = empresaCentro;
        this.categoria = categoria;
        this.tamanioNombre = tamanioNombre;
        this.accesoPrensa = accesoPrensa;
        
        //Id INCREMENTAL
        this.id = contadorId++;
    }

    public String getNombreYApellido() {
        return nombreYApellido;
    }

    public void setNombreYApellido(String nombreYApellido) {
        this.nombreYApellido = nombreYApellido;
    }

    public String getEmpresaCentro() {
        return empresaCentro;
    }

    public void setEmpresaCentro(String empresaCentro) {
        this.empresaCentro = empresaCentro;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public int getTamanioNombre() {
        return tamanioNombre;
    }

    public void setTamanioNombre(int tamanioNombre) {
        this.tamanioNombre = tamanioNombre;
    }
    
    //Solo get no set
    public int getId(){
        return id;
    }

    public boolean isAccesoPrensa() {
        return accesoPrensa;
    }

    public void setAccesoPrensa(boolean accesoPrensa) {
        this.accesoPrensa = accesoPrensa;
    }
    
    @Override
    public String toString() {
        if(accesoPrensa){
            return "[PRENSA][" + categoria + "]" + nombreYApellido + " - " +empresaCentro;
        }else{
           return "[" + categoria + "]" + nombreYApellido + " - " +empresaCentro;
        }
    }
    
    
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.oscarmartin_tarea23.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author Alumno
 */
public class GestionAcreditaciones {
    
    //Final para que no se pueda cambiar la referencia en memoria de la lista, pero se pueda modificar su contenido
    private final List<Acreditacion> acreditaciones;   
    

    public GestionAcreditaciones() {
        this.acreditaciones = new ArrayList<>();
    }
    
    //Añadir una acreditacion
    public void aniadirAcreditacion(Acreditacion acreditacion) {
        acreditaciones.add(acreditacion);
    }
    
    //Editar una acreditacion
    public void editarAcreditacion(int indice, Acreditacion acreditacion) {
        
        Acreditacion acre = acreditaciones.get(indice);

        acre.setNombreYApellido(acreditacion.getNombreYApellido());
        acre.setEmpresaCentro(acreditacion.getEmpresaCentro());
        acre.setCategoria(acreditacion.getCategoria());
        acre.setTamanioNombre(acreditacion.getTamanioNombre()); 
        acre.setAccesoPrensa(acreditacion.isAccesoPrensa());
    }
    
    //Eliminar una acreditacion en base al id del index seleccionado
    public void eliminarAcredtiacion(int id) {
        for (int i = 0; i < acreditaciones.size(); i++) {
            if (acreditaciones.get(i).getId() == id) {
                acreditaciones.remove(i);
                break;
            }
        }
    }
    
    //Filtar entre las acredticaciones cualquiera que tenga la cadena de texto
    public List <Acreditacion> filtrarAcreditaciones(String texto){
        
        List<Acreditacion> filtradas = new ArrayList<>();
        
        //Sin distinguir mayusculas o minusculas
        String textoMin = texto.toLowerCase();
        
        for(Acreditacion acre : acreditaciones){
            
            //Si el textoMin esta vacia, Java considera que una cadena vacia esta contenida en cualqueri cadena de texto
            if(acre.getNombreYApellido().toLowerCase().contains(textoMin) || acre.getEmpresaCentro().toLowerCase().contains(textoMin) || String.valueOf(acre.getCategoria()).toLowerCase().contains(textoMin)){
                filtradas.add(acre);
            }   
        }  
        return filtradas;   
    }
    
    public List <Acreditacion> filtrarAcreditacionesVIP(){
        List<Acreditacion> filtradas = new ArrayList<>();
        
        for(Acreditacion acre : acreditaciones){
            if(String.valueOf(acre.getCategoria()).toLowerCase().equals("vip")){
                filtradas.add(acre);    
            }
        }
        
        return filtradas; 
    }
    
    //Devolver toda la lista de manera que no se pueda modificar
    public List<Acreditacion> getAcreditaciones() {
        return Collections.unmodifiableList(acreditaciones);
    }
    
}

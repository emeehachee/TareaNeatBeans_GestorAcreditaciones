/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.oscarmartin_tarea23.controller;

import com.mycompany.oscarmartin_tarea23.modelo.Acreditacion;
import com.mycompany.oscarmartin_tarea23.modelo.Categoria;
import com.mycompany.oscarmartin_tarea23.view.VentanaSecundaria;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.border.Border;
import javax.swing.border.LineBorder;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/**
 *
 * @author Alumno
 */
public class VentanaSecundariaController {
    
    private final VentanaSecundaria vista;  
    
    //Acreditacion que se devuelve despues de confirmar en el formulario
    private Acreditacion resultadoAcreditacion;
    
    public VentanaSecundariaController(VentanaSecundaria vista, Acreditacion acre) {
        this.vista = vista;
        this.resultadoAcreditacion=null;
        
        //Si la acreditacion ya tiene datos (editar) seteo sus valores para que no aparezcan los predefinidos
        if(acre!=null) {
            vista.setNombreApellidos(acre.getNombreYApellido());
            vista.setEmpresaCentro(acre.getEmpresaCentro());
            
            //Concordancia con entre el jComboBox(minusucals) y el enum(mayusculas)
            if(acre.getCategoria()==Categoria.ASISTENTE) {
                vista.setCategoria("Asistente");
            }else if (acre.getCategoria() == Categoria.PONENTE) {
                vista.setCategoria("Ponente");
            }else {
                vista.setCategoria("VIP");
            }
            
            vista.setTamanioNombre(acre.getTamanioNombre());
            
            if(acre.isAccesoPrensa()){
                vista.setChexBoxAccesoPrensa(true);
                vista.addcolorTarjea(Color.YELLOW);
            }else{
                vista.setChexBoxAccesoPrensa(false);
                vista.addcolorTarjea(Color.white);
            }
        }
        
        //Llamo al metodo actualizar viste que setea los datos en la tarjeta
        actualizarVista();
        
        //Actulizar Nombre
        this.vista.addActualizarNombre(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                //Llamo al metodo para actualziar vista
                actualizarVista();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                actualizarVista();
            }

            //No se puede borrar este metodo al ser un Listener
            //No se usa porque detecta cambios de atributos del texto, no la insercion o eliminacion de caracteres
            @Override
            public void changedUpdate(DocumentEvent e) {
            }
        });
        
        //Actualizar Empresa
        this.vista.addActualizarEmpresa(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
               actualizarVista();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                actualizarVista();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
            }
        });
        
        //Actualizar Categoria
        this.vista.addActualizarCategoria(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                actualizarVista();
            }
        });
        
        //Actualizar tamaño letra del nombre
        this.vista.addActualizarTamanioLetra(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent e) {
                actualizarVista();
            }
        });
        
        //Pasar el raton por la tarjeta
        this.vista.addRatonTarjeta(new MouseAdapter() {
            @Override
            public void mouseExited(MouseEvent e) {
                //Llamo al metodo para quitar el borde a la tarjeta
               ratonTarjeta(false);  
            }
            
            @Override
            public void mouseEntered(MouseEvent e) {
                //Aqui para poner
                ratonTarjeta(true);
            }
        });
        
        //Foco del nombre
        this.vista.addFocoNombre(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                //Llamo al metodo focoNombre si lo tiene 
                focoNombre(false);
            }

            @Override
            public void focusGained(FocusEvent e) {
                //O si no
                focoNombre(true);
                
            }           
        });
        
        //Foco de la empresa
        this.vista.addFocoEmpresa(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                focoEmpresa(false);
            }

            @Override
            public void focusGained(FocusEvent e) {
                focoEmpresa(true);
            }
        });
        
        //Boton cancelar
        this.vista.addCancelar(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //Llamo a su metodo para cerrar la ventana
                cancelar();
               
            }
        });
        
        //Boton confirmar pase
        this.vista.addConfirmarPase(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //Llmao a su metodo para confirmar el pase si todo es correcto
                confirmarPase();
            }
        });
        
        this.vista.addAccesoZonaPrensa(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               accesoZonaPrensa();
            }
        });
    }
    
    //Metodo para actualizar la vista, recoge los datos de los txt y valida si son nulos para poner los valores por defecto o los que ya estan
    public void actualizarVista(){      
        //Recgo los valores de la vista y no del objeto acreditacion para que se actualize la vista si cambiamos informacion
        String nombre = this.vista.getNombreApellidos();
        
        //Si es vacio en la tarjeta aparece el valor por defecto, si no se muestra el valor que este en el campo 
        if(nombre.trim().isEmpty()){
            this.vista.setNombreVistaPrevia("NOMBRE Y APELLIDOS");            
        }else{
            this.vista.setNombreVistaPrevia(nombre);
            
            //y quito el borde de error si estaba puesto
            this.vista.addBorderErrorNombre(false);
        }
        
        String empresa = this.vista.getEmpresaCentro();
        
        if(empresa.trim().isEmpty()){
            this.vista.setEmpresaVistaPrevia("Empresa / Institucion");
        }else{
            this.vista.setEmpresaVistaPrevia(empresa);
            this.vista.addBorderErrorEmpresa(false);
        }
        
        String categoria = this.vista.getCategoria();   
        int tamanioNombre = this.vista.getTamanioNombre();
        
        this.vista.setCategoriaVistaPrevia(categoria);
        this.vista.setTamanioNombreVistaPrevia(tamanioNombre);
        
        //Color de texto y de la cabecera..
        this.vista.setColorTexto(Color.WHITE);
        //Se llama al metodo dentro, porque este devuelve un color en base a la categoria pasada, y con el set, lo seteamos directamente
        this.vista.setColorCabecera(colorCabecera(categoria));
    }
    
    //Metodo para elegir el color de la cabecera en base a la categoria elegida (y retornarlo)
    public Color colorCabecera(String categoria){
        
        String categoriaLower= categoria.toLowerCase();
        
        //Color por defecto
        Color color = Color.BLACK;
        
        if(categoriaLower.equals("vip")){
            color = new Color(184, 92, 29);
        }else if (categoriaLower.equals("ponente")){
            color = new Color(37, 99, 166);
        }else if (categoriaLower.equals("asistente")){
            color = new Color(36, 122, 82);
        }
        
        return color;  
    }
    
    //Metodo para que cuando se pasa el cursor por la tarjeta se ponga un borde azul mas ancho
    //cuando se sale vuelve al borde normal
    public void ratonTarjeta(Boolean raton){
        Border borde;
        
        if(raton){
            borde = new LineBorder(Color.BLUE, 3);
            
        }else{
             borde = new LineBorder(Color.BLACK, 1);
        }
        
        //Llamo al metodo actualizarBordeTarjeta y le paso el borde elegido
        this.vista.actualizarBordeTarjeta(borde);      
    }
    
    //Metodo para el foco del nombre
    public void focoNombre(Boolean foco){
        
        //Si el foco esta puesto cambia la etiquta de ayuda, si no, se pone la etiqueta por defecto
        if(foco){
            this.vista.setEtiquetaAyuda(" Escribe tu nombre ");
        }else{
            this.vista.setEtiquetaAyuda(" Completa los datos para generar la acreditación");
            
            //Si el nombre al salirse del foco esta vacio, pongo el borde en rojo, si no, lo quito
            if(this.vista.getNombreApellidos().trim().isEmpty()) {
                this.vista.addBorderErrorNombre(true);
            }else {
                this.vista.addBorderErrorNombre(false);
            }
        }
    }
    
    //Metodo para el foco de la empresa
    public void focoEmpresa(Boolean foco){
        
        if(foco){
            this.vista.setEtiquetaAyuda(" Escribe tu empresa");
        }else{
            this.vista.setEtiquetaAyuda(" Completa los datos para generar la acreditación");
            
            if (this.vista.getEmpresaCentro().trim().isEmpty()) {
                this.vista.addBorderErrorEmpresa(true);
            } else {
                this.vista.addBorderErrorEmpresa(false);
            }
        }      
    }
    
    //Metodo para confirmar pase
    public void confirmarPase(){
        
        //Cojo los nombres y valido si estan vacios
        String nombre = this.vista.getNombreApellidos();
        String empresa = this.vista.getEmpresaCentro();
        
        boolean nombreVacio = false;
        boolean empresaVacia = false;
        
        //Sin else en ambos porque quitar el borde rojo ya lo hace el metodo actulizarVista()
        if(nombre.trim().isEmpty()){
            this.vista.addBorderErrorNombre(true);
            nombreVacio=true;
        }
        
        
        if(empresa.trim().isEmpty()){
                this.vista.addBorderErrorEmpresa(true);
                empresaVacia=true;
        }  
        
        //Si no estan vacios, recojo la categorio y el tamaño y creo el objeto Acreditacion para retornaarlo
        //Si esta vacio muestra el error y no dejo confimar pase
        if(!nombreVacio && !empresaVacia){
            //El jcomboBox lo devuelve en minsuculas, por eso se pasa a mayusculas
            Categoria categoria = Categoria.valueOf(this.vista.getCategoria().toUpperCase());
            int tamanio = this.vista.getTamanioNombre();         
            boolean accesoPrensa=this.vista.isAccesoSelecionado();
            resultadoAcreditacion = new Acreditacion(nombre, empresa, categoria, tamanio,accesoPrensa);

            this.vista.dispose();  
        }else{
            this.vista.mostrarError("Tienes que rellenar los campos obligatorios!"); 
        }
    }
    
    //Metodo para el boton cancelar, que cierra la ventana
    public void cancelar(){
        this.vista.dispose();
    }
    
    //Metodo para devolver la acreditacion despues de darle a confirmar pase
    public Acreditacion getAcreditacion() {
        return resultadoAcreditacion;
    }
    
    public void accesoZonaPrensa(){
        boolean seleccionado=this.vista.isAccesoSelecionado();
        
        if(seleccionado){
            Color color = color = new Color(255,255,153);
            this.vista.addcolorTarjea(color);
        }else{
            this.vista.addcolorTarjea(Color.white);
        }
        
        actualizarVista();
    }
    
    
}

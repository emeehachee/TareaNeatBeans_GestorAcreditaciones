/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.oscarmartin_tarea23.controller;

import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLaf;
import com.formdev.flatlaf.FlatLightLaf;
import com.mycompany.oscarmartin_tarea23.modelo.Acreditacion;
import com.mycompany.oscarmartin_tarea23.modelo.Categoria;
import com.mycompany.oscarmartin_tarea23.modelo.GestionAcreditaciones;
import com.mycompany.oscarmartin_tarea23.view.VentanaPrincipal;
import com.mycompany.oscarmartin_tarea23.view.VentanaSecundaria;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/**
 *
 * @author Alumno
 */
public class VentanaPrincipalController {
    
    private final VentanaPrincipal vista;
    private final GestionAcreditaciones modelo;
    
    //Variable para confimar si se ha realizado minimo un cambio antes de salir 
    private boolean cambioRealizado;

    public VentanaPrincipalController(VentanaPrincipal vista, GestionAcreditaciones modelo) {
        this.vista = vista;
        this.modelo = modelo;
        this.cambioRealizado = false;
        
        //Filtrar Acreditaciones
        this.vista.addFiltrarAcreditaciones(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                //Llamo al metodo para filtrar las acreditaciones
                filtrarAcreditaciones();               
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                filtrarAcreditaciones();
            }
            
            //No se puede borrar este metodo al ser un Listener
            //No se usa porque detecta cambios de atributos del texto, no la insercion o eliminacion de caracteres
            @Override
            public void changedUpdate(DocumentEvent e) {               
            }
        });
        
        //Nueva acreditacion
        this.vista.addNuevaAcreditacion(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {           
                //Metodo para añadir una nueva Acreditacion
                nuevaAcreditacion();
            }
        });
        
        //Borrar una acreditacion
        this.vista.addEliminarAcreditacion(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //Metodo para eliminar una nueva Acreditacion
                eliminarAcreditacion();
            }
        });
        
        //Editar una acreditacion
        this.vista.addEditarAcreditacion(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //Metodo para editar una nueva Acreditacion
                editarAcreditacion();
            }
        });
        
        //Cambiar de tema
        this.vista.addCambiarTemaListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //Metodo para cambiar de tema
                cambiarTema();
            }
        });
        
        //Cerrar ventana
        this.vista.addCerrarPestaña(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                //Metodo para cerrar ventana
                cerraVentana();
            }         
        });
        
        //Doble click
        this.vista.addDobleClick(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                //Si son dos click-> llamo al metodo para editar la acreditacion pulsada
                if(e.getClickCount()==2){
                    editarAcreditacion();
                }         
            }      
        });
        
        this.vista.addDuplicarAcreditacion(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                duplicar();
            }
        });
    }
    
    //Metodo para mostrar las acreditaciones 
    public void mostrarAcreditaciones(){
        //Se llama al metodo refrescarLista de la vista y se le pasa lo la lista de acreditaciones que haya en el modelo
        //llamando a su metodo getAcreditaciones
        this.vista.refrescarLista(modelo.getAcreditaciones());
    }
    
    //Metodo para mostara las acreditaciones filtradas
    public void filtrarAcreditaciones(){
        //Se recoge el texto del txt_buscador
        String texto = this.vista.getTextoBuscador();
        
        //Y se esta vez al metodo del modelo filtrarAcreditaciones al que se le pasa el texto recogio
        this.vista.refrescarLista(modelo.filtrarAcreditaciones(texto));
    }
    
    //Metodo para añadir una nueva acreditacion
    public void nuevaAcreditacion(){
       //Recogo la acreditacion que devuelve el metodo abrirVentanaAcreditacion , y le paso null al ser una acreditacion nueva
       //se pondran entonces los datos por defecto
       Acreditacion acre= abrirVentanaAcreditacion(null);
       
       //Si el usuario ha confirmado la nueva acreditacion...
       if(acre!=null){
           //Añado la acreditacion a la lista
           this.modelo.aniadirAcreditacion(acre);
           //Actualizo la vista de la lista y el contador
           filtrarAcreditaciones();
           actualizarContador();
           //y ya la variable pasa a ser true por que se ha realizado un cambio
           cambioRealizado=true;  
       }
    }
   
    //Metodo para eliminar una acreditacion
    public void eliminarAcreditacion(){
       
       Acreditacion acre = this.vista.getAcreditacionSeleccionada();
       
       //Si la acredticacion es nula (no se pulado ninguna) muestro el error llamando al metodo mostrarAvisto
       if(acre==null){
           this.vista.mostrarAvisto("No se ha seleccionado ninguna fila");
       }else{
           //Si no muestro una vetanan para la confirmacion con el metodo mostrarConfirmacion
           boolean confirmacion=this.vista.mostrarConfirmacion("Quieres eliminar la acreditacion?");
           
           //Si es true, elimino la acreditacion
           if(confirmacion){
               this.modelo.eliminarAcredtiacion(acre.getId());
               filtrarAcreditaciones();
               actualizarContador();
               cambioRealizado = true;
           }
       }
    }
   
    //Metodo para editar una acreditacion
    public void editarAcreditacion(){
       
        Acreditacion datosAcreditacion = this.vista.getAcreditacionSeleccionada();

        if(datosAcreditacion==null){
            this.vista.mostrarAvisto("No se ha seleccionado ninguna fila");
        }else{
            //Abro la segunda ventana , pasandole la acreditacion seleccioanda
            //para que se setten sus datos
            Acreditacion acre = abrirVentanaAcreditacion(datosAcreditacion);
            
            //Si el usuario ha confiramdo los cambios
            if(acre!=null){
                //Busco el indice(posicion en la lista) de la acreditacion seleccionada en el modelo
                int indice = modelo.getAcreditaciones().indexOf(datosAcreditacion);

                //Actualizo los datos de ese indice ( se conversva el id porque el metodo editarAcreditacion modifica todo 
                //pero no toca el id del objeto acreditacion)
                this.modelo.editarAcreditacion(indice, acre);

                filtrarAcreditaciones();
                cambioRealizado = true;
            }
        }
    }
   
    //Metodo para abrir la segunda ventana al que se le pasa una acreditacion (o null)
    public Acreditacion abrirVentanaAcreditacion(Acreditacion acre){
        
        //Ventana modal
        VentanaSecundaria ventanaSec = new VentanaSecundaria(vista, true);
        
        //No le paso el modelo porque no se va a usar, pero si el objeto acredication
        VentanaSecundariaController ventanaSecundariaController =new VentanaSecundariaController(ventanaSec,acre);

        ventanaSec.setVisible(true);
              
        //Retorno la acreditacion (o null) que devuelve el metodo getAcreditacion
        Acreditacion acreDevuelta = ventanaSecundariaController.getAcreditacion();  ;
        return acreDevuelta;
    }
   
    //Metodo para actualizar el contador
    public void actualizarContador(){
        //Se llama al metodo de la vista setAcreditacionesEmtidias y se le pasa el tamaño de la lista gracias al metodo
        // del modelo getAcreditaciones al que lo hacemos un size
        
        List<Acreditacion> acreditacionesVIP= this.modelo.filtrarAcreditacionesVIP();
        this.vista.setAcreditacionesEmtidias(modelo.getAcreditaciones().size(), acreditacionesVIP.size());
    }
    
    //Metodo para cambiarTema
    public void cambiarTema(){
        
        boolean tglSeleccionado=this.vista.isTglSeleccionado();
        
        //Si es true, seteo el modo oscuro y el texto correspondiente
        if(tglSeleccionado){          
            FlatDarkLaf.setup();
            this.vista.setTextoTema("Modo Claro");        
        }else{
            //Si no, modo claro
            FlatLightLaf.setup();
            this.vista.setTextoTema("Modo Oscuro");
        }
        
        //Actualizo la apariencia de la interfaz para aplicar el nuevo tema
        FlatLaf.updateUI();     
    }
   
    //Metodo para cerra la ventana
    public void cerraVentana(){
        //Si ha habido un cambio, se necesita confimracion
        if(cambioRealizado){
            boolean confirmacion=this.vista.mostrarConfirmacion("Quieres cerrar la ventana?");
            
            //Si el usuario confirma, cierro la ventana
            if(confirmacion){
                this.vista.dispose(); 
            }
        }else{
            //Si no , se cierra sin preguntar
            this.vista.dispose();
        }      
    }
    
    public void duplicar(){
        
        Acreditacion datosAcreditacion = this.vista.getAcreditacionSeleccionada();

        if(datosAcreditacion==null){
            this.vista.mostrarAvisto("No se ha seleccionado ninguna fila");
        }else{
            boolean acceso = datosAcreditacion.isAccesoPrensa();
            String nombre=datosAcreditacion.getNombreYApellido();
            String empresa = datosAcreditacion.getEmpresaCentro();
            Categoria categoria = datosAcreditacion.getCategoria();

            int tamanioNombre= datosAcreditacion.getTamanioNombre();
            
            String nombreCopia=nombre+"copia";
            
            Acreditacion acreditacionDuplicada = new Acreditacion(nombreCopia,empresa,categoria,tamanioNombre,acceso);
            
            this.modelo.aniadirAcreditacion(acreditacionDuplicada);
            
            filtrarAcreditaciones();
            actualizarContador();
            
        }
    }
    
}

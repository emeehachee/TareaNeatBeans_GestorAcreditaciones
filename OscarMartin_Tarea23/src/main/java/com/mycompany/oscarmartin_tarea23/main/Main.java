/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.oscarmartin_tarea23.main;

import com.formdev.flatlaf.FlatLightLaf;
import com.formdev.flatlaf.intellijthemes.materialthemeuilite.FlatMTLightOwlIJTheme;
import com.mycompany.oscarmartin_tarea23.controller.VentanaPrincipalController;
import com.mycompany.oscarmartin_tarea23.modelo.GestionAcreditaciones;
import com.mycompany.oscarmartin_tarea23.view.VentanaPrincipal;

/**
 *
 * @author Alumno
 */
public class Main {
    
    public static void main(String[] args) {
        
        //Tema claro nada mas inicar la aplicacion
        FlatLightLaf.setup();
        
        VentanaPrincipal vista = new VentanaPrincipal();
        GestionAcreditaciones modelo = new GestionAcreditaciones();
    
        new VentanaPrincipalController(vista,modelo);
        
        //Hago la vista principal visible
        vista.setVisible(true);
        
    }
    
}

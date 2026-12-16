/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.oscarmartin_tarea23.view;

import com.mycompany.oscarmartin_tarea23.modelo.Acreditacion;
import java.awt.event.ActionListener;
import java.awt.event.MouseListener;
import java.awt.event.WindowListener;
import java.util.List;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.event.DocumentListener;

/**
 *
 * @author Alumno
 */
public class VentanaPrincipal extends javax.swing.JFrame {
    
    //almcancena objetos Acreditacion
    private final DefaultListModel<Acreditacion> modeloLista= new DefaultListModel<>();
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaPrincipal.class.getName());

    /**
     * Creates new form VentanaPrincipal
     */
    public VentanaPrincipal() {
        initComponents();
        
        //Para que aparezca centrado en la pantalla
        setLocationRelativeTo(null);
        
        //Establezco el tamano minimo de le ventana (el que aparece en Design) no se puede hacer mas pequeño pero si mas grande
        setMinimumSize(getSize());
        
        //seteo el modelo al jList
        lst_acreditaciones.setModel(modeloLista);
        
        //Metodo para añadir titulo y icono a la vettana
        configurarVentana();
        
        //FlatLaf, botones redondos, placeholder...
        personalizarComponentes();
    }
    
    //Puente filtrar acreditaciones
    public void addFiltrarAcreditaciones(DocumentListener l){
        //getDocument para coger el documento del jtextField y poder añadirle el Document Listener que detecta los cambios en su contenido
        //sin el no se permite hacer .addDocumetnListener
        txt_buscador.getDocument().addDocumentListener(l);
    }
    
    //Puente cambiar tema
    public void addCambiarTemaListener(ActionListener l){
        tgl_tema.addActionListener(l);
    }
    
    //Puente nueva acreditacion
    public void addNuevaAcreditacion(ActionListener l){
        btn_nueva.addActionListener(l);
    }
    
    //Puente editar acreditacion
    public void addEditarAcreditacion(ActionListener l){
        btn_editar.addActionListener(l);
    }
    
    //Puente eliminar acreditacion
    public void addEliminarAcreditacion(ActionListener l){
        btn_eliminar.addActionListener(l);
    }
    
    //Puente cerrar pestaña
    public void addCerrarPestaña(WindowListener l){
        //This para referinos al JFRAME
        this.addWindowListener(l);
    }
    
    //Puente doble click
    public void addDobleClick(MouseListener l){
        lst_acreditaciones.addMouseListener(l);
    }
    
    public void addDuplicarAcreditacion(ActionListener l){
        btn_duplicar.addActionListener(l);
    }
    
    //Get del texto a buscar
    public String getTextoBuscador(){
        return txt_buscador.getText();
    }
    
    //Get de la acreditacion seleccionada
    public Acreditacion getAcreditacionSeleccionada() {
        return lst_acreditaciones.getSelectedValue();
    }
    
    //Set del total de las acreditaciones emitidas
    public void setAcreditacionesEmtidias(int total, int VIP){
        lbl_contador.setText(String.valueOf(total));
        lbl_contadorVip.setText(String.valueOf(VIP));
    }
    
    //is del tlg seleccionado
    public boolean isTglSeleccionado(){
        boolean seleccionado = tgl_tema.isSelected();
        
        return seleccionado;
    }
    
    //Cambiar el texto de dentro del boton a modo oscuro/claro
    public void setTextoTema(String texto){
        tgl_tema.setText(texto);
    }
    
    //Metodo para mostarr un aviso con el mensaje pasado como parametro
    public void mostrarAvisto(String mensaje){
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
    
    //Metodo para mostar una confirmacion y devuelvo true si el usuario pulsa Si
    public boolean mostrarConfirmacion(String mensaje){
        
        boolean respuesta=false;
        
        int opcion = JOptionPane.showConfirmDialog(this, mensaje, "confirmacion", JOptionPane.YES_NO_OPTION);

        if(opcion == JOptionPane.YES_OPTION){
            respuesta=true;
        }
        
        return respuesta;      
    }
    
    //Metodo para refrescar la lista (jList) en base a la lista pasada 
    public void refrescarLista(List<Acreditacion> acreditaciones){
        modeloLista.clear();
        for(Acreditacion acre: acreditaciones){
            modeloLista.addElement(acre);
        } 
    }
    
    //Metodo para configurar la ventana (añadir titulo e icono)
    public void configurarVentana(){
        setTitle("Gestor de acreditaciones");
        setIconImage(new ImageIcon(getClass().getResource("/icons/acreditacion.png")).getImage());
    }
    
    //Metodo para persolanizar los Componetnes
    public void personalizarComponentes(){
        
        //PlaceHolder
        txt_buscador.putClientProperty( "JTextField.placeholderText","Filtrar por nombre, empresa o categoria...");
        
        //Botenes con esquinas redondas
        tgl_tema.putClientProperty("JButton.buttonType", "roundRect");
        btn_nueva.putClientProperty("JButton.buttonType", "roundRect");
        btn_editar.putClientProperty("JButton.buttonType", "roundRect");
        btn_eliminar.putClientProperty("JButton.buttonType", "roundRect");

        //Boton para borrar el contenido del buscador
        txt_buscador.putClientProperty("JTextField.showClearButton", true);        
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lbl_contador1 = new javax.swing.JLabel();
        txt_buscador = new javax.swing.JTextField();
        tgl_tema = new javax.swing.JToggleButton();
        scp_acreditaciones = new javax.swing.JScrollPane();
        lst_acreditaciones = new javax.swing.JList<>();
        btn_nueva = new javax.swing.JButton();
        btn_editar = new javax.swing.JButton();
        btn_eliminar = new javax.swing.JButton();
        lbl_emitidas = new javax.swing.JLabel();
        lbl_contador = new javax.swing.JLabel();
        btn_duplicar = new javax.swing.JButton();
        lbl_vip = new javax.swing.JLabel();
        lbl_contadorVip = new javax.swing.JLabel();

        lbl_contador1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbl_contador1.setText("0");

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("Gestor de Acreditaciones");
        setLocation(new java.awt.Point(500, 500));

        tgl_tema.setText("Modo Oscuro");

        scp_acreditaciones.setViewportView(lst_acreditaciones);

        btn_nueva.setText("Nueva");

        btn_editar.setText("Editar");

        btn_eliminar.setText("Eliminar");

        lbl_emitidas.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbl_emitidas.setText("Total emitidas:");

        lbl_contador.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbl_contador.setText("0");

        btn_duplicar.setText("Duplicar");

        lbl_vip.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbl_vip.setText("| Pases VIP:");

        lbl_contadorVip.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbl_contadorVip.setText("0");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(60, 60, 60)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lbl_emitidas, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_contador)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbl_vip)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbl_contadorVip)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btn_duplicar)
                        .addGap(28, 28, 28)
                        .addComponent(btn_nueva)
                        .addGap(31, 31, 31)
                        .addComponent(btn_editar)
                        .addGap(38, 38, 38)
                        .addComponent(btn_eliminar))
                    .addComponent(scp_acreditaciones, javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addComponent(txt_buscador, javax.swing.GroupLayout.PREFERRED_SIZE, 596, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(tgl_tema, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(40, 40, 40))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txt_buscador, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tgl_tema, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(29, 29, 29)
                .addComponent(scp_acreditaciones, javax.swing.GroupLayout.DEFAULT_SIZE, 171, Short.MAX_VALUE)
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_emitidas, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_eliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_editar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_nueva, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbl_contador)
                    .addComponent(btn_duplicar, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbl_vip, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbl_contadorVip))
                .addGap(51, 51, 51))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_duplicar;
    private javax.swing.JButton btn_editar;
    private javax.swing.JButton btn_eliminar;
    private javax.swing.JButton btn_nueva;
    private javax.swing.JLabel lbl_contador;
    private javax.swing.JLabel lbl_contador1;
    private javax.swing.JLabel lbl_contadorVip;
    private javax.swing.JLabel lbl_emitidas;
    private javax.swing.JLabel lbl_vip;
    private javax.swing.JList<Acreditacion> lst_acreditaciones;
    private javax.swing.JScrollPane scp_acreditaciones;
    private javax.swing.JToggleButton tgl_tema;
    private javax.swing.JTextField txt_buscador;
    // End of variables declaration//GEN-END:variables
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package com.mycompany.oscarmartin_tarea23.view;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.FocusListener;
import java.awt.event.MouseListener;
import javax.swing.JOptionPane;
import javax.swing.border.Border;
import javax.swing.event.ChangeListener;
import javax.swing.event.DocumentListener;

/**
 *
 * @author Alumno
 */
public class VentanaSecundaria extends javax.swing.JDialog {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaSecundaria.class.getName());

    /**
     * Creates new form VentanaSecundaria
     */
    public VentanaSecundaria(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        
        //Para que aprezca centrado respecto al padre
        setLocationRelativeTo(parent);
        
        //Establezco el tamano minimo de le ventana (el que aparece en Design) no se puede hacer mas pequeño pero si mas grande
        setMinimumSize(getSize());
        
        //FlatLaf, botones redondos, placeholder...
        personalizarComponentes();
    }
    
    //Puente actualizar nombre
    public void addActualizarNombre(DocumentListener l){
        txt_nombreApellidos.getDocument().addDocumentListener(l);
    }
    
    //Puente actualizar empresa
    public void addActualizarEmpresa(DocumentListener l){
        txt_empresaCentro.getDocument().addDocumentListener(l);
    }
        
    //Puente actualizar categoria
    public void addActualizarCategoria(ActionListener l){
        cbx_categoria.addActionListener(l);
    }
    
    //Puente actualizar tamaño nombre
    public void addActualizarTamanioLetra(ChangeListener l){
        //Se usa el escuchaor ChangeListener detectar los cambios en el valor del jSlider
        slr_tamanio.addChangeListener(l);
    }
    
    //Puente pasar raton por tarjeta
    public void addRatonTarjeta(MouseListener l){
        //Se usa el escuchador MouseListener, para el evento de pasr el cursor por la tarjeta
        pnl_tarjeta.addMouseListener(l);
    }
    
    //Puente foco nombre
    public void addFocoNombre(FocusListener l){
        //Se usa el escuchador FocusListener, para el evento de poner el foco en el campo
        txt_nombreApellidos.addFocusListener(l);
    }
    
    //Puente foco empresa
    public void addFocoEmpresa(FocusListener l){
        txt_empresaCentro.addFocusListener(l);
    }
    
    //Puente cancelar
    public void addCancelar(ActionListener l){
        btn_cancelar.addActionListener(l);
    }
    
    public void addAccesoZonaPrensa(ActionListener l){
        cbx_accesoZonaPrensa.addActionListener(l);
    }
    
    //Puente confirmar pase
    public void addConfirmarPase(ActionListener l){
        btn_confirmar.addActionListener(l);  
    }
    
    //Get del nombre 
    public String getNombreApellidos(){
        return txt_nombreApellidos.getText();
    }
    
    //Get de la empresa
    public String getEmpresaCentro(){
        return txt_empresaCentro.getText();
    }
    
    //Get de la categoria
    public String getCategoria(){
        String opcion = (String) cbx_categoria.getSelectedItem();
        
        return opcion;
    }
    
    //Get del tamaño del nombre
    public int getTamanioNombre(){
        int tam = slr_tamanio.getValue();
        
        return tam;
    }
    
    //set del nombre
    public void setNombreApellidos(String nombre){
        txt_nombreApellidos.setText(nombre);
    }
    
    //set de la empresa
    public void setEmpresaCentro(String empresa){
        txt_empresaCentro.setText(empresa);
    }
    
    //set de la categoria
    public void setCategoria(String categoria){
        cbx_categoria.setSelectedItem(categoria);
    }
    
    //set del tamaño de nombre
    public void setTamanioNombre(int tamanio){
        slr_tamanio.setValue(tamanio);
    }
    
    //set del nombre en la vista previa (tarjeta)
    public void setNombreVistaPrevia(String nombre){
        lbl_nombre.setText(nombre);
    }
    
    //set del taamño del nombre en la vista previa (tarjeta)
    public void setTamanioNombreVistaPrevia(int tamanio){
        //Misma fuente, solo cambio el tamanio
        lbl_nombre.setFont(new Font("Segoe UI", Font.BOLD, tamanio));
    }
    
    //set de lña empresa en la vista previa (tarjeta)
    public void setEmpresaVistaPrevia(String empresa){
        lbl_empresa.setText(empresa);
    }
    
    //set de la categoria en la vista previa (tarjeta)
    public void setCategoriaVistaPrevia(String categoria){
        lbl_categoria.setText(categoria.toUpperCase());
    }
    
    //set del color de la cabecera en la vista previa (tarjeta)
    public void setColorCabecera(Color color){
        lbl_categoria.setBackground(color);
    }
    
    //set del color de texto de la categoria en la vista previa (tarjeta)
    public void setColorTexto(Color color){
        lbl_categoria.setForeground(color);
    }
    
    //set del la etiqueta de ayuda 
    public void setEtiquetaAyuda(String texto){
        lbl_ayuda.setText(texto);
    }
    
    //Metodo para cambiar el borde de la tarjeta
    public void actualizarBordeTarjeta(Border borde){
        pnl_tarjeta.setBorder(borde);
    }
    
    //Metodo para añadir/quitar un borde de error al txt de nombre 
    public void addBorderErrorNombre(Boolean borde){
        if(borde){
            txt_nombreApellidos.putClientProperty("JComponent.outline", "error");
        }else{
            txt_nombreApellidos.putClientProperty("JComponent.outline", null);
        }
    }
    
    //Metodo para añadir/quitar un borde de error al txt de empresa 
    public void addBorderErrorEmpresa(Boolean borde){
        if(borde){
            txt_empresaCentro.putClientProperty("JComponent.outline", "error");
        }else{
            txt_empresaCentro.putClientProperty("JComponent.outline", null);
        }
    }
    
    //Metodo para mostrar un error, con el mensaje que se le pasa como parametro
    public void mostrarError(String mensaje){
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
    
    //Metodo para personalizar Componentes
    public void personalizarComponentes(){
        //PlaceHolders
        txt_nombreApellidos.putClientProperty("JTextField.placeholderText","Introduce tu nombre y apellidos");
        txt_empresaCentro.putClientProperty("JTextField.placeholderText","Introduce tu empresa o centro");
        
        //Botones esquinas redondeadas
        btn_confirmar.putClientProperty("JButton.buttonType", "roundRect");
        btn_cancelar.putClientProperty("JButton.buttonType", "roundRect");      
    }
    
   public boolean isAccesoSelecionado(){
       
       return cbx_accesoZonaPrensa.isSelected();
   }
   
   public void addcolorTarjea(Color color){
       
      pnl_tarjeta.setBackground(color);
   }
   
   public void setChexBoxAccesoPrensa(boolean acceso){
       if(acceso){
           cbx_accesoZonaPrensa.setSelected(acceso);
       }else{
           cbx_accesoZonaPrensa.setSelected(acceso);
       }
   }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnl_principal = new javax.swing.JPanel();
        pnl_formulario = new javax.swing.JPanel();
        lbl_etiquetaNombre = new javax.swing.JLabel();
        txt_nombreApellidos = new javax.swing.JTextField();
        lbl_etiquetaEmpresa = new javax.swing.JLabel();
        txt_empresaCentro = new javax.swing.JTextField();
        lbl_etiquetaCategoria = new javax.swing.JLabel();
        cbx_categoria = new javax.swing.JComboBox<>();
        lbl_etiquetaTamanio = new javax.swing.JLabel();
        slr_tamanio = new javax.swing.JSlider();
        btn_cancelar = new javax.swing.JButton();
        btn_confirmar = new javax.swing.JButton();
        cbx_accesoZonaPrensa = new javax.swing.JCheckBox();
        pnl_columnaDerecha = new javax.swing.JPanel();
        pnl_contenedorDerecho = new javax.swing.JPanel();
        pnl_tarjeta = new javax.swing.JPanel();
        lbl_empresa = new javax.swing.JLabel();
        lbl_nombre = new javax.swing.JLabel();
        lbl_categoria = new javax.swing.JLabel();
        lbl_ayuda = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Diseñador de Acreditación");
        setAlwaysOnTop(true);
        setModal(true);
        getContentPane().setLayout(new javax.swing.BoxLayout(getContentPane(), javax.swing.BoxLayout.Y_AXIS));

        pnl_formulario.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lbl_etiquetaNombre.setText("Nombre y apellidos:");
        lbl_etiquetaNombre.setToolTipText("");

        lbl_etiquetaEmpresa.setText("Empresa / Centro");

        lbl_etiquetaCategoria.setText("Categoria del pase:");

        cbx_categoria.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Asistente", "Ponente", "VIP" }));

        lbl_etiquetaTamanio.setText("Tamaño del nombre:");

        slr_tamanio.setMaximum(32);
        slr_tamanio.setMinimum(14);
        slr_tamanio.setValue(20);

        btn_cancelar.setText("Cancelar");

        btn_confirmar.setText("Confirmar Pase");

        cbx_accesoZonaPrensa.setText("Acceso a zona de prensa");

        javax.swing.GroupLayout pnl_formularioLayout = new javax.swing.GroupLayout(pnl_formulario);
        pnl_formulario.setLayout(pnl_formularioLayout);
        pnl_formularioLayout.setHorizontalGroup(
            pnl_formularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_formularioLayout.createSequentialGroup()
                .addGroup(pnl_formularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(pnl_formularioLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btn_cancelar)
                        .addGap(18, 18, 18)
                        .addComponent(btn_confirmar))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnl_formularioLayout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addGroup(pnl_formularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txt_empresaCentro)
                            .addComponent(cbx_categoria, 0, 270, Short.MAX_VALUE)
                            .addComponent(txt_nombreApellidos)
                            .addGroup(pnl_formularioLayout.createSequentialGroup()
                                .addGroup(pnl_formularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lbl_etiquetaTamanio)
                                    .addComponent(lbl_etiquetaCategoria)
                                    .addComponent(lbl_etiquetaEmpresa)
                                    .addComponent(lbl_etiquetaNombre))
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnl_formularioLayout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addGroup(pnl_formularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnl_formularioLayout.createSequentialGroup()
                                .addComponent(cbx_accesoZonaPrensa)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addComponent(slr_tamanio, javax.swing.GroupLayout.DEFAULT_SIZE, 264, Short.MAX_VALUE))))
                .addGap(27, 27, 27))
        );
        pnl_formularioLayout.setVerticalGroup(
            pnl_formularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_formularioLayout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(lbl_etiquetaNombre)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_nombreApellidos, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lbl_etiquetaEmpresa)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_empresaCentro, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lbl_etiquetaCategoria)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cbx_categoria, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lbl_etiquetaTamanio)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(slr_tamanio, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cbx_accesoZonaPrensa)
                .addGap(14, 14, 14)
                .addGroup(pnl_formularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_cancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_confirmar, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(16, Short.MAX_VALUE))
        );

        pnl_columnaDerecha.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        pnl_contenedorDerecho.setBorder(javax.swing.BorderFactory.createTitledBorder("Vista previa en vivo"));

        pnl_tarjeta.setBackground(new java.awt.Color(255, 255, 255));
        pnl_tarjeta.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lbl_empresa.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_empresa.setText("Empresa / Institucion");

        lbl_nombre.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lbl_nombre.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_nombre.setText("NOMBRE Y APELLIDOS");
        lbl_nombre.setMinimumSize(new java.awt.Dimension(215, 0));

        lbl_categoria.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lbl_categoria.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_categoria.setText("ASISTENTE");
        lbl_categoria.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        lbl_categoria.setOpaque(true);

        javax.swing.GroupLayout pnl_tarjetaLayout = new javax.swing.GroupLayout(pnl_tarjeta);
        pnl_tarjeta.setLayout(pnl_tarjetaLayout);
        pnl_tarjetaLayout.setHorizontalGroup(
            pnl_tarjetaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_tarjetaLayout.createSequentialGroup()
                .addGroup(pnl_tarjetaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnl_tarjetaLayout.createSequentialGroup()
                        .addGap(70, 70, 70)
                        .addComponent(lbl_empresa, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(8, 8, 8))
                    .addGroup(pnl_tarjetaLayout.createSequentialGroup()
                        .addGap(57, 57, 57)
                        .addGroup(pnl_tarjetaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_nombre, javax.swing.GroupLayout.DEFAULT_SIZE, 246, Short.MAX_VALUE)
                            .addComponent(lbl_categoria, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addGap(47, 47, 47))
        );
        pnl_tarjetaLayout.setVerticalGroup(
            pnl_tarjetaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_tarjetaLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(lbl_categoria, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lbl_nombre, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lbl_empresa, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(35, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout pnl_contenedorDerechoLayout = new javax.swing.GroupLayout(pnl_contenedorDerecho);
        pnl_contenedorDerecho.setLayout(pnl_contenedorDerechoLayout);
        pnl_contenedorDerechoLayout.setHorizontalGroup(
            pnl_contenedorDerechoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_contenedorDerechoLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(pnl_tarjeta, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(22, 22, 22))
        );
        pnl_contenedorDerechoLayout.setVerticalGroup(
            pnl_contenedorDerechoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_contenedorDerechoLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(pnl_tarjeta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(17, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout pnl_columnaDerechaLayout = new javax.swing.GroupLayout(pnl_columnaDerecha);
        pnl_columnaDerecha.setLayout(pnl_columnaDerechaLayout);
        pnl_columnaDerechaLayout.setHorizontalGroup(
            pnl_columnaDerechaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl_columnaDerechaLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnl_contenedorDerecho, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(31, 31, 31))
        );
        pnl_columnaDerechaLayout.setVerticalGroup(
            pnl_columnaDerechaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_columnaDerechaLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(pnl_contenedorDerecho, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(104, Short.MAX_VALUE))
        );

        lbl_ayuda.setText(" Completa los datos para generar la acreditación");

        javax.swing.GroupLayout pnl_principalLayout = new javax.swing.GroupLayout(pnl_principal);
        pnl_principal.setLayout(pnl_principalLayout);
        pnl_principalLayout.setHorizontalGroup(
            pnl_principalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_principalLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(pnl_principalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbl_ayuda, javax.swing.GroupLayout.PREFERRED_SIZE, 724, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnl_principalLayout.createSequentialGroup()
                        .addComponent(pnl_formulario, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(0, 0, 0)
                        .addComponent(pnl_columnaDerecha, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGap(40, 40, 40))
        );
        pnl_principalLayout.setVerticalGroup(
            pnl_principalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl_principalLayout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(pnl_principalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(pnl_formulario, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnl_columnaDerecha, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbl_ayuda, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(32, Short.MAX_VALUE))
        );

        getContentPane().add(pnl_principal);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_cancelar;
    private javax.swing.JButton btn_confirmar;
    private javax.swing.JCheckBox cbx_accesoZonaPrensa;
    private javax.swing.JComboBox<String> cbx_categoria;
    private javax.swing.JLabel lbl_ayuda;
    private javax.swing.JLabel lbl_categoria;
    private javax.swing.JLabel lbl_empresa;
    private javax.swing.JLabel lbl_etiquetaCategoria;
    private javax.swing.JLabel lbl_etiquetaEmpresa;
    private javax.swing.JLabel lbl_etiquetaNombre;
    private javax.swing.JLabel lbl_etiquetaTamanio;
    private javax.swing.JLabel lbl_nombre;
    private javax.swing.JPanel pnl_columnaDerecha;
    private javax.swing.JPanel pnl_contenedorDerecho;
    private javax.swing.JPanel pnl_formulario;
    private javax.swing.JPanel pnl_principal;
    private javax.swing.JPanel pnl_tarjeta;
    private javax.swing.JSlider slr_tamanio;
    private javax.swing.JTextField txt_empresaCentro;
    private javax.swing.JTextField txt_nombreApellidos;
    // End of variables declaration//GEN-END:variables
}

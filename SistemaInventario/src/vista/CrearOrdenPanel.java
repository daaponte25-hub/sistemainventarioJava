/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package vista;

import Modelo.Operador;
import Modelo.Orden;
import Modelo.Proveedor;
import controlador.OrdenController;
import controlador.ProveedorController;
import dao.ProveedorDAO;
import java.awt.CardLayout;
import java.time.LocalDateTime;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

/**
 *
 * @author 58414
 */
public class CrearOrdenPanel extends javax.swing.JPanel {
    private JPanel contenedorPrincipal;


    /**
     * Creates new form CrearOrdenPanel
     */
    public CrearOrdenPanel() {
        initComponents();
        contenedorPrincipal = null;
    }
    
    private void cargarProveedores() {
    try {
        ProveedorController controller = new ProveedorController();
        List<Proveedor> proveedores = controller.listarProveedores();

        javax.swing.DefaultComboBoxModel<String> modelo = new javax.swing.DefaultComboBoxModel<>();
        for (Proveedor p : proveedores) {
            modelo.addElement(p.getNombreProveedor());
        }
        comboProveedor.setModel(modelo);

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error al cargar proveedores: " + e.getMessage(),
                                      "Error", JOptionPane.ERROR_MESSAGE);
    }
}





    public CrearOrdenPanel(JPanel contenedorPrincipal) {
    this.contenedorPrincipal = contenedorPrincipal;
    initComponents();
    cargarProveedores(); 
}

    
    



    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        botonRegistrarOrden = new javax.swing.JButton();
        botonCancelar = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        campoFechaInicio = new javax.swing.JTextField();
        campoFechaEntrega = new javax.swing.JTextField();
        comboProveedor = new javax.swing.JComboBox<>();
        comboEstado = new javax.swing.JComboBox<>();
        campoTotal = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();

        jPanel1.setBackground(new java.awt.Color(190, 229, 250));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(204, 211, 222));
        jLabel1.setText("Crear Nueva Orden");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(57, 50, -1, -1));

        jSeparator1.setBackground(new java.awt.Color(190, 229, 250));
        jSeparator1.setForeground(new java.awt.Color(190, 229, 250));
        jPanel2.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(57, 88, 917, 10));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 920, 120));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setForeground(new java.awt.Color(255, 255, 255));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 18)); // NOI18N
        jLabel2.setText("Datos generales de la Orden");
        jPanel3.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 28, -1, -1));

        botonRegistrarOrden.setBackground(new java.awt.Color(3, 16, 105));
        botonRegistrarOrden.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 14)); // NOI18N
        botonRegistrarOrden.setForeground(new java.awt.Color(255, 255, 255));
        botonRegistrarOrden.setText("GUARDAR ORDEN");
        botonRegistrarOrden.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonRegistrarOrdenActionPerformed(evt);
            }
        });
        jPanel3.add(botonRegistrarOrden, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 340, 170, -1));

        botonCancelar.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 14)); // NOI18N
        botonCancelar.setText("CANCELAR");
        botonCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonCancelarActionPerformed(evt);
            }
        });
        jPanel3.add(botonCancelar, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 340, 190, -1));

        jLabel4.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 14)); // NOI18N
        jLabel4.setText("Fecha Estimada de Entrega");
        jPanel3.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 150, -1, -1));

        jLabel3.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 14)); // NOI18N
        jLabel3.setText("Fecha de Pedido");
        jPanel3.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 100, -1, -1));

        jLabel5.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 14)); // NOI18N
        jLabel5.setText("Proovedor");
        jPanel3.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 190, -1, -1));

        jLabel6.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 14)); // NOI18N
        jLabel6.setText("Estado");
        jPanel3.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 240, -1, -1));

        jLabel7.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 14)); // NOI18N
        jLabel7.setText("Costo Total Orden");
        jPanel3.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 290, -1, -1));

        campoFechaInicio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                campoFechaInicioActionPerformed(evt);
            }
        });
        jPanel3.add(campoFechaInicio, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 100, 410, -1));

        campoFechaEntrega.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                campoFechaEntregaActionPerformed(evt);
            }
        });
        jPanel3.add(campoFechaEntrega, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 150, 410, 20));

        comboProveedor.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Provedor 1", "Provedor 2", " " }));
        comboProveedor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                comboProveedorActionPerformed(evt);
            }
        });
        jPanel3.add(comboProveedor, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 190, -1, -1));

        comboEstado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Recibido", "En Proceso", "Cancelado" }));
        comboEstado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                comboEstadoActionPerformed(evt);
            }
        });
        jPanel3.add(comboEstado, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 230, -1, -1));

        campoTotal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                campoTotalActionPerformed(evt);
            }
        });
        jPanel3.add(campoTotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 280, 410, -1));

        jLabel8.setText("Formato: YYYY-MM-DD");
        jPanel3.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 120, -1, -1));

        jLabel9.setText("Formato: YYYY-MM-DD");
        jPanel3.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 170, -1, -1));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 130, 710, 450));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 740, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 763, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void campoFechaInicioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_campoFechaInicioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_campoFechaInicioActionPerformed

    private void campoFechaEntregaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_campoFechaEntregaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_campoFechaEntregaActionPerformed

    private void comboEstadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboEstadoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_comboEstadoActionPerformed

    private void comboProveedorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboProveedorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_comboProveedorActionPerformed

    private void campoTotalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_campoTotalActionPerformed


        // TODO add your handling code here:
    }//GEN-LAST:event_campoTotalActionPerformed

    private void botonRegistrarOrdenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonRegistrarOrdenActionPerformed
        try {
        LocalDateTime fechaInicio = utils.Validaciones.validarFecha(campoFechaInicio.getText());
        LocalDateTime fechaEntrega = utils.Validaciones.validarFecha(campoFechaEntrega.getText());
        utils.Validaciones.validarRangoFechas(fechaInicio, fechaEntrega);

        float total = utils.Validaciones.validarTotal(campoTotal.getText());
        String estado = utils.Validaciones.validarTexto((String) comboEstado.getSelectedItem(), "Estado");

        String proveedorNombre = utils.Validaciones.validarTexto((String) comboProveedor.getSelectedItem(), "Proveedor");

        ProveedorController controllerProv = new ProveedorController();
        Proveedor proveedorSeleccionado = controllerProv.buscarPorNombre(proveedorNombre);
        if (proveedorSeleccionado == null) {
            JOptionPane.showMessageDialog(this, "Proveedor no encontrado en la base de datos");
            return;
        }

        Orden orden = new Orden();
        orden.setFecha(fechaInicio);
        orden.setEstado(estado);
        orden.setTotal(total);
        orden.setProveedor(proveedorSeleccionado);

        Operador operadorActual = new Operador();
        operadorActual.setIdUsuario(1); // reemplazar por el id real del usuario logueado
        orden.setOperador(operadorActual);

        OrdenController controller = new OrdenController();
        controller.agregarOrden(orden);

        JOptionPane.showMessageDialog(this, "Orden registrada exitosamente");
        CardLayout cl = (CardLayout) contenedorPrincipal.getLayout();
        cl.show(contenedorPrincipal, "ordenes");

    } catch (IllegalArgumentException ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Error de validación", JOptionPane.ERROR_MESSAGE);
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error al registrar la orden: " + e.getMessage(),
                                      "Error", JOptionPane.ERROR_MESSAGE);
    }

    }//GEN-LAST:event_botonRegistrarOrdenActionPerformed

    private void botonCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonCancelarActionPerformed
        CardLayout cl = (CardLayout) contenedorPrincipal.getLayout();
        cl.show(contenedorPrincipal, "ordenes");
    }//GEN-LAST:event_botonCancelarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonCancelar;
    private javax.swing.JButton botonRegistrarOrden;
    private javax.swing.JTextField campoFechaEntrega;
    private javax.swing.JTextField campoFechaInicio;
    private javax.swing.JTextField campoTotal;
    private javax.swing.JComboBox<String> comboEstado;
    private javax.swing.JComboBox<String> comboProveedor;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JSeparator jSeparator1;
    // End of variables declaration//GEN-END:variables
}

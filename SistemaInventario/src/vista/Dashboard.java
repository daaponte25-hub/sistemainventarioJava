/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;

import Modelo.Conectarbd;
import java.awt.CardLayout;
import javax.swing.JPanel;
import vista.Sidebar;
import java.sql.Connection;


/**
 *
 * @author 58414
 */
public class Dashboard extends javax.swing.JFrame {

    private CardLayout cardLayout;
    private JPanel contentPanel;

    public Dashboard(String Role) {
        
        
        initComponents();

        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        Conectarbd conectar = new Conectarbd();
Connection conn = conectar.abrir();



        contentPanel.add(new Principal(), "dashboard");
        //contentPanel.add(new Principal(), "principal");
        //contentPanel.add(new InventarioPanel(), "inventario");
        contentPanel.add(new InventarioPanel(contentPanel), "inventario");
        contentPanel.add(new OrdenPanel(contentPanel), "ordenes");
        contentPanel.add(new CrearOrdenPanel(contentPanel), "crearOrdenPanel");
        contentPanel.add(new VentaPanel(), "ventas");
        contentPanel.add(new ReportePanel(conn), "reportes");
        contentPanel.add(new SoportePanel(), "soporte");
        contentPanel.add(new CrearProveedor(contentPanel), "crearProveedor");
        contentPanel.add(new CrearCategoria(contentPanel), "crearCategoria");
        contentPanel.add(new ProductoPanel(contentPanel), "crearProducto");
        contentPanel.add(new EditarProductoPanel(), "editarProducto");

        jPanel1.add(contentPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 0, 1030, 770));

        sidebar1.setDashboard(this);
        sidebar1.aplicarRol("admin");

        cardLayout.show(contentPanel, "dashboard");
    }

    
    public Dashboard() {
    initComponents();
}

    public void mostrarPanel(String nombrePanel) {
        cardLayout.show(contentPanel, nombrePanel);
    }
    // asi lo llams dashboard.mostrarPanel("dashboard");

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        sidebar1 = new vista.Sidebar();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(190, 229, 250));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel1.add(sidebar1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 300, 770));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(718, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Dashboard("admin").setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel jPanel1;
    private vista.Sidebar sidebar1;
    // End of variables declaration//GEN-END:variables
}

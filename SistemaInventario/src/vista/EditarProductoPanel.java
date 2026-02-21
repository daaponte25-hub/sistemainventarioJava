/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package vista;

import Modelo.Categoria;
import Modelo.Producto;
import controlador.CategoriaController;
import controlador.ProductoController;
import java.awt.CardLayout;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

/**
 *
 * @author 58414
 */
public class EditarProductoPanel extends javax.swing.JPanel {

    private JPanel contenedorPrincipal;
    public EditarProductoPanel() {
        initComponents();
        contenedorPrincipal = null;
    }
    
    private Producto producto;
    private ProductoController productoController;
    private CategoriaController categoriaController;

    public EditarProductoPanel(Producto producto) {
        this.producto = producto;
        productoController = new ProductoController();
        categoriaController = new CategoriaController();

        initComponents();
        cargarCategorias();
        cargarDatosProducto();
    }

    private void cargarCategorias() {
        combocategoria.removeAllItems();
        List<Categoria> categorias = categoriaController.listarCategorias();
        for (Categoria c : categorias) {
            combocategoria.addItem(c.getNombreCategoria());
        }
    }
    
    
    private void cargarDatosProducto() {
        nombre.setText(producto.getNombre());
        precio.setText(String.valueOf(producto.getPrecio()));
        estado.setSelectedItem(producto.getEstado());
        modelo.setText(producto.getModelo());
        descripcion.setText(producto.getDescripcion());
        numerodeSerie.setText(producto.getNumeroSerie());
        
        

        if (producto.getCategoria() != null) {
            combocategoria.setSelectedItem(producto.getCategoria().getNombreCategoria());
        }
    }
    
    
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        estado = new javax.swing.JComboBox<>();
        combocategoria = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        nombre = new javax.swing.JTextField();
        precio = new javax.swing.JTextField();
        numerodeSerie = new javax.swing.JTextField();
        modelo = new javax.swing.JTextField();
        descripcion = new javax.swing.JTextField();
        btnGuardarCambios = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();

        jPanel1.setBackground(new java.awt.Color(190, 229, 250));
        jPanel1.setAutoscrolls(true);
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(204, 204, 204));
        jLabel1.setText("Editar Producto");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 50, -1, 20));

        jSeparator1.setForeground(new java.awt.Color(190, 229, 250));
        jPanel2.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 90, 650, 10));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 740, 130));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 14)); // NOI18N
        jLabel2.setText("Nombre del producto");
        jPanel3.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, -1, -1));

        jLabel3.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 14)); // NOI18N
        jLabel3.setText("Precio");
        jPanel3.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 70, -1, -1));

        jLabel4.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 14)); // NOI18N
        jLabel4.setText("Estado");
        jPanel3.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 110, -1, -1));

        jLabel5.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 14)); // NOI18N
        jLabel5.setText("Categoria");
        jPanel3.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 150, -1, -1));

        estado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Disponible", "Vendido" }));
        jPanel3.add(estado, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 110, -1, -1));

        combocategoria.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jPanel3.add(combocategoria, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 150, -1, -1));

        jLabel6.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 14)); // NOI18N
        jLabel6.setText("Numero de Serie");
        jPanel3.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 210, -1, -1));

        jLabel7.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 14)); // NOI18N
        jLabel7.setText("Modelo");
        jPanel3.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 250, -1, -1));

        jLabel8.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 14)); // NOI18N
        jLabel8.setText("Descripcion");
        jPanel3.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 290, -1, -1));
        jPanel3.add(nombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 30, 400, -1));
        jPanel3.add(precio, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 70, 400, -1));
        jPanel3.add(numerodeSerie, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 210, 390, -1));
        jPanel3.add(modelo, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 250, 390, -1));

        descripcion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                descripcionActionPerformed(evt);
            }
        });
        jPanel3.add(descripcion, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 290, 390, -1));

        btnGuardarCambios.setBackground(new java.awt.Color(3, 16, 105));
        btnGuardarCambios.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 14)); // NOI18N
        btnGuardarCambios.setForeground(new java.awt.Color(255, 255, 255));
        btnGuardarCambios.setText("GUARDAR CAMBIOS");
        btnGuardarCambios.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarCambiosActionPerformed(evt);
            }
        });
        jPanel3.add(btnGuardarCambios, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 360, -1, -1));

        btnCancelar.setFont(new java.awt.Font("Yu Gothic UI Semibold", 1, 14)); // NOI18N
        btnCancelar.setText("CANCELAR");
        btnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarActionPerformed(evt);
            }
        });
        jPanel3.add(btnCancelar, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 360, 160, 30));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 160, 640, 560));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 763, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void descripcionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_descripcionActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_descripcionActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        //CardLayout cl = (CardLayout) contenedorPrincipal.getLayout();
         //cl.show(contenedorPrincipal, "inventario");
          SwingUtilities.getWindowAncestor(this).dispose();
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void btnGuardarCambiosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarCambiosActionPerformed
        try {
        // 1. Validaciones
        String nombreProd = utils.Validaciones.validarTexto(nombre.getText(), "Nombre del producto");
        float precioProd = utils.Validaciones.validarTotal(precio.getText());
        String estadoProd = utils.Validaciones.validarTexto((String) estado.getSelectedItem(), "Estado");
        String modeloProd = modelo.getText().trim();
        String descripcionProd = descripcion.getText().trim();
        String numeroSerieProd = numerodeSerie.getText().trim();

        // 2. Validar categoría seleccionada
        String categoriaNombre = (String) combocategoria.getSelectedItem();
        if (categoriaNombre == null || categoriaNombre.equals("Ninguna")) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar una categoría");
            return;
        }
        Categoria categoriaSeleccionada = categoriaController.listarCategorias()
                .stream()
                .filter(c -> c.getNombreCategoria().equals(categoriaNombre))
                .findFirst()
                .orElse(null);

        if (categoriaSeleccionada == null) {
            JOptionPane.showMessageDialog(this, "Categoría no encontrada en la base de datos");
            return;
        }

        // 3. Actualizar objeto Producto
        producto.setNombre(nombreProd);
        producto.setPrecio(precioProd);
        producto.setEstado(estadoProd);
        producto.setModelo(modeloProd);
        producto.setDescripcion(descripcionProd);
        producto.setNumeroSerie(numeroSerieProd);
        producto.setCategoria(categoriaSeleccionada);

        // 4. Guardar cambios en BD
        boolean exito = productoController.actualizarProducto(producto);

        if (exito) {
            JOptionPane.showMessageDialog(this, "Producto actualizado correctamente.");
            SwingUtilities.getWindowAncestor(this).dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Error al actualizar producto.", "Error", JOptionPane.ERROR_MESSAGE);
        }

    } catch (IllegalArgumentException ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Error de validación", JOptionPane.ERROR_MESSAGE);
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error inesperado: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_btnGuardarCambiosActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnGuardarCambios;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JComboBox<String> combocategoria;
    private javax.swing.JTextField descripcion;
    private javax.swing.JComboBox<String> estado;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JTextField modelo;
    private javax.swing.JTextField nombre;
    private javax.swing.JTextField numerodeSerie;
    private javax.swing.JTextField precio;
    // End of variables declaration//GEN-END:variables
}

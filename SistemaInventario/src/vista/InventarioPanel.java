/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package vista;
import controlador.ProductoController;
import controlador.CategoriaController;
import Modelo.Producto;
import Modelo.Categoria;
import java.awt.CardLayout;


import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.util.List;

/**
 *
 * @author 58414
 */
public class InventarioPanel extends javax.swing.JPanel {
    private ProductoController productoController;
    private CategoriaController categoriaController;
    private DefaultTableModel modeloTabla;
    private JPanel contenedorPrincipal;

     public InventarioPanel() {
        initComponents();
        contenedorPrincipal = null;
    }
    

    public InventarioPanel(JPanel contenedorPrincipal) {
        this.contenedorPrincipal = contenedorPrincipal;
        initComponents();
        productoController = new ProductoController();
        categoriaController = new CategoriaController();

        configurarTabla();
        cargarCategorias();
        cargarProductos();

        botonBuscar.addActionListener(e -> buscarProductos());
        tablaProductos.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int fila = tablaProductos.getSelectedRow();
                    if (fila != -1) {
                        int id = (int) modeloTabla.getValueAt(fila, 0);
                        Producto p = productoController.buscarProducto(id);
                        if (p != null) {
                            abrirEditarProducto(p);
                        }
                    }
                }
            }
        });
    }

    private void configurarTabla() {
    modeloTabla = new DefaultTableModel(
        new Object[]{"ID", "Nombre", "Precio", "Estado","Categoria"}, 0
    ) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    tablaProductos.setModel(modeloTabla);
}


    private void cargarCategorias() {
        comboCategorias.removeAllItems();
        comboCategorias.addItem("Todas");
        List<Categoria> categorias = categoriaController.listarCategorias();
        for (Categoria c : categorias) {
            comboCategorias.addItem(c.getNombreCategoria());
        }
    }

    private void cargarProductos() {
    modeloTabla.setRowCount(0); // limpiar tabla
    List<Producto> productos = productoController.listarProductos();

    for (Producto p : productos) {
       
        String categoriaNombre = (p.getCategoria() != null) 
            ? p.getCategoria().getNombreCategoria() 
            : "Sin categoría";

        modeloTabla.addRow(new Object[]{
            p.getIdProducto(),
            p.getNombre(),
            p.getPrecio(),
            p.getEstado(),
            categoriaNombre
        });
    }
}


   private void buscarProductos() {
    String nombre = campoBusqueda.getText().trim().toLowerCase();
    String categoriaSeleccionada = (String) comboCategorias.getSelectedItem();

    if (categoriaSeleccionada == null) {
        categoriaSeleccionada = "Todas";
    }

    modeloTabla.setRowCount(0);
    List<Producto> productos = productoController.listarProductos();

    for (Producto p : productos) {
        boolean coincideNombre = p.getNombre() != null && p.getNombre().toLowerCase().contains(nombre);
        boolean coincideCategoria = "Todas".equals(categoriaSeleccionada) ||
            (p.getCategoria() != null &&
             categoriaSeleccionada.equals(p.getCategoria().getNombreCategoria()));

        if (coincideNombre && coincideCategoria) {
            String categoriaNombre = (p.getCategoria() != null) 
                ? p.getCategoria().getNombreCategoria() 
                : "Sin categoría";

            modeloTabla.addRow(new Object[]{
                p.getIdProducto(),
                p.getNombre(),
                p.getPrecio(),
                p.getEstado(),
                categoriaNombre
            });
        }
    }
}





    private void abrirEditarProducto(Producto producto) {
    JFrame frame = new JFrame("Editar Producto");
    frame.setContentPane(new EditarProductoPanel(producto));
    frame.setSize(800, 700);
    frame.setLocationRelativeTo(null);
    frame.setVisible(true);
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        campoBusqueda = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        comboCategorias = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        botonBuscar = new javax.swing.JButton();
        botonCrearCategoria = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        scrollTabla = new java.awt.ScrollPane();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaProductos = new javax.swing.JTable();
        botonCrearProducto = new javax.swing.JButton();

        jPanel1.setBackground(new java.awt.Color(190, 229, 250));
        jPanel1.addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentShown(java.awt.event.ComponentEvent evt) {
                jPanel1ComponentShown(evt);
            }
        });
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        campoBusqueda.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 14)); // NOI18N
        campoBusqueda.setForeground(new java.awt.Color(204, 211, 222));
        jPanel2.add(campoBusqueda, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 20, 220, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/blusearch.png"))); // NOI18N
        jLabel1.setToolTipText("");
        jLabel1.setAlignmentY(1.0F);
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 30, -1, -1));

        comboCategorias.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        comboCategorias.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                comboCategoriasActionPerformed(evt);
            }
        });
        jPanel2.add(comboCategorias, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 60, 130, -1));

        jLabel2.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 14)); // NOI18N
        jLabel2.setText("Filtrar por Categorias:");
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, -1, -1));

        botonBuscar.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 14)); // NOI18N
        botonBuscar.setText("Buscar");
        botonBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonBuscarActionPerformed(evt);
            }
        });
        jPanel2.add(botonBuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 60, -1, -1));

        botonCrearCategoria.setBackground(new java.awt.Color(190, 229, 250));
        botonCrearCategoria.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 14)); // NOI18N
        botonCrearCategoria.setText("Crear Nueva Categoria");
        botonCrearCategoria.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonCrearCategoriaActionPerformed(evt);
            }
        });
        jPanel2.add(botonCrearCategoria, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 60, -1, -1));

        jButton1.setText("Refrescar");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 60, 120, -1));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 740, 110));

        tablaProductos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tablaProductos);

        scrollTabla.add(jScrollPane1);

        jPanel1.add(scrollTabla, new org.netbeans.lib.awtextra.AbsoluteConstraints(29, 165, 680, 550));

        botonCrearProducto.setBackground(new java.awt.Color(3, 16, 105));
        botonCrearProducto.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 14)); // NOI18N
        botonCrearProducto.setForeground(new java.awt.Color(255, 255, 255));
        botonCrearProducto.setText("Agregar Nuevo Producto");
        botonCrearProducto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonCrearProductoActionPerformed(evt);
            }
        });
        jPanel1.add(botonCrearProducto, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 120, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void comboCategoriasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboCategoriasActionPerformed
        String categoriaSeleccionada = (String) comboCategorias.getSelectedItem();
    if (categoriaSeleccionada == null) {
        categoriaSeleccionada = "Todas";
    }

    String nombre = campoBusqueda.getText().trim().toLowerCase();
    modeloTabla.setRowCount(0);
    List<Producto> productos = productoController.listarProductos();

    for (Producto p : productos) {
        boolean coincideNombre = p.getNombre() != null && p.getNombre().toLowerCase().contains(nombre);
        boolean coincideCategoria = "Todas".equals(categoriaSeleccionada) ||
            (p.getCategoria() != null &&
             categoriaSeleccionada.equals(p.getCategoria().getNombreCategoria()));

        if (coincideNombre && coincideCategoria) {
            modeloTabla.addRow(new Object[]{
                p.getIdProducto(),
                p.getNombre(),
                p.getPrecio(),
                p.getEstado()
            });
        }
    }
    }//GEN-LAST:event_comboCategoriasActionPerformed

    private void botonCrearProductoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonCrearProductoActionPerformed
        Producto nuevoProducto = new Producto();
        CardLayout cl = (CardLayout) contenedorPrincipal.getLayout();
        cl.show(contenedorPrincipal, "crearProducto");
      
    /*    Producto nuevoProducto = new Producto();
        JFrame frame = new JFrame("Crear Producto");
        frame.setContentPane(new ProductoPanel(nuevoProducto, true)); 
        frame.setSize(841, 754);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);*/
         

    }//GEN-LAST:event_botonCrearProductoActionPerformed

    private void botonBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonBuscarActionPerformed
        buscarProductos();
    }//GEN-LAST:event_botonBuscarActionPerformed

    private void botonCrearCategoriaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonCrearCategoriaActionPerformed
        //mostrarPanel("dashboard");
        CardLayout cl = (CardLayout) contenedorPrincipal.getLayout();
        cl.show(contenedorPrincipal, "crearCategoria");
        
       
        
       /* JFrame frame = new JFrame("Crear Categoria");
        frame.setContentPane(new CrearCategoria()); 
        frame.setSize(841, 754);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);*/

    }//GEN-LAST:event_botonCrearCategoriaActionPerformed

    private void jPanel1ComponentShown(java.awt.event.ComponentEvent evt) {//GEN-FIRST:event_jPanel1ComponentShown
        // TODO add your handling code here:
       //  configurarTabla();
       // cargarCategorias();
       // cargarProductos();

    }//GEN-LAST:event_jPanel1ComponentShown

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        configurarTabla();
        cargarCategorias();
        cargarProductos();    }//GEN-LAST:event_jButton1ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonBuscar;
    private javax.swing.JButton botonCrearCategoria;
    private javax.swing.JButton botonCrearProducto;
    private javax.swing.JTextField campoBusqueda;
    private javax.swing.JComboBox<String> comboCategorias;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private java.awt.ScrollPane scrollTabla;
    private javax.swing.JTable tablaProductos;
    // End of variables declaration//GEN-END:variables
}

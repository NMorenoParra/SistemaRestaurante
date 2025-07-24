package com.mycompany.sistemarestaurante.views;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class FormularioCarrito extends JFrame {

    private JComboBox<String> comboProductos;
    private JTextField txtCantidad;
    private JTable tablaCarrito;
    private DefaultTableModel modeloTabla;
    private JButton btnAgregar;

    // Mapeo nombre → id del producto
    private Map<String, Integer> mapaProductoId;

    public FormularioCarrito() {
        setTitle("Carrito de Ingredientes");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        inicializarComponentes();
    }

    private void inicializarComponentes() {
        setLayout(new BorderLayout());

        // Panel superior (formulario)
        JPanel panelSuperior = new JPanel(new FlowLayout());

        mapaProductoId = new HashMap<>();
        comboProductos = new JComboBox<>();
        txtCantidad = new JTextField(5);
        btnAgregar = new JButton("Agregar");

        // Simulación de productos desde base de datos
        agregarProducto("Arroz", 1);
        agregarProducto("Pollo", 2);
        agregarProducto("Carne", 3);
        agregarProducto("Huevos", 4);

        panelSuperior.add(new JLabel("Producto:"));
        panelSuperior.add(comboProductos);
        panelSuperior.add(new JLabel("Cantidad:"));
        panelSuperior.add(txtCantidad);
        panelSuperior.add(btnAgregar);

        add(panelSuperior, BorderLayout.NORTH);

        // Tabla
        String[] columnas = { "Producto", "Cantidad", "ID Producto" };
        modeloTabla = new DefaultTableModel(columnas, 0) {
            // Evitar edición directa de celdas
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaCarrito = new JTable(modeloTabla);
        add(new JScrollPane(tablaCarrito), BorderLayout.CENTER);

        // Acción botón
        btnAgregar.addActionListener(e -> agregarATabla());
    }

    private void agregarProducto(String nombre, int id) {
        comboProductos.addItem(nombre);
        mapaProductoId.put(nombre, id);
    }

    private void agregarATabla() {
        String nombre = (String) comboProductos.getSelectedItem();
        String cantidadStr = txtCantidad.getText().trim();

        if (nombre == null || cantidadStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccione producto e ingrese cantidad.");
            return;
        }

        try {
            double cantidad = Double.parseDouble(cantidadStr);
            int idProducto = mapaProductoId.get(nombre);

            modeloTabla.addRow(new Object[] {
                nombre,
                cantidad,
                idProducto
            });

            txtCantidad.setText("");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese una cantidad válida.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new FormularioCarrito().setVisible(true);
        });
    }
}

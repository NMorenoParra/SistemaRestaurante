package com.mycompany.sistemarestaurante.views;

import com.mycompany.sistemarestaurante.model.*;
import com.mycompany.sistemarestaurante.dao.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class frmPlate extends javax.swing.JPanel {

    private final PanelChanger panelChanger;
    private final PanelPlatos panelPlatos;
    private DefaultTableModel tableModel;
    private java.util.List<Producto> productosSeleccionados;

    public frmPlate(PanelChanger panelChanger, PanelPlatos panelPlatos) {
        this.panelChanger = panelChanger;
        this.panelPlatos = panelPlatos;
        this.productosSeleccionados = new ArrayList<>();
        initComponents();
        cargarProductos();
        configurarTabla();
    }

    private void cargarProductos() {
        // Este debería ir a la base de datos o lista de productos
        jComboBoxProductos.addItem("Papa");
        jComboBoxProductos.addItem("Arroz");
        jComboBoxProductos.addItem("Carne");
    }

    private void configurarTabla() {
        tableModel = new DefaultTableModel(new Object[]{"Producto", "Cantidad"}, 0);
        jTableProductos.setModel(tableModel);
    }

    private void btnAgregarProductoActionPerformed(java.awt.event.ActionEvent evt) {
        String producto = (String) jComboBoxProductos.getSelectedItem();
        String cantidad = jTextCantidad.getText();
        if (producto != null && !cantidad.isBlank()) {
            tableModel.addRow(new Object[]{producto, cantidad});
            jTextCantidad.setText("");
        }
    }

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {
        panelChanger.showCard("platos");
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {
        jComboBoxProductos = new JComboBox<>();
        jTextCantidad = new JTextField();
        jTableProductos = new JTable();
        JScrollPane scrollPane = new JScrollPane(jTableProductos);
        btnAgregarProducto = new JButton("Agregar");
        btnVolver = new JButton("Volver");

        setLayout(null);

        add(new JLabel("Producto:")).setBounds(30, 30, 100, 25);
        add(jComboBoxProductos).setBounds(130, 30, 150, 25);

        add(new JLabel("Cantidad:")).setBounds(30, 70, 100, 25);
        add(jTextCantidad).setBounds(130, 70, 150, 25);

        add(btnAgregarProducto).setBounds(300, 70, 100, 25);
        add(scrollPane).setBounds(30, 110, 370, 200);

        add(btnVolver).setBounds(30, 320, 100, 30);

        btnAgregarProducto.addActionListener(this::btnAgregarProductoActionPerformed);
        btnVolver.addActionListener(this::btnVolverActionPerformed);
    }

    // Variables declaration
    private JComboBox<String> jComboBoxProductos;
    private JTextField jTextCantidad;
    private JTable jTableProductos;
    private JButton btnAgregarProducto;
    private JButton btnVolver;
    // End of variables declaration
}

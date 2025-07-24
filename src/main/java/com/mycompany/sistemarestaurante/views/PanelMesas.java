/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemarestaurante.views;

import com.mycompany.sistemarestaurante.model.*;
import com.mycompany.sistemarestaurante.dao.*;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import javax.swing.*;
import java.util.*;
import javax.swing.table.*;

public class PanelMesas extends javax.swing.JPanel {
    
    private final PanelChanger panelChanger;
    
    private JLabel tituloLabel;
    private JTable tablaMesas;
    private JScrollPane scrollPane;
    private JButton btnRegistrar;

    public PanelMesas(PanelChanger panelChanger) {
        this.panelChanger = panelChanger;
        
        initComponents();
        cargarMesasEnTabla();
        
        btnRegistrar.addActionListener(e -> {
            panelChanger.showCard("registroMesa");
        });
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        tituloLabel = new JLabel("Mesas", SwingConstants.CENTER);
        tituloLabel.setFont(new java.awt.Font("Segoe UI", 1, 24)); // Tamaño y estilo de fuente
        tituloLabel.setForeground(new java.awt.Color(50, 50, 50)); // Color del texto
        
        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnRegistrar.setBackground(new Color(139, 17, 17));
        btnRegistrar.setFocusPainted(false);
        btnRegistrar.setForeground(new Color(255,255,255));
        btnRegistrar.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
        
        tablaMesas = new JTable() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 3 || column == 4 || column == 5;
            }
        };

        tablaMesas.setFillsViewportHeight(true);
        tablaMesas.setRowHeight(35);
        tablaMesas.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tablaMesas.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        tablaMesas.setSelectionBackground(new Color(255, 255, 215));
        tablaMesas.setGridColor(new Color(50, 50, 50));
        tablaMesas.setBackground(Color.WHITE);

        scrollPane = new JScrollPane(tablaMesas);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);

        setBackground(new java.awt.Color(255, 255, 215));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tituloLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 400, Short.MAX_VALUE)
                .addGroup(layout.createSequentialGroup()
                    .addGap(20)
                    .addComponent(btnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addComponent(scrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 600, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                    .addGap(20)
                    .addComponent(tituloLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(10)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10)
                    .addComponent(scrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                    .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void cargarMesasEnTabla(){
        DAOMesa dao = new DAOMesa();
        List<Mesa> lista = dao.consultar();
        
        String[] cols ={
            "Numero",
            "Capacidad",
            "Estado",
            "Editar",
            "Editar Estado",
            "Eliminar"
        };
        
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        
        for(Mesa m : lista){
            Object[] row = {
                m.getId(),
                m.getCapacidad(),
                m.getEstado(),
                "Editar",
                "Editar Estado",
                "Eliminar"
            };
            
            model.addRow(row);
        }
        tablaMesas.setModel(model);
        setupButtonColumns();
    }
    
    private void setupButtonColumns() {
        // Configurar columna "Editar"
        TableColumn editColumn = tablaMesas.getColumnModel().getColumn(3);
        editColumn.setCellRenderer(new PanelMesas.ButtonRenderer());
        editColumn.setCellEditor(new PanelMesas.ButtonEditor("Editar"));
        
        TableColumn editStatusColumn = tablaMesas.getColumnModel().getColumn(4);
        editStatusColumn.setCellRenderer(new PanelMesas.ButtonRenderer());
        editStatusColumn.setCellEditor(new PanelMesas.ButtonEditor("Editar Estado"));
        
        // Configurar columna "Eliminar"
        TableColumn deleteColumn = tablaMesas.getColumnModel().getColumn(5);
        deleteColumn.setCellRenderer(new PanelMesas.ButtonRenderer());
        deleteColumn.setCellEditor(new PanelMesas.ButtonEditor("Eliminar"));
    }
    
    private static class ButtonRenderer extends JButton implements TableCellRenderer {
        public ButtonRenderer() {
            setOpaque(true);
            setBackground(new Color(240, 230, 140)); // Color de fondo
            setFocusPainted(false);
            setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
        }
        
        @Override
        public Component getTableCellRendererComponent(
            JTable table, Object value, boolean isSelected, 
            boolean hasFocus, int row, int column) {
            
            setText((value == null) ? "" : value.toString());
            return this;
        }
    }
    
    private class ButtonEditor extends AbstractCellEditor implements TableCellEditor {
        private final JButton button;
        private final String buttonType;
        private int currentRow;
        
        public ButtonEditor(String buttonType) {
            this.buttonType = buttonType;
            button = new JButton(buttonType);
            button.setBackground(new Color(240, 230, 140));
            button.setFocusPainted(false);
            button.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
            
            button.addActionListener(e -> {
                // Obtener ID del usuario
                int id = (int) tablaMesas.getModel().getValueAt(currentRow, 0);
                
                if(button.getText().equals("Editar Estado")){
                    DAOMesa dao = new DAOMesa();
                    String estadoActual = (String) tablaMesas.getModel().getValueAt(currentRow, 2);
                    boolean answer = dao.modificarEstado(id);
                    
                    if(answer){
                        tablaMesas.getModel().setValueAt(estadoActual.equals("Disponible") ? "No Disponible" : "Disponible",currentRow, 2);
                        javax.swing.JOptionPane.showMessageDialog(tablaMesas, "¡Estado de mesa modificado con éxito!", "Éxito", javax.swing.JOptionPane.INFORMATION_MESSAGE);  
                    }
                    else{
                        javax.swing.JOptionPane.showMessageDialog(tablaMesas, "¡Error al modificar estado de mesa!", "Éxito", javax.swing.JOptionPane.INFORMATION_MESSAGE);
                    }  
                }
                else if(button.getText().equals("Editar")){
                    if(panelChanger instanceof DB){
                        ((DB) panelChanger).mostrarPanelEditarMesa(id);
                    }
                }
                else if(button.getText().equals("Eliminar")){
                    int confirmacion = JOptionPane.showConfirmDialog(
                        null,
                        "¿Estás seguro de que deseas eliminar esta mesa?",
                        "Confirmar eliminación",
                        JOptionPane.YES_NO_OPTION
                    );
                    
                    if (confirmacion == JOptionPane.YES_OPTION){
                        DAOMesa dao = new DAOMesa();
                        boolean answer = dao.eliminar(id);
                        
                        if (answer) {
                            DefaultTableModel modelo = (DefaultTableModel) tablaMesas.getModel();
                            modelo.removeRow(currentRow);
                            JOptionPane.showMessageDialog(null, "Mesa eliminada correctamente.");
                        } else {
                            JOptionPane.showMessageDialog(null, "No se pudo eliminar la mesa.");
                        }
                    }
                }
                // Detener la edición
                fireEditingStopped();
            });
        }
        
        @Override
        public Component getTableCellEditorComponent(
            JTable table, Object value, 
            boolean isSelected, int row, int column) {
            
            currentRow = row;
            button.setText(value.toString());
            return button;
        }
        
        @Override
        public Object getCellEditorValue() {
            return button.getText(); // Devuelve el texto del botón
        }
    }
    
    public void agregarMesaATabla(Mesa m){
        DefaultTableModel model = (DefaultTableModel) tablaMesas.getModel();
        Object[] row = {
                m.getId(),
                m.getCapacidad(),
                m.getEstado(),
                "Editar",
                "Eliminar"
            };
            
        model.addRow(row);
    }
    
    public void modificarFilaTabla(Mesa m){
        DefaultTableModel model = (DefaultTableModel) tablaMesas.getModel();
        for(int i = 0; i < model.getRowCount(); i++){
            int idTabla = Integer.parseInt(model.getValueAt(i, 0).toString());
            
            if(idTabla == m.getId()){
                model.setValueAt(m.getCapacidad(), i, 1);
                break;
            }
        }
    }

}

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

public class PanelContabilidad extends javax.swing.JPanel {
    
    private final PanelChanger panelChanger;
    private JLabel tituloLabel;
    private JTable tablaMovimientos;
    private JScrollPane scrollPane;
    private JButton btnRegistrar;

    public PanelContabilidad(PanelChanger panelChanger) {
        this.panelChanger = panelChanger;
        initComponents();
        cargarMovimientosEnTabla();
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        tituloLabel = new JLabel("Contabilidad", SwingConstants.CENTER);
        tituloLabel.setFont(new java.awt.Font("Segoe UI", 1, 24)); // Tamaño y estilo de fuente
        tituloLabel.setForeground(new java.awt.Color(50, 50, 50)); // Color del texto

        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnRegistrar.setBackground(new Color(139, 17, 17));
        btnRegistrar.setFocusPainted(false);
        btnRegistrar.setForeground(new Color(255,255,255));
        btnRegistrar.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));

        tablaMovimientos = new JTable() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 5 || column == 6;
            }
        };

        tablaMovimientos.setFillsViewportHeight(true);
        tablaMovimientos.setRowHeight(35);
        tablaMovimientos.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tablaMovimientos.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        tablaMovimientos.setSelectionBackground(new Color(255, 255, 215));
        tablaMovimientos.setGridColor(new Color(50, 50, 50));
        tablaMovimientos.setBackground(Color.WHITE);

        scrollPane = new JScrollPane(tablaMovimientos);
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
    
    
    private void cargarMovimientosEnTabla(){
        DAOMovimientoContable dao = new DAOMovimientoContable();
        List<MovimientoContable> lista = dao.consultar();
        
        String[] cols = {
            "Id",
            "Tipo",
            "Descripcion",
            "Monto",
            "Fecha y Hora",
            "Editar",
            "Eliminar"
        };
        
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        
        for(MovimientoContable mov : lista){
            Object[] row = {
                mov.getId(),
                mov.getTipo(),
                mov.getDescripcion(),
                mov.getMonto(),
                mov.getFechaHora(),
                "Editar",
                "Eliminar"
            };
            
            model.addRow(row);
        }
        
        tablaMovimientos.setModel(model);
        setupButtonColumns();
    }
    
    private void setupButtonColumns() {
        // Configurar columna "Editar"
        TableColumn editColumn = tablaMovimientos.getColumnModel().getColumn(5);
        editColumn.setCellRenderer(new PanelContabilidad.ButtonRenderer());
        editColumn.setCellEditor(new PanelContabilidad.ButtonEditor("Editar"));
        
        // Configurar columna "Eliminar"
        TableColumn deleteColumn = tablaMovimientos.getColumnModel().getColumn(6);
        deleteColumn.setCellRenderer(new PanelContabilidad.ButtonRenderer());
        deleteColumn.setCellEditor(new PanelContabilidad.ButtonEditor("Eliminar"));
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
                int id = (int) tablaMovimientos.getModel().getValueAt(currentRow, 0);
                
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
    
    public void agregarMovimientoATabla(MovimientoContable mov){
        DefaultTableModel model = (DefaultTableModel) tablaMovimientos.getModel();
        
        Object[] row = {
            mov.getId(),
            mov.getTipo(),
            mov.getDescripcion(),
            mov.getMonto(),
            mov.getFechaHora(),
            "Editar",
            "Eliminar"
        };
        
        model.addRow(row);
    }
    
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}

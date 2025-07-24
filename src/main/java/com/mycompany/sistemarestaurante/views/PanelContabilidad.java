/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemarestaurante.views;

import java.awt.*;
import javax.swing.*;
import javax.swing.*;
import javax.swing.table.*;
import com.mycompany.sistemarestaurante.model.*;
import com.mycompany.sistemarestaurante.dao.*;
import java.util.List;
import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import com.lowagie.text.PageSize;
import java.io.File;
import java.io.FileOutputStream;
import javax.swing.JTable;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import com.lowagie.text.Phrase;
import com.lowagie.text.Element;  // para la alineación
import com.lowagie.text.FontFactory; // para crear fuentes fácilmente
import com.lowagie.text.Phrase;

public class PanelContabilidad extends javax.swing.JPanel {
    
    private final PanelChanger panelChanger;
    private JLabel tituloLabel;
    private JTable tablaMovimientos;
    private JScrollPane scrollPane;
    private JButton btnRegistrar;
    private JButton btnImprimirPDF;

    public PanelContabilidad(PanelChanger panelChanger) {
        this.panelChanger = panelChanger;
        initComponents();
        cargarMovimientosEnTabla();
        
        btnRegistrar.addActionListener(e -> {
            panelChanger.showCard("registroContabilidad");
        });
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
        
        btnImprimirPDF = new JButton("Imprimir PDF");
        btnImprimirPDF.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnImprimirPDF.setBackground(new Color(17, 86, 139));
        btnImprimirPDF.setFocusPainted(false);
        btnImprimirPDF.setForeground(new Color(255,255,255));
        btnImprimirPDF.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
        
        btnImprimirPDF.addActionListener(e -> imprimirPDF());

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
                .addComponent(tituloLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 600, Short.MAX_VALUE)
                .addGroup(layout.createSequentialGroup()
                    .addGap(20)
                    .addComponent(btnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                    .addComponent(btnImprimirPDF, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                        .addComponent(btnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnImprimirPDF, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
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
                
                if(button.getText().equals("Editar")){
                    if(panelChanger instanceof DB){
                        ((DB) panelChanger).mostrarPanelEditarMovimiento(id);
                    }
                }
                else if(button.getText().equals("Eliminar")){
                    int confirmacion = JOptionPane.showConfirmDialog(
                        null,
                        "¿Estás seguro de que deseas eliminar este movimiento?",
                        "Confirmar eliminación",
                        JOptionPane.YES_NO_OPTION
                    );
                    
                    if (confirmacion == JOptionPane.YES_OPTION){
                        DAOMovimientoContable dao = new DAOMovimientoContable();
                        boolean answer = dao.eliminar(id);
                        
                        if (answer) {
                            DefaultTableModel modelo = (DefaultTableModel) tablaMovimientos.getModel();
                            modelo.removeRow(currentRow);
                            JOptionPane.showMessageDialog(null, "Movimiento eliminado correctamente.");
                        } else {
                            JOptionPane.showMessageDialog(null, "No se pudo eliminar el movimiento.");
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
    
    public void modificarFilaTabla(MovimientoContable mov){
        DefaultTableModel model = (DefaultTableModel) tablaMovimientos.getModel();
        
        for(int i = 0; i < model.getRowCount(); i++){
            int idTabla = Integer.parseInt(model.getValueAt(i, 0).toString());
            
            if(idTabla == mov.getId()){
                model.setValueAt(mov.getTipo(), i, 1);
                model.setValueAt(mov.getDescripcion(), i, 2);
                model.setValueAt(mov.getMonto(), i, 3);
                break;
            }
        }
    }
    
    private void imprimirPDF() {
       try {
           DAOMovimientoContable dao = new DAOMovimientoContable();
           List<MovimientoContable> listaMovimientos = dao.consultar();

           if(listaMovimientos.isEmpty()){
               JOptionPane.showMessageDialog(this, "No hay movimientos activos para generar el PDF.");
               return;
           }

           JFileChooser fileChooser = new JFileChooser();
           fileChooser.setDialogTitle("Guardar PDF");
           fileChooser.setSelectedFile(new java.io.File("contabilidad.pdf"));

           int userSelection = fileChooser.showSaveDialog(this);
           if (userSelection != JFileChooser.APPROVE_OPTION) {
               return;
           }

           File archivo = fileChooser.getSelectedFile();
           Document documento = new Document(PageSize.A4.rotate());
           PdfWriter.getInstance(documento, new FileOutputStream(archivo));
           documento.open();

           // Fuente para título (negrita, tamaño 18)
           Paragraph titulo = new Paragraph("Listado de Movimientos");
           titulo.setAlignment(Element.ALIGN_CENTER);  // Centrar texto
           documento.add(titulo);

           documento.add(new Paragraph(" ")); // salto de línea

           PdfPTable tablaPDF = new PdfPTable(5);
           tablaPDF.setWidthPercentage(100);



           // Encabezados centrados y en negrita
           String[] encabezados = {"Id", "Tipo", "Descripcion", "Monto", "Fecha y Hora"};
           for (String encabezado : encabezados) {
               PdfPCell celdaEncabezado = new PdfPCell(new Phrase(encabezado));
               celdaEncabezado.setHorizontalAlignment(Element.ALIGN_CENTER);
               tablaPDF.addCell(celdaEncabezado);
           }

           // Filas con datos centrados
           for (MovimientoContable mov : listaMovimientos) {
               PdfPCell celdaId = new PdfPCell(new Phrase(String.valueOf(mov.getId())));
               PdfPCell celdaTipo = new PdfPCell(new Phrase(mov.getTipo()));
               PdfPCell celdaDescripcion = new PdfPCell(new Phrase(mov.getDescripcion()));
               PdfPCell celdaMonto = new PdfPCell(new Phrase(String.valueOf(mov.getMonto())));
               PdfPCell celdaFechaHora = new PdfPCell(new Phrase(String.valueOf(mov.getFechaHora())));

               // Centrar texto en las celdas
               celdaId.setHorizontalAlignment(Element.ALIGN_CENTER);
               celdaTipo.setHorizontalAlignment(Element.ALIGN_CENTER);
               celdaDescripcion.setHorizontalAlignment(Element.ALIGN_CENTER);
               celdaMonto.setHorizontalAlignment(Element.ALIGN_CENTER);
               celdaFechaHora.setHorizontalAlignment(Element.ALIGN_CENTER);

               tablaPDF.addCell(celdaId);
               tablaPDF.addCell(celdaTipo);
               tablaPDF.addCell(celdaDescripcion);
               tablaPDF.addCell(celdaMonto);
               tablaPDF.addCell(celdaFechaHora);
           }

           documento.add(tablaPDF);
           documento.close();

           JOptionPane.showMessageDialog(this, "PDF generado correctamente en:\n" + archivo.getAbsolutePath());

       } catch (Exception ex) {
           ex.printStackTrace();
           JOptionPane.showMessageDialog(this, "Error al generar el PDF: " + ex.getMessage());
       }
   }
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}

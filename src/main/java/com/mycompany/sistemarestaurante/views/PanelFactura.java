package com.mycompany.sistemarestaurante.views;

import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class PanelFactura extends javax.swing.JPanel {

    /**
     * Creates new form PanelFactura
     */
    public PanelFactura() {
        initComponents();
    }

    // Declaramos el JLabel para el título
    private JLabel tituloLabel;

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        // Creamos el JLabel con el texto "Factura"
        tituloLabel = new JLabel("Factura", SwingConstants.CENTER);
        tituloLabel.setFont(new java.awt.Font("Segoe UI", 1, 24)); // Tamaño y estilo
        tituloLabel.setForeground(new java.awt.Color(50, 50, 50)); // Color del texto

        setBackground(new java.awt.Color(255, 255, 215));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tituloLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20)
                .addComponent(tituloLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(240, Short.MAX_VALUE)) // 300 - 40 - 20
        );
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}



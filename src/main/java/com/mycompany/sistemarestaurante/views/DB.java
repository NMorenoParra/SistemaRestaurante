/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemarestaurante.views;

import java.awt.CardLayout; 
import com.mycompany.sistemarestaurante.model.*;
import com.mycompany.sistemarestaurante.dao.*;
import java.awt.Component;
import java.awt.Frame;
//import java.awt.Image;
import javax.swing.*;

public final class DB extends javax.swing.JFrame implements PanelChanger{

    private CardLayout cardLayout;
    private Usuario user;
    private JPanel panelContenido;
    
    
    
    //////////////////////////// CONSTRUCTOR DB: //////////////////////////////
    public DB(Usuario user) {
        initComponents();
        
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        
        this.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                for (Frame frame : Frame.getFrames()) {
                    if (frame != null && frame.isVisible()) {
                        frame.dispose(); // Cierra cualquier otra ventana visible
                    }
                }

                Login login = new Login();
                login.setVisible(true);
                login.setLocationRelativeTo(null);
            }
        });
        
        this.user = user;
        configurarMenuPorRol();
    
        //ImageIcon iconoOriginal = new ImageIcon(getClass().getResource("/logo.png"));
        //Image imagenEscalada = iconoOriginal.getImage().getScaledInstance(
        /*    logoImg.getWidth(), logoImg.getHeight(), Image.SCALE_SMOOTH
        );
        logoImg.setIcon(new ImageIcon(imagenEscalada));*/

        cardLayout = new CardLayout();
        panelContenido.setLayout(cardLayout);
        
        // Agrega los paneles
        PanelContabilidad panelContabilidad = new PanelContabilidad(this);
        panelContenido.add(panelContabilidad,"contabilidad");
        frmContabilidad panelRegisterC = new frmContabilidad(this,panelContabilidad);
        JScrollPane scrollC = new JScrollPane(panelRegisterC);
        scrollC.setBorder(null);
        panelContenido.add(scrollC,"registroContabilidad");
        
        
        panelContenido.add(new PanelFactura(), "factura");
        panelContenido.add(new PanelInicio(), "inicio");
        
        
        //Mesa
        PanelMesas panelMesas = new PanelMesas(this);
        panelContenido.add(panelMesas, "mesas");
        frmMesas panelRegisterM = new frmMesas(this,panelMesas);
        JScrollPane scrollM = new JScrollPane(panelRegisterM);
        scrollM.setBorder(null);
        panelContenido.add(scrollM, "registroMesa");
        
        PanelPedidos panelPedidos = new PanelPedidos(this,user);
        panelContenido.add(panelPedidos, "pedidos");
        
        panelContenido.add(new PanelPerfil(), "perfil");
        
        PanelPlatos panelPlatos = new PanelPlatos(this);
        panelContenido.add(panelPlatos, "platos");
        frmPlatos panelRegisterPl = new frmPlatos(this,panelPlatos);
        JScrollPane scrollPl = new JScrollPane(panelRegisterPl);
        scrollPl.setBorder(null);
        panelContenido.add(scrollPl,"registroPlato");
        
        PanelProductos panelProductos = new PanelProductos(this);
        panelContenido.add(panelProductos, "productos");
        frmProductos panelRegisterP = new frmProductos(this,panelProductos);
        JScrollPane scrollP = new JScrollPane(panelRegisterP);
        scrollP.setBorder(null);
        panelContenido.add(scrollP, "registroProducto");
        
        PanelUsuarios panelUsuarios = new PanelUsuarios(this);
        panelContenido.add(panelUsuarios, "usuarios");
        frmUsers panel = new frmUsers(this,panelUsuarios);
        JScrollPane scroll = new JScrollPane(panel);
        scroll.setBorder(null); // Opcional: para que no aparezca el borde del scroll
        panelContenido.add(scroll, "registroUsuario");
        
        //agregar aqui modUsers
        
        setSize(1200, 700);
        setLocationRelativeTo(null);
        showCard("inicio");
        
        //Lista de Mesas
    }
    ///////////////////////////////////////////////////////////////////////////
    /// @param cardName/
    
    @Override
    public void showCard(String cardName) {
        cardLayout.show(panelContenido, cardName);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        logoImg = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        btnMiPerfil = new javax.swing.JButton();
        btnInicio = new javax.swing.JButton();
        btnUsuarios = new javax.swing.JButton();
        btnMesas = new javax.swing.JButton();
        btnProductos = new javax.swing.JButton();
        btnPlatos = new javax.swing.JButton();
        btnPedidos = new javax.swing.JButton();
        btnContabilidad = new javax.swing.JButton();
        btnFactura = new javax.swing.JButton();
        panelContenido = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(47, 7, 12));

        jPanel2.setBackground(new java.awt.Color(139, 17, 17));

        /*logoImg.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        logoImg.setIcon(new javax.swing.ImageIcon(getClass().getResource("/dashboard/logo.png"))); // NOI18N
        logoImg.setPreferredSize(new java.awt.Dimension(100, 100));*/

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(logoImg, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(logoImg, javax.swing.GroupLayout.PREFERRED_SIZE, 110, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel3.setBackground(new java.awt.Color(139, 17, 17));
        jPanel3.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 5, 5, 5));

        btnMiPerfil.setBackground(new java.awt.Color(87, 7, 12));
        btnMiPerfil.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnMiPerfil.setForeground(new java.awt.Color(255, 255, 255));
        btnMiPerfil.setText("Mi Perfil");
        btnMiPerfil.setBorderPainted(false);
        btnMiPerfil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMiPerfilActionPerformed(evt);
            }
        });

        btnInicio.setBackground(new java.awt.Color(87, 7, 12));
        btnInicio.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnInicio.setForeground(new java.awt.Color(255, 255, 255));
        btnInicio.setText("Inicio");
        btnInicio.setBorderPainted(false);
        btnInicio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInicioActionPerformed(evt);
            }
        });

        btnUsuarios.setBackground(new java.awt.Color(87, 7, 12));
        btnUsuarios.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnUsuarios.setForeground(new java.awt.Color(255, 255, 255));
        btnUsuarios.setText("Usuarios");
        btnUsuarios.setBorderPainted(false);
        btnUsuarios.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUsuariosActionPerformed(evt);
            }
        });

        btnMesas.setBackground(new java.awt.Color(87, 7, 12));
        btnMesas.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnMesas.setForeground(new java.awt.Color(255, 255, 255));
        btnMesas.setText("Mesas");
        btnMesas.setBorderPainted(false);
        btnMesas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMesasActionPerformed(evt);
            }
        });

        btnProductos.setBackground(new java.awt.Color(87, 7, 12));
        btnProductos.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnProductos.setForeground(new java.awt.Color(255, 255, 255));
        btnProductos.setText("Productos");
        btnProductos.setBorderPainted(false);
        btnProductos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProductosActionPerformed(evt);
            }
        });

        btnPlatos.setBackground(new java.awt.Color(87, 7, 12));
        btnPlatos.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnPlatos.setForeground(new java.awt.Color(255, 255, 255));
        btnPlatos.setText("Platos");
        btnPlatos.setBorderPainted(false);
        btnPlatos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPlatosActionPerformed(evt);
            }
        });

        btnPedidos.setBackground(new java.awt.Color(87, 7, 12));
        btnPedidos.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnPedidos.setForeground(new java.awt.Color(255, 255, 255));
        btnPedidos.setText("Pedidos");
        btnPedidos.setBorderPainted(false);
        btnPedidos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPedidosActionPerformed(evt);
            }
        });

        btnContabilidad.setBackground(new java.awt.Color(87, 7, 12));
        btnContabilidad.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnContabilidad.setForeground(new java.awt.Color(255, 255, 255));
        btnContabilidad.setText("Contabilidad");
        btnContabilidad.setBorderPainted(false);
        btnContabilidad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnContabilidadActionPerformed(evt);
            }
        });

        btnFactura.setBackground(new java.awt.Color(87, 7, 12));
        btnFactura.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnFactura.setForeground(new java.awt.Color(255, 255, 255));
        btnFactura.setText("Factura");
        btnFactura.setBorderPainted(false);
        btnFactura.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFacturaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnContabilidad, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btnPedidos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btnPlatos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btnProductos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btnMesas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btnUsuarios, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btnMiPerfil, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btnInicio, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btnFactura, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnInicio)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnMiPerfil)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnUsuarios)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnMesas)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnProductos)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnPlatos)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnPedidos)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnContabilidad)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnFactura)
                .addContainerGap(35, Short.MAX_VALUE))
        );

        panelContenido.setBackground(new java.awt.Color(255, 255, 215));
        panelContenido.setLayout(new java.awt.CardLayout());

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelContenido, javax.swing.GroupLayout.DEFAULT_SIZE, 820, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(panelContenido, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        getContentPane().add(jPanel1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents
    
    private void configurarMenuPorRol() {
        String rol = user.getRol().toLowerCase(); // convertir a minúsculas para evitar problemas

        // Primero ocultamos todos los botones
        btnUsuarios.setVisible(false);
        btnContabilidad.setVisible(false);
        btnFactura.setVisible(false);
        btnProductos.setVisible(false);
        btnPlatos.setVisible(false);
        btnPedidos.setVisible(false);
        btnMesas.setVisible(false);
        btnInicio.setVisible(false);
        btnMiPerfil.setVisible(false);

        // Ahora mostramos según el rol
        switch (rol) {
            case "administrador" -> {
                btnInicio.setVisible(true);
                btnUsuarios.setVisible(true);
                btnMesas.setVisible(true);
                btnProductos.setVisible(true);
                btnPlatos.setVisible(true);
                btnPedidos.setVisible(true);
                btnContabilidad.setVisible(true);
            }
            case "cajero" -> {
                btnInicio.setVisible(true);
                btnMesas.setVisible(true);
                btnPlatos.setVisible(true);
                btnPedidos.setVisible(true);
            }
            case "cocinero" -> {
                btnInicio.setVisible(true);
                btnMesas.setVisible(true);
                btnPlatos.setVisible(true);
                btnPedidos.setVisible(true);
            }
            case "mesero" -> {
                btnInicio.setVisible(true);
                btnMesas.setVisible(true);
                btnPlatos.setVisible(true);
                btnPedidos.setVisible(true);
            }
            default -> {
                // En caso de rol desconocido, solo mostramos inicio y perfil
                btnInicio.setVisible(true);
                btnMiPerfil.setVisible(true);
            }
        }
    }

    public JPanel getPanelContenido() {
        return panelContenido;
    }
    
    ///////////////////////// ACCIONES DE LOS BOTONES: /////////////////////////
    private void btnInicioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInicioActionPerformed
        showCard("inicio");
    }//GEN-LAST:event_btnInicioActionPerformed

    private void btnMiPerfilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMiPerfilActionPerformed
        showCard("perfil");
    }//GEN-LAST:event_btnMiPerfilActionPerformed

    private void btnUsuariosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUsuariosActionPerformed
        showCard("usuarios");
    }//GEN-LAST:event_btnUsuariosActionPerformed

    private void btnMesasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMesasActionPerformed
        showCard("mesas");
    }//GEN-LAST:event_btnMesasActionPerformed

    private void btnProductosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProductosActionPerformed
        showCard("productos");
    }//GEN-LAST:event_btnProductosActionPerformed

    private void btnPlatosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPlatosActionPerformed
        showCard("platos");
    }//GEN-LAST:event_btnPlatosActionPerformed

    private void btnPedidosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPedidosActionPerformed
        showCard("pedidos");
    }//GEN-LAST:event_btnPedidosActionPerformed

    private void btnContabilidadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnContabilidadActionPerformed
        showCard("contabilidad");
    }//GEN-LAST:event_btnContabilidadActionPerformed

    private void btnFacturaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFacturaActionPerformed
        showCard("factura");
    }//GEN-LAST:event_btnFacturaActionPerformed
    ////////////////////////////////////////////////////////////////////////////

   
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnContabilidad;
    private javax.swing.JButton btnFactura;
    private javax.swing.JButton btnInicio;
    private javax.swing.JButton btnMesas;
    private javax.swing.JButton btnMiPerfil;
    private javax.swing.JButton btnPedidos;
    private javax.swing.JButton btnPlatos;
    private javax.swing.JButton btnProductos;
    private javax.swing.JButton btnUsuarios;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JLabel logoImg;
    // End of variables declaration//GEN-END:variables


    public void mostrarPanelEditarUsuario(int idUsuario) {
        PanelUsuarios panelUsuarios = null;

        // Buscamos el panel actual de usuarios en panelContenido
        for (Component comp : panelContenido.getComponents()) {
            if (comp instanceof PanelUsuarios) {
                panelUsuarios = (PanelUsuarios) comp;
                break;
            }
        }

        if (panelUsuarios != null) {
            modUsers panelModU = new modUsers(this, panelUsuarios, idUsuario);
            JScrollPane scroll = new JScrollPane(panelModU);
            scroll.setBorder(null);
            panelContenido.add(scroll, "modificarUsuario");
            showCard("modificarUsuario");
        }
    }
    
    
    public void mostrarPanelEditarMesa(int id){
        PanelMesas panelMesas = null;
        
        for(Component comp: panelContenido.getComponents()){
            if(comp instanceof PanelMesas){
                panelMesas = (PanelMesas) comp;
                break;
            }
        }
        
        if(panelMesas != null){
            modMesas panelModM = new modMesas(this,panelMesas,id);
            JScrollPane scroll = new JScrollPane(panelModM);
            scroll.setBorder(null);
            panelContenido.add(scroll,"modificarMesa");
            showCard("modificarMesa");
        }
    }
    
    public void mostrarPanelEditarProducto(int id){
        PanelProductos panelProductos = null;
        
        for(Component comp: panelContenido.getComponents()){
            if(comp instanceof PanelProductos){
                panelProductos = (PanelProductos) comp;
                break;
            }
        }
        
        if(panelProductos != null){
            modProductos panelModP = new modProductos(this,panelProductos,id);
            JScrollPane scroll = new JScrollPane(panelModP);
            scroll.setBorder(null);
            panelContenido.add(scroll,"modificarProducto");
            showCard("modificarProducto");
        }
    }
    
    public void mostrarPanelEditarMovimiento(int id){
        PanelContabilidad panelContabilidad = null;
        
        for(Component comp : panelContenido.getComponents()){
            if(comp instanceof PanelContabilidad){
                panelContabilidad = (PanelContabilidad) comp;
                break;
            }
        }
        
        if(panelContabilidad != null){
            modContabilidad panelModMov = new modContabilidad(this,panelContabilidad,id);
            JScrollPane scroll = new JScrollPane(panelModMov);
            scroll.setBorder(null);
            panelContenido.add(scroll,"modificarContabilidad");
            showCard("modificarContabilidad");
        }
    }
    
    public void mostrarPanelEditarPlato(int id){
        PanelPlatos panelPlatos = null;
        
        for(Component comp: panelContenido.getComponents()){
            if(comp instanceof PanelPlatos){
                panelPlatos = (PanelPlatos) comp;
                break;
            }
        }
        
        if(panelPlatos != null){
            modPlatos panelModPl = new modPlatos(this,panelPlatos,id);
            JScrollPane scroll = new JScrollPane(panelModPl);
            scroll.setBorder(null);
            panelContenido.add(scroll,"modificarPlatos");
            showCard("modificarPlatos");
        }
    }
    
    public void mostrarPanelEditarPedido(int id){
        PanelPedidos panelPedidos = null;
        
        for(Component comp: panelContenido.getComponents()){
            if(comp instanceof PanelPedidos){
                panelPedidos = (PanelPedidos) comp;
                break;
            }
        }
        
        if(panelPedidos != null){
            modPedidos panelModPe = new modPedidos(this,panelPedidos,id);
            JScrollPane scroll = new JScrollPane(panelModPe);
            scroll.setBorder(null);
            panelContenido.add(scroll,"modificarPedidos");
            showCard("modificarPedidos");
        }
    }
    
    public void mostrarPanelRegistroPedido(Usuario user){
        PanelPedidos panelPedidos = null;
        
        for(Component comp: panelContenido.getComponents()){
            if(comp instanceof PanelPedidos){
                panelPedidos = (PanelPedidos) comp;
                break;
            }
        }
        
        if(panelPedidos != null){
            frmPedidos panelRegisterPe = new frmPedidos(this,panelPedidos,user);
            JScrollPane scroll = new JScrollPane(panelRegisterPe);
            scroll.setBorder(null);
            panelContenido.add(scroll,"registrarPedido");
            showCard("registrarPedido");
        }
    }
}


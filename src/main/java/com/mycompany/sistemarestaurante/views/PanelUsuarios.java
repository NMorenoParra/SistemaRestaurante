package com.mycompany.sistemarestaurante.views;
import javax.swing.*;
import javax.swing.table.*;
import com.mycompany.sistemarestaurante.model.*;
import com.mycompany.sistemarestaurante.dao.*;
import java.util.List;
import java.awt.*;
import java.awt.event.*;

public class PanelUsuarios extends javax.swing.JPanel {

    public PanelUsuarios(PanelChanger panelChanger) {
        this.panelChanger = panelChanger;
        initComponents();
        cargarUsuariosEnTabla();
        
        btnRegistrar.addActionListener(e -> {
            panelChanger.showCard("registroUsuario");
        });
    }
    
    private JLabel tituloLabel;
    private JTable tablaUsuarios;
    private JScrollPane scrollPane;
    private JButton btnRegistrar;
    private final PanelChanger panelChanger;

    private void initComponents() {
        tituloLabel = new JLabel("Usuarios", SwingConstants.CENTER);
        tituloLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        tituloLabel.setForeground(new Color(0,0,0));
        
        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnRegistrar.setBackground(new Color(139, 17, 17));
        btnRegistrar.setFocusPainted(false);
        btnRegistrar.setForeground(new Color(255,255,255));
        btnRegistrar.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));

        // Configuración de la tabla
        tablaUsuarios = new JTable() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 8 || column == 9; // Solo botones son editables
            }
        };
        
        tablaUsuarios.setFillsViewportHeight(true);
        tablaUsuarios.setRowHeight(35); // Altura mayor para botones
        tablaUsuarios.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tablaUsuarios.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        tablaUsuarios.setSelectionBackground(new Color(255, 255, 215));
        tablaUsuarios.setGridColor(new Color(50, 50, 50));
        tablaUsuarios.setBackground(Color.WHITE);

        scrollPane = new JScrollPane(tablaUsuarios);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        
        setBackground(new Color(255, 255, 215));

        // Layout mejorado
        setLayout(new BorderLayout(10, 10));
        
        // Panel superior para título y botón
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        topPanel.add(tituloLabel, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setOpaque(false);
        buttonPanel.add(btnRegistrar);
        topPanel.add(buttonPanel, BorderLayout.EAST);
        
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void cargarUsuariosEnTabla() {
        DAOUsuario dao = new DAOUsuario();
        List<Usuario> lista = dao.consultar();
        
        String[] cols = {
            "Id", 
            "Documento",
            "Nombre",
            "Rol",
            "Correo",
            "Celular",
            "Fecha Registro",
            "Especialidad",
            "Editar",
            "Eliminar"
        };
        
        // Modelo de tabla con celdas no editables excepto botones
        DefaultTableModel model = new DefaultTableModel(cols, 0);

        for(Usuario u : lista) {
            Object[] row = {
                u.getId(),
                u.getDocumento(),
                u.getNombreCompleto(),
                u.getRol(),
                u.getCorreo(),
                u.getCelular(),
                u.getFechaRegistro(),
                u instanceof Cocinero ? ((Cocinero)u).getEspecialidad() : "N/A",
                "Editar",  // Cambiado a String
                "Eliminar" // Cambiado a String
            };
            model.addRow(row);
        }
        
        tablaUsuarios.setModel(model);
        
        // Configurar renderizadores y editores
        setupButtonColumns();
    }
    
    private void setupButtonColumns() {
        // Configurar columna "Editar"
        TableColumn editColumn = tablaUsuarios.getColumnModel().getColumn(8);
        editColumn.setCellRenderer(new ButtonRenderer());
        editColumn.setCellEditor(new ButtonEditor("Editar"));
        
        // Configurar columna "Eliminar"
        TableColumn deleteColumn = tablaUsuarios.getColumnModel().getColumn(9);
        deleteColumn.setCellRenderer(new ButtonRenderer());
        deleteColumn.setCellEditor(new ButtonEditor("Eliminar"));
    }
    
    // Renderizador para botones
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
    
    // Editor para botones (CORREGIDO)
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
                int userId = (int) tablaUsuarios.getModel().getValueAt(currentRow, 0);
                if(button.getText().equals("Editar")){
                    if (panelChanger instanceof DB) {
                        ((DB) panelChanger).mostrarPanelEditarUsuario(userId);
                    }
                }
                else if(button.getText().equals("Eliminar")){
                    int confirmacion = JOptionPane.showConfirmDialog(
                        null,
                        "¿Estás seguro de que deseas eliminar este usuario?",
                        "Confirmar eliminación",
                        JOptionPane.YES_NO_OPTION
                    );
                    
                    if (confirmacion == JOptionPane.YES_OPTION) {
                        DAOUsuario dao = new DAOUsuario();
                        boolean eliminado = dao.eliminar(userId); 

                        if (eliminado) {
                            // Eliminar la fila de la tabla visualmente
                            DefaultTableModel modelo = (DefaultTableModel) tablaUsuarios.getModel();
                            modelo.removeRow(currentRow);
                            JOptionPane.showMessageDialog(null, "Usuario eliminado correctamente.");
                        } else {
                            JOptionPane.showMessageDialog(null, "No se pudo eliminar el usuario.");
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
    
    public void agregarUsuarioATabla(Usuario u) {
        DefaultTableModel model = (DefaultTableModel) tablaUsuarios.getModel();
        Object[] row = {
            u.getId(),
            u.getDocumento(),
            u.getNombreCompleto(),
            u.getRol(),
            u.getCorreo(),
            u.getCelular(),
            u.getFechaRegistro(),
            (u instanceof Cocinero) ? ((Cocinero) u).getEspecialidad() : "N/A",
            "Editar",
            "Eliminar"
        };
        model.addRow(row);
    }
    
    public void modificarFilaTabla(Usuario u){
        DefaultTableModel model = (DefaultTableModel) tablaUsuarios.getModel();
        
        for(int i = 0; i < model.getRowCount(); i++){
            int idTabla = Integer.parseInt(model.getValueAt(i, 0).toString());
            
            if(idTabla == u.getId()){
                model.setValueAt(u.getDocumento(),i, 1);
                model.setValueAt(u.getNombreCompleto(),i, 2);
                model.setValueAt(u.getRol(),i, 3);
                model.setValueAt(u.getCorreo(),i, 4);
                model.setValueAt(u.getCelular(),i, 5);
                if(u instanceof Cocinero){
                    model.setValueAt(((Cocinero) u).getEspecialidad(),i, 7);
                }
                break;
            }
        }
    }
   
}
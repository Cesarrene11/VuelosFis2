
package com.mycompany.vuelosfis.Vista;

import com.mycompany.vuelosfis.controlador.VueloController;
import com.mycompany.vuelosfis.modelo.Vuelo;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class ListaVuelosView extends javax.swing.JFrame {
    private VueloController controladorVuelo;
    private List<Vuelo> vuelos;
    
public ListaVuelosView() {
        initComponents();
        controladorVuelo = new VueloController();
        vuelos = controladorVuelo.listarVuelos(); 
        configurarTabla(); 
        cargarVuelos(); 
        this.setLocationRelativeTo(null);
    }

public void configurarTabla(){
    DefaultTableModel modeloTabla = new DefaultTableModel(); 
    modeloTabla.addColumn("Código"); 
    modeloTabla.addColumn("Origen"); 
    modeloTabla.addColumn("Destino"); 
    modeloTabla.addColumn("Fecha"); 
    modeloTabla.addColumn("Salida"); 
    modeloTabla.addColumn("Llegada"); 
    modeloTabla.addColumn("Avión"); 
    modeloTabla.addColumn("Precio"); 
    tblVuelos.setModel(modeloTabla); 
}

private void cargarVuelos() {
        DefaultTableModel modelo = (DefaultTableModel) tblVuelos.getModel();
        modelo.setRowCount(0); 

        for (int i = 0; i < vuelos.size(); i++) {
            Vuelo v = vuelos.get(i); 

            String origen = "N/A";
            String destino = "N/A";
            String avionModelo = "N/A";

      
            if (v.getRuta() != null) {
                origen = v.getRuta().getOrigen();
                destino = v.getRuta().getDestino();
            }
            if (v.getAvion() != null) {
                avionModelo = v.getAvion().getModelo();
            }

            // Crear la fila para la tabla
            Object[] fila = new Object[8];
            fila[0] = v.getCodigoVuelo();
            fila[1] = origen;
            fila[2] = destino;
            fila[3] = v.getFecha();
            fila[4] = v.getHoraSalida();
            fila[5] = v.getHoraLlegada();
            fila[6] = avionModelo;
            fila[7] = v.getPrecio();

            modelo.addRow(fila);
        }
    }

  


private void filtrarVuelos() {
    String origenSel = cmbDesde.getSelectedItem().toString();
    String destinoSel = cmbHacia.getSelectedItem().toString();
   //origen y destino no sean iguales
    if (!origenSel.equals("Todos") && origenSel.equals(destinoSel)) {
        javax.swing.JOptionPane.showMessageDialog(this, "El origen y el destino no pueden ser iguales", "Error de busqueda", 0);
        return;
    }

    DefaultTableModel modelo = (DefaultTableModel) tblVuelos.getModel();
    modelo.setRowCount(0); 

    int contador = 0;

    List<Vuelo> todosLosVuelos = controladorVuelo.listarVuelos();
    for (int i = 0; i < todosLosVuelos.size(); i++) {
        Vuelo v = todosLosVuelos.get(i);

        boolean coincideOrigen = false;
        if (origenSel.equals("Todos") || v.getRuta().getOrigen().equalsIgnoreCase(origenSel)) {
            coincideOrigen = true;
        }

        boolean coincideDestino = false;
        if (destinoSel.equals("Todos") || v.getRuta().getDestino().equalsIgnoreCase(destinoSel)) {
            coincideDestino = true;
        }

        if (coincideOrigen && coincideDestino) {
            Object[] fila = new Object[8];
            fila[0] = v.getCodigoVuelo();
            fila[1] = v.getRuta().getOrigen();
            fila[2] = v.getRuta().getDestino();
            fila[3] = v.getFecha();
            fila[4] = v.getHoraSalida();
            fila[5] = v.getHoraLlegada();
            fila[6] = v.getAvion().getModelo();
            fila[7] = "$" + v.getPrecio();
            
            modelo.addRow(fila);
            contador = contador + 1;
        }
    }

    // Si no se encontro nada avisar al usuario
    if (contador == 0) {
        javax.swing.JOptionPane.showMessageDialog(this, "Vuelos no disponibles para ese destino");
    }
}


    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    

    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel7 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblVuelos = new javax.swing.JTable();
        btnBuscarVuelo = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        cmbHacia = new javax.swing.JComboBox<>();
        cmbDesde = new javax.swing.JComboBox<>();
        btnSeleccionarV = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();

        jLabel7.setBackground(new java.awt.Color(0, 153, 204));
        jLabel7.setText(".");
        jLabel7.setOpaque(true);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setBackground(new java.awt.Color(0, 153, 204));
        jLabel1.setFont(new java.awt.Font("Gill Sans Ultra Bold Condensed", 0, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("LISTA DE VUELOS");
        jLabel1.setBorder(javax.swing.BorderFactory.createMatteBorder(8, 8, 8, 8, new java.awt.Color(0, 51, 153)));
        jLabel1.setOpaque(true);

        jLabel6.setBackground(new java.awt.Color(0, 153, 204));
        jLabel6.setText(".");
        jLabel6.setOpaque(true);

        jLabel8.setBackground(new java.awt.Color(0, 153, 204));
        jLabel8.setText(".");
        jLabel8.setOpaque(true);

        tblVuelos.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        tblVuelos.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tblVuelos);

        btnBuscarVuelo.setBackground(new java.awt.Color(0, 153, 204));
        btnBuscarVuelo.setFont(new java.awt.Font("Tw Cen MT Condensed", 0, 18)); // NOI18N
        btnBuscarVuelo.setForeground(new java.awt.Color(255, 255, 255));
        btnBuscarVuelo.setText("BUSCAR VUELO");
        btnBuscarVuelo.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnBuscarVuelo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarVueloActionPerformed(evt);
            }
        });

        jLabel3.setBackground(new java.awt.Color(0, 51, 153));
        jLabel3.setText(".");
        jLabel3.setOpaque(true);

        jLabel4.setBackground(new java.awt.Color(0, 51, 153));
        jLabel4.setText(".");
        jLabel4.setOpaque(true);

        jLabel16.setBackground(new java.awt.Color(255, 255, 255));
        jLabel16.setFont(new java.awt.Font("Tw Cen MT Condensed", 1, 14)); // NOI18N
        jLabel16.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel16.setText("¿A DÓNDE QUIERES IR?");
        jLabel16.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jLabel16.setOpaque(true);

        cmbHacia.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Quito", "Guayaquil", "Bogotá", "Lima", "Santiago", "Buenos Aires", "Montevideo", "São Paulo", "Río de Janeiro", "Ciudad de México", "Cancún", "Miami", "Orlando", "New York", "Los Ángeles", "Madrid", "Barcelona", "París", "Ámsterdam", "Toronto" }));
        cmbHacia.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        cmbDesde.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Quito", "Guayaquil", "Bogotá", "Lima", "Santiago", "Buenos Aires", "Medellín", "Cali", "La Paz", "Santa Cruz", "Asunción", "Montevideo", "São Paulo", "Río de Janeiro", "Ciudad de México", "Cancún", "Panamá", "San José", "San Salvador", "Caracas" }));
        cmbDesde.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        btnSeleccionarV.setBackground(new java.awt.Color(0, 153, 204));
        btnSeleccionarV.setFont(new java.awt.Font("Tw Cen MT Condensed", 0, 18)); // NOI18N
        btnSeleccionarV.setForeground(new java.awt.Color(255, 255, 255));
        btnSeleccionarV.setText("SELECCIONAR VUELO");
        btnSeleccionarV.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnSeleccionarV.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSeleccionarVActionPerformed(evt);
            }
        });

        jLabel2.setBackground(new java.awt.Color(0, 51, 153));
        jLabel2.setFont(new java.awt.Font("Tw Cen MT Condensed", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("DESDE");
        jLabel2.setOpaque(true);

        jLabel5.setBackground(new java.awt.Color(0, 51, 153));
        jLabel5.setFont(new java.awt.Font("Tw Cen MT Condensed", 0, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("HACIA");
        jLabel5.setOpaque(true);

        jLabel9.setBackground(new java.awt.Color(255, 255, 255));
        jLabel9.setFont(new java.awt.Font("Tw Cen MT Condensed", 0, 14)); // NOI18N
        jLabel9.setText("Precio base por persona. La clase de viaje se elige al realizar la reserva.");
        jLabel9.setOpaque(true);

        jLabel10.setBackground(new java.awt.Color(0, 102, 153));
        jLabel10.setText(".");
        jLabel10.setBorder(javax.swing.BorderFactory.createCompoundBorder());
        jLabel10.setOpaque(true);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(48, Short.MAX_VALUE)
                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 292, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 34, Short.MAX_VALUE)
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(cmbDesde, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(cmbHacia, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap(49, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 499, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jScrollPane1)
                        .addGap(14, 14, 14))))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(247, 247, 247)
                .addComponent(btnBuscarVuelo)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(220, 220, 220)
                .addComponent(btnSeleccionarV)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addComponent(jLabel1))
                    .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel16)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbDesde, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbHacia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addComponent(btnBuscarVuelo, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 204, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(btnSeleccionarV, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(23, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnBuscarVueloActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarVueloActionPerformed
           btnBuscarVuelo.addActionListener(e -> {
               filtrarVuelos();
});

    }//GEN-LAST:event_btnBuscarVueloActionPerformed

    private void btnSeleccionarVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSeleccionarVActionPerformed

   //ver que fila selecciono el usuario
int filaVisual = tblVuelos.getSelectedRow(); 

if (filaVisual == -1) {
    javax.swing.JOptionPane.showMessageDialog(this, "Debe seleccionar un vuelo");
    return;
}

String codTabla = tblVuelos.getValueAt(filaVisual, 0).toString();
Vuelo seleccionado = null;

for (int i = 0; i < vuelos.size(); i++) {
    Vuelo v = vuelos.get(i);
    if (v.getCodigoVuelo().equals(codTabla)) {
        seleccionado = v;
        break; 
    }
}

// Si encontramos el vuelo pasamos a la siguiente ventana
if (seleccionado != null) {
    // Abrir la ventana de asientos y mandarle el vuelo que encontramos
    SeleccionAsientosView vistaAsientos = new SeleccionAsientosView(seleccionado);
    vistaAsientos.setVisible(true);
    
    // Cerrar la ventana actual
    this.dispose();
} else {
    javax.swing.JOptionPane.showMessageDialog(this, "No se encontro el vuelo seleccionado");
}
    }//GEN-LAST:event_btnSeleccionarVActionPerformed

    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ListaVuelosView.class.getName());

 
    try {
        for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
            if ("Nimbus".equals(info.getName())) {
                javax.swing.UIManager.setLookAndFeel(info.getClassName());
                break;
            }
        }
    } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
        logger.log(java.util.logging.Level.SEVERE, null, ex);
    }

    java.awt.EventQueue.invokeLater(() -> new ListaVuelosView().setVisible(true));
}


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscarVuelo;
    private javax.swing.JButton btnSeleccionarV;
    private javax.swing.JComboBox<String> cmbDesde;
    private javax.swing.JComboBox<String> cmbHacia;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblVuelos;
    // End of variables declaration//GEN-END:variables
}

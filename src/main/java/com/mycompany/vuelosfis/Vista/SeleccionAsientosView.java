package com.mycompany.vuelosfis.Vista;

import com.mycompany.vuelosfis.controlador.AsientoController;
import com.mycompany.vuelosfis.modelo.Asiento;
import com.mycompany.vuelosfis.modelo.Vuelo;
import java.awt.Color;
import java.util.List;
import javax.swing.JButton;
public class SeleccionAsientosView extends javax.swing.JFrame {
    
private java.util.List<Asiento> asientosSeleccionados = new java.util.ArrayList<>();
private java.util.List<javax.swing.JButton> botonesSeleccionados = new java.util.ArrayList<>();

    private Vuelo vuelo;
    private Asiento asientoSeleccionado; 
    private JButton btnSeleccionadoVisualmente; 
    private AsientoController asientoController;
    private double totalAPagar; 
    
    
    
    private final Color COLOR_PRIMERA = new Color(200, 200, 200);   
    private final Color COLOR_EJECUTIVA = new Color(200, 200, 200); 
    private final Color COLOR_ECONOMICA = new Color(200, 200, 200); 
private final Color COLOR_SELECCION = new Color(0, 200, 83); 

private final Color COLOR_OCUPADO = new Color(211, 47, 47);  



public SeleccionAsientosView(Vuelo vueloRecibido) {
    initComponents();
    this.vuelo = vueloRecibido;  
    this.asientoController = new AsientoController();
    this.setLocationRelativeTo(null);
    vincularAsientosVisuales();
    mostrarInfo(); 
}



  private void pintarBoton(javax.swing.JButton boton, Color color) {
    boton.setBackground(color);
    boton.setOpaque(true);
    boton.setContentAreaFilled(true);
    boton.setBorderPainted(true); 
    boton.repaint(); 
}

  
  
private void vincularAsientosVisuales() {
    JButton[] botonesMenu = { 
        btn1A, btn1B, btn1C, btn1D, btn2A, btn2B, btn2C, btn2D, 
        btn3A, btn3B, btn3C, btn3D, btn4A, btn4B, btn4C, btn4D,
        btn5A, btn5B, btn5C, btn5D, btn6A, btn6B, btn6C, btn6D,
        btn7A, btn7B, btn7C, btn7D 
    };

  
    List<Asiento> listaDatos = this.asientoController.generarAsientos(this.vuelo.getCodigoVuelo());

    for (int i = 0; i < botonesMenu.length; i++) {
        JButton btn = botonesMenu[i];
        if (btn == null || i >= listaDatos.size()) continue;

        Asiento dato = listaDatos.get(i);
        
        // Asignacio  de clases según la fila 
        if (i < 8) {
            dato.setClase("Primera Clase");
        } else if (i < 16) {
            dato.setClase("Ejecutiva");
        } else {
            dato.setClase("Economica");
        }

        btn.setText(dato.getFila() + dato.getColumna());

        for (java.awt.event.ActionListener al : btn.getActionListeners()) {
            btn.removeActionListener(al);
        }

        //bloquea el botón si ya esta ocupado
        if (dato.isOcupado()) {
            pintarBoton(btn, Color.RED);
            btn.setEnabled(false);
            btn.setText("X"); 
        } else {
            pintarBoton(btn, obtenerColorPorClase(dato.getClase()));
            btn.setEnabled(true);
            
            final Asiento asientoParaClick = dato;
            btn.addActionListener(e -> seleccionarAsiento(asientoParaClick, btn));
        }
    }
}


    private Color obtenerColorPorClase(String clase) {
    if (clase == null) return Color.GRAY;
    switch (clase) {
        case "Primera Clase": return COLOR_PRIMERA; // Asegúrate que coincida con el texto exacto
        case "Ejecutiva": return COLOR_EJECUTIVA;
        default: return COLOR_ECONOMICA;
    }
}

    private void seleccionarAsiento(Asiento a, JButton btnActual) {
    if (asientosSeleccionados.contains(a)) {
        // DESELECCIONAR
        asientosSeleccionados.remove(a);
        botonesSeleccionados.remove(btnActual);
        pintarBoton(btnActual, obtenerColorPorClase(a.getClase()));
    } else {
        // SELECCIONAR
        asientosSeleccionados.add(a);
        botonesSeleccionados.add(btnActual);
        pintarBoton(btnActual, COLOR_SELECCION);
    }
    mostrarInfo(); 
}
    

private void mostrarInfo() {
    if (this.vuelo == null) return;

    double precioBaseVuelo = this.vuelo.getPrecio(); 
    
    this.totalAPagar = 0;  
    
    StringBuilder listaAsientos = new StringBuilder();

    for (Asiento a : asientosSeleccionados) {
        double recargo = asientoController.calcularRecargo(a.getClase(), precioBaseVuelo);
        
        this.totalAPagar += (precioBaseVuelo + recargo);
        
        listaAsientos.append(a.getFila()).append(a.getColumna()).append(" ");
    }

    String asientosTexto = asientosSeleccionados.isEmpty() ? "Ninguno" : listaAsientos.toString();

    lblInfo.setText("<html><body style='font-family: sans-serif;'>"
            + "<b>Vuelo:</b> " + vuelo.getCodigoVuelo() + "<br>"
            + "<b>Precio Base:</b> $" + String.format("%.2f", precioBaseVuelo) + "<br>"
            + "<b>Asientos:</b> " + asientosTexto + "<br>"
            + "<hr>");
}
    
    
    
    
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton5 = new javax.swing.JButton();
        jButton10 = new javax.swing.JButton();
        jButton21 = new javax.swing.JButton();
        jLabel23 = new javax.swing.JLabel();
        PanelSec = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        btn1A = new javax.swing.JButton();
        btn1B = new javax.swing.JButton();
        btn1C = new javax.swing.JButton();
        btn1D = new javax.swing.JButton();
        btn2A = new javax.swing.JButton();
        btn2B = new javax.swing.JButton();
        btn2C = new javax.swing.JButton();
        btn2D = new javax.swing.JButton();
        btn3B = new javax.swing.JButton();
        btn3C = new javax.swing.JButton();
        btn3D = new javax.swing.JButton();
        btn5B = new javax.swing.JButton();
        btn4B = new javax.swing.JButton();
        btn3A = new javax.swing.JButton();
        btn4C = new javax.swing.JButton();
        btn4D = new javax.swing.JButton();
        btn4A = new javax.swing.JButton();
        btn5A = new javax.swing.JButton();
        btn5C = new javax.swing.JButton();
        btn5D = new javax.swing.JButton();
        btn6A = new javax.swing.JButton();
        btn6B = new javax.swing.JButton();
        btn6C = new javax.swing.JButton();
        btn6D = new javax.swing.JButton();
        btn7B = new javax.swing.JButton();
        btn7C = new javax.swing.JButton();
        btn7A = new javax.swing.JButton();
        btn7D = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        btnConfirmar = new javax.swing.JButton();
        lblInfo = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        btnSiguiente = new javax.swing.JButton();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        btnRegresarA = new javax.swing.JButton();

        jButton5.setBackground(new java.awt.Color(0, 204, 102));
        jButton5.setText("jButton1");
        jButton5.setOpaque(true);

        jButton10.setBackground(new java.awt.Color(0, 204, 102));
        jButton10.setText("jButton1");
        jButton10.setOpaque(true);

        jButton21.setBackground(new java.awt.Color(0, 204, 102));
        jButton21.setText("jButton1");
        jButton21.setOpaque(true);

        jLabel23.setBackground(new java.awt.Color(0, 51, 153));
        jLabel23.setText(".");
        jLabel23.setOpaque(true);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        PanelSec.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setBackground(new java.awt.Color(0, 153, 204));
        jLabel1.setFont(new java.awt.Font("Gill Sans Ultra Bold Condensed", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("SELECCIÓN DE CLASE Y ASIENTOS");
        jLabel1.setBorder(javax.swing.BorderFactory.createMatteBorder(8, 8, 8, 8, new java.awt.Color(0, 51, 153)));
        jLabel1.setOpaque(true);

        btn1A.setBackground(new java.awt.Color(0, 204, 102));
        btn1A.setText("jButton1");
        btn1A.setOpaque(true);

        btn1B.setBackground(new java.awt.Color(0, 204, 102));
        btn1B.setText("jButton1");
        btn1B.setOpaque(true);

        btn1C.setBackground(new java.awt.Color(0, 204, 102));
        btn1C.setText("jButton1");
        btn1C.setOpaque(true);

        btn1D.setBackground(new java.awt.Color(0, 204, 102));
        btn1D.setText("jButton1");
        btn1D.setOpaque(true);

        btn2A.setBackground(new java.awt.Color(0, 204, 102));
        btn2A.setText("jButton1");
        btn2A.setOpaque(true);

        btn2B.setBackground(new java.awt.Color(0, 204, 102));
        btn2B.setText("jButton1");
        btn2B.setOpaque(true);

        btn2C.setBackground(new java.awt.Color(0, 204, 102));
        btn2C.setText("jButton1");
        btn2C.setOpaque(true);

        btn2D.setBackground(new java.awt.Color(0, 204, 102));
        btn2D.setText("jButton1");
        btn2D.setOpaque(true);

        btn3B.setBackground(new java.awt.Color(0, 204, 102));
        btn3B.setText("jButton1");
        btn3B.setOpaque(true);

        btn3C.setBackground(new java.awt.Color(0, 204, 102));
        btn3C.setText("jButton1");
        btn3C.setOpaque(true);

        btn3D.setBackground(new java.awt.Color(0, 204, 102));
        btn3D.setText("jButton1");
        btn3D.setOpaque(true);

        btn5B.setBackground(new java.awt.Color(0, 204, 102));
        btn5B.setText("jButton1");
        btn5B.setOpaque(true);

        btn4B.setBackground(new java.awt.Color(0, 204, 102));
        btn4B.setText("jButton1");
        btn4B.setOpaque(true);
        btn4B.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn4BActionPerformed(evt);
            }
        });

        btn3A.setBackground(new java.awt.Color(0, 204, 102));
        btn3A.setText("jButton1");
        btn3A.setOpaque(true);

        btn4C.setBackground(new java.awt.Color(0, 204, 102));
        btn4C.setText("jButton1");
        btn4C.setOpaque(true);
        btn4C.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn4CActionPerformed(evt);
            }
        });

        btn4D.setBackground(new java.awt.Color(0, 204, 102));
        btn4D.setText("jButton1");
        btn4D.setOpaque(true);
        btn4D.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn4DActionPerformed(evt);
            }
        });

        btn4A.setBackground(new java.awt.Color(0, 204, 102));
        btn4A.setText("jButton1");
        btn4A.setOpaque(true);
        btn4A.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn4AActionPerformed(evt);
            }
        });

        btn5A.setBackground(new java.awt.Color(0, 204, 102));
        btn5A.setText("jButton1");
        btn5A.setOpaque(true);

        btn5C.setBackground(new java.awt.Color(0, 204, 102));
        btn5C.setText("jButton1");
        btn5C.setOpaque(true);

        btn5D.setBackground(new java.awt.Color(0, 204, 102));
        btn5D.setText("jButton1");
        btn5D.setOpaque(true);

        btn6A.setBackground(new java.awt.Color(0, 204, 102));
        btn6A.setText("jButton1");
        btn6A.setOpaque(true);

        btn6B.setBackground(new java.awt.Color(0, 204, 102));
        btn6B.setText("jButton1");
        btn6B.setOpaque(true);

        btn6C.setBackground(new java.awt.Color(0, 204, 102));
        btn6C.setText("jButton1");
        btn6C.setOpaque(true);

        btn6D.setBackground(new java.awt.Color(0, 204, 102));
        btn6D.setText("jButton1");
        btn6D.setOpaque(true);

        btn7B.setBackground(new java.awt.Color(0, 204, 102));
        btn7B.setText("jButton1");
        btn7B.setOpaque(true);

        btn7C.setBackground(new java.awt.Color(0, 204, 102));
        btn7C.setText("jButton1");
        btn7C.setOpaque(true);

        btn7A.setBackground(new java.awt.Color(0, 204, 102));
        btn7A.setText("jButton1");
        btn7A.setOpaque(true);
        btn7A.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn7AActionPerformed(evt);
            }
        });

        btn7D.setBackground(new java.awt.Color(0, 204, 102));
        btn7D.setText("jButton1");
        btn7D.setOpaque(true);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("A");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("B");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("C");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("D");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("2");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setText("1");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setText("3");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel9.setText("5");

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel10.setText("4");

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel11.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel11.setText("6");

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel12.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel12.setText("7");

        btnConfirmar.setBackground(new java.awt.Color(0, 153, 204));
        btnConfirmar.setFont(new java.awt.Font("Tw Cen MT Condensed", 0, 18)); // NOI18N
        btnConfirmar.setForeground(new java.awt.Color(255, 255, 255));
        btnConfirmar.setText("CONFIRMAR ");
        btnConfirmar.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnConfirmar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConfirmarActionPerformed(evt);
            }
        });

        lblInfo.setText("jLabel13");

        jLabel13.setBackground(new java.awt.Color(0, 153, 204));
        jLabel13.setText(".");
        jLabel13.setOpaque(true);

        jLabel14.setBackground(new java.awt.Color(0, 51, 153));
        jLabel14.setText(".");
        jLabel14.setOpaque(true);

        jLabel16.setBackground(new java.awt.Color(255, 255, 255));
        jLabel16.setFont(new java.awt.Font("Tw Cen MT Condensed", 0, 14)); // NOI18N
        jLabel16.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel16.setText("1-2: Primera Clase + $500 p/p");
        jLabel16.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jLabel16.setOpaque(true);

        jLabel17.setBackground(new java.awt.Color(255, 255, 255));
        jLabel17.setFont(new java.awt.Font("Tw Cen MT Condensed", 0, 14)); // NOI18N
        jLabel17.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel17.setText("5-7: Clase Económica (Precio Base) p/p");
        jLabel17.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jLabel17.setOpaque(true);

        jLabel18.setBackground(new java.awt.Color(255, 255, 255));
        jLabel18.setFont(new java.awt.Font("Tw Cen MT Condensed", 0, 14)); // NOI18N
        jLabel18.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel18.setText("3-4: Clase Ejecutiva + $200 p/p");
        jLabel18.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jLabel18.setOpaque(true);

        jLabel15.setBackground(new java.awt.Color(0, 51, 153));
        jLabel15.setFont(new java.awt.Font("Tw Cen MT Condensed", 0, 18)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(255, 255, 255));
        jLabel15.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel15.setText("FILAS");
        jLabel15.setOpaque(true);

        btnSiguiente.setBackground(new java.awt.Color(0, 153, 204));
        btnSiguiente.setFont(new java.awt.Font("Tw Cen MT Condensed", 0, 18)); // NOI18N
        btnSiguiente.setForeground(new java.awt.Color(255, 255, 255));
        btnSiguiente.setText("SIGUIENTE");
        btnSiguiente.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnSiguiente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSiguienteActionPerformed(evt);
            }
        });

        jLabel19.setBackground(new java.awt.Color(255, 255, 255));
        jLabel19.setFont(new java.awt.Font("Tw Cen MT Condensed", 0, 14)); // NOI18N
        jLabel19.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel19.setText("OCUPADO");
        jLabel19.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jLabel19.setOpaque(true);

        jLabel20.setBackground(new java.awt.Color(255, 255, 255));
        jLabel20.setFont(new java.awt.Font("Tw Cen MT Condensed", 0, 14)); // NOI18N
        jLabel20.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel20.setText("DISPONIBLE");
        jLabel20.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jLabel20.setOpaque(true);

        jLabel21.setBackground(new java.awt.Color(204, 0, 0));
        jLabel21.setText(".");
        jLabel21.setOpaque(true);

        jLabel22.setBackground(new java.awt.Color(204, 204, 204));
        jLabel22.setText(".");
        jLabel22.setOpaque(true);

        btnRegresarA.setBackground(new java.awt.Color(0, 153, 204));
        btnRegresarA.setFont(new java.awt.Font("Tw Cen MT Condensed", 0, 18)); // NOI18N
        btnRegresarA.setForeground(new java.awt.Color(255, 255, 255));
        btnRegresarA.setText("REGRESAR");
        btnRegresarA.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        btnRegresarA.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegresarAActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout PanelSecLayout = new javax.swing.GroupLayout(PanelSec);
        PanelSec.setLayout(PanelSecLayout);
        PanelSecLayout.setHorizontalGroup(
            PanelSecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelSecLayout.createSequentialGroup()
                .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(PanelSecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PanelSecLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(PanelSecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelSecLayout.createSequentialGroup()
                                .addGroup(PanelSecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(PanelSecLayout.createSequentialGroup()
                                        .addGroup(PanelSecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addGroup(PanelSecLayout.createSequentialGroup()
                                                .addGroup(PanelSecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addGroup(PanelSecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addGroup(PanelSecLayout.createSequentialGroup()
                                                        .addComponent(btn1A, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                        .addComponent(btn1B, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                    .addGroup(PanelSecLayout.createSequentialGroup()
                                                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addGap(18, 18, 18)
                                                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                    .addGroup(PanelSecLayout.createSequentialGroup()
                                                        .addComponent(btn2A, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                        .addComponent(btn2B, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                    .addGroup(PanelSecLayout.createSequentialGroup()
                                                        .addComponent(btn3A, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                        .addComponent(btn3B, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                    .addGroup(PanelSecLayout.createSequentialGroup()
                                                        .addComponent(btn4A, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                        .addComponent(btn4B, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                    .addGroup(PanelSecLayout.createSequentialGroup()
                                                        .addComponent(btn5A, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                        .addComponent(btn5B, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                    .addGroup(PanelSecLayout.createSequentialGroup()
                                                        .addComponent(btn6A, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                        .addComponent(btn6B, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                                .addGap(79, 79, 79))
                                            .addGroup(PanelSecLayout.createSequentialGroup()
                                                .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addGroup(PanelSecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addGroup(PanelSecLayout.createSequentialGroup()
                                                        .addComponent(btn7A, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                        .addComponent(btn7B, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                    .addComponent(btnConfirmar))
                                                .addGap(50, 50, 50)))
                                        .addGroup(PanelSecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(PanelSecLayout.createSequentialGroup()
                                                .addComponent(btn1C, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(18, 18, 18)
                                                .addComponent(btn1D, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(PanelSecLayout.createSequentialGroup()
                                                .addComponent(btn2C, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(18, 18, 18)
                                                .addComponent(btn2D, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(PanelSecLayout.createSequentialGroup()
                                                .addComponent(btn3C, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(18, 18, 18)
                                                .addComponent(btn3D, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(PanelSecLayout.createSequentialGroup()
                                                .addComponent(btn4C, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(18, 18, 18)
                                                .addComponent(btn4D, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(PanelSecLayout.createSequentialGroup()
                                                .addComponent(btn5C, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(18, 18, 18)
                                                .addComponent(btn5D, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(PanelSecLayout.createSequentialGroup()
                                                .addComponent(btn6C, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(18, 18, 18)
                                                .addComponent(btn6D, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(PanelSecLayout.createSequentialGroup()
                                                .addComponent(btn7C, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(18, 18, 18)
                                                .addComponent(btn7D, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(PanelSecLayout.createSequentialGroup()
                                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(18, 18, 18)
                                                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addComponent(btnSiguiente)))
                                    .addGroup(PanelSecLayout.createSequentialGroup()
                                        .addGroup(PanelSecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(PanelSecLayout.createSequentialGroup()
                                                .addGap(12, 12, 12)
                                                .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jLabel19)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jLabel22, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jLabel20)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED))
                                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelSecLayout.createSequentialGroup()
                                                .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(82, 82, 82)))
                                        .addComponent(lblInfo, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(139, 139, 139))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelSecLayout.createSequentialGroup()
                                .addGroup(PanelSecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel1)
                                    .addGroup(PanelSecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addComponent(jLabel16, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jLabel18, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                                    .addComponent(jLabel17))
                                .addGap(160, 160, 160))))
                    .addGroup(PanelSecLayout.createSequentialGroup()
                        .addGap(130, 130, 130)
                        .addComponent(btnRegresarA)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        PanelSecLayout.setVerticalGroup(
            PanelSecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel13, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(PanelSecLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(PanelSecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblInfo, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(PanelSecLayout.createSequentialGroup()
                        .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel18)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel17)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(PanelSecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel19)
                            .addComponent(jLabel20)
                            .addComponent(jLabel21)
                            .addComponent(jLabel22))))
                .addGap(19, 19, 19)
                .addGroup(PanelSecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4)
                    .addComponent(jLabel5))
                .addGap(18, 18, 18)
                .addGroup(PanelSecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn1A, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn1B, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7)
                    .addComponent(btn1C, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn1D, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(PanelSecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn2A, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn2B, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6)
                    .addComponent(btn2C, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn2D, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(41, 41, 41)
                .addGroup(PanelSecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn3A, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn3B, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn3C, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn3D, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8))
                .addGap(15, 15, 15)
                .addGroup(PanelSecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(btn4A, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn4B, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn4C, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn4D, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(38, 38, 38)
                .addGroup(PanelSecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn5A, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn5B, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn5C, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn5D, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(PanelSecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn6A, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn6B, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn6C, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn6D, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel11))
                .addGap(18, 18, 18)
                .addGroup(PanelSecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn7B, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn7A, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn7C, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn7D, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel12))
                .addGap(38, 38, 38)
                .addGroup(PanelSecLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnConfirmar, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSiguiente, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnRegresarA, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(11, Short.MAX_VALUE))
            .addComponent(jLabel14, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(PanelSec, javax.swing.GroupLayout.PREFERRED_SIZE, 429, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(PanelSec, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn4BActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn4BActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btn4BActionPerformed

    private void btn4CActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn4CActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btn4CActionPerformed

    private void btn4DActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn4DActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btn4DActionPerformed

    private void btn4AActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn4AActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btn4AActionPerformed

    private void btn7AActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn7AActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btn7AActionPerformed

    private void btnConfirmarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfirmarActionPerformed
if (asientosSeleccionados.isEmpty()) {
        javax.swing.JOptionPane.showMessageDialog(this, "Por favor, seleccione al menos un asiento.");
        return;
    }

    int numeroPasajeros = asientosSeleccionados.size();
    int respuesta = javax.swing.JOptionPane.showConfirmDialog(this, 
            "¿Confirmar la selección de " + numeroPasajeros + " asientos?", 
            "Confirmar", 
            javax.swing.JOptionPane.YES_NO_OPTION);

    if (respuesta == javax.swing.JOptionPane.YES_OPTION) {
        //cambiar el color de los asientos seleccionados a ROJO
       
        for (javax.swing.JButton boton : botonesSeleccionados) {
            boton.setBackground(java.awt.Color.RED); 
            boton.setForeground(java.awt.Color.WHITE); 
            boton.setEnabled(false); 
        }

        javax.swing.JOptionPane.showMessageDialog(this, "Asientos Seleccionados. Haga clic en Siguiente para continuar.");
        
        //activar el botón Siguiente
        btnSiguiente.setEnabled(true); 
    }
    }//GEN-LAST:event_btnConfirmarActionPerformed

    private void btnSiguienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSiguienteActionPerformed

    if (asientosSeleccionados == null || asientosSeleccionados.isEmpty()) {
        javax.swing.JOptionPane.showMessageDialog(this, "Debe seleccionar y confirmar sus asientos primero.");
        return;
    }

    try {
        
        ConfirmacionReservaView vistaPago = new ConfirmacionReservaView(this.vuelo, this.asientosSeleccionados, this.totalAPagar);
        
        // mostrar la nueva ventana
        vistaPago.setLocationRelativeTo(null); 
        vistaPago.setVisible(true);
        
     
        this.dispose(); 
        
    } catch (Exception e) {
        javax.swing.JOptionPane.showMessageDialog(this, "Error al abrir la ventana de reserva: " + e.getMessage());
    }
    }//GEN-LAST:event_btnSiguienteActionPerformed

    private void btnRegresarAActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegresarAActionPerformed
     
    ListaVuelosView listaVistas = new ListaVuelosView();
    
    listaVistas.setVisible(true);

    this.dispose();
    }//GEN-LAST:event_btnRegresarAActionPerformed

    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    /**
     * @param args the command line arguments
     */
   public static void main(String args[]) {

    try {
        for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
            if ("Nimbus".equals(info.getName())) {
                javax.swing.UIManager.setLookAndFeel(info.getClassName());
                break;
            }
        }
    } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
        
        java.util.logging.Logger.getLogger(SeleccionAsientosView.class.getName())
                .log(java.util.logging.Level.SEVERE, null, ex);
    }

    java.awt.EventQueue.invokeLater(() -> {
   
        com.mycompany.vuelosfis.modelo.Vuelo vueloPrueba = new com.mycompany.vuelosfis.modelo.Vuelo(); 
      
        new SeleccionAsientosView(vueloPrueba).setVisible(true);
    });
}
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel PanelSec;
    private javax.swing.JButton btn1A;
    private javax.swing.JButton btn1B;
    private javax.swing.JButton btn1C;
    private javax.swing.JButton btn1D;
    private javax.swing.JButton btn2A;
    private javax.swing.JButton btn2B;
    private javax.swing.JButton btn2C;
    private javax.swing.JButton btn2D;
    private javax.swing.JButton btn3A;
    private javax.swing.JButton btn3B;
    private javax.swing.JButton btn3C;
    private javax.swing.JButton btn3D;
    private javax.swing.JButton btn4A;
    private javax.swing.JButton btn4B;
    private javax.swing.JButton btn4C;
    private javax.swing.JButton btn4D;
    private javax.swing.JButton btn5A;
    private javax.swing.JButton btn5B;
    private javax.swing.JButton btn5C;
    private javax.swing.JButton btn5D;
    private javax.swing.JButton btn6A;
    private javax.swing.JButton btn6B;
    private javax.swing.JButton btn6C;
    private javax.swing.JButton btn6D;
    private javax.swing.JButton btn7A;
    private javax.swing.JButton btn7B;
    private javax.swing.JButton btn7C;
    private javax.swing.JButton btn7D;
    private javax.swing.JButton btnConfirmar;
    private javax.swing.JButton btnRegresarA;
    private javax.swing.JButton btnSiguiente;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton21;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JLabel lblInfo;
    // End of variables declaration//GEN-END:variables
}

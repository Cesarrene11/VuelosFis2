package com.mycompany.vuelosfis;

import com.mycompany.vuelosfis.Vista.LoginView;
import javax.swing.SwingUtilities;


public class VuelosFis {

    public static void main(String[] args) {
        // Usamos invokeLater para asegurar que la interfaz gráfica se crea
        // dentro del hilo de despacho de eventos de Swing .
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                iniciarAplicacion();
            }
        });
    }

    /**
     * Lanza la primera vista (Login) que conecta con los DAOs a través de su controlador.
     */
    public static void iniciarAplicacion() {
        // 1. Instanciamos la vista de Login
        LoginView login = new LoginView();
        
        // 2. Centramos la ventana en la pantalla
        login.setLocationRelativeTo(null);
        
        // 3. Hacemos visible la aplicación
        login.setVisible(true);
    }
}
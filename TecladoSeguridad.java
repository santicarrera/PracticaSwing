
package practicaswing;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TecladoSeguridad extends JFrame {
    private JTextField pantallaPin;
    
    public TecladoSeguridad(){
        // 1. Configuración de la ventana principal
        super("Ignition System - Dodge Challenger R/T");
        setSize(350, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Usamos BorderLayout para la ventana principal: la pantalla arriba (NORTH) y el teclado en el centro (CENTER)
        Container cp = getContentPane();
        cp.setLayout(new BorderLayout(10, 10));// para separar la pantalla arriba y el teclado abajo
        cp.setBackground(Color.BLACK);

        // 2. La Pantalla del PIN (Arriba)
        pantallaPin = new JTextField();
        pantallaPin.setEditable(false); // No se puede escribir con el teclado físico, solo con los botones
        pantallaPin.setBackground(Color.DARK_GRAY);
        pantallaPin.setForeground(Color.RED);
        pantallaPin.setFont(new Font("Consolas", Font.BOLD, 36));
        pantallaPin.setHorizontalAlignment(JTextField.CENTER);
        
        // Le damos un pequeño margen (Border) para que no quede pegado a los bordes
        pantallaPin.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        cp.add(pantallaPin, BorderLayout.NORTH);

        // 3. El Teclado Numérico (Centro) - Aplicando el GridLayout de la teoría
        JPanel panelTeclado = new JPanel();
        // GridLayout de 4 filas y 3 columnas, con 5 píxeles de separación horizontal y vertical
        panelTeclado.setLayout(new GridLayout(4, 3, 5, 5));
        panelTeclado.setBackground(Color.BLACK);

        // Manejador de eventos compartido para todos los números
        ActionListener eventoNumero = new EventoBotonNumero();

        // Agregamos los botones del 1 al 9 usando un bucle, igual que en el PDF
        for (int i = 1; i <= 9; i++) {
            JButton botonNum = crearBotonDeportivo(String.valueOf(i));
            botonNum.addActionListener(eventoNumero);
            panelTeclado.add(botonNum);
        }

        // Agregamos la última fila: "Borrar", "0", y "START"
        JButton botonBorrar = crearBotonDeportivo("DEL");
        botonBorrar.setForeground(Color.ORANGE);
        botonBorrar.addActionListener(e -> pantallaPin.setText("")); // Función lambda para limpiar la pantalla

        JButton botonCero = crearBotonDeportivo("0");
        botonCero.addActionListener(eventoNumero);

        JButton botonStart = crearBotonDeportivo("START");
        botonStart.setForeground(Color.RED);
        botonStart.addActionListener(new EventoStart());

        panelTeclado.add(botonBorrar);
        panelTeclado.add(botonCero);
        panelTeclado.add(botonStart);

        cp.add(panelTeclado, BorderLayout.CENTER);
    }
    
    // Método auxiliar para no repetir código al diseñar los botones
    // En lugar de darle color y fuente a los 12 botones uno por uno, cree el método crearBotonDeportivo()
    // Principio DRY - Don't Repeat Yourself
    private JButton crearBotonDeportivo(String texto) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Arial", Font.BOLD, 20));
        boton.setBackground(Color.BLACK);
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        // Borde rojo sutil para darle aspecto deportivo
        boton.setBorder(BorderFactory.createLineBorder(new Color(150, 0, 0), 2));
        return boton;
    }
    
    // Evento para los números: agrega el número presionado a la pantalla
    // Con e.getSource(), el programa sabe exactamente qué botón fue presionado y extrae su texto para ponerlo en la pantalla.
    private class EventoBotonNumero implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            JButton botonPresionado = (JButton) e.getSource();
            String pinActual = pantallaPin.getText();
            
            // Limitamos el PIN a 4 dígitos de seguridad
            if (pinActual.length() < 4) {
                pantallaPin.setText(pinActual + botonPresionado.getText());
            }
        }
    }
    
    // Evento para el botón START
    private class EventoStart implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String pin = pantallaPin.getText();
            if (pin.equals("3920")) { // 392 por el motor V8 HEMI 392 del Scat Pack
                JOptionPane.showMessageDialog(TecladoSeguridad.this, 
                        "¡Motor Encendido! Modo Track activado.", 
                        "Sistema V8", JOptionPane.INFORMATION_MESSAGE);
                pantallaPin.setText("");
            } else {
                JOptionPane.showMessageDialog(TecladoSeguridad.this, 
                        "PIN Incorrecto. Inmovilizador de motor activo.", 
                        "Alerta de Seguridad", JOptionPane.ERROR_MESSAGE);
                pantallaPin.setText("");
            }
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TecladoSeguridad().setVisible(true);
        });
    }
}

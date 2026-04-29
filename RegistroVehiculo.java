
package practicaswing;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RegistroVehiculo extends JFrame {
    private JTextField campoMarca;
    private JTextField campoModelo;
    private JComboBox<String> comboAnio;
    
    public RegistroVehiculo(){
        // 1. Configuración de la ventana
        super("Bitácora de Vehículos - Nuevo Ingreso");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Usamos BorderLayout para el contenedor principal
        Container cp = getContentPane();
        cp.setLayout(new BorderLayout(10, 10));
        // Agregamos un borde vacío alrededor de todo para que no quede pegado al margen
        ((JComponent) cp).setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // 2. PANEL DE DATOS (Centro) 
        // Usa GridLayout para acomodar las etiquetas y los campos perfectamente alineados
        JPanel panelDatos = new JPanel();
        panelDatos.setLayout(new GridLayout(3, 2, 10, 15)); // 3 filas, 2 columnas, con espacio entre celdas

        panelDatos.add(new JLabel("Marca del Vehículo:"));
        campoMarca = new JTextField(15);
        panelDatos.add(campoMarca);

        panelDatos.add(new JLabel("Modelo / Motor:"));
        campoModelo = new JTextField(15);
        panelDatos.add(campoModelo);

        panelDatos.add(new JLabel("Año de Fabricación:"));
        
        
        // el PDF original pedía la fecha de nacimiento usando tres JTextField separados
        // eso es propenso a errores (un usuario podría escribir letras en lugar de números)
        // MEJORA: Panel para el año usando JComboBox en lugar de JTextFields simples
        JPanel panelAnio = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        String[] anios = {"2026", "2025", "2024", "2023", "2022", "Anteriores..."};
        comboAnio = new JComboBox<>(anios);
        comboAnio.setBackground(Color.WHITE);
        panelAnio.add(comboAnio);
        panelDatos.add(panelAnio);

        // 3. PANEL DE BOTONES (Abajo) - Usa FlowLayout (Diapositiva 23)
        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new FlowLayout(FlowLayout.RIGHT)); // Botones alineados a la derecha

        JButton botonGuardar = new JButton("Guardar en Bitácora");
        botonGuardar.setBackground(new Color(34, 139, 34)); // Verde
        botonGuardar.setForeground(Color.WHITE);
        
        JButton botonCancelar = new JButton("Cancelar");
        botonCancelar.setBackground(new Color(178, 34, 34)); // Rojo
        botonCancelar.setForeground(Color.WHITE);

        // Agregamos eventos a los botones
        botonGuardar.addActionListener(new EventoGuardar());
        botonCancelar.addActionListener(e -> limpiarFormulario()); // Función lambda (forma corta)

        panelBotones.add(botonGuardar);
        panelBotones.add(botonCancelar);

        // 4. Agregamos los paneles al contenedor principal (Diapositiva 23)
        cp.add(panelDatos, BorderLayout.CENTER);
        cp.add(panelBotones, BorderLayout.SOUTH);
    }
    
    // Clase interna para el evento de guardar
    private class EventoGuardar implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String marca = campoMarca.getText().trim();
            String modelo = campoModelo.getText().trim();
            String anio = (String) comboAnio.getSelectedItem();

            if (marca.isEmpty() || modelo.isEmpty()) {
                JOptionPane.showMessageDialog(RegistroVehiculo.this,
                        "Por favor, complete la Marca y el Modelo.",
                        "Datos incompletos", JOptionPane.WARNING_MESSAGE);
            } else {
                String resumen = "Vehículo registrado con éxito:\n" +
                                 "- Marca: " + marca + "\n" +
                                 "- Modelo: " + modelo + "\n" +
                                 "- Año: " + anio;
                JOptionPane.showMessageDialog(RegistroVehiculo.this,
                        resumen, "Registro Exitoso", JOptionPane.INFORMATION_MESSAGE);
                limpiarFormulario(); // Limpiamos después de guardar
            }
        }
    }
    
    // Método auxiliar para borrar los textos
    // Cuando le dan a "Cancelar" o cuando guardan un vehículo con éxito, llamás a esta función para vaciar los campos de texto y usar requestFocus()
    
    private void limpiarFormulario() {
        campoMarca.setText("");
        campoModelo.setText("");
        comboAnio.setSelectedIndex(0); // Vuelve al primer año de la lista
        campoMarca.requestFocus(); // Pone el cursor de nuevo en el primer campo
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new RegistroVehiculo().setVisible(true);
        });
    }
}

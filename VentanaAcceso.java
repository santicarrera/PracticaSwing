
package practicaswing;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaAcceso extends JFrame{ 
//al usar extends le digo a java que nuestra clase es una ventan de swing
// hereda todas las funciones para minimizarse, cerrarse y mostrarse
    private JTextField campoUsuario;// donde el usuario va a escribir 
    private JButton botonIngresar;// el boton que vamos a utilizar
    
    public VentanaAcceso(){
        // 1. Creacion de ventanas
        super("Acceso - Chat Galáctico"); //super = llama al constructor de la ventana madre (JFrame)
        setSize(450, 150); // tamano en pixeles de la ventana
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // es importante para que el programa deje de correr cuando cerremos la ventana
        setLocationRelativeTo(null);//esto centra la ventana en la pantalla
        
        // 2. Layout y panel principal
        Container cp = getContentPane();// seria nuestro contenedor para meter todo con lo que queramos interactuar.
        // el layout decide como se acomodan las cosas
        // FlowLayout es el mas simple, pone los elementos uno al lado del otro y si no entran, salta de linea
        cp.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 30));
        
        //cambio el color del fondo
        cp.setBackground(new Color(15, 15, 30));
        
        // 3. creacion y estilos de componentes
        JLabel etiquetaUsuario = new JLabel("Nombre de Viajero:");
        etiquetaUsuario.setForeground(Color.CYAN); // Letra color cyan
        etiquetaUsuario.setFont(new Font("Consolas", Font.BOLD, 14));

        campoUsuario = new JTextField(15); // es donde el usuario escribe. el 15 define el tamano en px 
        campoUsuario.setBackground(Color.DARK_GRAY);
        campoUsuario.setForeground(Color.WHITE);
        campoUsuario.setCaretColor(Color.CYAN); // El color del palito que titila al escribir

        botonIngresar = new JButton("Iniciar Salto");// boton para que el usuario interactue
        botonIngresar.setBackground(Color.CYAN);
        botonIngresar.setForeground(Color.BLACK);
        botonIngresar.setFocusPainted(false); // Saca el recuadro feo al hacer clic

        // 4. Añadir componentes al contenedor
        // CP es la accion de pegar cada componente
        // Si no haces add, el componente existe en el código pero no se ve en la ventana.
        cp.add(etiquetaUsuario);
        cp.add(campoUsuario);
        cp.add(botonIngresar);

        // 5. Manejo de Eventos 
        // Le decimos al botón qué tiene que hacer cuando lo clickean
        botonIngresar.addActionListener(new EventoIngreso());
    }
    
    private class EventoIngreso implements ActionListener{
        // Creamos una clase especial que sabe qué hacer ante un clic
        @Override
        public void actionPerformed(ActionEvent e){
            // Es el método que Java ejecuta automáticamente en el momento exacto en que haces clic
            // Todo lo que escribas dentro de las llaves de este método es lo que el programa "hace"
            // En este caso leer el texto y validar
            String usuario = campoUsuario.getText().trim();
            
            //VALIDACION: que pasa si el usuario aprieta el boton sin escribir nada
            if(usuario.isEmpty()){
                //Mensaje de advertencia
                // Creamos una ventana para dar aviso
                JOptionPane.showMessageDialog(VentanaAcceso.this, "Error: Identificación vacía. Por favor, ingrese su nombre.",
                        "Falla de Sistema",
                        JOptionPane.WARNING_MESSAGE);
            } else {
                //Mensaje de exito
                JOptionPane.showMessageDialog(VentanaAcceso.this,
                        "¡Bienvenido a la red espacial, " + usuario + "!",
                        "Conexión Establecida",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }
    // Método main para que puedas darle a "Run File" y probar solo esta ventana
    public static void main(String[] args) {
        // Ejecutamos la interfaz de forma segura
        SwingUtilities.invokeLater(() -> {
            new VentanaAcceso().setVisible(true);
        });
    }
}

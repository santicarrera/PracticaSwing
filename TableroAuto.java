
package practicaswing;

import javax.swing.*;
import java.awt.*;

// 1. La ventana principal que va a contener nuestro dibujo
public class TableroAuto extends JFrame {
    
    public TableroAuto() {
        super("Tablero - Velocímetro Analógico");
        setSize(400, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Agregamos nuestro panel de dibujo personalizado a la ventana 
        getContentPane().add(new PanelVelocimetro());
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TableroAuto().setVisible(true);
        });
    }
}

// 2. Nuestra clase personalizada que hereda de JPanel para poder dibujar
// Al heredar de JPanel, transformamos un panel normal en un lienzo en blanco.
class PanelVelocimetro extends JPanel{
    // 3. Sobreescribimos paintComponent, el método mágico que pinta en pantalla
    @Override
    protected void paintComponent(Graphics g){
        //Java lo llama automáticamente cada vez que la ventana necesita redibujarse
        // El objeto Graphics g es tu "pincel" virtual; tiene todos los métodos para dibujar líneas, círculos y textos.
        super.paintComponent(g); // Siempre hay que llamar primero al super para que limpie el fondo

        // Fondo del panel (negro)
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, getWidth(), getHeight());

        // Calculamos el centro de la ventana dinámicamente
        int centroX = getWidth() / 2;
        int centroY = getHeight() / 2;
        int radio = 130;

        // 4. Dibujamos las esferas del velocímetro 
        // Borde exterior rojo
        g.setColor(Color.RED);
        g.drawOval(centroX - radio - 2, centroY - radio - 2, (radio + 2) * 2, (radio + 2) * 2);
        
        // Fondo del reloj gris oscuro
        g.setColor(Color.DARK_GRAY);
        g.fillOval(centroX - radio, centroY - radio, radio * 2, radio * 2);

        // 5. La Matemática: Dibujar las marcas de velocidad (Ticks) 
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 14));
        
        int velocidadMax = 280;
        double anguloInicio = Math.PI * 0.8; // Empezamos a dibujar abajo a la izquierda
        double anguloFin = Math.PI * 2.2;    // Terminamos abajo a la derecha
        double rangoAngulo = anguloFin - anguloInicio;

        // Bucle para dibujar una rayita cada 20 km/h
        for (int v = 0; v <= velocidadMax; v += 20) {
            double proporcion = (double) v / velocidadMax;
            double angulo = anguloInicio + proporcion * rangoAngulo;
            
            // Calculamos X e Y usando Trigonometría 
            // Math.cos(angulo) y Math.sin(angulo): Java usa estas funciones trigonométricas para convertir un ángulo (donde queremos poner la rayita) en una posición X e Y en la pantalla.
            // El bucle for: Recorre desde 0 hasta 280 km/h. En cada vuelta, calcula un ángulo un poquito más avanzado y dibuja una línea corta entre un punto interior y uno exterior.
            int xInterior = (int) (centroX + (radio - 15) * Math.cos(angulo));
            int yInterior = (int) (centroY + (radio - 15) * Math.sin(angulo));
            int xExterior = (int) (centroX + radio * Math.cos(angulo));
            int yExterior = (int) (centroY + radio * Math.sin(angulo));
            
            // Si pasamos los 200 km/h, las rayitas se pintan de rojo (Zona Roja)
            g.setColor(v >= 200 ? Color.RED : Color.WHITE);
            g.drawLine(xInterior, yInterior, xExterior, yExterior);

            // Escribimos los números de la velocidad cada 40 km/h para que no se encimen
            if (v % 40 == 0) {
                int xTexto = (int) (centroX + (radio - 35) * Math.cos(angulo)) - 10;
                int yTexto = (int) (centroY + (radio - 35) * Math.sin(angulo)) + 5;
                g.drawString(String.valueOf(v), xTexto, yTexto);
            }
        }

        // 6. Dibujamos la Aguja marcando una velocidad (ej: 130 km/h)
        int velActual = 130;
        double anguloAguja = anguloInicio + ((double)velActual / velocidadMax) * rangoAngulo;
        int xAguja = (int) (centroX + (radio - 25) * Math.cos(anguloAguja));
        int yAguja = (int) (centroY + (radio - 25) * Math.sin(anguloAguja));

        g.setColor(Color.RED);
        g.drawLine(centroX, centroY, xAguja, yAguja);
        // Hacemos la aguja un poquito más gruesa dibujando líneas al lado
        g.drawLine(centroX + 1, centroY + 1, xAguja, yAguja);
        g.drawLine(centroX - 1, centroY - 1, xAguja, yAguja);

        // 7. Eje central de la aguja y texto digital
        g.setColor(Color.WHITE);
        g.fillOval(centroX - 8, centroY - 8, 16, 16);
        g.setColor(Color.RED);
        g.fillOval(centroX - 4, centroY - 4, 8, 8);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Consolas", Font.BOLD, 22));
        g.drawString(String.valueOf(velActual), centroX - 18, centroY + 50);
        g.setFont(new Font("Consolas", Font.PLAIN, 12));
        g.drawString("km/h", centroX - 15, centroY + 65);
        
    }
    
}


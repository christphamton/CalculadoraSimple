import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// Clase principal de la calculadora
//heredamos de jframe e implemtamos el manejo de botones
public class CalculadoraGUI extends JFrame implements ActionListener {
    private JTextField campoResultado;//sera el campo donde el resultado se vera grande
    private JTextField campoHistorial;//muestra la operacion realizada en pantalla arriba de resultado
    private double num1, num2, resultado; // Variables para operar
    private String operador; // Guarda el operador (+, -, *, /)

    // Constructor -> Aquí armamos la interfaz de todo lo que contendra la calculadora basica
    public CalculadoraGUI() {
        // Configuración de la ventana
        setTitle("Calculadora");//titulo de la calculadora
        setSize(350, 500);//tamaño de la ventana de la calculadora
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//para que funcione cerrar con el boton x
        setLocationRelativeTo(null); // Centrar la ventana
        setLayout(new BorderLayout(10, 10)); // Espaciado entre componentes
        // -------------------------------
        // Panel superior -> historial + resultado
        // -------------------------------

        JPanel panelSuperior = new JPanel(new BorderLayout());
        campoHistorial = new JTextField();
        campoHistorial.setEditable(false);
        campoHistorial.setFont(new Font("Arial", Font.PLAIN, 14));//TIPOLOGIA DE LETRAS Y TAMAÑO
        campoHistorial.setForeground(Color.GRAY);//COLOR PLOMO PARA LA DIFERENCIA DE COLORES
        campoHistorial.setHorizontalAlignment(SwingConstants.RIGHT);//alinear a la derecha
        panelSuperior.add(campoHistorial, BorderLayout.NORTH);

        // ================= Campo de texto (Pantalla) =================
        campoResultado = new JTextField();
        campoResultado.setEditable(false); // No escribir manualmente
        campoResultado.setFont(new Font("Consolas", Font.BOLD, 28)); // Fuente de texto BOLD
        campoResultado.setHorizontalAlignment(JTextField.RIGHT); // Alineado a la derecha
        campoResultado.setBackground(new Color(240, 240, 240)); // Fondo gris claro #RGB(240,240,240)
        campoResultado.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        campoResultado.setHorizontalAlignment(SwingConstants.RIGHT);
        panelSuperior.add(campoResultado, BorderLayout.CENTER);

        add(panelSuperior, BorderLayout.NORTH);// Division de espacio en bloques por orden , norte , este ,etc..

        // ================= Panel de botones =================
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 4, 8, 8)); // 5 filas x 4 columnas con espacio

        // Lista de botones
        String[] botones = {
                "7", "8", "9", "⌫",
                "4", "5", "6", "+",
                "1", "2", "3", "-",
                "0", ".", "=", "*",
                "C", "(", ")", "/"
        };

        // Crear y personalizar botones
        for (String texto : botones) {
            JButton boton = new JButton(texto);
            boton.setFont(new Font("Arial", Font.BOLD, 22));
            boton.setFocusPainted(false); // Quita el borde feo al hacer click

            // Diferenciar botones por colores
            if (texto.matches("[0-9]") || texto.equals(".")) {
                boton.setBackground(new Color(220, 220, 220)); // Gris claro
            } else if (texto.equals("=")) {
                boton.setBackground(new Color(0, 150, 136)); // Verde elegante
                boton.setForeground(Color.WHITE);
            } else if (texto.equals("C") || texto.equals("⌫")) {
                boton.setBackground(new Color(244, 67, 54)); // Rojo
                boton.setForeground(Color.WHITE);
            } else {
                boton.setBackground(new Color(100, 181, 246)); // Azul suave
                boton.setForeground(Color.WHITE);
            }

            // Acción al presionar
            boton.addActionListener(this);
            panel.add(boton);
        }

        add(panel, BorderLayout.CENTER);

        // Margen alrededor
        getContentPane().setBackground(new Color(250, 250, 250));
        ((JPanel) getContentPane()).setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
    }

    // ================= Lógica de la calculadora =================
    @Override
    public void actionPerformed(ActionEvent e) {
        String comando = e.getActionCommand();

        // Si es número o punto -> lo agrega al campo de texto
        if (comando.matches("[0-9]") || comando.equals(".")) {//0123456789 ---.
            campoResultado.setText(campoResultado.getText() + comando);

            // Operadores matemáticos
        } else if (comando.matches("[+\\-*/]")) {
            num1 = Double.parseDouble(campoResultado.getText());
            operador = comando;
            campoHistorial.setText(campoResultado.getText() +" "+ operador);// como se mostrara el historial
            campoResultado.setText("");

            // Botón igual "=" -> realiza la operación
        } else if (comando.equals("=")) {
            num2 = Double.parseDouble(campoResultado.getText());
            switch (operador) {
                case "+": resultado = num1 + num2; break;
                case "-": resultado = num1 - num2; break;
                case "*": resultado = num1 * num2; break;
                case "/":
                    if (num2 != 0) {
                        resultado = num1 / num2;
                    } else {
                        campoResultado.setText("Error: /0");
                        return;
                    }
                    break;
            }
            campoHistorial.setText(num1+ " " + operador + " " + num2 + " =" );
            campoResultado.setText(String.valueOf(resultado));

            // Limpiar con "C"
        } else if (comando.equals("C")) {
            campoResultado.setText("");
            campoResultado.setText("");
            num1 = num2 = resultado = 0;
            operador = "";

            // Retroceso ⌫ (borra último caracter)
        } else if (comando.equals("⌫")) {
            String textoActual = campoResultado.getText();
            if (!textoActual.isEmpty()) {
                campoResultado.setText(textoActual.substring(0, textoActual.length() - 1));
            }
        }
    }

    // ================= MAIN =================
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new CalculadoraGUI().setVisible(true);
        });
    }
}

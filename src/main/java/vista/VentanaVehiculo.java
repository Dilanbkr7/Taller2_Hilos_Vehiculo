package vista;

import hilos.HiloGuardarMongo;
import modelo.Vehiculo;

import javax.swing.*;
import java.awt.*;

public class VentanaVehiculo extends JFrame {

    private JTextField txtPlaca, txtMarca, txtModelo, txtColor, txtAnio;
    private JTextArea area;

    public VentanaVehiculo() {
        setTitle("APP ESFOTCAR");
        setSize(520, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        ImageIcon icono = new ImageIcon(getClass().getResource("/lambv.png"));
        setIconImage(icono.getImage());

        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(new Color(220, 245, 225));

        JLabel titulo = new JLabel("APP ESFOTCAR", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 28));
        titulo.setForeground(new Color(0, 90, 45));
        titulo.setBorder(BorderFactory.createEmptyBorder(15, 10, 5, 10));

        Image imagen = icono.getImage().getScaledInstance(180, 110, Image.SCALE_SMOOTH);
        JLabel lblImagen = new JLabel(new ImageIcon(imagen));
        lblImagen.setHorizontalAlignment(SwingConstants.CENTER);
        lblImagen.setBorder(BorderFactory.createEmptyBorder(5, 10, 15, 10));

        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.setBackground(new Color(220, 245, 225));
        panelSuperior.add(titulo, BorderLayout.NORTH);
        panelSuperior.add(lblImagen, BorderLayout.CENTER);

        JPanel panelDatos = new JPanel(new GridLayout(6, 2, 12, 12));
        panelDatos.setBackground(new Color(220, 245, 225));
        panelDatos.setBorder(BorderFactory.createEmptyBorder(10, 35, 15, 35));

        txtPlaca = crearCampo();
        txtMarca = crearCampo();
        txtModelo = crearCampo();
        txtColor = crearCampo();
        txtAnio = crearCampo();

        JButton btnGuardar = new JButton("GUARDAR VEHÍCULO");
        btnGuardar.setBackground(new Color(0, 120, 60));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFont(new Font("Arial", Font.BOLD, 14));
        btnGuardar.setFocusPainted(false);

        panelDatos.add(crearLabel("Placa:"));
        panelDatos.add(txtPlaca);

        panelDatos.add(crearLabel("Marca:"));
        panelDatos.add(txtMarca);

        panelDatos.add(crearLabel("Modelo:"));
        panelDatos.add(txtModelo);

        panelDatos.add(crearLabel("Color:"));
        panelDatos.add(txtColor);

        panelDatos.add(crearLabel("Año:"));
        panelDatos.add(txtAnio);

        panelDatos.add(new JLabel(""));
        panelDatos.add(btnGuardar);

        area = new JTextArea(6, 20);
        area.setEditable(false);
        area.setFont(new Font("Arial", Font.PLAIN, 14));
        area.setBackground(new Color(245, 255, 245));
        area.setForeground(new Color(20, 70, 40));
        area.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JScrollPane scroll = new JScrollPane(area);
        scroll.setBorder(BorderFactory.createTitledBorder("Resultado"));

        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
        panelPrincipal.add(panelDatos, BorderLayout.CENTER);
        panelPrincipal.add(scroll, BorderLayout.SOUTH);

        add(panelPrincipal);

        btnGuardar.addActionListener(e -> guardar());
    }

    private JTextField crearCampo() {
        JTextField campo = new JTextField();
        campo.setFont(new Font("Arial", Font.PLAIN, 14));
        campo.setBorder(BorderFactory.createLineBorder(new Color(0, 110, 55), 1));
        return campo;
    }

    private JLabel crearLabel(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Arial", Font.BOLD, 13));
        label.setForeground(new Color(0, 70, 35));
        return label;
    }

    private void guardar() {
        try {
            Vehiculo v = new Vehiculo(
                    txtPlaca.getText(),
                    txtMarca.getText(),
                    txtModelo.getText(),
                    txtColor.getText(),
                    Integer.parseInt(txtAnio.getText())
            );

            area.setText(
                    "VEHÍCULO REGISTRADO\n\n" +
                            "Placa: " + v.getPlaca() + "\n" +
                            "Marca: " + v.getMarca() + "\n" +
                            "Modelo: " + v.getModelo() + "\n" +
                            "Color: " + v.getColor() + "\n" +
                            "Año: " + v.getAnio() + "\n\n" +
                            "Guardando datos en MongoDB mediante un hilo..."
            );

            new HiloGuardarMongo(v).start();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Ingrese correctamente los datos");
        }
    }
}
package vista;

import modelo.Usuario;
import javax.swing.*;

public class MenuPrincipal extends JFrame {
    private JPanel panel;
    private JLabel lblTitulo;
    private JButton btn1, btn2, btn3, btnSalir;

    public MenuPrincipal(Usuario usuario) {
        setTitle("Menú Principal - Rol: " + usuario.getRol());
        setSize(400, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        panel = new JPanel();
        lblTitulo = new JLabel("Bienvenido, " + usuario.getNombre() + " (" + usuario.getRol() + ")");
        btnSalir = new JButton("Cerrar sesión");

        // Botones por rol
        switch (usuario.getRol()) {
            case "Administrador":
                btn1 = new JButton("Gestionar Usuarios");
                btn2 = new JButton("Ver Reportes");
                btn3 = new JButton("Configuración General");
                break;
            case "Presidente":
                btn1 = new JButton("Aprobar Solicitudes");
                btn2 = new JButton("Ver Reporte Financiero");
                btn3 = new JButton("Revisar Movimientos");
                break;
            case "Tesorero":
                btn1 = new JButton("Registrar Depósitos");
                btn2 = new JButton("Registrar Retiros");
                btn3 = new JButton("Ver Balance");
                break;
            case "Secretaria":
                btn1 = new JButton("Registrar Clientes");
                btn2 = new JButton("Actualizar Datos");
                btn3 = new JButton("Generar Informes");
                break;
            case "Cliente":
                btn1 = new JButton("Ver Saldo");
                btn2 = new JButton("Realizar Transferencia");
                btn3 = new JButton("Historial de Movimientos");
                break;
            default:
                btn1 = new JButton("Sin opciones");
                btn2 = new JButton(" ");
                btn3 = new JButton(" ");
        }

        panel.add(lblTitulo);
        panel.add(btn1);
        panel.add(btn2);
        panel.add(btn3);
        panel.add(btnSalir);

        add(panel);
        setVisible(true);

        btnSalir.addActionListener(e -> {
            dispose();
            new LoginForm().setVisible(true);
        });
    }
}


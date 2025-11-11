package vista;

import modelo.Usuario;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class RegistroForm extends JFrame {
    private JPanel panel;
    private JTextField txtNombre;
    private JTextField txtUsuario;
    private JPasswordField txtPassword;
    private JComboBox<String> cbRol;
    private JButton btnRegistrar;
    private JButton btnIrLogin;
    public static ArrayList<Usuario> listaUsuarios = new ArrayList<>();

    public RegistroForm() {
        setTitle("Registro de Usuarios - Banco");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        panel = new JPanel(new GridLayout(5, 2, 5, 5));
        txtNombre = new JTextField();
        txtUsuario = new JTextField();
        txtPassword = new JPasswordField();
        cbRol = new JComboBox<>(new String[]{"Administrador", "Presidente", "Tesorero", "Secretaria", "Cliente"});
        btnRegistrar = new JButton("Registrar");
        btnIrLogin = new JButton("Ir al Login");

        panel.add(new JLabel("Nombre completo:"));
        panel.add(txtNombre);
        panel.add(new JLabel("Usuario:"));
        panel.add(txtUsuario);
        panel.add(new JLabel("Contraseña:"));
        panel.add(txtPassword);
        panel.add(new JLabel("Rol:"));
        panel.add(cbRol);
        panel.add(btnRegistrar);
        panel.add(btnIrLogin);

        add(panel);
        setVisible(true);

        btnRegistrar.addActionListener(e -> registrarUsuario());
        btnIrLogin.addActionListener(e -> {
            dispose();
            new LoginForm().setVisible(true);
        });
    }

    private void registrarUsuario() {
        String nombre = txtNombre.getText().trim();
        String user = txtUsuario.getText().trim();
        String pass = new String(txtPassword.getPassword()).trim();
        String rol = (String) cbRol.getSelectedItem();

        if (nombre.isEmpty() || user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios");
            return;
        }

        for (Usuario u : listaUsuarios) {
            if (u.getUsuario().equalsIgnoreCase(user)) {
                JOptionPane.showMessageDialog(this, "El usuario ya existe");
                return;
            }
        }

        listaUsuarios.add(new Usuario(nombre, user, pass, rol));
        JOptionPane.showMessageDialog(this, "Usuario registrado exitosamente (" + rol + ")");
        txtNombre.setText("");
        txtUsuario.setText("");
        txtPassword.setText("");
    }
}

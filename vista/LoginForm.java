package vista;

import modelo.Usuario;
import javax.swing.*;

public class LoginForm extends JFrame {
    private JPanel panel;
    private JTextField txtUsuario;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JButton btnRegistro;

    public LoginForm() {
        setTitle("Login - Banco Familiar");
        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        txtUsuario = new JTextField();
        txtPassword = new JPasswordField();
        btnLogin = new JButton("Ingresar");
        btnRegistro = new JButton("Ir al Registro");

        panel.add(new JLabel("Usuario:"));
        panel.add(txtUsuario);
        panel.add(new JLabel("Contraseña:"));
        panel.add(txtPassword);
        panel.add(btnLogin);
        panel.add(btnRegistro);

        add(panel);
        setVisible(true);

        btnLogin.addActionListener(e -> validarLogin());
        btnRegistro.addActionListener(e -> {
            dispose();
            new RegistroForm().setVisible(true);
        });
    }

    private void validarLogin() {
        String user = txtUsuario.getText().trim();
        String pass = new String(txtPassword.getPassword()).trim();

        if (user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe ingresar usuario y contraseña");
            return;
        }

        for (Usuario u : RegistroForm.listaUsuarios) {
            if (u.getUsuario().equals(user) && u.getPassword().equals(pass)) {
                JOptionPane.showMessageDialog(this, "Bienvenido " + u.getNombre());
                new MenuPrincipal(u).setVisible(true);
                dispose();
                return;
            }
        }

        JOptionPane.showMessageDialog(this, "Credenciales incorrectas");
    }
}

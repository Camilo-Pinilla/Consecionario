package com.pinilla35.concesionario.views;

import com.pinilla35.concesionario.Customer;
import com.pinilla35.concesionario.Helpers;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.CompoundBorder;
import javax.swing.text.AbstractDocument;
import java.awt.*;

public class LoginForm extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger =
            java.util.logging.Logger.getLogger(LoginForm.class.getName());

    private Customer customer;
    private Helpers helpers;

    // Componentes
    private JTextField txtIdentification;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JButton btnRegisterCustomer;
    private JLabel lblIdentificationError;
    private JLabel lblPasswordError;

    public LoginForm() {
        initComponents();
        initData();
    }

    public LoginForm(Customer customer) {
        initComponents();
        this.customer = customer;
        helpers = new Helpers(customer);
    }

    private void initData() {
        customer = new Customer();
        customer.addCustomer(1, 1023370916, "Angel", "Barrera", 20, "angel.barrera@gmail.com", "AngelB1");
        customer.addCustomer(2, 1045678234, "Laura", "Gómez", 25, "laura.gomez@gmail.com", "LauraG2");
        customer.addCustomer(3, 1098765432, "Carlos", "Ruiz", 30, "carlos.ruiz@gmail.com", "CarlosR3");
        customer.addCustomer(4, 1011223344, "María", "Torres", 22, "maria.torres@gmail.com", "MariaT4");
        customer.addCustomer(5, 1055443322, "Andrés", "Morales", 28, "andres.morales@gmail.com", "AndresM5");
        customer.addCustomer(6, 1077889900, "Michel", "Castillo", 24, "valeria.castro@gmail.com", "ValeriaC6");
        customer.addCustomer(7, 1033221100, "Felipe", "Hernández", 35, "felipe.hdez@gmail.com", "FelipeH7");
        customer.addCustomer(8, 1066554433, "Carmen", "Jiménez", 27, "sofia.jimenez@gmail.com", "SofiaJ8");
        customer.addCustomer(9, 1099887766, "Diego", "Ramírez", 32, "diego.ramirez@gmail.com", "DiegoR9");
        customer.addCustomer(10, 1022334455, "Camila", "Vargas", 21, "camila.vargas@gmail.com", "CamilaV10");

        helpers = new Helpers(customer);

        // Solo dígitos en identificación
        ((AbstractDocument) txtIdentification.getDocument())
                .setDocumentFilter(UIUtils.numbersOnlyFilter());

        // Enter en identificación → mueve foco a contraseña
        txtIdentification.addActionListener(e -> txtPassword.requestFocusInWindow());

        // Enter en contraseña → dispara login
        txtPassword.addActionListener(e -> btnLogin.doClick());

        // Listeners de foco
        txtIdentification.addFocusListener(UIUtils.createFocusBorderListener(txtIdentification));
        txtPassword.addFocusListener(UIUtils.createFocusBorderListener(txtPassword));

        // Limpiar error al escribir
        txtIdentification.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void changedUpdate(javax.swing.event.DocumentEvent e) {}
            public void insertUpdate(javax.swing.event.DocumentEvent e) {
                UIUtils.clearFieldError(txtIdentification, lblIdentificationError);
            }
            public void removeUpdate(javax.swing.event.DocumentEvent e) {
                UIUtils.clearFieldError(txtIdentification, lblIdentificationError);
            }
        });
        txtPassword.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void changedUpdate(javax.swing.event.DocumentEvent e) {}
            public void insertUpdate(javax.swing.event.DocumentEvent e) {
                UIUtils.clearFieldError(txtPassword, lblPasswordError);
            }
            public void removeUpdate(javax.swing.event.DocumentEvent e) {
                UIUtils.clearFieldError(txtPassword, lblPasswordError);
            }
        });
    }

    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        UIUtils.configureWindow(this, "Concesionario - Login", 420, 420);
        setLayout(new BorderLayout());

        // --- HEADER ---
        JPanel panelHeader = new JPanel(new BorderLayout());
        panelHeader.setBackground(UIUtils.PRIMARY_DARK);
        panelHeader.setBorder(new EmptyBorder(20, 24, 20, 24));
        JLabel lblAppTitle = new JLabel("Sistema Concesionario");
        lblAppTitle.setFont(UIUtils.FONT_TITLE);
        lblAppTitle.setForeground(Color.WHITE);
        lblAppTitle.setHorizontalAlignment(SwingConstants.CENTER);
        panelHeader.add(lblAppTitle, BorderLayout.CENTER);

        // --- CARD CENTRAL ---
        JPanel panelCard = new JPanel();
        panelCard.setLayout(new BoxLayout(panelCard, BoxLayout.Y_AXIS));
        panelCard.setBackground(UIUtils.BG_CARD);
        panelCard.setBorder(new CompoundBorder(
            new LineBorder(UIUtils.BORDER_DEFAULT, 1, true),
            new EmptyBorder(28, 36, 28, 36)
        ));

        JLabel lblTitle = UIUtils.createSectionLabel("Iniciar Sesión");
        lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Campo Identificación
        JLabel lblIdLabel = UIUtils.createFieldLabel("Identificación:");
        lblIdLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        txtIdentification = UIUtils.createStyledTextField("Ingrese su número de identificación");
        txtIdentification.setAlignmentX(Component.LEFT_ALIGNMENT);
        txtIdentification.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        lblIdentificationError = UIUtils.createInlineErrorLabel();
        lblIdentificationError.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Campo Contraseña (typo corregido)
        JLabel lblPassLabel = UIUtils.createFieldLabel("Contraseña:");
        lblPassLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        txtPassword = UIUtils.createStyledPasswordField("Ingrese su contraseña");
        txtPassword.setAlignmentX(Component.LEFT_ALIGNMENT);
        txtPassword.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        lblPasswordError = UIUtils.createInlineErrorLabel();
        lblPasswordError.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Botones
        btnLogin = UIUtils.createPrimaryButton("Iniciar Sesión");
        btnLogin.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnLogin.setMaximumSize(new Dimension(220, 38));
        btnLogin.addActionListener(this::btnLoginActionPerformed);

        btnRegisterCustomer = UIUtils.createSecondaryButton("Registrarse");
        btnRegisterCustomer.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnRegisterCustomer.setMaximumSize(new Dimension(220, 38));
        btnRegisterCustomer.addActionListener(this::btnRegisterCustomerActionPerformed);

        panelCard.add(lblTitle);
        panelCard.add(Box.createRigidArea(new Dimension(0, 20)));
        panelCard.add(lblIdLabel);
        panelCard.add(Box.createRigidArea(new Dimension(0, 4)));
        panelCard.add(txtIdentification);
        panelCard.add(lblIdentificationError);
        panelCard.add(Box.createRigidArea(new Dimension(0, 10)));
        panelCard.add(lblPassLabel);
        panelCard.add(Box.createRigidArea(new Dimension(0, 4)));
        panelCard.add(txtPassword);
        panelCard.add(lblPasswordError);
        panelCard.add(Box.createRigidArea(new Dimension(0, 22)));
        panelCard.add(btnLogin);
        panelCard.add(Box.createRigidArea(new Dimension(0, 10)));
        panelCard.add(btnRegisterCustomer);

        // Wrapper para centrar el card
        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setBackground(UIUtils.BG_WINDOW);
        centerWrapper.setBorder(new EmptyBorder(24, 32, 24, 32));
        centerWrapper.add(panelCard);

        // --- FOOTER ---
        JPanel panelFooter = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelFooter.setBackground(UIUtils.BG_WINDOW);
        JLabel lblFooter = new JLabel("Concesionario v1.0");
        lblFooter.setFont(UIUtils.FONT_SMALL);
        lblFooter.setForeground(UIUtils.TEXT_SECONDARY);
        panelFooter.add(lblFooter);

        add(panelHeader, BorderLayout.NORTH);
        add(centerWrapper, BorderLayout.CENTER);
        add(panelFooter, BorderLayout.SOUTH);
    }

    private void btnLoginActionPerformed(java.awt.event.ActionEvent evt) {
        String identificationText = txtIdentification.getText().trim();
        String pass = new String(txtPassword.getPassword()).trim();

        boolean valid = true;
        if (identificationText.isEmpty()) {
            UIUtils.markFieldError(txtIdentification, lblIdentificationError, "Campo obligatorio");
            valid = false;
        }
        if (pass.isEmpty()) {
            UIUtils.markFieldError(txtPassword, lblPasswordError, "Campo obligatorio");
            valid = false;
        }
        if (!valid) return;

        int identification;
        try {
            identification = Integer.parseInt(identificationText);
        } catch (NumberFormatException e) {
            UIUtils.markFieldError(txtIdentification, lblIdentificationError, "Solo se permiten números");
            return;
        }

        Customer loggedCustomer = helpers.login(identification, pass);
        if (loggedCustomer != null) {
            MenuForm menuForm = new MenuForm(customer, loggedCustomer);
            menuForm.setVisible(true);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this,
                "Usuario y/o contraseña no válido",
                "Error de autenticación",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btnRegisterCustomerActionPerformed(java.awt.event.ActionEvent evt) {
        RegisterCustomerForm registerCustomerForm = new RegisterCustomerForm(customer);
        registerCustomerForm.setVisible(true);
        this.dispose();
    }

    public static void main(String[] args) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        java.awt.EventQueue.invokeLater(() -> new LoginForm().setVisible(true));
    }
}

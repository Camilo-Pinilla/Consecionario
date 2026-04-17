package com.pinilla35.concesionario.views;

import com.pinilla35.concesionario.Customer;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentListener;
import javax.swing.event.DocumentEvent;
import javax.swing.text.AbstractDocument;
import java.awt.*;

public class RegisterCustomerForm extends javax.swing.JFrame {

    private Customer customer;

    // Campos
    private JTextField txtID;
    private JTextField txtIdentification;
    private JTextField txtName;
    private JTextField txtLastName;
    private JTextField txtAge;
    private JTextField txtEmail;
    private JPasswordField txtPassword;   // FIX: era JTextField, ahora JPasswordField

    // Botones
    private JButton btnSubmitRegister;
    private JButton btnCancel;

    // Labels de error inline
    private JLabel lblIDError;
    private JLabel lblIdentificationError;
    private JLabel lblNameError;
    private JLabel lblLastNameError;
    private JLabel lblAgeError;
    private JLabel lblEmailError;
    private JLabel lblPasswordError;

    public RegisterCustomerForm(Customer customer) {
        this.customer = customer;
        initComponents();
        initData();
    }

    private void initData() {
        // DocumentFilter reutilizable (instancia nueva para cada campo)
        ((AbstractDocument) txtID.getDocument()).setDocumentFilter(UIUtils.numbersOnlyFilter());
        ((AbstractDocument) txtIdentification.getDocument()).setDocumentFilter(UIUtils.numbersOnlyFilter());
        ((AbstractDocument) txtAge.getDocument()).setDocumentFilter(UIUtils.numbersOnlyFilter());

        // Listeners de foco
        txtID.addFocusListener(UIUtils.createFocusBorderListener(txtID));
        txtIdentification.addFocusListener(UIUtils.createFocusBorderListener(txtIdentification));
        txtName.addFocusListener(UIUtils.createFocusBorderListener(txtName));
        txtLastName.addFocusListener(UIUtils.createFocusBorderListener(txtLastName));
        txtAge.addFocusListener(UIUtils.createFocusBorderListener(txtAge));
        txtEmail.addFocusListener(UIUtils.createFocusBorderListener(txtEmail));
        txtPassword.addFocusListener(UIUtils.createFocusBorderListener(txtPassword));

        // Limpiar error al escribir
        addClearErrorListener(txtID, lblIDError);
        addClearErrorListener(txtIdentification, lblIdentificationError);
        addClearErrorListener(txtName, lblNameError);
        addClearErrorListener(txtLastName, lblLastNameError);
        addClearErrorListener(txtAge, lblAgeError);
        addClearErrorListener(txtEmail, lblEmailError);
        addClearErrorListener(txtPassword, lblPasswordError);
    }

    private void addClearErrorListener(JComponent field, JLabel errorLabel) {
        javax.swing.text.Document doc;
        if (field instanceof JTextField tf) {
            doc = tf.getDocument();
        } else if (field instanceof JPasswordField pf) {
            doc = pf.getDocument();
        } else {
            return;
        }
        doc.addDocumentListener(new DocumentListener() {
            public void changedUpdate(DocumentEvent e) {}
            public void insertUpdate(DocumentEvent e) { UIUtils.clearFieldError(field, errorLabel); }
            public void removeUpdate(DocumentEvent e) { UIUtils.clearFieldError(field, errorLabel); }
        });
    }

    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        UIUtils.configureWindow(this, "Concesionario - Registro Cliente", 520, 560);
        setLayout(new BorderLayout());

        // --- HEADER ---
        JPanel panelHeader = new JPanel(new BorderLayout());
        panelHeader.setBackground(UIUtils.PRIMARY_DARK);
        panelHeader.setBorder(new EmptyBorder(18, 24, 18, 24));
        JLabel lblTitle = UIUtils.createTitleLabel("Registro de Cliente");
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        panelHeader.add(lblTitle, BorderLayout.CENTER);

        // --- FORMULARIO (GridBagLayout) ---
        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBackground(UIUtils.BG_WINDOW);
        panelForm.setBorder(new EmptyBorder(20, 28, 8, 28));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 0.5;
        gbc.insets = new Insets(0, 6, 0, 6);

        // Crear campos
        txtID             = UIUtils.createStyledTextField("ID del cliente");
        txtIdentification = UIUtils.createStyledTextField("Número de identificación");
        txtName           = UIUtils.createStyledTextField("Nombre");
        txtLastName       = UIUtils.createStyledTextField("Apellido");
        txtAge            = UIUtils.createStyledTextField("Edad");
        txtEmail          = UIUtils.createStyledTextField("Correo electrónico");
        txtPassword       = UIUtils.createStyledPasswordField("Contraseña");

        // Crear labels de error
        lblIDError             = UIUtils.createInlineErrorLabel();
        lblIdentificationError = UIUtils.createInlineErrorLabel();
        lblNameError           = UIUtils.createInlineErrorLabel();
        lblLastNameError       = UIUtils.createInlineErrorLabel();
        lblAgeError            = UIUtils.createInlineErrorLabel();
        lblEmailError          = UIUtils.createInlineErrorLabel();
        lblPasswordError       = UIUtils.createInlineErrorLabel();

        // Fila 0: labels ID | Identificación
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 1;
        panelForm.add(UIUtils.createFieldLabel("ID:"), gbc);
        gbc.gridx = 1;
        panelForm.add(UIUtils.createFieldLabel("Identificación:"), gbc);

        // Fila 1: campos ID | Identificación
        gbc.gridy = 1; gbc.insets = new Insets(4, 6, 0, 6);
        gbc.gridx = 0; panelForm.add(txtID, gbc);
        gbc.gridx = 1; panelForm.add(txtIdentification, gbc);

        // Fila 2: errores ID | Identificación
        gbc.gridy = 2; gbc.insets = new Insets(2, 6, 8, 6);
        gbc.gridx = 0; panelForm.add(lblIDError, gbc);
        gbc.gridx = 1; panelForm.add(lblIdentificationError, gbc);

        // Fila 3: labels Nombre | Apellido
        gbc.gridy = 3; gbc.insets = new Insets(0, 6, 0, 6);
        gbc.gridx = 0; panelForm.add(UIUtils.createFieldLabel("Nombre:"), gbc);
        gbc.gridx = 1; panelForm.add(UIUtils.createFieldLabel("Apellido:"), gbc);

        // Fila 4: campos
        gbc.gridy = 4; gbc.insets = new Insets(4, 6, 0, 6);
        gbc.gridx = 0; panelForm.add(txtName, gbc);
        gbc.gridx = 1; panelForm.add(txtLastName, gbc);

        // Fila 5: errores
        gbc.gridy = 5; gbc.insets = new Insets(2, 6, 8, 6);
        gbc.gridx = 0; panelForm.add(lblNameError, gbc);
        gbc.gridx = 1; panelForm.add(lblLastNameError, gbc);

        // Fila 6: labels Edad | Email
        gbc.gridy = 6; gbc.insets = new Insets(0, 6, 0, 6);
        gbc.gridx = 0; panelForm.add(UIUtils.createFieldLabel("Edad:"), gbc);
        gbc.gridx = 1; panelForm.add(UIUtils.createFieldLabel("Email:"), gbc);

        // Fila 7: campos
        gbc.gridy = 7; gbc.insets = new Insets(4, 6, 0, 6);
        gbc.gridx = 0; panelForm.add(txtAge, gbc);
        gbc.gridx = 1; panelForm.add(txtEmail, gbc);

        // Fila 8: errores
        gbc.gridy = 8; gbc.insets = new Insets(2, 6, 8, 6);
        gbc.gridx = 0; panelForm.add(lblAgeError, gbc);
        gbc.gridx = 1; panelForm.add(lblEmailError, gbc);

        // Fila 9: label Contraseña (ocupa 2 columnas)
        gbc.gridy = 9; gbc.gridx = 0; gbc.gridwidth = 2; gbc.insets = new Insets(0, 6, 0, 6);
        panelForm.add(UIUtils.createFieldLabel("Contraseña:"), gbc);

        // Fila 10: campo contraseña
        gbc.gridy = 10; gbc.insets = new Insets(4, 6, 0, 6);
        panelForm.add(txtPassword, gbc);

        // Fila 11: error contraseña
        gbc.gridy = 11; gbc.insets = new Insets(2, 6, 8, 6);
        panelForm.add(lblPasswordError, gbc);

        // --- BOTONES ---
        JPanel panelButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 14));
        panelButtons.setBackground(UIUtils.BG_WINDOW);
        panelButtons.setBorder(new EmptyBorder(0, 28, 8, 28));

        btnCancel = UIUtils.createDangerButton("Cancelar");
        btnSubmitRegister = UIUtils.createPrimaryButton("Registrar");

        btnCancel.addActionListener(this::btnCancelActionPerformed);
        btnSubmitRegister.addActionListener(this::btnSubmitRegisterActionPerformed);

        panelButtons.add(btnCancel);
        panelButtons.add(btnSubmitRegister);

        add(panelHeader, BorderLayout.NORTH);
        add(panelForm, BorderLayout.CENTER);
        add(panelButtons, BorderLayout.SOUTH);
    }

    private void btnSubmitRegisterActionPerformed(java.awt.event.ActionEvent evt) {
        String idText             = txtID.getText().trim();
        String identificationText = txtIdentification.getText().trim();
        String nameText           = txtName.getText().trim();
        String lastNameText       = txtLastName.getText().trim();
        String ageText            = txtAge.getText().trim();
        String emailText          = txtEmail.getText().trim();
        String passwordText       = new String(txtPassword.getPassword()).trim();

        // Marcar todos los campos vacíos de una vez
        boolean valid = true;
        if (idText.isEmpty()) {
            UIUtils.markFieldError(txtID, lblIDError, "Campo obligatorio"); valid = false;
        }
        if (identificationText.isEmpty()) {
            UIUtils.markFieldError(txtIdentification, lblIdentificationError, "Campo obligatorio"); valid = false;
        }
        if (nameText.isEmpty()) {
            UIUtils.markFieldError(txtName, lblNameError, "Campo obligatorio"); valid = false;
        }
        if (lastNameText.isEmpty()) {
            UIUtils.markFieldError(txtLastName, lblLastNameError, "Campo obligatorio"); valid = false;
        }
        if (ageText.isEmpty()) {
            UIUtils.markFieldError(txtAge, lblAgeError, "Campo obligatorio"); valid = false;
        }
        if (emailText.isEmpty()) {
            UIUtils.markFieldError(txtEmail, lblEmailError, "Campo obligatorio"); valid = false;
        }
        if (passwordText.isEmpty()) {
            UIUtils.markFieldError(txtPassword, lblPasswordError, "Campo obligatorio"); valid = false;
        }
        if (!valid) return;

        // Validación de email
        if (!emailText.matches("^[a-zA-Z0-9._%+\\-]+@[a-zA-Z0-9.\\-]+\\.[a-zA-Z]{2,}$")) {
            UIUtils.markFieldError(txtEmail, lblEmailError, "Formato de email inválido");
            return;
        }

        // Conversión y validación numérica
        int idNumber, identificationNumber, ageNumber;
        try {
            idNumber = Integer.parseInt(idText);
        } catch (NumberFormatException e) {
            UIUtils.markFieldError(txtID, lblIDError, "Ingrese un número válido");
            return;
        }
        try {
            identificationNumber = Integer.parseInt(identificationText);
        } catch (NumberFormatException e) {
            UIUtils.markFieldError(txtIdentification, lblIdentificationError, "Ingrese un número válido");
            return;
        }
        try {
            ageNumber = Integer.parseInt(ageText);
        } catch (NumberFormatException e) {
            UIUtils.markFieldError(txtAge, lblAgeError, "Ingrese un número válido");
            return;
        }

        // Validación de rango de edad
        if (ageNumber < 18 || ageNumber > 100) {
            UIUtils.markFieldError(txtAge, lblAgeError, "La edad debe estar entre 18 y 100");
            return;
        }

        customer.addCustomer(idNumber, identificationNumber, nameText, lastNameText, ageNumber, emailText, passwordText);

        JOptionPane.showMessageDialog(this,
            "Cliente registrado correctamente.",
            "Registro exitoso",
            JOptionPane.INFORMATION_MESSAGE);

        LoginForm loginForm = new LoginForm(customer);
        loginForm.setVisible(true);
        this.dispose();
    }

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {
        LoginForm loginForm = new LoginForm(customer);
        loginForm.setVisible(true);
        this.dispose();
    }
}

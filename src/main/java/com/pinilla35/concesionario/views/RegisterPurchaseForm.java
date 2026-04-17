package com.pinilla35.concesionario.views;

import com.pinilla35.concesionario.Customer;
import com.pinilla35.concesionario.PaymentsType;
import com.pinilla35.concesionario.Purchase;
import com.pinilla35.concesionario.Vehicle;
import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.text.AbstractDocument;
import java.awt.*;
import java.awt.event.ItemEvent;

public class RegisterPurchaseForm extends javax.swing.JFrame {

    private Customer customer;
    private Customer loggedCustomer;
    private Vehicle vehicle;
    private Purchase purchase;
    private PaymentsType payments;

    // Componentes de búsqueda
    private JTextField txtBrandVehicle;
    private JButton btnSearch;
    private JPanel panelVehicleInfo;
    private JLabel lblVehicleFound;

    // Combo y panel de pago dinámico
    private JComboBox<String> cmbPaymentMethod;
    private JPanel panelPaymentCards;
    private JTextField txtCardNumber;
    private JTextField txtCashAmount;
    private JTextField txtCardNumberMixed;
    private JTextField txtCashAmountMixed;

    // Botones
    private JButton btnSubmitRegister;
    private JButton btnCancel;

    // Vehículo actualmente encontrado
    private Vehicle foundVehicle;

    public RegisterPurchaseForm(Customer customer, Customer loggedCustomer, Vehicle vehicle, Purchase purchase, PaymentsType payments) {
        this.customer = customer;
        this.loggedCustomer = loggedCustomer;
        this.vehicle = vehicle;
        this.purchase = purchase;
        this.payments = payments;
        initComponents();
    }

    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        UIUtils.configureWindow(this, "Concesionario - Registro de Venta", 480, 480);
        setLayout(new BorderLayout());

        // --- HEADER ---
        JPanel panelHeader = new JPanel(new BorderLayout());
        panelHeader.setBackground(UIUtils.PRIMARY_DARK);
        panelHeader.setBorder(new EmptyBorder(16, 24, 16, 24));
        JLabel lblTitle = UIUtils.createTitleLabel("Registro de Venta");
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        panelHeader.add(lblTitle, BorderLayout.CENTER);

        // --- CONTENIDO ---
        JPanel panelContent = new JPanel();
        panelContent.setLayout(new BoxLayout(panelContent, BoxLayout.Y_AXIS));
        panelContent.setBackground(UIUtils.BG_WINDOW);
        panelContent.setBorder(new EmptyBorder(20, 28, 12, 28));

        // -- Sección vehículo --
        JLabel lblSectionVehicle = UIUtils.createSectionLabel("Vehículo:");
        lblSectionVehicle.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Fila: campo marca + botón buscar
        JPanel panelSearchRow = new JPanel(new BorderLayout(10, 0));
        panelSearchRow.setBackground(UIUtils.BG_WINDOW);
        panelSearchRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelSearchRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        txtBrandVehicle = UIUtils.createStyledTextField("Ingrese la marca del vehículo");
        txtBrandVehicle.addActionListener(e -> performVehicleSearch());
        txtBrandVehicle.addFocusListener(UIUtils.createFocusBorderListener(txtBrandVehicle));

        btnSearch = UIUtils.createSecondaryButton("Buscar");
        btnSearch.addActionListener(e -> performVehicleSearch());

        panelSearchRow.add(UIUtils.createFieldLabel("Marca:"), BorderLayout.NORTH);
        panelSearchRow.add(txtBrandVehicle, BorderLayout.CENTER);
        panelSearchRow.add(btnSearch, BorderLayout.EAST);

        // Panel de info del vehículo encontrado
        panelVehicleInfo = new JPanel(new BorderLayout());
        panelVehicleInfo.setBackground(UIUtils.BG_WINDOW);
        panelVehicleInfo.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelVehicleInfo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        panelVehicleInfo.setVisible(false);

        lblVehicleFound = new JLabel(" ");
        lblVehicleFound.setFont(UIUtils.FONT_SMALL);
        lblVehicleFound.setBorder(new CompoundBorder(
            new LineBorder(UIUtils.BORDER_DEFAULT, 1, true),
            new EmptyBorder(6, 10, 6, 10)
        ));
        panelVehicleInfo.add(lblVehicleFound, BorderLayout.CENTER);

        JSeparator separator = UIUtils.createSeparator();
        separator.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        separator.setAlignmentX(Component.LEFT_ALIGNMENT);

        // -- Sección pago --
        JLabel lblSectionPayment = UIUtils.createSectionLabel("Método de pago:");
        lblSectionPayment.setAlignmentX(Component.LEFT_ALIGNMENT);

        cmbPaymentMethod = UIUtils.createStyledComboBox(new String[]{"Tarjeta", "Efectivo", "Mixto"});
        cmbPaymentMethod.setAlignmentX(Component.LEFT_ALIGNMENT);
        cmbPaymentMethod.setMaximumSize(new Dimension(200, 36));

        // Panel CardLayout para campos dinámicos de pago
        panelPaymentCards = new JPanel(new CardLayout());
        panelPaymentCards.setBackground(UIUtils.BG_WINDOW);
        panelPaymentCards.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelPaymentCards.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));

        // Card: Tarjeta
        JPanel cardTarjeta = new JPanel();
        cardTarjeta.setLayout(new BoxLayout(cardTarjeta, BoxLayout.Y_AXIS));
        cardTarjeta.setBackground(UIUtils.BG_WINDOW);
        JLabel lblCardNum = UIUtils.createFieldLabel("Número de tarjeta:");
        lblCardNum.setAlignmentX(Component.LEFT_ALIGNMENT);
        txtCardNumber = UIUtils.createStyledTextField("16 dígitos");
        txtCardNumber.setAlignmentX(Component.LEFT_ALIGNMENT);
        txtCardNumber.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        ((AbstractDocument) txtCardNumber.getDocument()).setDocumentFilter(UIUtils.numbersOnlyFilter());
        cardTarjeta.add(lblCardNum);
        cardTarjeta.add(Box.createRigidArea(new Dimension(0, 4)));
        cardTarjeta.add(txtCardNumber);

        // Card: Efectivo
        JPanel cardEfectivo = new JPanel();
        cardEfectivo.setLayout(new BoxLayout(cardEfectivo, BoxLayout.Y_AXIS));
        cardEfectivo.setBackground(UIUtils.BG_WINDOW);
        JLabel lblCash = UIUtils.createFieldLabel("Monto en efectivo ($):");
        lblCash.setAlignmentX(Component.LEFT_ALIGNMENT);
        txtCashAmount = UIUtils.createStyledTextField("Ej: 75000000");
        txtCashAmount.setAlignmentX(Component.LEFT_ALIGNMENT);
        txtCashAmount.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        ((AbstractDocument) txtCashAmount.getDocument()).setDocumentFilter(UIUtils.numbersOnlyFilter());
        cardEfectivo.add(lblCash);
        cardEfectivo.add(Box.createRigidArea(new Dimension(0, 4)));
        cardEfectivo.add(txtCashAmount);

        // Card: Mixto
        JPanel cardMixto = new JPanel(new GridLayout(1, 2, 12, 0));
        cardMixto.setBackground(UIUtils.BG_WINDOW);
        JPanel mixtoLeft = new JPanel();
        mixtoLeft.setLayout(new BoxLayout(mixtoLeft, BoxLayout.Y_AXIS));
        mixtoLeft.setBackground(UIUtils.BG_WINDOW);
        JLabel lblMixCard = UIUtils.createFieldLabel("N° tarjeta:");
        txtCardNumberMixed = UIUtils.createStyledTextField("Número tarjeta");
        ((AbstractDocument) txtCardNumberMixed.getDocument()).setDocumentFilter(UIUtils.numbersOnlyFilter());
        mixtoLeft.add(lblMixCard);
        mixtoLeft.add(Box.createRigidArea(new Dimension(0, 4)));
        mixtoLeft.add(txtCardNumberMixed);

        JPanel mixtoRight = new JPanel();
        mixtoRight.setLayout(new BoxLayout(mixtoRight, BoxLayout.Y_AXIS));
        mixtoRight.setBackground(UIUtils.BG_WINDOW);
        JLabel lblMixCash = UIUtils.createFieldLabel("Monto efectivo ($):");
        txtCashAmountMixed = UIUtils.createStyledTextField("Monto");
        ((AbstractDocument) txtCashAmountMixed.getDocument()).setDocumentFilter(UIUtils.numbersOnlyFilter());
        mixtoRight.add(lblMixCash);
        mixtoRight.add(Box.createRigidArea(new Dimension(0, 4)));
        mixtoRight.add(txtCashAmountMixed);
        cardMixto.add(mixtoLeft);
        cardMixto.add(mixtoRight);

        // Card vacío (espacio reservado)
        JPanel cardEmpty = new JPanel();
        cardEmpty.setBackground(UIUtils.BG_WINDOW);

        panelPaymentCards.add(cardTarjeta, "Tarjeta");
        panelPaymentCards.add(cardEfectivo, "Efectivo");
        panelPaymentCards.add(cardMixto, "Mixto");
        panelPaymentCards.add(cardEmpty, "");

        // Listener del combo → cambia card
        cmbPaymentMethod.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                CardLayout cl = (CardLayout) panelPaymentCards.getLayout();
                cl.show(panelPaymentCards, (String) e.getItem());
            }
        });

        // Ensamblar contenido
        panelContent.add(lblSectionVehicle);
        panelContent.add(Box.createRigidArea(new Dimension(0, 8)));
        panelContent.add(panelSearchRow);
        panelContent.add(Box.createRigidArea(new Dimension(0, 8)));
        panelContent.add(panelVehicleInfo);
        panelContent.add(Box.createRigidArea(new Dimension(0, 16)));
        panelContent.add(separator);
        panelContent.add(Box.createRigidArea(new Dimension(0, 16)));
        panelContent.add(lblSectionPayment);
        panelContent.add(Box.createRigidArea(new Dimension(0, 8)));
        panelContent.add(cmbPaymentMethod);
        panelContent.add(Box.createRigidArea(new Dimension(0, 10)));
        panelContent.add(panelPaymentCards);

        // --- BOTONES ---
        JPanel panelButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 12));
        panelButtons.setBackground(UIUtils.BG_WINDOW);
        btnCancel = UIUtils.createDangerButton("Cancelar");
        btnSubmitRegister = UIUtils.createPrimaryButton("Confirmar compra");
        btnCancel.addActionListener(this::btnCancelActionPerformed);
        btnSubmitRegister.addActionListener(this::btnSubmitRegisterActionPerformed);
        panelButtons.add(btnCancel);
        panelButtons.add(btnSubmitRegister);

        add(panelHeader, BorderLayout.NORTH);
        add(panelContent, BorderLayout.CENTER);
        add(panelButtons, BorderLayout.SOUTH);
    }

    private void performVehicleSearch() {
        String brand = txtBrandVehicle.getText().trim();
        if (brand.isEmpty()) return;

        foundVehicle = vehicle.findByBrand(brand);
        if (foundVehicle != null) {
            lblVehicleFound.setText(
                foundVehicle.getBrand() + " " + foundVehicle.getModel()
                + "  |  Placa: " + foundVehicle.getPlate()
                + "  |  Precio: " + String.format("$%,.0f", foundVehicle.getPrice())
                + "  |  Disponibles: " + foundVehicle.getAvailability()
            );
            lblVehicleFound.setForeground(UIUtils.SUCCESS);
            lblVehicleFound.setBorder(new CompoundBorder(
                new LineBorder(UIUtils.SUCCESS, 1, true),
                new EmptyBorder(6, 10, 6, 10)
            ));
        } else {
            lblVehicleFound.setText("Vehículo no encontrado para la marca: " + brand);
            lblVehicleFound.setForeground(UIUtils.DANGER);
            lblVehicleFound.setBorder(new CompoundBorder(
                new LineBorder(UIUtils.DANGER, 1, true),
                new EmptyBorder(6, 10, 6, 10)
            ));
            foundVehicle = null;
        }
        panelVehicleInfo.setVisible(true);
        panelVehicleInfo.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
    }

    private void btnSubmitRegisterActionPerformed(java.awt.event.ActionEvent evt) {
        String brandVehicleText = txtBrandVehicle.getText().trim();

        if (brandVehicleText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese la marca del vehículo.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Buscar si aún no se buscó o el campo cambió
        if (foundVehicle == null || !foundVehicle.getBrand().equalsIgnoreCase(brandVehicleText)) {
            performVehicleSearch();
        }

        if (foundVehicle == null) {
            JOptionPane.showMessageDialog(this, "Vehículo no encontrado.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (foundVehicle.getAvailability() == 0) {
            JOptionPane.showMessageDialog(this, "Vehículo sin disponibilidad.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String paymentMethod = (String) cmbPaymentMethod.getSelectedItem();

        // Confirmación antes de registrar
        int confirm = JOptionPane.showConfirmDialog(this,
            "¿Confirmar la compra de " + foundVehicle.getBrand() + " " + foundVehicle.getModel()
            + " por " + String.format("$%,.0f", foundVehicle.getPrice()) + "?",
            "Confirmar compra",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);
        if (confirm != JOptionPane.YES_OPTION) return;

        // Registrar método de pago real
        int paymentId = payments.getPaymentsTypeList().size() + 1;
        switch (paymentMethod) {
            case "Tarjeta" -> payments.addCardPayment(paymentId, txtCardNumber.getText().trim());
            case "Efectivo" -> {
                double cashAmt = parseSafeDouble(txtCashAmount.getText().trim());
                payments.addCashPayment(paymentId, cashAmt);
            }
            case "Mixto" -> {
                double cashAmt = parseSafeDouble(txtCashAmountMixed.getText().trim());
                payments.addMixedPayment(paymentId, txtCardNumberMixed.getText().trim(), cashAmt);
            }
            default -> payments.addCardPayment(paymentId, "");
        }

        int idCustomer = loggedCustomer.getId();
        purchase.addBuy(purchase.getPurchaseList().size() + 1, idCustomer, foundVehicle.getId(), paymentId);
        vehicle.putAvailability(foundVehicle.getId());

        JOptionPane.showMessageDialog(this,
            "Pago confirmado!\nMétodo: " + paymentMethod
            + "\nVehículo: " + foundVehicle.getBrand() + " " + foundVehicle.getModel()
            + "\nTotal: " + String.format("$%,.0f", foundVehicle.getPrice()),
            "Confirmación de pago", JOptionPane.INFORMATION_MESSAGE);

        JOptionPane.showMessageDialog(this,
            "Informe de compra:\nCliente: " + loggedCustomer.getName() + " " + loggedCustomer.getLastName()
            + "\nVehículo: " + foundVehicle.getBrand() + " " + foundVehicle.getModel()
            + "\nPlaca: " + foundVehicle.getPlate()
            + "\nMétodo de pago: " + paymentMethod
            + "\nTotal pagado: " + String.format("$%,.0f", foundVehicle.getPrice()),
            "Informe de compra", JOptionPane.INFORMATION_MESSAGE);

        MenuForm menuForm = new MenuForm(customer, loggedCustomer, vehicle);
        menuForm.setVisible(true);
        this.dispose();
    }

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {
        MenuForm menuForm = new MenuForm(customer, loggedCustomer, vehicle);
        menuForm.setVisible(true);
        this.dispose();
    }

    private double parseSafeDouble(String text) {
        try {
            return Double.parseDouble(text);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
}

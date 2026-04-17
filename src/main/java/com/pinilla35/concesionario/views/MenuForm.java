package com.pinilla35.concesionario.views;

import com.pinilla35.concesionario.Customer;
import com.pinilla35.concesionario.PaymentsType;
import com.pinilla35.concesionario.Purchase;
import com.pinilla35.concesionario.Vehicle;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;

public class MenuForm extends javax.swing.JFrame {

    private Customer customer;
    private Customer loggedCustomer;
    private Vehicle vehicle;
    private Purchase purchase;
    private PaymentsType payments;

    // Botones
    private JButton btnFindByPlate;
    private JButton btnFindByModel;
    private JButton btnFindByBrand;
    private JButton btnFindLastReport;
    private JButton btnNewPurchase;
    private JButton btnAllReportInventory;
    private JButton btnExit;

    // Tabla de vehículos
    private JTable vehicleTable;
    private DefaultTableModel tableModel;

    // Label de bienvenida
    private JLabel lblWelcome;

    public MenuForm(Customer customer, Customer loggedCustomer) {
        this.customer = customer;
        this.loggedCustomer = loggedCustomer;
        initComponents();
        initData();
    }

    public MenuForm(Customer customer, Customer loggedCustomer, Vehicle vehicle) {
        this.customer = customer;
        this.loggedCustomer = loggedCustomer;
        this.vehicle = vehicle;
        purchase = new Purchase();
        payments = new PaymentsType();
        initComponents();
        lblWelcome.setText("  " + loggedCustomer.getName() + " " + loggedCustomer.getLastName());
        populateTable();
    }

    private void initData() {
        vehicle = new Vehicle();
        vehicle.addVehicle(1,  "ABC123", "Mazda",     "CX-5",     3, 89900000.0);
        vehicle.addVehicle(2,  "DEF456", "Toyota",    "Corolla",  5, 75000000.0);
        vehicle.addVehicle(3,  "GHI789", "Chevrolet", "Onix",     8, 62000000.0);
        vehicle.addVehicle(4,  "JKL012", "Renault",   "Sandero",  2, 58500000.0);
        vehicle.addVehicle(5,  "MNO345", "Ford",      "Territory",4, 95000000.0);
        vehicle.addVehicle(6,  "PQR678", "Nissan",    "Kicks",    6, 72000000.0);
        vehicle.addVehicle(7,  "STU901", "Kia",       "Sportage", 1, 98000000.0);
        vehicle.addVehicle(8,  "VWX234", "Hyundai",   "Tucson",   3, 102000000.0);
        vehicle.addVehicle(9,  "YZA567", "Honda",     "HR-V",     7, 88000000.0);
        vehicle.addVehicle(10, "BCD890", "Suzuki",    "Vitara",   2, 79000000.0);

        purchase = new Purchase();
        payments = new PaymentsType();

        lblWelcome.setText("  " + loggedCustomer.getName() + " " + loggedCustomer.getLastName());
        populateTable();
    }

    /** Llena la JTable con los datos del inventario actual */
    private void populateTable() {
        tableModel.setRowCount(0);
        for (Vehicle v : vehicle.getVehicleList()) {
            tableModel.addRow(new Object[]{
                v.getPlate(),
                v.getBrand(),
                v.getModel(),
                v.getAvailability(),
                String.format("$%,.0f", v.getPrice())
            });
        }
    }

    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        UIUtils.configureWindow(this, "Concesionario - Menú Principal", 820, 520);
        setLayout(new BorderLayout());

        // ================================================================
        // HEADER
        // ================================================================
        JPanel panelHeader = new JPanel(new BorderLayout());
        panelHeader.setBackground(UIUtils.PRIMARY_DARK);
        panelHeader.setBorder(new EmptyBorder(14, 20, 14, 20));

        JLabel lblTitle = UIUtils.createTitleLabel("Menú Principal");
        lblTitle.setForeground(Color.WHITE);

        // Sub-panel derecho del header: icono usuario + nombre
        JPanel panelUserInfo = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        panelUserInfo.setBackground(UIUtils.PRIMARY_DARK);
        JLabel lblUserIcon = new JLabel("●");
        lblUserIcon.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        lblUserIcon.setForeground(UIUtils.ACCENT);
        lblWelcome = new JLabel(" ");
        lblWelcome.setFont(UIUtils.FONT_SMALL);
        lblWelcome.setForeground(new Color(148, 163, 184));
        panelUserInfo.add(lblUserIcon);
        panelUserInfo.add(lblWelcome);

        panelHeader.add(lblTitle, BorderLayout.WEST);
        panelHeader.add(panelUserInfo, BorderLayout.EAST);

        // ================================================================
        // PANEL IZQUIERDO — botones de acción (ancho fijo)
        // ================================================================
        JPanel panelLeft = new JPanel();
        panelLeft.setLayout(new BoxLayout(panelLeft, BoxLayout.Y_AXIS));
        panelLeft.setBackground(new Color(241, 245, 249));
        panelLeft.setBorder(new CompoundBorderHelper(
            new MatteBorder(0, 0, 0, 1, UIUtils.BORDER_DEFAULT),
            new EmptyBorder(20, 16, 16, 16)
        ));
        panelLeft.setPreferredSize(new Dimension(200, 0));

        // --- Sección Buscar ---
        JLabel lblSectionSearch = UIUtils.createSectionLabel("Consultar por:");
        lblSectionSearch.setAlignmentX(Component.LEFT_ALIGNMENT);

        btnFindByPlate = makeMenuButton("  Placa");
        btnFindByModel = makeMenuButton("  Modelo");
        btnFindByBrand = makeMenuButton("  Marca");
        btnFindByPlate.addActionListener(this::btnFindByPlateActionPerformed);
        btnFindByModel.addActionListener(this::btnFindByModelActionPerformed);
        btnFindByBrand.addActionListener(this::btnFindByBrandActionPerformed);

        // --- Separador ---
        JSeparator sep1 = UIUtils.createSeparator();
        sep1.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        sep1.setAlignmentX(Component.LEFT_ALIGNMENT);

        // --- Sección Ventas ---
        JLabel lblSectionSales = UIUtils.createSectionLabel("Ventas:");
        lblSectionSales.setAlignmentX(Component.LEFT_ALIGNMENT);

        btnFindLastReport     = makeMenuButton("  Último reporte");
        btnNewPurchase        = makeMenuButtonPrimary("  Realizar compra");
        btnAllReportInventory = makeMenuButton("  Reporte inventario");
        btnFindLastReport.addActionListener(this::btnFindLastReportActionPerformed);
        btnNewPurchase.addActionListener(this::btnNewPurchaseActionPerformed);
        btnAllReportInventory.addActionListener(this::btnAllReportInventoryActionPerformed);

        panelLeft.add(lblSectionSearch);
        panelLeft.add(Box.createRigidArea(new Dimension(0, 10)));
        panelLeft.add(btnFindByPlate);
        panelLeft.add(Box.createRigidArea(new Dimension(0, 6)));
        panelLeft.add(btnFindByModel);
        panelLeft.add(Box.createRigidArea(new Dimension(0, 6)));
        panelLeft.add(btnFindByBrand);
        panelLeft.add(Box.createRigidArea(new Dimension(0, 18)));
        panelLeft.add(sep1);
        panelLeft.add(Box.createRigidArea(new Dimension(0, 18)));
        panelLeft.add(lblSectionSales);
        panelLeft.add(Box.createRigidArea(new Dimension(0, 10)));
        panelLeft.add(btnFindLastReport);
        panelLeft.add(Box.createRigidArea(new Dimension(0, 6)));
        panelLeft.add(btnNewPurchase);
        panelLeft.add(Box.createRigidArea(new Dimension(0, 6)));
        panelLeft.add(btnAllReportInventory);
        panelLeft.add(Box.createVerticalGlue());

        // ================================================================
        // PANEL DERECHO — tabla de vehículos
        // ================================================================
        JPanel panelRight = new JPanel(new BorderLayout());
        panelRight.setBackground(UIUtils.BG_WINDOW);
        panelRight.setBorder(new EmptyBorder(16, 16, 8, 16));

        JLabel lblTableTitle = UIUtils.createSectionLabel("Inventario de Vehículos");
        lblTableTitle.setBorder(new EmptyBorder(0, 0, 10, 0));

        // Modelo de tabla (no editable)
        String[] columns = {"Placa", "Marca", "Modelo", "Disponibles", "Precio"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override public boolean isCellEditable(int row, int col) { return false; }
        };
        vehicleTable = new JTable(tableModel);
        vehicleTable.setRowHeight(28);
        vehicleTable.setFont(UIUtils.FONT_LABEL);
        vehicleTable.setForeground(UIUtils.TEXT_PRIMARY);
        vehicleTable.setBackground(UIUtils.BG_CARD);
        vehicleTable.setSelectionBackground(new Color(219, 234, 254));
        vehicleTable.setSelectionForeground(UIUtils.TEXT_PRIMARY);
        vehicleTable.setGridColor(UIUtils.BORDER_DEFAULT);
        vehicleTable.setShowVerticalLines(false);
        vehicleTable.setFillsViewportHeight(true);
        vehicleTable.setIntercellSpacing(new Dimension(0, 1));

        // Encabezado de tabla
        JTableHeader header = vehicleTable.getTableHeader();
        header.setFont(UIUtils.FONT_SECTION);
        header.setBackground(UIUtils.PRIMARY_DARK);
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(0, 34));
        header.setBorder(new EmptyBorder(0, 0, 0, 0));
        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setHorizontalAlignment(SwingConstants.LEFT);

        // Centrar columna Disponibles
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        vehicleTable.getColumnModel().getColumn(3).setCellRenderer(centerRenderer);

        // Alineación derecha para Precio
        DefaultTableCellRenderer rightRenderer = new DefaultTableCellRenderer();
        rightRenderer.setHorizontalAlignment(SwingConstants.RIGHT);
        vehicleTable.getColumnModel().getColumn(4).setCellRenderer(rightRenderer);

        // Anchos de columna
        vehicleTable.getColumnModel().getColumn(0).setPreferredWidth(75);   // Placa
        vehicleTable.getColumnModel().getColumn(1).setPreferredWidth(90);   // Marca
        vehicleTable.getColumnModel().getColumn(2).setPreferredWidth(90);   // Modelo
        vehicleTable.getColumnModel().getColumn(3).setPreferredWidth(80);   // Disponibles
        vehicleTable.getColumnModel().getColumn(4).setPreferredWidth(110);  // Precio

        // Filas alternas
        vehicleTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object val, boolean sel, boolean foc, int row, int col) {
                super.getTableCellRendererComponent(t, val, sel, foc, row, col);
                setBorder(new EmptyBorder(0, 8, 0, 8));
                if (!sel) {
                    setBackground(row % 2 == 0 ? UIUtils.BG_CARD : new Color(248, 250, 252));
                }
                // Colorear Disponibles: rojo si 0, naranja si 1-2, verde si > 2
                if (col == 3 && !sel) {
                    int disp = (val instanceof Integer) ? (Integer) val : 0;
                    setForeground(disp == 0 ? UIUtils.DANGER : disp <= 2 ? new Color(234, 88, 12) : UIUtils.SUCCESS);
                    setHorizontalAlignment(SwingConstants.CENTER);
                } else if (col == 4) {
                    setHorizontalAlignment(SwingConstants.RIGHT);
                    setForeground(sel ? UIUtils.TEXT_PRIMARY : UIUtils.TEXT_PRIMARY);
                } else {
                    setHorizontalAlignment(SwingConstants.LEFT);
                    setForeground(sel ? UIUtils.TEXT_PRIMARY : UIUtils.TEXT_PRIMARY);
                }
                return this;
            }
        });

        JScrollPane scrollPane = new JScrollPane(vehicleTable);
        scrollPane.setBorder(new MatteBorder(1, 1, 1, 1, UIUtils.BORDER_DEFAULT));
        scrollPane.getViewport().setBackground(UIUtils.BG_CARD);

        panelRight.add(lblTableTitle, BorderLayout.NORTH);
        panelRight.add(scrollPane, BorderLayout.CENTER);

        // ================================================================
        // FOOTER — botón Salir
        // ================================================================
        JPanel panelFooter = new JPanel(new FlowLayout(FlowLayout.RIGHT, 16, 10));
        panelFooter.setBackground(UIUtils.BG_WINDOW);
        panelFooter.setBorder(new MatteBorder(1, 0, 0, 0, UIUtils.BORDER_DEFAULT));
        btnExit = UIUtils.createDangerButton("Salir");
        btnExit.addActionListener(this::btnExitActionPerformed);
        panelFooter.add(btnExit);

        add(panelHeader, BorderLayout.NORTH);
        add(panelLeft,   BorderLayout.WEST);
        add(panelRight,  BorderLayout.CENTER);
        add(panelFooter, BorderLayout.SOUTH);
    }

    // Botón de menú lateral — texto completo ancho
    private JButton makeMenuButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(UIUtils.FONT_LABEL);
        btn.setBackground(new Color(226, 232, 240));
        btn.setForeground(UIUtils.TEXT_PRIMARY);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(8, 10, 8, 10));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
        UIUtils.addHoverEffect(btn, new Color(226, 232, 240), new Color(203, 213, 225));
        return btn;
    }

    private JButton makeMenuButtonPrimary(String text) {
        JButton btn = new JButton(text);
        btn.setFont(UIUtils.FONT_BUTTON);
        btn.setBackground(UIUtils.ACCENT);
        btn.setForeground(Color.WHITE);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(8, 10, 8, 10));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
        UIUtils.addHoverEffect(btn, UIUtils.ACCENT, UIUtils.ACCENT_HOVER);
        return btn;
    }

    // ================================================================
    // MANEJADORES DE EVENTOS
    // ================================================================

    private void btnFindByPlateActionPerformed(java.awt.event.ActionEvent evt) {
        String plate = JOptionPane.showInputDialog(this, "Ingrese la placa del vehículo:");
        if (plate != null && !plate.trim().isEmpty()) {
            Vehicle found = vehicle.findByPlate(plate.trim().toUpperCase());
            if (found != null) {
                showVehicleDialog(found, "Resultado — Búsqueda por Placa");
            } else {
                JOptionPane.showMessageDialog(this, "No se encontró ningún vehículo con la placa \"" + plate.toUpperCase() + "\".",
                    "Sin resultados", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    private void btnFindByModelActionPerformed(java.awt.event.ActionEvent evt) {
        String model = JOptionPane.showInputDialog(this, "Ingrese el modelo del vehículo:");
        if (model != null && !model.trim().isEmpty()) {
            Vehicle found = vehicle.findByModel(model.trim());
            if (found != null) {
                showVehicleDialog(found, "Resultado — Búsqueda por Modelo");
            } else {
                JOptionPane.showMessageDialog(this, "No se encontró ningún vehículo con el modelo \"" + model + "\".",
                    "Sin resultados", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    private void btnFindByBrandActionPerformed(java.awt.event.ActionEvent evt) {
        String brand = JOptionPane.showInputDialog(this, "Ingrese la marca del vehículo:");
        if (brand != null && !brand.trim().isEmpty()) {
            Vehicle found = vehicle.findByBrand(brand.trim());
            if (found != null) {
                showVehicleDialog(found, "Resultado — Búsqueda por Marca");
            } else {
                JOptionPane.showMessageDialog(this, "No se encontró ningún vehículo con la marca \"" + brand + "\".",
                    "Sin resultados", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    /** Muestra los detalles de un vehículo en un diálogo formateado */
    private void showVehicleDialog(Vehicle v, String title) {
        String estado = v.getAvailability() == 0 ? "Agotado"
                      : v.getAvailability() <= 2  ? "Disponibilidad baja"
                      : "Disponible";
        JOptionPane.showMessageDialog(this,
            "Placa:          " + v.getPlate() + "\n"
            + "Marca:          " + v.getBrand() + "\n"
            + "Modelo:         " + v.getModel() + "\n"
            + "Disponibles:    " + v.getAvailability() + " unidades\n"
            + "Precio:         " + String.format("$%,.0f", v.getPrice()) + "\n"
            + "Estado:         " + estado,
            title, JOptionPane.INFORMATION_MESSAGE);
    }

    private void btnFindLastReportActionPerformed(java.awt.event.ActionEvent evt) {
        Vehicle last = vehicle.getLastVehicle();
        if (last != null) {
            showVehicleDialog(last, "Último vehículo registrado");
        }
    }

    private void btnNewPurchaseActionPerformed(java.awt.event.ActionEvent evt) {
        RegisterPurchaseForm registerPurchaseForm = new RegisterPurchaseForm(
            customer, loggedCustomer, vehicle, purchase, payments);
        registerPurchaseForm.setVisible(true);
        this.dispose();
    }

    private void btnAllReportInventoryActionPerformed(java.awt.event.ActionEvent evt) {
        List<Vehicle> list = vehicle.getVehicleList();

        // --- Calcular estadísticas ---
        int totalUnidades = list.stream().mapToInt(Vehicle::getAvailability).sum();
        double valorTotal = list.stream().mapToDouble(v -> v.getPrice() * v.getAvailability()).sum();
        long agotados     = list.stream().filter(v -> v.getAvailability() == 0).count();
        long disponibles  = list.size() - agotados;
        double precioMin  = list.stream().mapToDouble(Vehicle::getPrice).min().orElse(0);
        double precioMax  = list.stream().mapToDouble(Vehicle::getPrice).max().orElse(0);
        double precioProm = list.stream().mapToDouble(Vehicle::getPrice).average().orElse(0);

        // --- Tabla del reporte ---
        String[] cols = {"#", "Placa", "Marca", "Modelo", "Disponibles", "Precio", "Estado"};
        DefaultTableModel reportModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        for (Vehicle v : list) {
            String estado = v.getAvailability() == 0 ? "Agotado"
                          : v.getAvailability() <= 2  ? "Stock bajo"
                          : "Disponible";
            reportModel.addRow(new Object[]{
                v.getId(),
                v.getPlate(),
                v.getBrand(),
                v.getModel(),
                v.getAvailability(),
                String.format("$%,.0f", v.getPrice()),
                estado
            });
        }

        JTable reportTable = new JTable(reportModel);
        reportTable.setRowHeight(26);
        reportTable.setFont(UIUtils.FONT_LABEL);
        reportTable.setForeground(UIUtils.TEXT_PRIMARY);
        reportTable.setGridColor(UIUtils.BORDER_DEFAULT);
        reportTable.setShowVerticalLines(false);
        reportTable.setFillsViewportHeight(true);

        JTableHeader rHeader = reportTable.getTableHeader();
        rHeader.setFont(UIUtils.FONT_SECTION);
        rHeader.setBackground(UIUtils.PRIMARY_DARK);
        rHeader.setForeground(Color.WHITE);
        rHeader.setPreferredSize(new Dimension(0, 30));

        // Renderer que colorea la columna Estado
        reportTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object val, boolean sel, boolean foc, int row, int col) {
                super.getTableCellRendererComponent(t, val, sel, foc, row, col);
                setBorder(new EmptyBorder(0, 8, 0, 8));
                if (!sel) {
                    setBackground(row % 2 == 0 ? UIUtils.BG_CARD : new Color(248, 250, 252));
                }
                if (col == 6 && !sel) {
                    String s = val != null ? val.toString() : "";
                    setForeground(s.equals("Agotado")    ? UIUtils.DANGER
                                : s.equals("Stock bajo") ? new Color(234, 88, 12)
                                : UIUtils.SUCCESS);
                } else {
                    setForeground(UIUtils.TEXT_PRIMARY);
                }
                setHorizontalAlignment(col == 0 || col == 4 ? SwingConstants.CENTER
                                      : col == 5            ? SwingConstants.RIGHT
                                      : SwingConstants.LEFT);
                return this;
            }
        });

        // Anchos de columna
        int[] widths = {30, 70, 80, 80, 80, 105, 90};
        for (int i = 0; i < widths.length; i++) {
            reportTable.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
        }

        JScrollPane tableScroll = new JScrollPane(reportTable);
        tableScroll.setPreferredSize(new Dimension(570, 240));
        tableScroll.setBorder(new MatteBorder(1, 1, 1, 1, UIUtils.BORDER_DEFAULT));

        // --- Panel de estadísticas ---
        JPanel panelStats = new JPanel(new GridLayout(2, 4, 12, 6));
        panelStats.setBackground(new Color(241, 245, 249));
        panelStats.setBorder(new EmptyBorder(10, 12, 10, 12));

        panelStats.add(statCard("Total modelos",    String.valueOf(list.size())));
        panelStats.add(statCard("Unidades totales", String.valueOf(totalUnidades)));
        panelStats.add(statCard("Disponibles",      String.valueOf(disponibles)));
        panelStats.add(statCard("Agotados",         String.valueOf(agotados)));
        panelStats.add(statCard("Precio mínimo",    String.format("$%,.0f", precioMin)));
        panelStats.add(statCard("Precio máximo",    String.format("$%,.0f", precioMax)));
        panelStats.add(statCard("Precio promedio",  String.format("$%,.0f", precioProm)));
        panelStats.add(statCard("Valor inventario", String.format("$%,.0f", valorTotal)));

        // --- Ensamble del diálogo ---
        JPanel dialogPanel = new JPanel(new BorderLayout(0, 10));
        dialogPanel.setBackground(UIUtils.BG_WINDOW);

        JLabel lblReportTitle = UIUtils.createSectionLabel("Reporte de Inventario");
        lblReportTitle.setBorder(new EmptyBorder(0, 0, 6, 0));

        dialogPanel.add(lblReportTitle, BorderLayout.NORTH);
        dialogPanel.add(tableScroll,    BorderLayout.CENTER);
        dialogPanel.add(panelStats,     BorderLayout.SOUTH);

        JOptionPane.showMessageDialog(this, dialogPanel, "Reporte de Inventario", JOptionPane.PLAIN_MESSAGE);
    }

    /** Crea una mini-tarjeta de estadística (label + valor) */
    private JPanel statCard(String label, String value) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(UIUtils.BG_CARD);
        card.setBorder(new EmptyBorder(6, 10, 6, 10));

        JLabel lblVal = new JLabel(value);
        lblVal.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblVal.setForeground(UIUtils.ACCENT);
        lblVal.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblLbl = new JLabel(label);
        lblLbl.setFont(UIUtils.FONT_SMALL);
        lblLbl.setForeground(UIUtils.TEXT_SECONDARY);
        lblLbl.setAlignmentX(Component.LEFT_ALIGNMENT);

        card.add(lblVal);
        card.add(lblLbl);
        return card;
    }

    private void btnExitActionPerformed(java.awt.event.ActionEvent evt) {
        int option = JOptionPane.showConfirmDialog(this,
            "¿Está seguro que desea salir?",
            "Confirmar salida",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);
        if (option == JOptionPane.YES_OPTION) {
            this.dispose();
        }
    }

    // ================================================================
    // Clase auxiliar interna para combinar dos Border sin dependencias extra
    // ================================================================
    private static class CompoundBorderHelper extends javax.swing.border.AbstractBorder {
        private final javax.swing.border.Border outer;
        private final javax.swing.border.Border inner;

        CompoundBorderHelper(javax.swing.border.Border outer, javax.swing.border.Border inner) {
            this.outer = outer;
            this.inner = inner;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int w, int h) {
            outer.paintBorder(c, g, x, y, w, h);
            Insets oi = outer.getBorderInsets(c);
            inner.paintBorder(c, g, x + oi.left, y + oi.top,
                w - oi.left - oi.right, h - oi.top - oi.bottom);
        }

        @Override
        public Insets getBorderInsets(Component c) {
            Insets oi = outer.getBorderInsets(c);
            Insets ii = inner.getBorderInsets(c);
            return new Insets(oi.top + ii.top, oi.left + ii.left,
                oi.bottom + ii.bottom, oi.right + ii.right);
        }
    }
}

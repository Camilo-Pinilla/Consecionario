package com.pinilla35.concesionario.views;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class UIUtils {

    // --- Paleta de colores ---
    public static final Color BG_WINDOW      = new Color(248, 250, 252);
    public static final Color BG_CARD        = new Color(255, 255, 255);
    public static final Color PRIMARY_DARK   = new Color(30, 41, 59);
    public static final Color PRIMARY_LIGHT  = new Color(100, 116, 139);
    public static final Color ACCENT         = new Color(59, 130, 246);
    public static final Color ACCENT_HOVER   = new Color(37, 99, 235);
    public static final Color DANGER         = new Color(239, 68, 68);
    public static final Color DANGER_HOVER   = new Color(220, 38, 38);
    public static final Color SUCCESS        = new Color(22, 163, 74);
    public static final Color TEXT_PRIMARY   = new Color(15, 23, 42);
    public static final Color TEXT_SECONDARY = new Color(100, 116, 139);
    public static final Color BORDER_DEFAULT = new Color(203, 213, 225);
    public static final Color BORDER_ERROR   = new Color(239, 68, 68);
    public static final Color BORDER_FOCUS   = new Color(59, 130, 246);

    // --- Fuentes ---
    public static final Font FONT_TITLE   = new Font("Segoe UI", Font.BOLD, 20);
    public static final Font FONT_SECTION = new Font("Segoe UI", Font.BOLD, 13);
    public static final Font FONT_LABEL   = new Font("Segoe UI", Font.PLAIN, 12);
    public static final Font FONT_INPUT   = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FONT_BUTTON  = new Font("Segoe UI", Font.BOLD, 12);
    public static final Font FONT_SMALL   = new Font("Segoe UI", Font.PLAIN, 11);
    public static final Font FONT_MONO    = new Font("Consolas", Font.PLAIN, 12);

    private UIUtils() {}

    // --- DocumentFilter solo números ---
    public static DocumentFilter numbersOnlyFilter() {
        return new DocumentFilter() {
            @Override
            public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr) throws BadLocationException {
                if (string != null && string.matches("[0-9]+")) {
                    super.insertString(fb, offset, string, attr);
                }
            }
            @Override
            public void replace(FilterBypass fb, int offset, int length, String string, AttributeSet attr) throws BadLocationException {
                if (string != null && string.matches("[0-9]*")) {
                    super.replace(fb, offset, length, string, attr);
                }
            }
        };
    }

    // --- Campos de texto ---
    public static JTextField createStyledTextField(String tooltip) {
        JTextField field = new JTextField();
        field.setFont(FONT_INPUT);
        field.setForeground(TEXT_PRIMARY);
        field.setToolTipText(tooltip);
        field.setBorder(new CompoundBorder(
            new LineBorder(BORDER_DEFAULT, 1, true),
            new EmptyBorder(6, 10, 6, 10)
        ));
        field.setBackground(BG_CARD);
        return field;
    }

    public static JPasswordField createStyledPasswordField(String tooltip) {
        JPasswordField field = new JPasswordField();
        field.setFont(FONT_INPUT);
        field.setForeground(TEXT_PRIMARY);
        field.setToolTipText(tooltip);
        field.setBorder(new CompoundBorder(
            new LineBorder(BORDER_DEFAULT, 1, true),
            new EmptyBorder(6, 10, 6, 10)
        ));
        field.setBackground(BG_CARD);
        return field;
    }

    // --- Labels ---
    public static JLabel createFieldLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(FONT_LABEL);
        lbl.setForeground(TEXT_SECONDARY);
        return lbl;
    }

    public static JLabel createTitleLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(FONT_TITLE);
        lbl.setForeground(TEXT_PRIMARY);
        return lbl;
    }

    public static JLabel createSectionLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(FONT_SECTION);
        lbl.setForeground(PRIMARY_DARK);
        return lbl;
    }

    public static JLabel createInlineErrorLabel() {
        JLabel lbl = new JLabel(" ");
        lbl.setFont(FONT_SMALL);
        lbl.setForeground(DANGER);
        lbl.setVisible(false);
        return lbl;
    }

    // --- Botones ---
    public static JButton createPrimaryButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(FONT_BUTTON);
        btn.setBackground(ACCENT);
        btn.setForeground(Color.WHITE);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(8, 18, 8, 18));
        addHoverEffect(btn, ACCENT, ACCENT_HOVER);
        return btn;
    }

    public static JButton createDangerButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(FONT_BUTTON);
        btn.setBackground(DANGER);
        btn.setForeground(Color.WHITE);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(8, 18, 8, 18));
        addHoverEffect(btn, DANGER, DANGER_HOVER);
        return btn;
    }

    public static JButton createSecondaryButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(FONT_BUTTON);
        btn.setBackground(new Color(71, 85, 105));
        btn.setForeground(Color.WHITE);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(8, 18, 8, 18));
        addHoverEffect(btn, new Color(71, 85, 105), new Color(51, 65, 85));
        return btn;
    }

    // --- Combo ---
    public static JComboBox<String> createStyledComboBox(String[] items) {
        JComboBox<String> combo = new JComboBox<>(items);
        combo.setFont(FONT_INPUT);
        combo.setBackground(BG_CARD);
        combo.setForeground(TEXT_PRIMARY);
        return combo;
    }

    // --- Separador ---
    public static JSeparator createSeparator() {
        JSeparator sep = new JSeparator();
        sep.setForeground(BORDER_DEFAULT);
        return sep;
    }

    // --- Hover en botones ---
    public static void addHoverEffect(JButton btn, Color normal, Color hover) {
        btn.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { btn.setBackground(hover); }
            @Override public void mouseExited(MouseEvent e)  { btn.setBackground(normal); }
        });
    }

    // --- Borde de foco ---
    public static FocusListener createFocusBorderListener(JComponent field) {
        return new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                field.setBorder(new CompoundBorder(
                    new LineBorder(BORDER_FOCUS, 2, true),
                    new EmptyBorder(5, 9, 5, 9)
                ));
            }
            @Override
            public void focusLost(FocusEvent e) {
                field.setBorder(new CompoundBorder(
                    new LineBorder(BORDER_DEFAULT, 1, true),
                    new EmptyBorder(6, 10, 6, 10)
                ));
            }
        };
    }

    // --- Marcar / limpiar error en campo ---
    public static void markFieldError(JComponent field, JLabel errorLabel, String message) {
        field.setBorder(new CompoundBorder(
            new LineBorder(BORDER_ERROR, 2, true),
            new EmptyBorder(5, 9, 5, 9)
        ));
        if (errorLabel != null) {
            errorLabel.setText(message);
            errorLabel.setVisible(true);
        }
    }

    public static void clearFieldError(JComponent field, JLabel errorLabel) {
        field.setBorder(new CompoundBorder(
            new LineBorder(BORDER_DEFAULT, 1, true),
            new EmptyBorder(6, 10, 6, 10)
        ));
        if (errorLabel != null) {
            errorLabel.setText(" ");
            errorLabel.setVisible(false);
        }
    }

    // --- Configurar ventana ---
    public static void configureWindow(JFrame frame, String title, int width, int height) {
        frame.setTitle(title);
        frame.setSize(width, height);
        frame.setMinimumSize(new Dimension(width, height));
        frame.getContentPane().setBackground(BG_WINDOW);
        frame.setLocationRelativeTo(null);
    }

    // --- Panel con padding ---
    public static JPanel createPaddedPanel(int top, int left, int bottom, int right) {
        JPanel panel = new JPanel();
        panel.setBackground(BG_WINDOW);
        panel.setBorder(new EmptyBorder(top, left, bottom, right));
        return panel;
    }
}

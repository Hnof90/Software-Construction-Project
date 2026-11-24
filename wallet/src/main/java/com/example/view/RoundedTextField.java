package com.example.view;

import javax.swing.JTextField;
import javax.swing.BorderFactory;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Color;

// This class creates a custom JTextField with rounded corners and a placeholder text.
public class RoundedTextField extends JTextField {
    private String placeholder = "Enter your Account ID ...";
    
    public RoundedTextField() {
    setOpaque(false);
    setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));

    addFocusListener(new java.awt.event.FocusAdapter() {
        @Override
        public void focusGained(java.awt.event.FocusEvent e) {
            repaint();
        }

        @Override
        public void focusLost(java.awt.event.FocusEvent e) {
            repaint();
        }
    });
}

    // Override the paintComponent method to customize the appearance of the text field
    @Override
    protected void paintComponent(Graphics g) {

    Graphics2D g2 = (Graphics2D) g.create();

    g2.setRenderingHint(
        RenderingHints.KEY_ANTIALIASING,
        RenderingHints.VALUE_ANTIALIAS_ON
    );

    // Draw background first
    g2.setColor(Color.WHITE);
    g2.fillRoundRect(
        0, 0, getWidth(), getHeight(), 18, 18
    );

    g2.dispose();

    // Let Swing draw the text and cursor
    super.paintComponent(g);

    // Draw placeholder only when empty and not focused
    if (getText().isEmpty()) { {

        Graphics2D g3 = (Graphics2D) g.create();

        g3.setColor(Color.GRAY);
        g3.setFont(getFont());

        g3.drawString(
            placeholder,
            getInsets().left,
            getHeight() / 2
                + getFontMetrics(getFont()).getAscent() / 2 - 2
        );

        g3.dispose();
        }
    }
}
    // Override the paintBorder method to customize the border of the text field
    @Override
    protected void paintBorder(Graphics g) {

    Graphics2D g2 = (Graphics2D) g.create();

    g2.setRenderingHint(
        RenderingHints.KEY_ANTIALIASING,
        RenderingHints.VALUE_ANTIALIAS_ON
    );

    g2.setColor(new Color(8, 127, 120));
    g2.setStroke(new java.awt.BasicStroke(1.5f));

    g2.drawRoundRect(
        0, 0,
        getWidth() - 1,
        getHeight() - 1,
        18, 18
    );

    g2.dispose();
}

    //Set the placeholder text for the RoundedTextField 
    public void setPlaceholder(String placeholder) {
    this.placeholder = placeholder;
    repaint();
    }
}
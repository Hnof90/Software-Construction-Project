package com.example.view;

import javax.swing.Icon;
import javax.swing.JButton;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

// A custom JButton class that creates a button with rounded corners
public class RoundedButton extends JButton {

    public RoundedButton(String text, Icon icon) {
    super(text, icon);

    setContentAreaFilled(true);
    setOpaque(true);
    setBorderPainted(false);
    setFocusPainted(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
    Graphics2D g2 = (Graphics2D) g.create();

    g2.setRenderingHint(
        RenderingHints.KEY_ANTIALIASING,
        RenderingHints.VALUE_ANTIALIAS_ON
    );

    g2.clip(new java.awt.geom.RoundRectangle2D.Float(
        0, 0, getWidth(), getHeight(), 25, 25
    ));

    super.paintComponent(g2);

    g2.dispose();
}
}
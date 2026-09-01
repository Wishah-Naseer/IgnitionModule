package com.example.ignition.client.components;

import javax.swing.JComponent;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Ellipse2D;

/**
 * A circular LED indicator component for Ignition Vision.
 *
 * Displays a glowing circle whose color switches between {@code onColor} and
 * {@code offColor} based on the {@code on} property. An optional text label is
 * drawn beneath the LED.
 *
 * Properties exposed to the Designer:
 *   on          – boolean – whether the LED is illuminated
 *   onColor     – Color   – color when on  (default: green)
 *   offColor    – Color   – color when off (default: dark grey)
 *   borderColor – Color   – ring around the LED circle
 *   ledLabel    – String  – text beneath the LED
 */
public class CustomLEDIndicator extends JComponent {

    public static final String COMPONENT_TYPE = "com.example.CustomLEDIndicator";

    private boolean on = false;
    private Color onColor = new Color(0, 200, 0);
    private Color offColor = new Color(80, 80, 80);
    private Color borderColor = Color.DARK_GRAY;
    private String ledLabel = "";

    public CustomLEDIndicator() {
        setOpaque(false);
        setPreferredSize(new Dimension(60, 60));
        setName("LED Indicator");
    }

    // -------------------------------------------------------------------------
    // Painting
    // -------------------------------------------------------------------------

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        try {
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();
            FontMetrics fm = g2.getFontMetrics();
            int labelH = (ledLabel != null && !ledLabel.isEmpty()) ? fm.getHeight() + 2 : 0;

            int available = h - labelH;
            int d = Math.max(4, Math.min(w, available) - 8);
            int x = (w - d) / 2;
            int y = (available - d) / 2;

            Color active = on ? onColor : offColor;

            // Outer glow when on
            if (on) {
                g2.setColor(new Color(active.getRed(), active.getGreen(), active.getBlue(), 55));
                g2.fill(new Ellipse2D.Double(x - 6, y - 6, d + 12, d + 12));
            }

            // LED body
            g2.setColor(active);
            g2.fill(new Ellipse2D.Double(x, y, d, d));

            // Specular highlight
            g2.setColor(new Color(255, 255, 255, 130));
            g2.fill(new Ellipse2D.Double(x + d * 0.18, y + d * 0.10, d * 0.40, d * 0.35));

            // Border ring
            g2.setColor(borderColor);
            g2.setStroke(new BasicStroke(1.5f));
            g2.draw(new Ellipse2D.Double(x, y, d, d));

            // Label
            if (labelH > 0) {
                g2.setColor(getForeground() != null ? getForeground() : Color.BLACK);
                int tx = (w - fm.stringWidth(ledLabel)) / 2;
                int ty = available + fm.getAscent();
                g2.drawString(ledLabel, tx, ty);
            }
        } finally {
            g2.dispose();
        }
    }

    // -------------------------------------------------------------------------
    // Properties (all fire PropertyChange so Ignition binding works)
    // -------------------------------------------------------------------------

    public boolean isOn() {
        return on;
    }

    public void setOn(boolean on) {
        boolean old = this.on;
        this.on = on;
        firePropertyChange("on", old, on);
        repaint();
    }

    public Color getOnColor() {
        return onColor;
    }

    public void setOnColor(Color onColor) {
        Color old = this.onColor;
        this.onColor = onColor != null ? onColor : new Color(0, 200, 0);
        firePropertyChange("onColor", old, this.onColor);
        repaint();
    }

    public Color getOffColor() {
        return offColor;
    }

    public void setOffColor(Color offColor) {
        Color old = this.offColor;
        this.offColor = offColor != null ? offColor : new Color(80, 80, 80);
        firePropertyChange("offColor", old, this.offColor);
        repaint();
    }

    public Color getBorderColor() {
        return borderColor;
    }

    public void setBorderColor(Color borderColor) {
        Color old = this.borderColor;
        this.borderColor = borderColor != null ? borderColor : Color.DARK_GRAY;
        firePropertyChange("borderColor", old, this.borderColor);
        repaint();
    }

    public String getLedLabel() {
        return ledLabel;
    }

    public void setLedLabel(String ledLabel) {
        String old = this.ledLabel;
        this.ledLabel = ledLabel != null ? ledLabel : "";
        firePropertyChange("ledLabel", old, this.ledLabel);
        repaint();
    }
}

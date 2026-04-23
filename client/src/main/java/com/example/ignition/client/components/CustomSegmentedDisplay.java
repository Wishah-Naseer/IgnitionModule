package com.example.ignition.client.components;

import javax.swing.JComponent;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

/**
 * A numeric display with a segmented-display aesthetic for Ignition Vision.
 *
 * Renders a dark bezel with a monospaced numeric value and an optional unit
 * string, mimicking industrial digital readout panels.
 *
 * Properties exposed to the Designer:
 *   value         – double – numeric value to display
 *   unit          – String – engineering unit suffix (e.g. "°C", "bar")
 *   decimalPlaces – int    – digits after the decimal point (0–6)
 *   displayColor  – Color  – text / digit color (default: bright green)
 *   bezelColor    – Color  – background bezel color (default: near-black)
 */
public class CustomSegmentedDisplay extends JComponent {

    public static final String COMPONENT_TYPE = "com.example.CustomSegmentedDisplay";

    private double value = 0.0;
    private String unit = "";
    private int decimalPlaces = 2;
    private Color displayColor = new Color(0, 210, 60);
    private Color bezelColor = new Color(18, 18, 18);

    private static final Font DISPLAY_FONT = new Font("Monospaced", Font.BOLD, 28);
    private static final Font UNIT_FONT = new Font("SansSerif", Font.PLAIN, 12);

    public CustomSegmentedDisplay() {
        setOpaque(true);
        setPreferredSize(new Dimension(160, 64));
        setName("Segmented Display");
    }

    // -------------------------------------------------------------------------
    // Painting
    // -------------------------------------------------------------------------

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        try {
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                    RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();

            // Bezel background
            g2.setColor(bezelColor);
            g2.fillRoundRect(0, 0, w, h, 8, 8);

            // Ghost / dim segment layer (optional subtle effect)
            g2.setColor(new Color(displayColor.getRed(), displayColor.getGreen(),
                    displayColor.getBlue(), 28));
            g2.setFont(DISPLAY_FONT);
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString("88.88", (w - fm.stringWidth("88.88")) / 2,
                    (h + fm.getAscent() - fm.getDescent()) / 2);

            // Format value
            String fmt = "%." + Math.max(0, Math.min(6, decimalPlaces)) + "f";
            String valueStr = String.format(fmt, value);

            // Value
            g2.setColor(displayColor);
            g2.setFont(DISPLAY_FONT);
            fm = g2.getFontMetrics();
            int valueWidth = fm.stringWidth(valueStr);

            boolean hasUnit = unit != null && !unit.isEmpty();
            FontMetrics ufm = null;
            int unitWidth = 0;
            if (hasUnit) {
                g2.setFont(UNIT_FONT);
                ufm = g2.getFontMetrics();
                unitWidth = ufm.stringWidth(unit) + 4;
            }

            int totalWidth = valueWidth + unitWidth;
            int startX = (w - totalWidth) / 2;
            int midY = (h + fm.getAscent() - fm.getDescent()) / 2;

            g2.setColor(displayColor);
            g2.setFont(DISPLAY_FONT);
            g2.drawString(valueStr, startX, midY);

            if (hasUnit) {
                g2.setFont(UNIT_FONT);
                g2.drawString(unit, startX + valueWidth + 4, midY);
            }
        } finally {
            g2.dispose();
        }
    }

    // -------------------------------------------------------------------------
    // Properties
    // -------------------------------------------------------------------------

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        double old = this.value;
        this.value = value;
        firePropertyChange("value", old, value);
        repaint();
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        String old = this.unit;
        this.unit = unit != null ? unit : "";
        firePropertyChange("unit", old, this.unit);
        repaint();
    }

    public int getDecimalPlaces() {
        return decimalPlaces;
    }

    public void setDecimalPlaces(int decimalPlaces) {
        int old = this.decimalPlaces;
        this.decimalPlaces = Math.max(0, Math.min(6, decimalPlaces));
        firePropertyChange("decimalPlaces", old, this.decimalPlaces);
        repaint();
    }

    public Color getDisplayColor() {
        return displayColor;
    }

    public void setDisplayColor(Color displayColor) {
        Color old = this.displayColor;
        this.displayColor = displayColor != null ? displayColor : new Color(0, 210, 60);
        firePropertyChange("displayColor", old, this.displayColor);
        repaint();
    }

    public Color getBezelColor() {
        return bezelColor;
    }

    public void setBezelColor(Color bezelColor) {
        Color old = this.bezelColor;
        this.bezelColor = bezelColor != null ? bezelColor : new Color(18, 18, 18);
        firePropertyChange("bezelColor", old, this.bezelColor);
        repaint();
    }
}

package com.example.ignition.client.components;

import java.beans.BeanDescriptor;
import java.beans.IntrospectionException;
import java.beans.PropertyDescriptor;
import java.beans.SimpleBeanInfo;

/**
 * BeanInfo for {@link CustomSegmentedDisplay}.
 */
public class CustomSegmentedDisplayBeanInfo extends SimpleBeanInfo {

    @Override
    public BeanDescriptor getBeanDescriptor() {
        BeanDescriptor bd = new BeanDescriptor(CustomSegmentedDisplay.class);
        bd.setDisplayName("Custom Segmented Display");
        bd.setShortDescription("An industrial-style numeric readout with configurable colors and unit suffix.");
        return bd;
    }

    @Override
    public PropertyDescriptor[] getPropertyDescriptors() {
        try {
            Class<CustomSegmentedDisplay> c = CustomSegmentedDisplay.class;

            PropertyDescriptor value = new PropertyDescriptor("value", c);
            value.setDisplayName("Value");
            value.setShortDescription("Numeric value to display.");

            PropertyDescriptor unit = new PropertyDescriptor("unit", c);
            unit.setDisplayName("Unit");
            unit.setShortDescription("Engineering unit suffix shown after the number (e.g. °C, bar).");

            PropertyDescriptor decimalPlaces = new PropertyDescriptor("decimalPlaces", c);
            decimalPlaces.setDisplayName("Decimal Places");
            decimalPlaces.setShortDescription("Number of digits after the decimal point (0–6).");

            PropertyDescriptor displayColor = new PropertyDescriptor("displayColor", c);
            displayColor.setDisplayName("Display Color");
            displayColor.setShortDescription("Color of the digit characters.");

            PropertyDescriptor bezelColor = new PropertyDescriptor("bezelColor", c);
            bezelColor.setDisplayName("Bezel Color");
            bezelColor.setShortDescription("Background color of the display bezel.");

            return new PropertyDescriptor[]{value, unit, decimalPlaces, displayColor, bezelColor};
        } catch (IntrospectionException e) {
            throw new RuntimeException("Failed to build BeanInfo for CustomSegmentedDisplay", e);
        }
    }
}

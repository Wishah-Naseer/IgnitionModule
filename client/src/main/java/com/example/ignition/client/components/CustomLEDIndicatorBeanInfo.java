package com.example.ignition.client.components;

import java.beans.BeanDescriptor;
import java.beans.IntrospectionException;
import java.beans.PropertyDescriptor;
import java.beans.SimpleBeanInfo;

/**
 * BeanInfo for {@link CustomLEDIndicator}.
 *
 * Explicitly lists the component's custom properties so the Ignition Designer
 * shows them in the property table with correct display names and descriptions.
 * Inherited Swing properties (bounds, enabled, visible, etc.) are discovered
 * automatically via introspection.
 */
public class CustomLEDIndicatorBeanInfo extends SimpleBeanInfo {

    @Override
    public BeanDescriptor getBeanDescriptor() {
        BeanDescriptor bd = new BeanDescriptor(CustomLEDIndicator.class);
        bd.setDisplayName("Custom LED Indicator");
        bd.setShortDescription("A glowing LED indicator with configurable colors and a text label.");
        return bd;
    }

    @Override
    public PropertyDescriptor[] getPropertyDescriptors() {
        try {
            Class<CustomLEDIndicator> c = CustomLEDIndicator.class;

            PropertyDescriptor on = new PropertyDescriptor("on", c);
            on.setDisplayName("On");
            on.setShortDescription("Whether the LED is illuminated.");

            PropertyDescriptor onColor = new PropertyDescriptor("onColor", c);
            onColor.setDisplayName("On Color");
            onColor.setShortDescription("Fill color when the LED is on.");

            PropertyDescriptor offColor = new PropertyDescriptor("offColor", c);
            offColor.setDisplayName("Off Color");
            offColor.setShortDescription("Fill color when the LED is off.");

            PropertyDescriptor borderColor = new PropertyDescriptor("borderColor", c);
            borderColor.setDisplayName("Border Color");
            borderColor.setShortDescription("Color of the ring drawn around the LED.");

            PropertyDescriptor ledLabel = new PropertyDescriptor("ledLabel", c);
            ledLabel.setDisplayName("Label");
            ledLabel.setShortDescription("Text displayed beneath the LED circle.");

            return new PropertyDescriptor[]{on, onColor, offColor, borderColor, ledLabel};
        } catch (IntrospectionException e) {
            throw new RuntimeException("Failed to build BeanInfo for CustomLEDIndicator", e);
        }
    }
}

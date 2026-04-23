package com.example.ignition.designer.components;

import com.example.ignition.client.components.CustomLEDIndicator;
import com.example.ignition.client.components.CustomLEDIndicatorBeanInfo;
import com.example.ignition.common.ModuleConstants;
import com.inductiveautomation.vision.api.client.components.model.AbstractComponentDescriptor;

import javax.swing.ImageIcon;
import java.awt.Dimension;
import java.beans.BeanInfo;

/**
 * Registers the {@link CustomLEDIndicator} in the Ignition Designer palette.
 *
 * {@link AbstractComponentDescriptor} is part of the Vision client API and
 * provides sensible defaults; override only what you need to customise.
 */
public class CustomLEDIndicatorDescriptor extends AbstractComponentDescriptor {

    /** Unique dot-separated type string — must never change after first deployment. */
    public static final String COMPONENT_TYPE = CustomLEDIndicator.COMPONENT_TYPE;

    public CustomLEDIndicatorDescriptor() {
        super(COMPONENT_TYPE);
    }

    @Override
    public String getModuleId() {
        return ModuleConstants.MODULE_ID;
    }

    @Override
    public String getName() {
        return "Custom LED Indicator";
    }

    @Override
    public String getPaletteCategory() {
        return ModuleConstants.COMPONENT_CATEGORY;
    }

    @Override
    public String getPaletteDescription() {
        return "A glowing LED indicator whose on/off state and color can be bound to tags.";
    }

    @Override
    public Class<?> getComponentClass() {
        return CustomLEDIndicator.class;
    }

    @Override
    public BeanInfo getBeanInfo() {
        return new CustomLEDIndicatorBeanInfo();
    }

    /** Icon shown in the Designer palette (16×16 or 32×32). Return null to use the default. */
    @Override
    public ImageIcon getPaletteIcon() {
        return null;
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(60, 60);
    }
}

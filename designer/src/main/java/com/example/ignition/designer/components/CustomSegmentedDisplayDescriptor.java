package com.example.ignition.designer.components;

import com.example.ignition.client.components.CustomSegmentedDisplay;
import com.example.ignition.client.components.CustomSegmentedDisplayBeanInfo;
import com.example.ignition.common.ModuleConstants;
import com.inductiveautomation.vision.api.client.components.model.AbstractComponentDescriptor;

import javax.swing.ImageIcon;
import java.awt.Dimension;
import java.beans.BeanInfo;

/**
 * Registers the {@link CustomSegmentedDisplay} in the Ignition Designer palette.
 */
public class CustomSegmentedDisplayDescriptor extends AbstractComponentDescriptor {

    public static final String COMPONENT_TYPE = CustomSegmentedDisplay.COMPONENT_TYPE;

    public CustomSegmentedDisplayDescriptor() {
        super(COMPONENT_TYPE);
    }

    @Override
    public String getModuleId() {
        return ModuleConstants.MODULE_ID;
    }

    @Override
    public String getName() {
        return "Custom Segmented Display";
    }

    @Override
    public String getPaletteCategory() {
        return ModuleConstants.COMPONENT_CATEGORY;
    }

    @Override
    public String getPaletteDescription() {
        return "An industrial-style numeric readout. Bind the 'value' property to a numeric tag.";
    }

    @Override
    public Class<?> getComponentClass() {
        return CustomSegmentedDisplay.class;
    }

    @Override
    public BeanInfo getBeanInfo() {
        return new CustomSegmentedDisplayBeanInfo();
    }

    @Override
    public ImageIcon getPaletteIcon() {
        return null;
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(160, 64);
    }
}

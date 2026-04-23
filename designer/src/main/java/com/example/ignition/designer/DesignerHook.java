package com.example.ignition.designer;

import com.example.ignition.designer.components.CustomLEDIndicatorDescriptor;
import com.example.ignition.designer.components.CustomSegmentedDisplayDescriptor;
import com.inductiveautomation.ignition.common.licensing.LicenseState;
import com.inductiveautomation.ignition.designer.model.AbstractDesignerModuleHook;
import com.inductiveautomation.ignition.designer.model.DesignerContext;
import com.inductiveautomation.vision.api.designer.VisionDesignerInterface;
import com.inductiveautomation.vision.api.client.components.model.ComponentDescriptor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Arrays;
import java.util.List;

/**
 * Designer-scope entry point for the Custom Components module.
 *
 * Registers custom Vision components into the Designer palette so they appear
 * under the "Custom Components" category and can be dragged onto windows.
 *
 * To add more components:
 *  1. Create the Swing class in the {@code client} subproject.
 *  2. Create a BeanInfo class alongside it.
 *  3. Create a descriptor class in this subproject's {@code components} package.
 *  4. Add the descriptor to {@link #buildDescriptors()}.
 */
public class DesignerHook extends AbstractDesignerModuleHook {

    private static final Logger log = LoggerFactory.getLogger(DesignerHook.class);

    private DesignerContext context;

    @Override
    public void startup(DesignerContext context, LicenseState activationState) throws Exception {
        this.context = context;
        log.info("Custom Components module starting in Designer.");

        VisionDesignerInterface vdi = context.getModule(VisionDesignerInterface.class);
        if (vdi == null) {
            log.warn("VisionDesignerInterface is not available — is the Vision module installed?");
            return;
        }

        registerComponents(vdi);
    }

    @Override
    public void shutdown() {
        log.info("Custom Components module stopped in Designer.");
    }

    // -------------------------------------------------------------------------
    // Component registration
    // -------------------------------------------------------------------------

    /**
     * Returns all component descriptors this module contributes.
     * Adding a new component means adding its descriptor to this list.
     */
    private List<ComponentDescriptor> buildDescriptors() {
        return Arrays.asList(
                new CustomLEDIndicatorDescriptor(),
                new CustomSegmentedDisplayDescriptor()
        );
    }

    private void registerComponents(VisionDesignerInterface vdi) {
        for (ComponentDescriptor descriptor : buildDescriptors()) {
            try {
                vdi.getComponentRegistry().registerComponent(descriptor);
                log.info("Registered component: {}", descriptor.getName());
            } catch (Exception e) {
                log.error("Failed to register component '{}': {}",
                        descriptor.getName(), e.getMessage(), e);
            }
        }
    }
}

package com.example.ignition.gateway;

import com.inductiveautomation.ignition.common.licensing.LicenseState;
import com.inductiveautomation.ignition.gateway.model.AbstractGatewayModuleHook;
import com.inductiveautomation.ignition.gateway.model.GatewayContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Gateway-scope entry point for the Custom Components module.
 *
 * Vision components are client/designer-side only, so the gateway hook is
 * intentionally minimal. Extend this class if you need gateway services
 * (e.g. tag providers, RPC handlers, web endpoints).
 */
public class GatewayHook extends AbstractGatewayModuleHook {

    private static final Logger log = LoggerFactory.getLogger(GatewayHook.class);

    private GatewayContext context;

    @Override
    public void setup(GatewayContext context) {
        this.context = context;
        log.debug("Custom Components gateway setup complete.");
    }

    @Override
    public void startup(LicenseState licenseState) {
        log.info("Custom Components module started on gateway (version {}).",
                getClass().getPackage().getImplementationVersion());
    }

    @Override
    public void shutdown() {
        log.info("Custom Components module stopped on gateway.");
    }

    /** Allow the module to run without a paid license during development. */
    @Override
    public boolean isFreeModule() {
        return true;
    }
}

package com.example.ignition.client;

import com.inductiveautomation.ignition.client.model.AbstractClientModuleHook;
import com.inductiveautomation.ignition.client.model.ClientContext;
import com.inductiveautomation.ignition.common.licensing.LicenseState;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Client-scope entry point for the Custom Components module.
 *
 * Component classes ({@code CustomLEDIndicator}, {@code CustomSegmentedDisplay}) are
 * loaded automatically by Vision because they live on the client classpath and are
 * declared via their {@code ComponentDescriptor}s in the Designer hook.
 *
 * Add runtime client services here as the module grows (e.g. client RPC, tag
 * subscriptions, etc.).
 */
public class ClientHook extends AbstractClientModuleHook {

    private static final Logger log = LoggerFactory.getLogger(ClientHook.class);

    @Override
    public void startup(ClientContext context, LicenseState licenseState) throws Exception {
        log.info("Custom Components module started on client.");
    }

    @Override
    public void shutdown() {
        log.info("Custom Components module stopped on client.");
    }
}

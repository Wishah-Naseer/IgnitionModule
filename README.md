# Custom Components — Ignition Module

An [Inductive Automation Ignition](https://inductiveautomation.com/) module that adds custom Vision components to the Designer palette.

## Components included

| Component | Type string | Description |
|-----------|-------------|-------------|
| **Custom LED Indicator** | `com.example.CustomLEDIndicator` | Circular LED that switches between configurable on/off colours. Bind the `on` property to any boolean tag. |
| **Custom Segmented Display** | `com.example.CustomSegmentedDisplay` | Dark-bezel numeric readout. Bind the `value` property to any numeric tag; set `unit` for an engineering-unit suffix. |

Both components appear under the **Custom Components** palette category in the Designer.

## Project layout

```
custom-components-module/
├── common/      # Shared constants (GCD scope)
├── gateway/     # Gateway hook — extend for RPC / tag providers (G scope)
├── client/      # Swing component classes + BeanInfo (CD scope)
└── designer/    # ComponentDescriptors + DesignerHook (D scope)
```

## Requirements

| Dependency | Version |
|------------|---------|
| Ignition   | >= 8.1.0 |
| Java       | 11      |
| Gradle     | 7.6.1 (via wrapper) |

## Building

```bash
./gradlew build            # compile + run checks
./gradlew buildModl        # produce the .modl file in build/
```

The signed `.modl` file will be in `build/`. Install it through the Ignition Gateway's **Modules** page.

## Adding a new component

1. Create the Swing class in `client/src/main/java/.../client/components/`.
2. Create a matching `*BeanInfo` class in the same package.
3. Create a `*Descriptor` class in `designer/src/main/java/.../designer/components/`.
4. Add the descriptor to `DesignerHook.buildDescriptors()`.

That's it — no XML configuration is required.

## Module signing

Ignition 8.x requires modules to be signed before installation on production gateways.
See the Inductive Automation module signing guide for details. For development, enable
*developer mode* on the gateway to skip signature verification.

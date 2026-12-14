# Using EclipseUI 1.20.1 Fabric

EclipseUI is a client-side configuration UI library for Fabric on Minecraft 1.20.1. The examples use Mojang mappings, matching the provided build.

## Add the library

Download the 1.20.1 Fabric JAR from the EclipseUI (UNOFFICIAL) project and place it in your development project's libs directory. Add the local JAR as a mod dependency:

    dependencies {
        modImplementation files("libs/EclipseUI-fabric-1.0.5.1-fabric-1.20.1.jar")
    }

ModMenu is optional. This library does not require Fabric API.

## Open a configuration screen

Create a Screen from your config entry point and return to its parent after saving or closing:

    import dev.eclipseui.EclipseUI;
    import dev.eclipseui.api.Theme;
    import net.minecraft.client.gui.screens.Screen;
    import net.minecraft.network.chat.Component;

    public static Screen createConfigScreen(Screen parent) {
        return EclipseUI.configScreen()
            .title(Component.literal("My Mod Configuration"))
            .parent(parent)
            .theme(Theme.MODERN)
            .category(category -> category
                .name(Component.literal("General"))
                .toggle(toggle -> toggle
                    .name(Component.literal("Enable Feature"))
                    .binding(() -> config.enabled, value -> config.enabled = value)
                    .defaultValue(true)
                )
                .slider(slider -> slider
                    .name(Component.literal("Range"))
                    .range(0, 100, 1)
                    .bindingInt(() -> config.range, value -> config.range = value)
                    .defaultValue(50)
                )
            )
            .build();
    }

Choose Theme.FAITHFUL for the vanilla-style theme. The library also provides dropdown, color picker, and text input widgets.

## ModMenu integration

Implement ModMenuApi and return the screen factory:

    public final class MyModMenuIntegration implements ModMenuApi {
        @Override
        public ConfigScreenFactory<?> getModConfigScreenFactory() {
            return MyMod::createConfigScreen;
        }
    }

Register that class in fabric.mod.json under the modmenu entrypoint. The testmod/ directory contains a working example.

## Build compatibility

The library JAR targets Java 17 and Minecraft 1.20.1. The Gradle plugins used to build it require JDK 25.

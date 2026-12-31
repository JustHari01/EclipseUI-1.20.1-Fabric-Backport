# EclipseUI (UNOFFICIAL) 1.20.1 Fabric Backport

An unofficial Fabric 1.20.1 backport of EclipseUI, the lightweight themeable configuration-screen library by Coredex.

This client-side library provides Faithful and Modern themes, configuration widgets, and ModMenu integration. It keeps the upstream mod ID, so use one EclipseUI version at a time.

## Install

Use Minecraft 1.20.1 with Fabric Loader 0.16.14 or newer and Java 17 or newer. ModMenu 7.2.2 or newer is optional and enables the configuration entry in ModMenu.

This is a library mod. Install it when another mod requires EclipseUI, or to try the included demonstration project. It runs on the client.

## Features

- Faithful and Modern UI themes
- Toggle, slider, dropdown, color picker, and text input widgets
- ModMenu config screen integration
- 1.20.1-compatible vanilla widget rendering and input handling

## Source and license

This backport is based on Coredex's EclipseUI legacy-1.21.1 source branch at commit f3fe14571a5da0336e1ab7ffff75ced8fbfc5f04:

https://github.com/coredex-source/EclipseUI/tree/legacy-1.21.1

The original source and this backport are distributed under the MIT License. The upstream copyright notice is preserved in LICENSE. The changes adapt the Fabric build and Minecraft client APIs for 1.20.1.

This backport uses a separate 512x512 project icon. See [PORTING.md](PORTING.md) for the compatibility changes and verification status.

Backport source, build instructions, and issue tracking:

https://github.com/JustHari01/EclipseUI-1.20.1-Fabric-Backport

## Build

Use JDK 25 to run the Gradle plugins. The released mod targets Java 17.

From the repository root, run:

    .\gradlew.bat :1.20.1-fabric:buildAll

The remapped JAR and sources JAR are copied to bin/. The testmod/ project demonstrates integration; compile it with:

    cd testmod
    .\gradlew.bat :fabric:build


This unofficial backport was prepared with assistance from AI.

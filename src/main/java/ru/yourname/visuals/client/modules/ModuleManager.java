package ru.yourname.visuals.client.modules;

import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
    public static final List<Module> modules = new ArrayList<>();

    public static void init() {
        modules.add(new FullbrightModule());
        modules.add(new NoHurtCamModule());
        modules.add(new CrosshairModule());
        modules.add(new ParticlesModule());
    }

    public static void onTick() {
        for (Module m : modules) {
            if (m.isEnabled()) {
                m.onTick();
            }
        }
    }
}

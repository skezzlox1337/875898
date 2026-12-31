package ru.yourname.visuals.client.modules;

public abstract class Module {
    private final String name;
    private final String category;
    private boolean enabled;

    public Module(String name, String category) {
        this.name = name;
        this.category = category;
    }

    public void toggle() {
        enabled = !enabled;
        if (enabled) onEnable();
        else onDisable();
        ru.yourname.visuals.client.ConfigManager.save();
    }

    public boolean isEnabled() {
        return enabled;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public void onEnable() {}
    public void onDisable() {}
    public void onTick() {}
}

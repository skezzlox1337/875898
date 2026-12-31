package ru.yourname.visuals.client.gui;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import ru.yourname.visuals.client.modules.Module;
import ru.yourname.visuals.client.modules.ModuleManager;

import java.util.ArrayList;
import java.util.List;

public class VisualsScreen extends Screen {
    private final List<ButtonWidget> moduleButtons = new ArrayList<>();

    public VisualsScreen() {
        super(Text.literal("Visuals"));
    }

    @Override
    protected void init() {
        moduleButtons.clear();
        int startY = 70;
        int x = this.width / 2 - 100;

        for (Module module : ModuleManager.modules) {
            final Module mod = module;
            ButtonWidget button = ButtonWidget.builder(
                    getButtonText(mod),
                    b -> {
                        mod.toggle();
                        b.setMessage(getButtonText(mod));
                    }
            ).dimensions(x, startY, 200, 22).build();

            this.addDrawableChild(button);
            moduleButtons.add(button);
            startY += 28;
        }

        this.addDrawableChild(ButtonWidget.builder(Text.literal("Close"), b -> this.close())
                .dimensions(this.width / 2 - 50, this.height - 40, 100, 20)
                .build());
    }

    private Text getButtonText(Module module) {
        String status = module.isEnabled() ? "§aON" : "§cOFF";
        return Text.literal(module.getName() + "  " + status);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        // Тёмный полупрозрачный фон
        context.fill(0, 0, this.width, this.height, 0xCC0B0B12);

        // Верхняя полоска
        context.fill(0, 0, this.width, 50, 0xFF12121A);

        // Заголовок
        context.drawCenteredTextWithShadow(this.textRenderer, "Visuals", this.width / 2, 18, 0xE0E0E0);

        // Подсказка
        context.drawCenteredTextWithShadow(this.textRenderer, "Right Shift — open / close", this.width / 2, 36, 0x666666);

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}

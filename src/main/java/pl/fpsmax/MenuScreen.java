package pl.fpsmax;

import net.minecraft.client.Options;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class MenuScreen extends Screen {
    private static final String[] TABS = {"Cząsteczki", "Obiekty", "Świat i HUD"};
    private int tab = 0;
    private int page = 0;

    public MenuScreen() { super(Component.literal("FPS Max")); }

    private String[][] list() {
        return tab == 0 ? Lists.PARTICLES : tab == 1 ? Lists.ENTITIES : Lists.VISUALS;
    }

    private void button(String text, int x, int y, int w, Runnable action) {
        addRenderableWidget(Button.builder(Component.literal(text), b -> action.run()).bounds(x, y, w, 18).build());
    }

    @Override
    protected void init() {
        int left = width / 2 - 155;
        for (int i = 0; i < TABS.length; i++) {
            int t = i;
            button((tab == i ? "> " : "") + TABS[i], left + i * 104, 20, 102, () -> { tab = t; page = 0; rebuildWidgets(); });
        }
        String[][] items = list();
        int rows = Math.max(1, (height - 130) / 20);
        int per = rows * 2;
        int pages = (items.length + per - 1) / per;
        page = Math.min(page, pages - 1);
        for (int i = 0; i < per && page * per + i < items.length; i++) {
            String[] o = items[page * per + i];
            button(o[1] + (Config.on(o[0]) ? " [X]" : " [ ]"), left + (i % 2) * 156, 44 + (i / 2) * 20, 154, () -> {
                Config.set(o[0], !Config.on(o[0]));
                Config.save();
                rebuildWidgets();
            });
        }
        int y = height - 80;
        button("< Strona", left, y, 100, () -> { page = Math.max(0, page - 1); rebuildWidgets(); });
        button((page + 1) + " / " + pages, left + 105, y, 100, () -> { });
        button("Strona >", left + 210, y, 100, () -> { page = Math.min(pages - 1, page + 1); rebuildWidgets(); });
        Options opt = minecraft.options;
        button("Simulation: " + opt.simulationDistance().get() + " (klik)", left, y + 20, 154, () -> {
            int s = opt.simulationDistance().get();
            opt.simulationDistance().set(s >= 12 || s < 1 ? 1 : s + 1);
            opt.save();
            rebuildWidgets();
        });
        button("Render: " + opt.renderDistance().get() + " (klik)", left + 156, y + 20, 154, () -> {
            int r = opt.renderDistance().get();
            opt.renderDistance().set(r >= 16 ? 2 : r + 1);
            opt.save();
            rebuildWidgets();
        });
        button("MAX FPS", left, y + 40, 100, () -> { Presets.max(); rebuildWidgets(); });
        button("Zbalansowany", left + 105, y + 40, 100, () -> { Presets.balanced(); rebuildWidgets(); });
        button("Reset moda", left + 210, y + 40, 100, () -> { Config.clear(); Config.save(); rebuildWidgets(); });
        button("Gotowe", width / 2 - 50, y + 60, 100, this::onClose);
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        super.render(g, mouseX, mouseY, delta);
        g.drawCenteredString(font, "FPS Max  ([X] = włączone)", width / 2, 7, 0xFFFFFFFF);
    }
}

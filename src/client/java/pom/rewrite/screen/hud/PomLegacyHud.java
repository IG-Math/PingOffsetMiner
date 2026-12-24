package pom.rewrite.screen.hud;

import kotlin.Pair;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Font;
import org.jetbrains.annotations.NotNull;
import org.polyfrost.oneconfig.api.hud.v1.LegacyHud;

import java.util.Arrays;

public abstract class PomLegacyHud extends LegacyHud {
    private final int xPercent;
    private final int yPercent;
    private String[] lines = {""};

    protected PomLegacyHud(String id, String title, int xPercent, int yPercent) {
        super(id, title, Category.Companion.getINFO());
        this.xPercent = xPercent;
        this.yPercent = yPercent;
    }

    protected abstract String[] updateLines();

    protected int lineColor(int line) {
        return 0xFFFFFFFF;
    }

    @Override
    public boolean update() {
        String[] updated = updateLines();
        if (Arrays.equals(lines, updated)) {
            return false;
        }
        lines = updated;
        return true;
    }

    @Override
    public float getWidth() {
        Font font = Minecraft.getInstance().font;
        return (float) Arrays.stream(lines).mapToInt(line -> font.width(line)).max().orElse(0);
    }

    @Override
    public float getHeight() {
        return (float) (lines.length * Minecraft.getInstance().font.lineHeight);
    }

    @Override
    public Pair<Float, Float> defaultPosition() {
        Minecraft mc = Minecraft.getInstance();
        return new Pair<>(
                mc.getWindow().getGuiScaledWidth() * (xPercent / 100f),
                mc.getWindow().getGuiScaledHeight() * (yPercent / 100f)
        );
    }

    @Override
    public void render(@NotNull GuiGraphicsExtractor graphics) {
        Font font = Minecraft.getInstance().font;
        for (int i = 0; i < lines.length; i++) {
            graphics.text(font, lines[i], 0, i * font.lineHeight, lineColor(i));
        }
    }
}

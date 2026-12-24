package pom.rewrite.screen.hud.elements;

import pom.rewrite.features.gui.TickDisplay;
import pom.rewrite.screen.hud.PomLegacyHud;
import pom.rewrite.utility.stats.MiningStats;
import pom.rewrite.utility.stats.TickStats;

import java.awt.Color;

public final class TickHud extends PomLegacyHud {
    private String tickText = "0/0";
    private int tickColor = Color.RED.getRGB();

    public TickHud() {
        super("tick_display", "Tick Display", TickDisplay.xPos.getInt(), TickDisplay.yPos.getInt());
    }

    @Override
    protected String[] updateLines() {
        TickStats ticks = TickStats.instance();
        tickText = ticks.ticksElapsed() + "/" + ticks.ticksNeeded();
        tickColor = (ticks.timeoutExceeded() ? TickDisplay.postMined : TickDisplay.preMined).getColor().getRGB();
        return new String[]{tickText};
    }

    @Override
    public boolean update() {
        int previousColor = tickColor;
        return super.update() || previousColor != tickColor;
    }

    @Override
    protected int lineColor(int line) {
        return tickColor;
    }

    @Override
    public boolean shouldShow() {
        return TickDisplay.instance.isEnabled() && MiningStats.instance().shouldRender();
    }

    @Override
    public boolean showByDefault() {
        return true;
    }
}

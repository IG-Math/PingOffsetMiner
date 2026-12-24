package pom.rewrite.screen.hud.elements;

import pom.rewrite.features.gui.EfficiencyDisplay;
import pom.rewrite.screen.hud.PomLegacyHud;
import pom.rewrite.utility.server.IslandUtils;
import pom.rewrite.utility.stats.EfficiencyStats;

public final class EfficiencyHud extends PomLegacyHud {
    private static final int LABEL_COLOR = 0xFF55FFFF;
    private static final int VALUE_COLOR = 0xFFFFFFFF;
    private String uptimeText = "Uptime: 30.0s";
    private String efficiencyText = "Efficiency: 100%";

    public EfficiencyHud() {
        super("efficiency_display", "Efficiency Display", EfficiencyDisplay.xPos.getInt(), EfficiencyDisplay.yPos.getInt());
    }

    @Override
    protected String[] updateLines() {
        EfficiencyStats stats = EfficiencyStats.getInstance();
        uptimeText = String.format("Uptime: %.1fs", stats.getUptime());
        efficiencyText = "Efficiency: " + stats.getEfficiency() + "%";
        return new String[]{uptimeText, efficiencyText};
    }

    @Override
    protected int lineColor(int line) {
        return line == 0 ? LABEL_COLOR : VALUE_COLOR;
    }

    @Override
    public boolean shouldShow() {
        return EfficiencyDisplay.instance.isEnabled()
                && IslandUtils.isIsland()
                && EfficiencyStats.getInstance().isMining();
    }

    @Override
    public boolean showByDefault() {
        return true;
    }
}

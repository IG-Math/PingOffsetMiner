package pom.rewrite.screen.hud.elements;

import pom.rewrite.features.gui.EfficiencyDisplay;
import pom.rewrite.screen.hud.PomLegacyHud;
import pom.rewrite.utility.server.IslandUtils;
import pom.rewrite.utility.stats.EfficiencyStats;

public class EfficiencyHud extends PomLegacyHud {

    private final EfficiencyStats stats = EfficiencyStats.getInstance();

    public EfficiencyHud() {
        super("efficiency_display", "Efficiency display",
                EfficiencyDisplay.xPos.getInt(), EfficiencyDisplay.yPos.getInt());
    }

    @Override
    protected String[] updateLines() {
        if (!EfficiencyDisplay.instance.isEnabled() || !IslandUtils.isIsland() || !stats.isMining()) {
            return new String[0];
        }
        return new String[] {
                String.format("Uptime: %.1fs", stats.getUptime()),
                String.format("Efficiency: %d%%", stats.getEfficiency())
        };
    }
}

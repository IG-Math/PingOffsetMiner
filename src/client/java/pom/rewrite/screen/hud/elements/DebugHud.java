package pom.rewrite.screen.hud.elements;

import pom.rewrite.features.PingOffsetMiner;
import pom.rewrite.features.debug.Logging;
import pom.rewrite.screen.hud.PomLegacyHud;
import pom.rewrite.utility.block.BlockData;
import pom.rewrite.utility.server.IslandUtils;
import pom.rewrite.utility.stats.MiningStats;
import pom.rewrite.utility.stats.TickStats;

public final class DebugHud extends PomLegacyHud {
    private String[] debugLines = {"", "", "", "", "", "", ""};

    public DebugHud() {
        super("debug_display", "Debug Display", Logging.xPos.getInt(), Logging.yPos.getInt());
    }

    @Override
    protected String[] updateLines() {
        debugLines = new String[]{
                "Enabled: " + PingOffsetMiner.instance.isEnabled(),
                "Island: " + IslandUtils.isIsland(),
                "Mining Speed: " + MiningStats.instance().getMiningSpeed(),
                "Ticks: " + TickStats.instance().ticksNeeded(),
                "Block: " + (BlockData.getInstance().getCurrentBlock() == null
                        ? "Null"
                        : BlockData.getInstance().getCurrentBlock().id),
                "CD: " + MiningStats.instance().getMsbCooldown(),
                "ShouldRender: " + MiningStats.instance().shouldRender()
        };
        return debugLines;
    }

    @Override
    protected int lineColor(int line) {
        return 0xFFFF5555;
    }

    @Override
    public boolean shouldShow() {
        return Logging.instance.isEnabled();
    }
}

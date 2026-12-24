package pom.rewrite.screen.hud.elements;

import pom.rewrite.config.Feature;
import pom.rewrite.features.gui.TickDisplay;
import pom.rewrite.screen.hud.PomLegacyHud;
import pom.rewrite.utility.stats.MiningStats;
import pom.rewrite.utility.stats.TickStats;

public class TickHud extends PomLegacyHud {

    private final Feature feature = TickDisplay.instance;
    private final TickStats ticks = TickStats.instance();
    private final MiningStats miningStats = MiningStats.instance();

    public TickHud() {
        super("tick_display", "Tick display", TickDisplay.xPos.getInt(), TickDisplay.yPos.getInt());
    }

    @Override
    protected String[] updateLines() {
        if (!feature.isEnabled() || !miningStats.shouldRender()) {
            return new String[0];
        }
        return new String[] {ticks.ticksElapsed() + "/" + ticks.ticksNeeded()};
    }

    @Override
    protected int lineColor(int line) {
        return (ticks.timeoutExceeded() ? TickDisplay.postMined : TickDisplay.preMined).getColor().getRGB();
    }
}

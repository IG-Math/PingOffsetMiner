package pom.rewrite.screen.hud.elements;

import pom.rewrite.features.debug.Profiler;
import pom.rewrite.screen.hud.PomLegacyHud;
import pom.rewrite.utility.server.ServerStats;

public class ProfilerHud extends PomLegacyHud {

    public ProfilerHud() {
        super("profiler", "Ping and TPS", Profiler.xPos.getInt(), Profiler.yPos.getInt());
    }

    @Override
    protected String[] updateLines() {
        if (!Profiler.instance.isEnabled()) {
            return new String[0];
        }
        return new String[] {
                String.format("Ping: %d | TPS: %.1f", ServerStats.getPing(), ServerStats.getTps())
        };
    }
}

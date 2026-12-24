package pom.rewrite.screen.hud.elements;

import pom.rewrite.features.debug.Profiler;
import pom.rewrite.screen.hud.PomLegacyHud;
import pom.rewrite.utility.server.ServerStats;

public final class ProfilerHud extends PomLegacyHud {
    private String status = "Ping: 120 | TPS: 20.0";

    public ProfilerHud() {
        super("profiler", "Ping and TPS", Profiler.xPos.getInt(), Profiler.yPos.getInt());
    }

    @Override
    protected String[] updateLines() {
        status = String.format("Ping: %d | TPS: %.1f", ServerStats.getPing(), ServerStats.getTps());
        return new String[]{status};
    }

    @Override
    protected int lineColor(int line) {
        return 0xFF55FFFF;
    }

    @Override
    public boolean shouldShow() {
        return Profiler.instance.isEnabled();
    }
}

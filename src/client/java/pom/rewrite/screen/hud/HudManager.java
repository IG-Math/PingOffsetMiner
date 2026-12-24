package pom.rewrite.screen.hud;

import pom.rewrite.screen.hud.elements.DebugHud;
import pom.rewrite.screen.hud.elements.EfficiencyHud;
import pom.rewrite.screen.hud.elements.ProfilerHud;
import pom.rewrite.screen.hud.elements.TickHud;

public class HudManager {
    public static void init() {
        org.polyfrost.oneconfig.api.hud.v1.HudManager.register(
                new TickHud(),
                new EfficiencyHud(),
                new DebugHud(),
                new ProfilerHud()
        );
    }
}

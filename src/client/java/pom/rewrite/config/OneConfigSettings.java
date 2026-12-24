package pom.rewrite.config;

import com.google.gson.JsonObject;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.minecraft.sounds.SoundSource;
import org.polyfrost.compose.render.PolyColor;
import org.polyfrost.oneconfig.api.config.v1.Config;
import org.polyfrost.oneconfig.api.config.v1.Tree;
import org.polyfrost.oneconfig.api.config.v1.annotations.Dropdown;
import org.polyfrost.oneconfig.api.config.v1.annotations.Number;
import org.polyfrost.oneconfig.api.config.v1.annotations.Slider;
import org.polyfrost.oneconfig.api.config.v1.annotations.Switch;
import org.polyfrost.oneconfig.api.config.v1.annotations.TextList;
import pom.rewrite.features.PingOffsetMiner;
import pom.rewrite.features.debug.CustomStats;
import pom.rewrite.features.debug.HSMModern;
import pom.rewrite.features.debug.Logging;
import pom.rewrite.features.debug.PrecisionMining;
import pom.rewrite.features.debug.Profiler;
import pom.rewrite.features.gui.EfficiencyDisplay;
import pom.rewrite.features.gui.PerformanceDisplay;
import pom.rewrite.features.gui.TickDisplay;
import pom.rewrite.features.render.HighlightRender;
import pom.rewrite.features.render.MsbRender;
import pom.rewrite.features.render.OutlineRender;
import pom.rewrite.features.render.ProgressRender;
import pom.rewrite.features.sound.SoundAlert;
import pom.rewrite.features.toggles.BlockToggles;
import pom.rewrite.features.toggles.IslandToggles;
import pom.rewrite.utility.block.BlockObject;
import pom.rewrite.utility.block.BlockUtil;
import pom.rewrite.utility.server.IslandUtils;

import java.awt.Color;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public final class OneConfigSettings extends Config {
    @Switch(title = "Enable POM", category = "General", subcategory = "Core")
    public boolean pomEnabled = PingOffsetMiner.instance.isEnabled();
    @Switch(title = "Modern HSM", category = "General", subcategory = "Core")
    public boolean hsmModernEnabled = HSMModern.instance.isEnabled();
    @Switch(title = "Precision Mining", category = "General", subcategory = "Core")
    public boolean precisionMiningEnabled = PrecisionMining.precisionMining.isEnabled();

    @Switch(title = "Block Highlight", category = "Rendering")
    public boolean highlightEnabled = HighlightRender.instance.isEnabled();
    @Switch(title = "Highlight Depth Test", category = "Rendering")
    public boolean highlightDepthTest = HighlightRender.depthToggle.getBool();
    @org.polyfrost.oneconfig.api.config.v1.annotations.Color(title = "Pre-mining Highlight", category = "Rendering")
    public PolyColor highlightPreMined = toPolyColor(HighlightRender.preMined.getColor());
    @org.polyfrost.oneconfig.api.config.v1.annotations.Color(title = "Post-mining Highlight", category = "Rendering")
    public PolyColor highlightPostMined = toPolyColor(HighlightRender.postMined.getColor());

    @Switch(title = "Block Outline", category = "Rendering")
    public boolean outlineEnabled = OutlineRender.instance.isEnabled();
    @Switch(title = "Outline Depth Test", category = "Rendering")
    public boolean outlineDepthTest = OutlineRender.depthToggle.getBool();
    @org.polyfrost.oneconfig.api.config.v1.annotations.Color(title = "Pre-mining Outline", category = "Rendering")
    public PolyColor outlinePreMined = toPolyColor(OutlineRender.preMined.getColor());
    @org.polyfrost.oneconfig.api.config.v1.annotations.Color(title = "Post-mining Outline", category = "Rendering")
    public PolyColor outlinePostMined = toPolyColor(OutlineRender.postMined.getColor());
    @Slider(title = "Outline Width", min = 0.5f, max = 10f, step = 0.5f, category = "Rendering")
    public double outlineWidth = OutlineRender.lineWidth.getDouble();

    @Switch(title = "Tick HUD", category = "HUD")
    public boolean tickHudEnabled = TickDisplay.instance.isEnabled();
    @org.polyfrost.oneconfig.api.config.v1.annotations.Color(title = "Pre-mining Tick Color", category = "HUD")
    public PolyColor tickPreMined = toPolyColor(TickDisplay.preMined.getColor());
    @org.polyfrost.oneconfig.api.config.v1.annotations.Color(title = "Post-mining Tick Color", category = "HUD")
    public PolyColor tickPostMined = toPolyColor(TickDisplay.postMined.getColor());
    @Switch(title = "Efficiency HUD", category = "HUD")
    public boolean efficiencyHudEnabled = EfficiencyDisplay.instance.isEnabled();
    @Number(title = "Efficiency Timeout (seconds)", min = 1, max = 3600, category = "HUD")
    public int efficiencyTimeout = EfficiencyDisplay.timeout.getInt();
    @Number(title = "Efficiency Scale", min = 1, max = 5, category = "HUD")
    public int efficiencyScale = EfficiencyDisplay.scale.getInt();
    @Switch(title = "Ping and TPS HUD", category = "HUD")
    public boolean profilerHudEnabled = Profiler.instance.isEnabled();
    @Switch(title = "Debug HUD", category = "HUD")
    public boolean debugHudEnabled = Logging.instance.isEnabled();

    @Switch(title = "Performance Display", category = "HUD")
    public boolean performanceDisplayEnabled = PerformanceDisplay.instance.isEnabled();
    @Number(title = "Performance Display Scale", min = 1, max = 5, category = "HUD")
    public int performanceDisplayScale = PerformanceDisplay.scale.getInt();

    @Switch(title = "Progress Rendering", category = "Rendering")
    public boolean progressRenderingEnabled = ProgressRender.instance.isEnabled();
    @Switch(title = "MSB Rendering", category = "Rendering")
    public boolean msbRenderingEnabled = MsbRender.instance.isEnabled();
    @Switch(title = "MSB Toggle", category = "Rendering")
    public boolean msbToggle = MsbRender.msbToggle.getBool();

    @Switch(title = "Custom Stats", category = "Debug")
    public boolean customStatsEnabled = CustomStats.instance.isEnabled();
    @Number(title = "Mining Speed", min = 0, max = 20000, category = "Debug")
    public int customMiningSpeed = CustomStats.customSpeed.getInt();
    @Number(title = "Ping (ms)", min = 0, max = 200, category = "Debug")
    public int customPing = CustomStats.customPing.getInt();
    @Slider(title = "TPS", min = 0, max = 20, step = 0.1f, category = "Debug")
    public double customTps = CustomStats.customTps.getDouble();
    @Number(title = "Extra Speed", min = 0, max = 20000, category = "Debug")
    public int extraSpeed = CustomStats.extraSpeed.getInt();
    @Number(title = "Extra Metal Speed", min = 0, max = 20000, category = "Debug")
    public int extraSpeedMetal = CustomStats.extraSpeedMetal.getInt();
    @Number(title = "Extra Ore Speed", min = 0, max = 20000, category = "Debug")
    public int extraSpeedOre = CustomStats.extraSpeedOre.getInt();
    @Number(title = "Tick Margin", min = -10, max = 10, category = "Debug")
    public int tickMargin = CustomStats.tickMargin.getInt();

    @Switch(title = "Enable Sound Alerts", category = "Sounds")
    public boolean soundAlertsEnabled = SoundAlert.instance.isEnabled();
    @Dropdown(title = "Sound Source", options = {
            "MASTER", "MUSIC", "RECORDS", "WEATHER", "BLOCKS",
            "HOSTILE", "NEUTRAL", "PLAYERS", "AMBIENT", "VOICE"
    }, category = "Sounds")
    public int soundSource = SoundAlert.soundSource.value().ordinal();
    @TextList(title = "Sound Event IDs", category = "Sounds")
    public String[] soundEvents = SoundAlert.soundSet.getSet().toArray(String[]::new);

    @Switch(title = "Restrict Blocks", category = "Toggles")
    public boolean restrictBlocks = hasDisabled(legacyToggles("enabled_blocks", "blocks"));
    @TextList(title = "Enabled Blocks", category = "Toggles")
    public String[] enabledBlocks = selectedWhenRestricted(legacyToggles("enabled_blocks", "blocks"));
    @Switch(title = "Restrict Islands", category = "Toggles")
    public boolean restrictIslands = hasDisabled(legacyToggles("islandToggles", "islands"));
    @TextList(title = "Enabled Islands", category = "Toggles")
    public String[] enabledIslands = selectedWhenRestricted(legacyToggles("islandToggles", "islands"));

    public OneConfigSettings() {
        super("ping-offset-miner", null, "Ping Offset Miner", null);
    }

    @Override
    protected void onInitialized(Tree tree) {
        addCallback("pomEnabled", this::syncToLegacy);
        addCallback("hsmModernEnabled", this::syncToLegacy);
        addCallback("precisionMiningEnabled", this::syncToLegacy);
        addCallback("highlightEnabled", this::syncToLegacy);
        addCallback("highlightDepthTest", this::syncToLegacy);
        addCallback("highlightPreMined", this::syncToLegacy);
        addCallback("highlightPostMined", this::syncToLegacy);
        addCallback("outlineEnabled", this::syncToLegacy);
        addCallback("outlineDepthTest", this::syncToLegacy);
        addCallback("outlinePreMined", this::syncToLegacy);
        addCallback("outlinePostMined", this::syncToLegacy);
        addCallback("outlineWidth", this::syncToLegacy);
        addCallback("tickHudEnabled", this::syncToLegacy);
        addCallback("tickPreMined", this::syncToLegacy);
        addCallback("tickPostMined", this::syncToLegacy);
        addCallback("efficiencyHudEnabled", this::syncToLegacy);
        addCallback("efficiencyTimeout", this::syncToLegacy);
        addCallback("efficiencyScale", this::syncToLegacy);
        addCallback("profilerHudEnabled", this::syncToLegacy);
        addCallback("debugHudEnabled", this::syncToLegacy);
        addCallback("performanceDisplayEnabled", this::syncToLegacy);
        addCallback("performanceDisplayScale", this::syncToLegacy);
        addCallback("progressRenderingEnabled", this::syncToLegacy);
        addCallback("msbRenderingEnabled", this::syncToLegacy);
        addCallback("msbToggle", this::syncToLegacy);
        addCallback("customStatsEnabled", this::syncToLegacy);
        addCallback("customMiningSpeed", this::syncToLegacy);
        addCallback("customPing", this::syncToLegacy);
        addCallback("customTps", this::syncToLegacy);
        addCallback("extraSpeed", this::syncToLegacy);
        addCallback("extraSpeedMetal", this::syncToLegacy);
        addCallback("extraSpeedOre", this::syncToLegacy);
        addCallback("tickMargin", this::syncToLegacy);
        addCallback("soundAlertsEnabled", this::syncToLegacy);
        addCallback("soundSource", this::syncToLegacy);
        addCallback("soundEvents", this::syncToLegacy);
        addCallback("restrictBlocks", this::syncToLegacy);
        addCallback("enabledBlocks", this::syncToLegacy);
        addCallback("restrictIslands", this::syncToLegacy);
        addCallback("enabledIslands", this::syncToLegacy);
        syncToLegacy();
        ClientLifecycleEvents.CLIENT_STARTED.register(client -> {
            if (!BlockUtil.getBlocks().isEmpty()) {
                writeBlockToggles(restrictBlocks, enabledBlocks);
            }
            if (!IslandUtils.getIslands().isEmpty()) {
                writeIslandToggles(restrictIslands, enabledIslands);
            }
        });
        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> ConfigHandler.save());
    }

    private void syncToLegacy() {
        PingOffsetMiner.instance.setEnabled(pomEnabled);
        HSMModern.instance.setEnabled(hsmModernEnabled);
        PrecisionMining.precisionMining.setEnabled(precisionMiningEnabled);

        HighlightRender.instance.setEnabled(highlightEnabled);
        HighlightRender.depthToggle.set(highlightDepthTest);
        HighlightRender.preMined.set(fromPolyColor(highlightPreMined));
        HighlightRender.postMined.set(fromPolyColor(highlightPostMined));

        OutlineRender.instance.setEnabled(outlineEnabled);
        OutlineRender.depthToggle.set(outlineDepthTest);
        OutlineRender.preMined.set(fromPolyColor(outlinePreMined));
        OutlineRender.postMined.set(fromPolyColor(outlinePostMined));
        OutlineRender.lineWidth.set(outlineWidth);

        TickDisplay.instance.setEnabled(tickHudEnabled);
        TickDisplay.preMined.set(fromPolyColor(tickPreMined));
        TickDisplay.postMined.set(fromPolyColor(tickPostMined));
        EfficiencyDisplay.instance.setEnabled(efficiencyHudEnabled);
        EfficiencyDisplay.timeout.set(efficiencyTimeout);
        EfficiencyDisplay.scale.set(efficiencyScale);
        Profiler.instance.setEnabled(profilerHudEnabled);
        Logging.instance.setEnabled(debugHudEnabled);
        PerformanceDisplay.instance.setEnabled(performanceDisplayEnabled);
        PerformanceDisplay.scale.set(performanceDisplayScale);

        ProgressRender.instance.setEnabled(progressRenderingEnabled);
        MsbRender.instance.setEnabled(msbRenderingEnabled);
        MsbRender.msbToggle.set(msbToggle);

        CustomStats.instance.setEnabled(customStatsEnabled);
        CustomStats.customSpeed.set(customMiningSpeed);
        CustomStats.customPing.set(customPing);
        CustomStats.customTps.set(customTps);
        CustomStats.extraSpeed.set(extraSpeed);
        CustomStats.extraSpeedMetal.set(extraSpeedMetal);
        CustomStats.extraSpeedOre.set(extraSpeedOre);
        CustomStats.tickMargin.set(tickMargin);

        SoundAlert.instance.setEnabled(soundAlertsEnabled);
        SoundAlert.soundSource.set(soundSourceValue());
        SoundAlert.soundSet.set(Arrays.asList(soundEvents));

        if (!BlockUtil.getBlocks().isEmpty()) {
            writeBlockToggles(restrictBlocks, enabledBlocks);
        }
        if (!IslandUtils.getIslands().isEmpty()) {
            writeIslandToggles(restrictIslands, enabledIslands);
        }
    }

    private static void writeBlockToggles(boolean restricted, String[] enabled) {
        Set<String> selected = new HashSet<>(Arrays.asList(enabled));
        JsonObject values = new JsonObject();
        for (BlockObject block : BlockUtil.getBlocks().values()) {
            for (String id : block.block) {
                if (!id.contains("pane")) {
                    values.addProperty(id, !restricted || selected.contains(id));
                }
            }
        }
        BlockToggles.blocks.getMap().keySet().forEach(id -> values.addProperty(id, !restricted || selected.contains(id)));
        BlockToggles.blocks.set(values);
    }

    private static void writeIslandToggles(boolean restricted, String[] enabled) {
        Set<String> selected = new HashSet<>(Arrays.asList(enabled));
        JsonObject values = new JsonObject();
        IslandUtils.getIslands().keySet().forEach(id -> values.addProperty(id, !restricted || selected.contains(id)));
        IslandToggles.islands.getMap().keySet().forEach(id -> values.addProperty(id, !restricted || selected.contains(id)));
        IslandToggles.islands.set(values);
    }

    private SoundSource soundSourceValue() {
        return soundSource >= 0 && soundSource < SoundSource.values().length
                ? SoundSource.values()[soundSource]
                : SoundSource.BLOCKS;
    }

    private static PolyColor toPolyColor(Color color) {
        return PolyColor.Companion.rgba(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
    }

    private static Color fromPolyColor(PolyColor color) {
        return new Color(color.getRawArgb(), true);
    }

    private static Map<String, Boolean> legacyToggles(String feature, String setting) {
        var featureData = ConfigHandler.get().get(feature);
        if (featureData == null || !featureData.isJsonObject()) {
            return Map.of();
        }
        var toggleData = featureData.getAsJsonObject().get(setting);
        if (toggleData == null || !toggleData.isJsonObject()) {
            return Map.of();
        }

        Map<String, Boolean> values = new LinkedHashMap<>();
        toggleData.getAsJsonObject().entrySet().forEach(entry -> {
            if (entry.getValue().isJsonPrimitive() && entry.getValue().getAsJsonPrimitive().isBoolean()) {
                values.put(entry.getKey(), entry.getValue().getAsBoolean());
            }
        });
        return values;
    }

    private static boolean hasDisabled(Map<String, Boolean> values) {
        return values.values().stream().anyMatch(enabled -> !enabled);
    }

    private static String[] selectedWhenRestricted(Map<String, Boolean> values) {
        if (!hasDisabled(values)) {
            return new String[0];
        }
        return values.entrySet().stream()
                .filter(Map.Entry::getValue)
                .map(Map.Entry::getKey)
                .toArray(String[]::new);
    }
}

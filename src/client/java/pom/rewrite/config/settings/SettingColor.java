package pom.rewrite.config.settings;

import pom.rewrite.config.Feature;

import java.awt.Color;


public class SettingColor extends SettingGeneric {
    public SettingColor(Object defValue, String name, String parentName) {
        super(defValue, name, parentName);
    }

    public SettingColor(Object defValue, String name, Feature parentInstance) {
        this(defValue, name, parentInstance.name());
    }

    public Color getColor() {
        return new Color(this.get().getAsInt(), true);
    }
}

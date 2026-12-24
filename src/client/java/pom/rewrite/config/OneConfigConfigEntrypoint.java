package pom.rewrite.config;

import org.polyfrost.oneconfig.api.config.v1.ConfigEntrypoint;

public class OneConfigConfigEntrypoint implements ConfigEntrypoint {
    @Override
    public void registerConfigs(ConfigEntrypoint.Context context) {
        context.register(new OneConfigSettings());
    }
}

package com.shadowstudios.industries.api.addon;

/**
 * Base interface for all Shadow Industries addons.
 */
public interface ShadowAddon {

    String ENTRYPOINT_KEY = "shadow_industries";

    AddonInfo getInfo();

    void onInitialize(AddonContext context);

    default void onServerStarted(AddonContext context) {}

    default void onServerStopped(AddonContext context) {}
}
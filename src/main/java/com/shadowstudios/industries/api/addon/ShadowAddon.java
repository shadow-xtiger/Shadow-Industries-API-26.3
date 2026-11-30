package com.shadowstudios.industries.api.addon;

/**
 * Base interface for all Shadow Industries addons.
 */
public interface ShadowAddon {

    /**
     * The entrypoint key used in fabric.mod.json.
     */
    String ENTRYPOINT_KEY = "shadow_industries";

    /**
     * Returns information about this addon.
     */
    AddonInfo getInfo();

    /**
     * Called when Shadow Industries initializes this addon.
     */
    void onInitialize(AddonContext context);
}
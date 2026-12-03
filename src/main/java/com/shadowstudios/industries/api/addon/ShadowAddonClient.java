package com.shadowstudios.industries.api.addon;

/**
 * Client interface for all Shadow Industries addons.
 */
public interface ShadowAddonClient {

    String ENTRYPOINT_KEY = "shadow_industries_client";

    void onInitializeClient(AddonContext context);
}

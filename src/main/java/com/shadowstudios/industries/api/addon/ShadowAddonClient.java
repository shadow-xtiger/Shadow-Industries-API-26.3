package com.shadowstudios.industries.api.addon;

/**
 * Client interface for all Shadow Industries addons.
 */
public interface ShadowAddonClient {

    String ENTRYPOINT = "shadow_industries_client";

    void onInitializeClient(AddonContext context);
}

package com.shadowstudios.industries.api.addon;

/**
 * Provides access to Shadow Industries API functionality.
 */
public interface AddonContext {

    /**
     * Returns information about the addon using this context.
     */
    AddonInfo getAddonInfo();
}
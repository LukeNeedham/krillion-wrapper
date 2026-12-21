package com.lukeneedham.krillionwrapper.game

/** The page the app wraps. The host that stays in the app is taken from it. */
internal const val GAME_URL = "https://krillion.io/"

/**
 * The CSS rules of krillion.io for the shared ad blocker (`AdBlockingWebViewClient` of the common library): its own ad slots and
 * sticky ad dock, and the layout that reserves room for them, which is given back to the game.
 */
internal const val GAME_SITE_CSS =
    ".kr-ad-placement,.kr-ad-results,[class*=\"kr-ad-dock\"],[class*=\"kr-ad-rail\"]" +
        "{display:none !important;height:0 !important;min-height:0 !important;}" +
        // The page reserves room at the bottom for the ad dock; give that space back to the game
        ".kr-ad-layout{--kr-rail-bottom:0px !important;--kr-ad-dock-lift:0px !important;}" +
        // The game screen is fixed 50px above the bottom of the page, leaving an empty strip where the sticky ad would go
        ".ds-root{bottom:0 !important;}"

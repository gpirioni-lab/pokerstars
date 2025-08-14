package com.pokerstars.mf;

import org.jetbrains.annotations.NotNull;

public enum f {
    STARTUP("*TUP"),
    APPS_FLYER("AF"),
    GENERAL("APP"),
    POKER("PKR"),
    ANALYTICS("GAI"),
    SNOWPLOW("SGAI"),
    LIVE_PERSON("LP"),
    LOCALE("I18N"),
    LOBBIES("LBY"),
    PSE("PSE"),
    AMELCO_SPORTS("PNTR"),
    ISP("ISP"),
    CASINO_RACES("RCES"),
    UGC("UGC"),
    TPS("TSP"),
    WZRD("WZRD"),
    ACMS("ACMS"),
    STARS_WEB("*WGT"),
    STMP("STMP"),
    MUST_GO_JACKPOT("MDJP"),
    CCMS("CCMS"),
    SPIN_OF_DAY("SOTD"),
    CONFIG("CFG"),
    UNICLIENT("UNIC"),
    DEEP_LINKS("C2L"),
    VISIBILITY("VISI"),
    RAMS("RAMS"),
    CRM("*CRM"),
    STYLE("STYL"),
    WMEM("WMEM"),
    PRESENT("SCRN"),
    MPSR("MPSR"),
    TAGR("TAGR"),
    SSUB("SSUB"),
    HOME_GAMES("HGMS"),
    GEO_LOC("GEO"),
    JSBR("JSBR"),
    APP_UPDATE("UPDT"),
    PLAID("PLAID"),
    POWER_PATH("POWER PATH"),
    EXT_ACTIVITY("EXTERNAL ACTIVITY"),
    Health("HLTH"),
    APP_STRATEGY("APST"),
    IDP_CLIENT("IDP"),
    RCFG_CLIENT("RCFG");
    
    @NotNull
    private final String value;

    private f(String str) {
        this.value = str;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}

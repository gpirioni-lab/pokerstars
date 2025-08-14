package com.pokerstars.mpbba.api.components.starsweb;

import org.jetbrains.annotations.NotNull;

public final class ModelNames {
    @NotNull
    public static final ModelNames INSTANCE = new ModelNames();
    @NotNull
    public static final String app = "starsweb.app";
    @NotNull
    public static final String auth = "starsweb.auth";
    @NotNull
    public static final String balance = "starsweb.balance";
    @NotNull
    public static final String clientUtils = "starsweb.$client";
    @NotNull
    public static final String googlePay = "starsweb.googlePay";
    @NotNull
    public static final String miniGames = "starsweb.minigames";
    @NotNull
    public static final String mitId = "starsweb.mitid";
    @NotNull
    public static final String plaid = "starsweb.plaid";
    @NotNull
    public static final String root = "starsweb";
    @NotNull
    public static final String sound = "starsweb.sound";

    private ModelNames() {
    }
}

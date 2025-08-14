package com.pokerstars.mpbba.api;

import org.jetbrains.annotations.NotNull;

public interface Transformer {

    public static final class DefaultImpls {
        public static boolean staticTransformer(@NotNull Transformer transformer) {
            return false;
        }
    }

    @NotNull
    String getKey();

    boolean staticTransformer();

    @NotNull
    String transform(@NotNull String str);
}

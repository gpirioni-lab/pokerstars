package dn;

import org.jetbrains.annotations.NotNull;

public enum u {
    IN("in"),
    OUT("out"),
    INV("");
    
    @NotNull
    private final String presentation;

    private u(String str) {
        this.presentation = str;
    }

    @NotNull
    public String toString() {
        return this.presentation;
    }
}

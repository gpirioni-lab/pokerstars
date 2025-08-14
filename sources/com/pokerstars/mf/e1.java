package com.pokerstars.mf;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public enum e1 {
    ALL("ALL", 0, "", (int) null, '.', ',', false),
    PLAY("PLAY", 2, "", (int) null, ',', '.', false),
    FPP("FPP", 0, "", (int) null, '.', ',', false),
    USD("USD", 2, "$", "¢", ',', '.', true),
    EUR("EUR", 2, "€", (int) null, '.', ',', true);
    
    @NotNull
    public static final a Companion = null;
    @NotNull
    private final String code;
    private char decimalSeparator;
    private final String decimalSymbol;
    private char groupingSeparator;
    private final boolean isReal;
    private final int pow;
    @NotNull
    private final String symbol;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final e1 a(String str) {
            for (e1 e1Var : e1.values()) {
                if (Intrinsics.a(e1Var.getCode(), str)) {
                    return e1Var;
                }
            }
            return e1.PLAY;
        }
    }

    static {
        String str;
        ALL = new e1("ALL", 0, "ALL", 0, "", (String) null, '.', ',', false);
        PLAY = new e1("PLAY", 1, "PLAY", 2, "", (String) null, ',', '.', false);
        FPP = new e1("FPP", 2, "FPP", 0, "", (String) null, '.', ',', false);
        USD = new e1("USD", 3, "USD", 2, "$", "¢", ',', '.', true);
        EUR = new e1("EUR", 4, "EUR", 2, "€", (String) null, '.', ',', true);
        if (Intrinsics.a(w.f31752g, "caon")) {
            str = "$";
        } else {
            str = "C$";
        }
        CAD = new e1("CAD", 5, "CAD", 2, str, "¢", ',', '.', true);
        GBP = new e1("GBP", 6, "GBP", 2, "£", (String) null, ',', '.', true);
        DKK = new e1("DKK", 7, "DKK", 2, "kr", (String) null, '.', ',', true);
        INR = new e1("INR", 8, "INR", 2, "₹", (String) null, ',', '.', true);
        BGN = new e1("BGN", 9, "BGN", 2, "лв", (String) null, '.', ',', true);
        RON = new e1("RON", 10, "RON", 2, "RON", (String) null, '.', ',', true);
        BRL = new e1("BRL", 11, "BRL", 2, "R", (String) null, '.', ',', true);
        SEK = new e1("SEK", 12, "SEK", 2, "SEK", (String) null, ' ', ',', true);
        CZK = new e1("CZK", 13, "CZK", 2, "kč", (String) null, '.', ',', true);
        $VALUES = $values();
        Companion = new a((DefaultConstructorMarker) null);
    }

    private e1(String str, int i10, String str2, String str3, char c10, char c11, boolean z10) {
        this.code = str;
        this.pow = i10;
        this.symbol = str2;
        this.decimalSymbol = str3;
        this.groupingSeparator = c10;
        this.decimalSeparator = c11;
        this.isReal = z10;
    }

    @NotNull
    public static final e1 from(String str) {
        return Companion.a(str);
    }

    @NotNull
    public final String getCode() {
        return this.code;
    }

    public final char getDecimalSeparator() {
        return this.decimalSeparator;
    }

    public final String getDecimalSymbol() {
        return this.decimalSymbol;
    }

    public final char getGroupingSeparator() {
        return this.groupingSeparator;
    }

    public final int getPow() {
        return this.pow;
    }

    @NotNull
    public final String getSymbol() {
        return this.symbol;
    }

    public final boolean isReal() {
        return this.isReal;
    }

    public final void setDecimalSeparator(char c10) {
        this.decimalSeparator = c10;
    }

    public final void setGroupingSeparator(char c10) {
        this.groupingSeparator = c10;
    }

    @NotNull
    public String toString() {
        return this.code;
    }
}

package com.pokerstars.mf;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.m;
import tf.q;
import we.j;

public final class l1 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final l1 f31317a = new l1();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final String[] f31318b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final String f31319c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final String f31320d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final String f31321e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final String f31322f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final m f31323g = o.a(a.f31324l);

    static final class a extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f31324l = new a();

        a() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            if (l1.i()) {
                return "sn.poker";
            }
            if (l1.j()) {
                return "sn.sports";
            }
            if (q.f39874p0.c().C0()) {
                return "sn.social-casino";
            }
            return k1.LOBBY_BAR.on() ? "sn.casino.lobbybar" : "sn.casino";
        }
    }

    static {
        String str;
        String str2;
        String str3 = "PS";
        f31318b = new String[]{str3, "SC", "BS"};
        String str4 = "";
        if (g("casino")) {
            str3 = "SC";
        } else if (g("sports")) {
            str3 = "BS";
        } else if (!g("poker")) {
            j.g(false, "An unrecognized flavor is being used.");
            str3 = str4;
        }
        f31319c = str3;
        if (g("casino")) {
            str = "Casino";
        } else if (g("sports")) {
            str = "Sports";
        } else if (g("poker")) {
            str = "Poker";
        } else {
            j.g(false, "An unrecognized flavor is being used.");
            str = str4;
        }
        f31320d = str;
        if (g("casino")) {
            str2 = "pokerstarscasino";
        } else if (g("sports")) {
            str2 = "betstars";
        } else if (g("poker")) {
            str2 = "pokerstars";
        } else {
            j.g(false, "An unrecognized flavor is being used.");
            str2 = str4;
        }
        f31321e = str2;
        if (g("casino")) {
            str4 = "pokerstarscasino";
        } else if (g("sports")) {
            str4 = "pokerstarssports";
        } else if (g("poker")) {
            str4 = "pokerstars";
        } else {
            j.g(false, "An unrecognized flavor is being used.");
        }
        f31322f = str4;
    }

    private l1() {
    }

    @NotNull
    public static final String a() {
        return f31320d;
    }

    @NotNull
    public static final String b() {
        return f31321e;
    }

    @NotNull
    public static final String c() {
        String str;
        try {
            str = MfLobbyService.n1().X0("full_brand_name");
            if (str == null) {
                throw new Exception("CFG Not yet initialised");
            } else if (!r.E(str)) {
                return str;
            } else {
                j.g(false, "An unrecognized flavor is being used.");
                return "";
            }
        } catch (Exception e10) {
            d1.f(e10);
            String message = e10.getMessage();
            j.g(false, "An unexpected error occurred " + message);
            if (g("casino")) {
                if (MfRAMService.R1().a7()) {
                    str = "PokerStars Vegas";
                } else {
                    str = "PokerStars Casino";
                }
            } else if (g("sports")) {
                str = "PokerStars Sports";
            } else if (g("poker")) {
                str = "PokerStars";
            } else {
                str = "";
            }
        }
    }

    @NotNull
    public static final String d() {
        return (String) f31323g.getValue();
    }

    @NotNull
    public static final String e() {
        return f31322f;
    }

    @NotNull
    public static final String f() {
        return f31319c;
    }

    public static final boolean g(@NotNull String str) {
        return Intrinsics.a("casino", str);
    }

    public static final boolean h() {
        return true;
    }

    public static final boolean i() {
        return false;
    }

    public static final boolean j() {
        return false;
    }
}

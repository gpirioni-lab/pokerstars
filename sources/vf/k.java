package vf;

import com.google.gson.JsonObject;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.q3;
import com.pokerstars.mf.w1;
import com.pokerstars.mppoker.Lobby;
import com.pokerstars.mppoker.PKRTileListType;
import com.pokerstars.mppoker.VectorLobbyListInfo;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.m;

public final class k {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final k f40241a = new k();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static LinkedHashMap<String, a> f40242b = new LinkedHashMap<>();
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final m<LinkedHashMap<String, a>> f40243c = o.a(b.f40254l);

    public static class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f40244a;

        /* renamed from: b  reason: collision with root package name */
        private final String f40245b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f40246c;

        /* renamed from: d  reason: collision with root package name */
        private String f40247d;

        /* renamed from: e  reason: collision with root package name */
        private String f40248e;

        /* renamed from: f  reason: collision with root package name */
        private String f40249f;

        /* renamed from: g  reason: collision with root package name */
        private String f40250g;

        /* renamed from: h  reason: collision with root package name */
        private String f40251h;

        /* renamed from: i  reason: collision with root package name */
        private String f40252i;

        /* renamed from: j  reason: collision with root package name */
        private boolean f40253j;

        public a(@NotNull String str, String str2, boolean z10, String str3, String str4, String str5, String str6, String str7) {
            this.f40244a = str;
            this.f40245b = str2;
            this.f40246c = z10;
            this.f40247d = str3;
            this.f40248e = str4;
            this.f40249f = str5;
            this.f40250g = str6;
            this.f40251h = str7;
        }

        public final String a() {
            return this.f40252i;
        }

        public final String b() {
            return this.f40251h;
        }

        public final boolean c() {
            return this.f40253j;
        }

        @NotNull
        public final String d() {
            return this.f40244a;
        }

        public final String e() {
            return this.f40245b;
        }

        public final String f() {
            return this.f40247d;
        }

        public final boolean g() {
            return this.f40246c;
        }

        public final void h(String str) {
            this.f40252i = str;
        }

        public final void i(boolean z10) {
            this.f40253j = z10;
        }
    }

    static final class b extends t implements Function0<LinkedHashMap<String, a>> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f40254l = new b();

        b() {
            super(0);
        }

        @NotNull
        /* renamed from: b */
        public final LinkedHashMap<String, a> invoke() {
            String str;
            String str2;
            String str3;
            LinkedHashMap<String, a> linkedHashMap = new LinkedHashMap<>();
            JsonObject l02 = MfLobbyService.n1().l0();
            boolean on2 = k1.POKER_MOVIE_TILES.on();
            for (String asJsonObject : l02.keySet()) {
                JsonObject asJsonObject2 = l02.getAsJsonObject(asJsonObject);
                String N = w1.N(asJsonObject2.get("key"));
                if (N != null) {
                    String N2 = w1.N(asJsonObject2.get("img"));
                    boolean I = w1.I(asJsonObject2.get("isStatic"), false);
                    String str4 = null;
                    if (on2) {
                        str = w1.N(asJsonObject2.get("video"));
                    } else {
                        str = null;
                    }
                    if (on2) {
                        str2 = w1.N(asJsonObject2.get("video_poster"));
                    } else {
                        str2 = null;
                    }
                    if (on2) {
                        str3 = w1.N(asJsonObject2.get("movie"));
                    } else {
                        str3 = null;
                    }
                    if (on2) {
                        str4 = w1.N(asJsonObject2.get("movie_poster"));
                    }
                    linkedHashMap.put(N, new a(N, N2, I, str, str2, str3, str4, w1.N(asJsonObject2.get("group"))));
                }
            }
            return linkedHashMap;
        }
    }

    private k() {
    }

    public static final a b(@NotNull q3 q3Var) {
        return f40242b.get(s.a1(q3Var.f(), "poker-", (String) null, 2, (Object) null));
    }

    @NotNull
    public static final synchronized LinkedHashMap<String, a> c() {
        LinkedHashMap<String, a> linkedHashMap;
        synchronized (k.class) {
            linkedHashMap = f40242b;
        }
        return linkedHashMap;
    }

    public final a a(@NotNull String str) {
        m<LinkedHashMap<String, a>> mVar = f40243c;
        a aVar = (a) mVar.getValue().get(str);
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = (a) mVar.getValue().get(e0.H(PKRTileListType.PKRL_CashAll));
        if (aVar2 == null) {
            return null;
        }
        return new a(str, aVar2.e(), false, (String) null, (String) null, (String) null, (String) null, (String) null);
    }

    public final void d(@NotNull VectorLobbyListInfo vectorLobbyListInfo) {
        boolean z10;
        String str;
        a a10;
        if (f40242b.isEmpty()) {
            a a11 = a("recentlyplayed_all");
            a a12 = a("currentlyplaying_all");
            a a13 = a("homegames_all");
            a a14 = a("homegames_cash");
            a a15 = a("homegames_mtt");
            a a16 = a("allgamesfortickets");
            a a17 = a("pppentries");
            if (a11 != null) {
                f40242b.put("recentlyplayed_all", a11);
            }
            if (a12 != null) {
                f40242b.put("currentlyplaying_all", a12);
            }
            if (a13 != null) {
                f40242b.put("homegames_all", a13);
            }
            if (a14 != null) {
                f40242b.put("homegames_cash", a14);
            }
            if (a15 != null) {
                f40242b.put("homegames_mtt", a15);
            }
            if (a16 != null) {
                f40242b.put("allgamesfortickets", a16);
            }
            if (a17 != null) {
                f40242b.put("pppentries", a17);
            }
        }
        Iterator it = vectorLobbyListInfo.iterator();
        while (it.hasNext()) {
            Lobby.LobbyListInfo lobbyListInfo = (Lobby.LobbyListInfo) it.next();
            if (lobbyListInfo.getListId().length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                if (MfRAMService.R1().P3()) {
                    str = "pff-" + lobbyListInfo.getListId();
                } else {
                    str = lobbyListInfo.getListId();
                }
                if (!f40242b.containsKey(str) && (a10 = f40241a.a(lobbyListInfo.getListId())) != null) {
                    f40242b.put(str, a10);
                }
                a aVar = f40242b.get(str);
                if (aVar != null) {
                    aVar.h(lobbyListInfo.getDisplayName());
                    aVar.i(lobbyListInfo.getHasGames());
                }
            }
        }
    }
}

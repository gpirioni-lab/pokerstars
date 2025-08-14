package yf;

import com.google.gson.JsonObject;
import com.pokerstars.mf.w1;
import com.pokerstars.mpbba.api.components.starsweb.BaseStarsWebModule;
import com.pokerstars.mpbba.impl.components.StarsWebViewContainer;
import com.pokerstars.mppoker.GameItem;
import com.pokerstars.mppoker.HomeGamesProvider;
import com.pokerstars.mppoker.ListProvider;
import com.pokerstars.mppoker.Lobby;
import com.pokerstars.mppoker.PKRTileListType;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.p;
import org.jetbrains.annotations.NotNull;
import sk.y;

public final class a extends BaseStarsWebModule {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final C0721a f40811a = new C0721a((DefaultConstructorMarker) null);

    /* renamed from: yf.a$a  reason: collision with other inner class name */
    public static final class C0721a {
        private C0721a() {
        }

        public /* synthetic */ C0721a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* synthetic */ class b extends p implements Function2<String, String[], Boolean> {
        b(Object obj) {
            super(2, obj, a.class, "openTable", "openTable(Ljava/lang/String;[Ljava/lang/String;)Z", 0);
        }

        @NotNull
        public final Boolean invoke(@NotNull String str, @NotNull String[] strArr) {
            return Boolean.valueOf(((a) this.receiver).j(str, strArr));
        }
    }

    /* synthetic */ class c extends p implements Function2<String, String[], Boolean> {
        c(Object obj) {
            super(2, obj, a.class, "openTourn", "openTourn(Ljava/lang/String;[Ljava/lang/String;)Z", 0);
        }

        @NotNull
        public final Boolean invoke(@NotNull String str, @NotNull String[] strArr) {
            return Boolean.valueOf(((a) this.receiver).l(str, strArr));
        }
    }

    /* synthetic */ class d extends p implements Function2<String, String[], Boolean> {
        d(Object obj) {
            super(2, obj, a.class, "leaveTourn", "leaveTourn(Ljava/lang/String;[Ljava/lang/String;)Z", 0);
        }

        @NotNull
        public final Boolean invoke(@NotNull String str, @NotNull String[] strArr) {
            return Boolean.valueOf(((a) this.receiver).h(str, strArr));
        }
    }

    /* synthetic */ class e extends p implements Function2<String, String[], Boolean> {
        e(Object obj) {
            super(2, obj, a.class, "refresh", "refresh(Ljava/lang/String;[Ljava/lang/String;)Z", 0);
        }

        @NotNull
        public final Boolean invoke(@NotNull String str, @NotNull String[] strArr) {
            return Boolean.valueOf(((a) this.receiver).m(str, strArr));
        }
    }

    /* synthetic */ class f extends p implements Function2<String, String[], Boolean> {
        f(Object obj) {
            super(2, obj, a.class, "menuItemsVisibility", "menuItemsVisibility(Ljava/lang/String;[Ljava/lang/String;)Z", 0);
        }

        @NotNull
        public final Boolean invoke(@NotNull String str, @NotNull String[] strArr) {
            return Boolean.valueOf(((a) this.receiver).i(str, strArr));
        }
    }

    /* synthetic */ class g extends p implements Function2<String, String[], Boolean> {
        g(Object obj) {
            super(2, obj, a.class, "bruteForceClose", "bruteForceClose(Ljava/lang/String;[Ljava/lang/String;)Z", 0);
        }

        @NotNull
        public final Boolean invoke(@NotNull String str, @NotNull String[] strArr) {
            return Boolean.valueOf(((a) this.receiver).g(str, strArr));
        }
    }

    public static final class h extends ListProvider {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ long f40812a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ long f40813b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(long j10, long j11, PKRTileListType pKRTileListType) {
            super(pKRTileListType);
            this.f40812a = j10;
            this.f40813b = j11;
        }

        public void onItemsReloaded(long j10, @NotNull ListProvider.ItemListInfo itemListInfo) {
            long itemsCount = getItemsCount();
            for (long j11 = 0; j11 < itemsCount; j11++) {
                GameItem gameItem = getGameItem(j11);
                if (this.f40812a == gameItem.getClubId() && (this.f40813b == gameItem.getTournamentId().longValue() || this.f40813b == gameItem.getPrimaryId().longValue())) {
                    Lobby.openGame(getTableDesc(j11));
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public final boolean g(String str, String[] strArr) {
        StarsWebViewContainer webContainer = getWebContainer();
        if (webContainer == null) {
            return true;
        }
        webContainer.forceCloseWebScreen();
        return true;
    }

    /* access modifiers changed from: private */
    public final boolean h(String str, String[] strArr) {
        l(str, strArr);
        return true;
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [androidx.fragment.app.Fragment] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean i(java.lang.String r6, java.lang.String[] r7) {
        /*
            r5 = this;
            int r6 = r7.length
            r0 = 1
            if (r6 <= r0) goto L_0x0025
            r6 = r7[r0]
            java.lang.String r7 = "share"
            r1 = 0
            r2 = 2
            r3 = 0
            boolean r7 = kotlin.text.s.W(r6, r7, r1, r2, r3)
            java.lang.String r4 = "settings"
            boolean r6 = kotlin.text.s.W(r6, r4, r1, r2, r3)
            androidx.fragment.app.Fragment r1 = r5.getFragment()
            boolean r2 = r1 instanceof he.c
            if (r2 == 0) goto L_0x0020
            r3 = r1
            he.c r3 = (he.c) r3
        L_0x0020:
            if (r3 == 0) goto L_0x0025
            r3.F0(r7, r6)
        L_0x0025:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: yf.a.i(java.lang.String, java.lang.String[]):boolean");
    }

    /* access modifiers changed from: private */
    public final boolean j(String str, String[] strArr) {
        if (strArr.length > 1) {
            JsonObject G = w1.G(strArr[1]);
            long w10 = w1.w(G, "clubId", -1);
            long w11 = w1.w(G, "tableId", -1);
            if (w10 > 0 && w11 > 0) {
                k(w11, w10);
            }
        }
        return true;
    }

    private final void k(long j10, long j11) {
        new h(j11, j10, PKRTileListType.PKRL_HomeGames_All).requestItems(Long.MAX_VALUE);
    }

    /* access modifiers changed from: private */
    public final boolean l(String str, String[] strArr) {
        if (strArr.length > 1) {
            JsonObject G = w1.G(strArr[1]);
            long w10 = w1.w(G, "clubId", -1);
            long w11 = w1.w(G, "tournId", -1);
            if (w10 > 0 && w11 > 0) {
                k(w11, w10);
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public final boolean m(String str, String[] strArr) {
        HomeGamesProvider f10 = vf.e.f(vf.e.f40132a, (vf.c) null, 1, (Object) null);
        if (f10 != null) {
            f10.requestUserClubs();
        }
        return true;
    }

    public void buildFunctions(@NotNull Map<String, Function2<String, String[], Boolean>> map) {
        super.buildFunctions(map);
        map.putAll(n0.k(y.a("openTable", new b(this))));
        map.putAll(n0.k(y.a("openTourn", new c(this))));
        map.putAll(n0.k(y.a("leaveTourn", new d(this))));
        map.putAll(n0.k(y.a("refresh", new e(this))));
        map.putAll(n0.k(y.a("menuItemsVisibility", new f(this))));
        map.putAll(n0.k(y.a("bruteForceClose", new g(this))));
    }

    @NotNull
    public String objectName() {
        return "starsweb.homegames";
    }
}

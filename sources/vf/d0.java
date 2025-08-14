package vf;

import com.google.android.exoplayer2.ExoPlayer;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.w1;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.urbanairship.push.PushMessage;
import com.urbanairship.remotedata.RemoteData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class d0 {
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public static final a f40119m = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final o f40120a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final JsonObject f40121b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final ArrayList<String> f40122c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final ArrayList<String> f40123d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final ArrayList<String> f40124e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final ArrayList<String> f40125f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final ArrayList<String> f40126g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final ArrayList<String> f40127h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final ArrayList<String> f40128i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final ArrayList<String> f40129j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final ArrayList<String> f40130k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final ArrayList<String> f40131l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final String h(Map<String, Long> map, long j10) {
            long j11;
            long j12;
            long j13;
            Long l10 = map.get("micro");
            if (l10 != null) {
                j11 = l10.longValue();
            } else {
                j11 = 500;
            }
            Long l11 = map.get("low");
            if (l11 != null) {
                j12 = l11.longValue();
            } else {
                j12 = ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS;
            }
            Long l12 = map.get("mid");
            if (l12 != null) {
                j13 = l12.longValue();
            } else {
                j13 = RemoteData.DEFAULT_FOREGROUND_REFRESH_INTERVAL_MS;
            }
            if (j10 < j11) {
                return "micro";
            }
            if (j10 < j12) {
                return "low";
            }
            if (j10 < j13) {
                return "mid";
            }
            return PushMessage.PRIORITY_HIGH;
        }

        /* access modifiers changed from: private */
        public final ArrayList<String> i(JsonObject jsonObject, String str) {
            return w1.c(w1.n(jsonObject, str));
        }

        /* access modifiers changed from: private */
        public final boolean j(Collection<String> collection, String str) {
            return k(collection, s0.d(str));
        }

        /* access modifiers changed from: private */
        public final boolean k(Collection<String> collection, Collection<String> collection2) {
            if (collection.isEmpty() || collection.contains(StyleConstants.SpecialSymbols.WILD_CARD) || (!z.n0(collection, collection2).isEmpty())) {
                return true;
            }
            return false;
        }

        /* access modifiers changed from: private */
        public final String l(Map<String, Long> map, long j10) {
            long j11;
            long j12;
            long j13;
            Long l10 = map.get("micro");
            if (l10 != null) {
                j11 = l10.longValue();
            } else {
                j11 = 10;
            }
            Long l11 = map.get("low");
            if (l11 != null) {
                j12 = l11.longValue();
            } else {
                j12 = 50;
            }
            Long l12 = map.get("mid");
            if (l12 != null) {
                j13 = l12.longValue();
            } else {
                j13 = 100;
            }
            if (j10 <= j11) {
                return "micro";
            }
            if (j10 <= j12) {
                return "low";
            }
            if (j10 <= j13) {
                return "mid";
            }
            return PushMessage.PRIORITY_HIGH;
        }

        /* access modifiers changed from: private */
        public final Set<String> m(long j10) {
            return e0.f40137a.y((int) j10);
        }

        /* access modifiers changed from: private */
        public final Set<String> n(boolean z10, long j10, long j11, int i10, boolean z11, boolean z12) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            String str = "";
            if (z10) {
                String str2 = e0.f40137a.z().get(4);
                if (str2 == null) {
                    str2 = str;
                }
                linkedHashSet.add(str2);
            }
            if (0 < j10) {
                String str3 = e0.f40137a.z().get(0);
                if (str3 == null) {
                    str3 = str;
                }
                linkedHashSet.add(str3);
            }
            if (0 < j11) {
                String str4 = e0.f40137a.z().get(1);
                if (str4 == null) {
                    str4 = str;
                }
                linkedHashSet.add(str4);
            }
            if (i10 > 0) {
                String str5 = e0.f40137a.z().get(5);
                if (str5 == null) {
                    str5 = str;
                }
                linkedHashSet.add(str5);
            }
            if (z11 && MfRAMService.R1().o3()) {
                String str6 = e0.f40137a.z().get(6);
                if (str6 == null) {
                    str6 = str;
                }
                linkedHashSet.add(str6);
            }
            if (z12 && MfRAMService.R1().T0()) {
                String str7 = e0.f40137a.z().get(7);
                if (str7 != null) {
                    str = str7;
                }
                linkedHashSet.add(str);
            }
            return linkedHashSet;
        }
    }

    public d0(@NotNull JsonObject jsonObject, @NotNull o oVar) {
        this.f40120a = oVar;
        this.f40121b = w1.u(jsonObject, "styles");
        a aVar = f40119m;
        this.f40122c = aVar.i(jsonObject, "types");
        this.f40123d = aVar.i(jsonObject, "limits");
        this.f40124e = aVar.i(jsonObject, "seats");
        this.f40125f = aVar.i(jsonObject, "stakes");
        this.f40126g = aVar.i(jsonObject, "buyin");
        this.f40127h = aVar.i(jsonObject, "currency");
        this.f40128i = aVar.i(jsonObject, "tourngroup");
        this.f40129j = aVar.i(jsonObject, "fee");
        this.f40130k = aVar.i(jsonObject, "variants");
        this.f40131l = aVar.i(jsonObject, "tournvariants");
    }

    @NotNull
    public final JsonObject a() {
        return this.f40121b;
    }

    public final boolean b(@NotNull v vVar) {
        long j10;
        Map<String, Long> map;
        Map<String, Long> map2;
        if (0 < vVar.d()) {
            j10 = vVar.d();
        } else {
            j10 = vVar.h();
        }
        String valueOf = String.valueOf(j10);
        long h10 = vVar.h() + vVar.j();
        if (vVar.q()) {
            map = this.f40120a.b();
        } else {
            map = this.f40120a.d();
        }
        if (vVar.q()) {
            map2 = this.f40120a.a();
        } else {
            map2 = this.f40120a.c();
        }
        a aVar = f40119m;
        String e10 = aVar.l(map, vVar.f());
        String a10 = aVar.h(map2, h10);
        Set g10 = aVar.n(vVar.p(), vVar.a(), vVar.b(), vVar.k(), vVar.o(), false);
        Set f10 = aVar.m(vVar.m());
        boolean c10 = aVar.j(this.f40122c, e0.j(vVar.e()));
        boolean c11 = aVar.j(this.f40123d, e0.m(vVar.i()));
        boolean c12 = aVar.j(this.f40124e, String.valueOf(vVar.g()));
        boolean c13 = aVar.j(this.f40125f, e10);
        boolean c14 = aVar.j(this.f40126g, a10);
        boolean c15 = aVar.j(this.f40127h, vVar.c());
        boolean c16 = aVar.j(this.f40128i, e0.v(vVar.l()));
        boolean c17 = aVar.j(this.f40129j, valueOf);
        boolean d10 = aVar.k(this.f40130k, g10);
        boolean d11 = aVar.k(this.f40131l, f10);
        if (!c10 || !c11 || !c12 || !c13 || !c14 || !c15 || !c16 || !c17 || !d10 || !d11) {
            return false;
        }
        return true;
    }
}

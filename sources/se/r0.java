package se;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.Fragment;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.analytics.reporting.MfAppHealthClient;
import com.pokerstars.casinog.fragments.o0;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfLobbyServiceExt;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.e1;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.g9;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.m1;
import com.pokerstars.mf.m3;
import com.pokerstars.mf.n0;
import com.pokerstars.mf.n1;
import com.pokerstars.mf.o3;
import com.pokerstars.mf.o8;
import com.pokerstars.mf.o9;
import com.pokerstars.mf.s1;
import com.pokerstars.mf.t1;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRWebTokenType;
import com.pokerstars.mpsrv.Regulator;
import com.pokerstars.mpsrv.Translation;
import com.urbanairship.util.Attributes;
import de.x;
import hf.u0;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import ld.f0;
import le.p0;
import okhttp3.OkHttpClient;
import okhttp3.ResponseBody;
import retrofit2.u;
import retrofit2.v;
import vf.k0;
import we.b2;
import we.l0;
import we.p1;
import we.z;

public class r0 {

    /* renamed from: e  reason: collision with root package name */
    private static final String f28269e = b2.a();

    /* renamed from: f  reason: collision with root package name */
    private static final r0 f28270f = new r0();

    /* renamed from: g  reason: collision with root package name */
    private static volatile g1 f28271g;

    /* renamed from: h  reason: collision with root package name */
    private static HashMap<String, Integer> f28272h;

    /* renamed from: i  reason: collision with root package name */
    private static HashMap<Integer, ArrayList<Integer>> f28273i;

    /* renamed from: j  reason: collision with root package name */
    private static boolean f28274j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public static String f28275k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private static n1 f28276l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private static o3 f28277m;

    /* renamed from: n  reason: collision with root package name */
    private static final HashMap<Integer, h1> f28278n = W();
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private n1 f28279a;

    /* renamed from: b  reason: collision with root package name */
    private int f28280b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final n0 f28281c = new n0();

    /* renamed from: d  reason: collision with root package name */
    private t6 f28282d = new i();

    class a implements retrofit2.d<JsonElement> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a1 f28283a;

        a(a1 a1Var) {
            this.f28283a = a1Var;
        }

        public void onFailure(@NonNull retrofit2.b<JsonElement> bVar, @NonNull Throwable th2) {
            this.f28283a.a((Object) null, (Object) null, new Error(-1, ""));
        }

        public void onResponse(@NonNull retrofit2.b<JsonElement> bVar, @NonNull u<JsonElement> uVar) {
            if (uVar.f()) {
                this.f28283a.a((Object) null, uVar.a(), (Error) null);
            } else {
                this.f28283a.a((Object) null, uVar.toString(), new Error(-1, ""));
            }
        }
    }

    class b implements retrofit2.d<JsonObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a1 f28284a;

        b(a1 a1Var) {
            this.f28284a = a1Var;
        }

        public void onFailure(@NonNull retrofit2.b<JsonObject> bVar, @NonNull Throwable th2) {
            this.f28284a.a((Object) null, (Object) null, new Error(-1, ""));
        }

        public void onResponse(@NonNull retrofit2.b<JsonObject> bVar, @NonNull u<JsonObject> uVar) {
            if (uVar.f()) {
                this.f28284a.a((Object) null, uVar.a(), (Error) null);
            } else {
                this.f28284a.a((Object) null, uVar.toString(), new Error(-1, uVar.g()));
            }
        }
    }

    class c implements retrofit2.d<mf.a> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a1 f28285a;

        c(a1 a1Var) {
            this.f28285a = a1Var;
        }

        public void onFailure(@NonNull retrofit2.b<mf.a> bVar, @NonNull Throwable th2) {
            this.f28285a.a((Object) null, (Object) null, new Error(-1, ""));
        }

        public void onResponse(@NonNull retrofit2.b<mf.a> bVar, @NonNull u<mf.a> uVar) {
            ResponseBody d10;
            mf.a a10 = uVar.a();
            if (a10 == null || !uVar.f()) {
                try {
                    d10 = uVar.d();
                    if (d10 != null) {
                        JsonObject G = w1.G(d10.string());
                        int r10 = w1.r(G, TtmlNode.ATTR_ID, -1);
                        this.f28285a.a((Object) null, uVar, new Error((short) r10, w1.z(G, "content")));
                    } else {
                        this.f28285a.a((Object) null, uVar, new Error(-1, "response.errorBody() is `null`"));
                    }
                    if (d10 != null) {
                        d10.close();
                        return;
                    }
                    return;
                } catch (IOException e10) {
                    this.f28285a.a((Object) null, uVar, new Error(-1, e10.getMessage()));
                    return;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            } else {
                this.f28285a.a((Object) null, a10, (Error) null);
                return;
            }
            throw th;
        }
    }

    class d implements retrofit2.d<List<mf.b>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a1 f28286a;

        d(a1 a1Var) {
            this.f28286a = a1Var;
        }

        public void onFailure(@NonNull retrofit2.b<List<mf.b>> bVar, @NonNull Throwable th2) {
            this.f28286a.a((Object) null, (Object) null, new Error(-1, ""));
        }

        public void onResponse(@NonNull retrofit2.b<List<mf.b>> bVar, @NonNull u<List<mf.b>> uVar) {
            List a10 = uVar.a();
            if (a10 == null || !uVar.f()) {
                this.f28286a.a((Object) null, uVar, new Error(-1, uVar.g()));
            } else {
                this.f28286a.a((Object) null, a10, (Error) null);
            }
        }
    }

    class e implements retrofit2.d<JsonObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a1 f28287a;

        e(a1 a1Var) {
            this.f28287a = a1Var;
        }

        public void onFailure(@NonNull retrofit2.b<JsonObject> bVar, @NonNull Throwable th2) {
            a3.f30956a.i(this, com.pokerstars.mf.f.CCMS, new s0(th2));
            this.f28287a.a((Object) null, (Object) null, new Error(-1, ""));
        }

        public void onResponse(@NonNull retrofit2.b<JsonObject> bVar, @NonNull u<JsonObject> uVar) {
            JsonObject a10 = uVar.a();
            if (a10 == null || !uVar.f()) {
                this.f28287a.a((Object) null, uVar, new Error(-1, uVar.g()));
            } else {
                this.f28287a.a((Object) null, a10, (Error) null);
            }
        }
    }

    class f implements retrofit2.d<JsonObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a1 f28288a;

        f(a1 a1Var) {
            this.f28288a = a1Var;
        }

        public void onFailure(@NonNull retrofit2.b<JsonObject> bVar, @NonNull Throwable th2) {
            a3.f30956a.i(this, com.pokerstars.mf.f.UGC, new t0(th2));
            this.f28288a.a((Object) null, (Object) null, new Error(-1, ""));
        }

        public void onResponse(@NonNull retrofit2.b<JsonObject> bVar, @NonNull u<JsonObject> uVar) {
            JsonObject a10 = uVar.a();
            if (a10 == null || !uVar.f()) {
                this.f28288a.a((Object) null, uVar, new Error(-1, uVar.g()));
            } else {
                this.f28288a.a((Object) null, a10, (Error) null);
            }
        }
    }

    class g implements retrofit2.d<JsonObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a1 f28289a;

        g(a1 a1Var) {
            this.f28289a = a1Var;
        }

        public void onFailure(@NonNull retrofit2.b<JsonObject> bVar, @NonNull Throwable th2) {
            this.f28289a.a((Object) null, (Object) null, new Error(-1, ""));
        }

        public void onResponse(@NonNull retrofit2.b<JsonObject> bVar, @NonNull u<JsonObject> uVar) {
            JsonObject a10 = uVar.a();
            if (a10 == null || !uVar.f()) {
                this.f28289a.a((Object) null, uVar, new Error(-1, uVar.g()));
            } else {
                this.f28289a.a((Object) null, a10, (Error) null);
            }
        }
    }

    class h implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Map f28290a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ a1 f28291b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ m1 f28292c;

        class a implements retrofit2.d<JsonObject> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ String f28293a;

            a(String str) {
                this.f28293a = str;
            }

            /* access modifiers changed from: private */
            public static /* synthetic */ String j(JsonObject jsonObject) {
                return "Mf - UGC - launchH5GameContainer.startNewGame: " + jsonObject;
            }

            /* access modifiers changed from: private */
            public static /* synthetic */ String m(int i10) {
                return "Mf - UGC - received code : " + i10;
            }

            /* access modifiers changed from: private */
            public static /* synthetic */ String n() {
                return "Mf - UGC - empty response body?";
            }

            public void onFailure(@NonNull retrofit2.b<JsonObject> bVar, @NonNull Throwable th2) {
                a3.f30956a.i(this, com.pokerstars.mf.f.UGC, new b1(th2));
                h.this.f28291b.a((Object) null, (Object) null, new Error(-3, th2.getMessage()));
            }

            public void onResponse(@NonNull retrofit2.b<JsonObject> bVar, @NonNull u<JsonObject> uVar) {
                JsonObject a10 = uVar.a();
                JsonObject jsonObject = new JsonObject();
                if (a10 == null || !uVar.f()) {
                    ResponseBody d10 = uVar.d();
                    int i10 = -1;
                    String str = "";
                    boolean z10 = false;
                    if (d10 != null) {
                        try {
                            jsonObject = w1.G(d10.string());
                            if (jsonObject.size() > 0) {
                                h.this.f28292c.m(w1.u(jsonObject, "data"));
                                i10 = w1.r(jsonObject, TtmlNode.ATTR_ID, 0);
                                str = p1.E(w1.z(jsonObject, "content"), str);
                                a3.f30956a.t(this, com.pokerstars.mf.f.UGC, new x0(i10));
                                if (i10 == 11) {
                                    h hVar = h.this;
                                    r0.F1(hVar.f28290a, hVar.f28292c, this.f28293a, hVar.f28291b);
                                } else if (i10 != 12) {
                                    z10 = true;
                                } else {
                                    h hVar2 = h.this;
                                    r0.E1(hVar2.f28290a, hVar2.f28292c, hVar2.f28291b);
                                }
                            }
                            a3.f30956a.H(this, com.pokerstars.mf.f.UGC, new y0(i10));
                        } catch (Exception e10) {
                            a3 a3Var = a3.f30956a;
                            com.pokerstars.mf.f fVar = com.pokerstars.mf.f.UGC;
                            a3Var.P(this, fVar, new z0(e10));
                            a3Var.H(this, fVar, new y0(-1));
                        } catch (Throwable th2) {
                            a3.f30956a.H(this, com.pokerstars.mf.f.UGC, new y0(-1));
                            throw th2;
                        }
                    } else {
                        a3.f30956a.H(this, com.pokerstars.mf.f.UGC, new a1());
                    }
                    if (z10) {
                        h.this.f28291b.a((Object) null, jsonObject, new Error((short) i10, str));
                        return;
                    }
                    return;
                }
                a3 a3Var2 = a3.f30956a;
                com.pokerstars.mf.f fVar2 = com.pokerstars.mf.f.UGC;
                a3Var2.t(this, fVar2, new v0(a10));
                h.this.f28292c.m(a10);
                o9 n10 = o9.n();
                h hVar3 = h.this;
                n10.x(hVar3.f28292c, this.f28293a, hVar3.f28291b);
                a3Var2.H(this, fVar2, new w0(a10));
            }
        }

        h(Map map, a1 a1Var, m1 m1Var) {
            this.f28290a = map;
            this.f28291b = a1Var;
            this.f28292c = m1Var;
        }

        public void a(@Nullable Object obj, @Nullable Object obj2, @Nullable Error error) {
            a3.f30956a.t(r0.class, com.pokerstars.mf.f.UGC, new u0(this.f28290a));
            if (error != null) {
                this.f28291b.a(obj, obj2, error);
                return;
            }
            JsonObject e10 = this.f28292c.e();
            String str = "";
            if (e10 != null) {
                str = w1.O(e10.get("xtk"), str);
            }
            r0.f0().c(this.f28290a).enqueue(new a(str));
        }
    }

    class i extends t6 {
        i() {
        }

        public void z() {
            if (!r0.f28275k.equals(MfRAMService.R1().C1().toString())) {
                r0.F0();
            }
        }
    }

    class j implements retrofit2.d<JsonObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ m1 f28296a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f28297b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ a1 f28298c;

        j(m1 m1Var, String str, a1 a1Var) {
            this.f28296a = m1Var;
            this.f28297b = str;
            this.f28298c = a1Var;
        }

        public void onFailure(@NonNull retrofit2.b<JsonObject> bVar, @NonNull Throwable th2) {
            a3.f30956a.i(this, com.pokerstars.mf.f.UGC, new d1(th2));
            this.f28298c.a((Object) null, (Object) null, new Error(-3, th2.getMessage()));
        }

        public void onResponse(@NonNull retrofit2.b<JsonObject> bVar, @NonNull u<JsonObject> uVar) {
            JsonObject a10 = uVar.a();
            if (a10 == null || !uVar.f()) {
                this.f28298c.a((Object) null, uVar.d(), new Error(-3, "resumeGame : null Object received?"));
                return;
            }
            a3.f30956a.t(this, com.pokerstars.mf.f.UGC, new c1(a10));
            this.f28296a.m(a10);
            this.f28296a.n(true);
            o9.n().x(this.f28296a, this.f28297b, this.f28298c);
        }
    }

    static /* synthetic */ class k {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f28299a;

        /* JADX WARNING: Can't wrap try/catch for region: R(44:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|(3:43|44|46)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(46:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|35|36|37|38|39|40|41|42|43|44|46) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0084 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0090 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x009c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x00a8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x00b4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x00c0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x00cc */
        /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x00d8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:39:0x00e4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:41:0x00f0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:43:0x00fc */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                se.h1[] r0 = se.h1.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f28299a = r0
                se.h1 r1 = se.h1.noCountry     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f28299a     // Catch:{ NoSuchFieldError -> 0x001d }
                se.h1 r1 = se.h1.sysErr     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f28299a     // Catch:{ NoSuchFieldError -> 0x0028 }
                se.h1 r1 = se.h1.inputErr     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f28299a     // Catch:{ NoSuchFieldError -> 0x0033 }
                se.h1 r1 = se.h1.busyErr     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f28299a     // Catch:{ NoSuchFieldError -> 0x003e }
                se.h1 r1 = se.h1.obsoleteErr     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f28299a     // Catch:{ NoSuchFieldError -> 0x0049 }
                se.h1 r1 = se.h1.timeoutErr     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f28299a     // Catch:{ NoSuchFieldError -> 0x0054 }
                se.h1 r1 = se.h1.gameunavailable     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f28299a     // Catch:{ NoSuchFieldError -> 0x0060 }
                se.h1 r1 = se.h1.slotLimitExceeded     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f28299a     // Catch:{ NoSuchFieldError -> 0x006c }
                se.h1 r1 = se.h1.incompatiblePlatform     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f28299a     // Catch:{ NoSuchFieldError -> 0x0078 }
                se.h1 r1 = se.h1.requestIncompatiblePlatform     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f28299a     // Catch:{ NoSuchFieldError -> 0x0084 }
                se.h1 r1 = se.h1.otherFSBInProgress     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = f28299a     // Catch:{ NoSuchFieldError -> 0x0090 }
                se.h1 r1 = se.h1.cannotAccess     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                int[] r0 = f28299a     // Catch:{ NoSuchFieldError -> 0x009c }
                se.h1 r1 = se.h1.accessRestricted     // Catch:{ NoSuchFieldError -> 0x009c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                int[] r0 = f28299a     // Catch:{ NoSuchFieldError -> 0x00a8 }
                se.h1 r1 = se.h1.shutdownErr     // Catch:{ NoSuchFieldError -> 0x00a8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a8 }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a8 }
            L_0x00a8:
                int[] r0 = f28299a     // Catch:{ NoSuchFieldError -> 0x00b4 }
                se.h1 r1 = se.h1.authErr     // Catch:{ NoSuchFieldError -> 0x00b4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b4 }
                r2 = 15
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00b4 }
            L_0x00b4:
                int[] r0 = f28299a     // Catch:{ NoSuchFieldError -> 0x00c0 }
                se.h1 r1 = se.h1.nosessionErr     // Catch:{ NoSuchFieldError -> 0x00c0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c0 }
                r2 = 16
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00c0 }
            L_0x00c0:
                int[] r0 = f28299a     // Catch:{ NoSuchFieldError -> 0x00cc }
                se.h1 r1 = se.h1.sessionAithErr     // Catch:{ NoSuchFieldError -> 0x00cc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00cc }
                r2 = 17
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00cc }
            L_0x00cc:
                int[] r0 = f28299a     // Catch:{ NoSuchFieldError -> 0x00d8 }
                se.h1 r1 = se.h1.sessionClosedErr     // Catch:{ NoSuchFieldError -> 0x00d8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00d8 }
                r2 = 18
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00d8 }
            L_0x00d8:
                int[] r0 = f28299a     // Catch:{ NoSuchFieldError -> 0x00e4 }
                se.h1 r1 = se.h1.multiPlatformLogin     // Catch:{ NoSuchFieldError -> 0x00e4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00e4 }
                r2 = 19
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00e4 }
            L_0x00e4:
                int[] r0 = f28299a     // Catch:{ NoSuchFieldError -> 0x00f0 }
                se.h1 r1 = se.h1.gameinactionErr     // Catch:{ NoSuchFieldError -> 0x00f0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00f0 }
                r2 = 20
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00f0 }
            L_0x00f0:
                int[] r0 = f28299a     // Catch:{ NoSuchFieldError -> 0x00fc }
                se.h1 r1 = se.h1.interruptedgameErr     // Catch:{ NoSuchFieldError -> 0x00fc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00fc }
                r2 = 21
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00fc }
            L_0x00fc:
                int[] r0 = f28299a     // Catch:{ NoSuchFieldError -> 0x0108 }
                se.h1 r1 = se.h1.noSessionLimitIsSet     // Catch:{ NoSuchFieldError -> 0x0108 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0108 }
                r2 = 22
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0108 }
            L_0x0108:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: se.r0.k.<clinit>():void");
        }
    }

    class l implements retrofit2.d<JsonObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a1 f28300a;

        l(a1 a1Var) {
            this.f28300a = a1Var;
        }

        public void onFailure(@NonNull retrofit2.b<JsonObject> bVar, @NonNull Throwable th2) {
            this.f28300a.a((Object) null, (Object) null, new Error(-1, ""));
        }

        public void onResponse(@NonNull retrofit2.b<JsonObject> bVar, @NonNull u<JsonObject> uVar) {
            if (uVar.f()) {
                this.f28300a.a((Object) null, uVar.a(), (Error) null);
            } else {
                this.f28300a.a((Object) null, uVar.toString(), new Error(-1, ""));
            }
        }
    }

    class m implements retrofit2.d<JsonObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a1 f28301a;

        m(a1 a1Var) {
            this.f28301a = a1Var;
        }

        public void onFailure(@NonNull retrofit2.b<JsonObject> bVar, @NonNull Throwable th2) {
            this.f28301a.a((Object) null, (Object) null, new Error(-1, ""));
        }

        public void onResponse(@NonNull retrofit2.b<JsonObject> bVar, @NonNull u<JsonObject> uVar) {
            if (uVar.f()) {
                this.f28301a.a((Object) null, uVar.a(), (Error) null);
            } else {
                this.f28301a.a((Object) null, uVar.toString(), new Error(-1, ""));
            }
        }
    }

    class n implements retrofit2.d<JsonObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f28302a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ a1 f28303b;

        n(String str, a1 a1Var) {
            this.f28302a = str;
            this.f28303b = a1Var;
        }

        public void onFailure(@NonNull retrofit2.b<JsonObject> bVar, @NonNull Throwable th2) {
            t1.f31678a.p(bVar.request().method(), this.f28302a, bVar.request().url().toString(), System.currentTimeMillis(), new Error(-1, ""));
            this.f28303b.a((Object) null, bVar.request().method(), new Error(-1, th2.getLocalizedMessage()));
        }

        public void onResponse(@NonNull retrofit2.b<JsonObject> bVar, u<JsonObject> uVar) {
            String str;
            if (bVar.request() != null) {
                str = bVar.request().method();
            } else {
                str = "";
            }
            if (!uVar.f() || uVar.a() == null) {
                t1.f31678a.p(str, this.f28302a, bVar.request().url().toString(), System.currentTimeMillis(), new Error(-1, ""));
                this.f28303b.a(str, uVar, new Error(-1, ""));
                return;
            }
            t1.f31678a.p(str, this.f28302a, bVar.request().url().toString(), System.currentTimeMillis(), (Error) null);
            this.f28303b.a(str, uVar.a(), (Error) null);
        }
    }

    class o implements retrofit2.d<JsonArray> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a1 f28304a;

        o(a1 a1Var) {
            this.f28304a = a1Var;
        }

        public void onFailure(@NonNull retrofit2.b<JsonArray> bVar, @NonNull Throwable th2) {
            this.f28304a.a((Object) null, (Object) null, new Error(-1, ""));
        }

        public void onResponse(@NonNull retrofit2.b<JsonArray> bVar, @NonNull u<JsonArray> uVar) {
            JsonArray a10 = uVar.a();
            if (a10 == null || !uVar.f()) {
                this.f28304a.a((Object) null, uVar, new Error(-1, uVar.g()));
            } else {
                this.f28304a.a((Object) null, a10, (Error) null);
            }
        }
    }

    class p implements retrofit2.d<JsonArray> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a1 f28305a;

        p(a1 a1Var) {
            this.f28305a = a1Var;
        }

        public void onFailure(@NonNull retrofit2.b<JsonArray> bVar, @NonNull Throwable th2) {
            this.f28305a.a((Object) null, (Object) null, new Error(-1, ""));
        }

        public void onResponse(@NonNull retrofit2.b<JsonArray> bVar, @NonNull u<JsonArray> uVar) {
            JsonArray a10 = uVar.a();
            if (a10 == null || !uVar.f()) {
                this.f28305a.a((Object) null, uVar, new Error(-1, uVar.g()));
            } else {
                this.f28305a.a((Object) null, a10, (Error) null);
            }
        }
    }

    class q implements retrofit2.d<String> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a1 f28306a;

        q(a1 a1Var) {
            this.f28306a = a1Var;
        }

        public void onFailure(@NonNull retrofit2.b<String> bVar, @NonNull Throwable th2) {
            a3.f30956a.i(this, com.pokerstars.mf.f.CCMS, new e1(th2));
            this.f28306a.a((Object) null, (Object) null, new Error(-1, ""));
        }

        public void onResponse(@NonNull retrofit2.b<String> bVar, @NonNull u<String> uVar) {
            String a10 = uVar.a();
            if (a10 == null || !uVar.f()) {
                this.f28306a.a((Object) null, uVar, new Error(-1, uVar.g()));
            } else {
                this.f28306a.a((Object) null, a10, (Error) null);
            }
        }
    }

    class r implements retrofit2.d<String> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a1 f28307a;

        r(a1 a1Var) {
            this.f28307a = a1Var;
        }

        public void onFailure(@NonNull retrofit2.b<String> bVar, @NonNull Throwable th2) {
            a3.f30956a.i(this, com.pokerstars.mf.f.CCMS, new f1(th2));
            this.f28307a.a((Object) null, (Object) null, new Error(-1, ""));
        }

        public void onResponse(@NonNull retrofit2.b<String> bVar, @NonNull u<String> uVar) {
            String a10 = uVar.a();
            if (a10 == null || !uVar.f()) {
                this.f28307a.a((Object) null, uVar, new Error(-1, uVar.g()));
            } else {
                this.f28307a.a((Object) null, a10, (Error) null);
            }
        }
    }

    class s implements retrofit2.d<JsonElement> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a1 f28308a;

        s(a1 a1Var) {
            this.f28308a = a1Var;
        }

        public void onFailure(@NonNull retrofit2.b<JsonElement> bVar, @NonNull Throwable th2) {
            this.f28308a.a((Object) null, (Object) null, new Error(-1, ""));
        }

        public void onResponse(@NonNull retrofit2.b<JsonElement> bVar, @NonNull u<JsonElement> uVar) {
            if (uVar.f()) {
                this.f28308a.a((Object) null, uVar.a(), (Error) null);
            } else {
                this.f28308a.a((Object) null, uVar.toString(), new Error(-1, ""));
            }
        }
    }

    private r0() {
    }

    public static void A0(@Nullable m1 m1Var, @Nullable Error error, @Nullable Object obj, @Nullable String str, boolean z10) {
        if (k1.NEW_CASINO_ERROR_HANDLING.on()) {
            B0(m1Var, error, obj, str, z10);
        } else {
            C0(m1Var, error, obj, str, z10);
        }
    }

    private static void A1(@NonNull n1 n1Var, @Nullable Map<String, String> map) {
        String str;
        n1 n1Var2 = n1Var;
        Map<String, String> map2 = map;
        N1();
        o3 b10 = n1Var.b();
        m3 o10 = b10.o();
        if (o10.k() != null) {
            int k10 = (int) b10.k();
            int G = (int) b10.G();
            String k11 = o10.k();
            ArrayList arrayList = new ArrayList(o10.j());
            if (b10.r() != null) {
                str = b10.r().getCode();
            } else {
                str = null;
            }
            if (sd.c.f28159a.k()) {
                Q1(new p0(k10, G, k11, b10.i(), b10.t(), str, arrayList, b10.A(), b10.B()), n1Var2);
            }
        }
        o9.n().y((String) null, (JsonObject) null);
        if (map2 != null) {
            w1(n1Var.b(), map2);
        } else {
            MfRAMService.R1().M6(new p(n1Var2));
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:13|14|15) */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0032, code lost:
        r7 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:?, code lost:
        we.h.g(r2, (androidx.fragment.app.Fragment) null, true);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0037, code lost:
        r9 = com.pokerstars.mf.a3.f30956a;
        r4 = com.pokerstars.mf.f.UGC;
        r5 = new se.o(r3, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0044, code lost:
        com.pokerstars.mf.a3.f30956a.H(r0, com.pokerstars.mf.f.UGC, new se.o(r3, r2));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0050, code lost:
        throw r7;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0034 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void B0(@androidx.annotation.Nullable com.pokerstars.mf.m1 r7, @androidx.annotation.Nullable com.pokerstars.mpsrv.Error r8, @androidx.annotation.Nullable java.lang.Object r9, @androidx.annotation.Nullable java.lang.String r10, boolean r11) {
        /*
            java.lang.Class<se.r0> r0 = se.r0.class
            com.google.gson.JsonObject r1 = new com.google.gson.JsonObject
            r1.<init>()
            if (r8 != 0) goto L_0x000c
            java.lang.String r2 = ""
            goto L_0x0010
        L_0x000c:
            java.lang.String r2 = r8.getErrStr()
        L_0x0010:
            if (r8 != 0) goto L_0x0014
            r3 = -3
            goto L_0x0018
        L_0x0014:
            short r3 = r8.getCode()
        L_0x0018:
            boolean r4 = r9 instanceof okhttp3.ResponseBody
            r5 = 1
            r6 = 0
            if (r4 == 0) goto L_0x0051
            okhttp3.ResponseBody r9 = (okhttp3.ResponseBody) r9     // Catch:{ Exception -> 0x0034 }
            java.lang.String r9 = r9.string()     // Catch:{ Exception -> 0x0034 }
            com.google.gson.JsonObject r1 = com.pokerstars.mf.w1.G(r9)     // Catch:{ Exception -> 0x0034 }
            com.pokerstars.mf.a3 r9 = com.pokerstars.mf.a3.f30956a
            com.pokerstars.mf.f r4 = com.pokerstars.mf.f.UGC
            se.o r5 = new se.o
            r5.<init>(r3, r2)
            goto L_0x0040
        L_0x0032:
            r7 = move-exception
            goto L_0x0044
        L_0x0034:
            we.h.g(r2, r6, r5)     // Catch:{ all -> 0x0032 }
            com.pokerstars.mf.a3 r9 = com.pokerstars.mf.a3.f30956a
            com.pokerstars.mf.f r4 = com.pokerstars.mf.f.UGC
            se.o r5 = new se.o
            r5.<init>(r3, r2)
        L_0x0040:
            r9.H(r0, r4, r5)
            goto L_0x0058
        L_0x0044:
            com.pokerstars.mf.a3 r8 = com.pokerstars.mf.a3.f30956a
            com.pokerstars.mf.f r9 = com.pokerstars.mf.f.UGC
            se.o r10 = new se.o
            r10.<init>(r3, r2)
            r8.H(r0, r9, r10)
            throw r7
        L_0x0051:
            boolean r1 = r9 instanceof com.google.gson.JsonObject
            if (r1 == 0) goto L_0x0070
            r1 = r9
            com.google.gson.JsonObject r1 = (com.google.gson.JsonObject) r1
        L_0x0058:
            int r9 = r1.size()
            if (r9 != 0) goto L_0x006c
            java.lang.String r9 = "content"
            r1.addProperty((java.lang.String) r9, (java.lang.String) r2)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r3)
            java.lang.String r0 = "id"
            r1.addProperty((java.lang.String) r0, (java.lang.Number) r9)
        L_0x006c:
            z0(r7, r8, r1, r10, r11)
            return
        L_0x0070:
            we.h.g(r2, r6, r5)
            com.pokerstars.mf.a3 r10 = com.pokerstars.mf.a3.f30956a
            com.pokerstars.mf.f r11 = com.pokerstars.mf.f.UGC
            se.q r1 = new se.q
            r1.<init>(r3, r2)
            r10.H(r0, r11, r1)
            G0(r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: se.r0.B0(com.pokerstars.mf.m1, com.pokerstars.mpsrv.Error, java.lang.Object, java.lang.String, boolean):void");
    }

    public static void B1(@NonNull n1 n1Var, @Nullable Map<String, String> map) {
        String str;
        n1 n1Var2 = n1Var;
        if (!f28274j && !xf.d.n()) {
            o3 b10 = n1Var.b();
            if (!MfRAMService.R1().B3()) {
                o3 b11 = n1Var.b();
                m3 o10 = b11.o();
                if (o10.k() != null) {
                    int k10 = (int) b11.k();
                    int G = (int) b11.G();
                    String k11 = o10.k();
                    ArrayList arrayList = new ArrayList(o10.j());
                    if (b11.r() != null) {
                        str = b11.r().getCode();
                    } else {
                        str = null;
                    }
                    if (sd.c.f28159a.k()) {
                        Q1(new p0(k10, G, k11, b11.i(), b11.t(), str, arrayList, b11.A(), b11.B()), n1Var2);
                    }
                }
                n0().O1(n1Var2, MfRAMService.R1().X1());
                hf.i.j().g((Fragment) null, u0.I("sn.login"));
            } else if (b10.A()) {
                A1(n1Var, map);
            } else if (!MfRAMService.R1().z3()) {
                A1(n1Var, map);
            }
        }
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:71:0x0180 */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0143 A[Catch:{ Exception -> 0x0180 }] */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x019c  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x01bc  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void C0(@androidx.annotation.Nullable com.pokerstars.mf.m1 r11, @androidx.annotation.Nullable com.pokerstars.mpsrv.Error r12, @androidx.annotation.Nullable java.lang.Object r13, @androidx.annotation.Nullable java.lang.String r14, boolean r15) {
        /*
            java.lang.String r0 = ""
            java.lang.Class<se.r0> r1 = se.r0.class
            boolean r2 = r13 instanceof okhttp3.ResponseBody
            r3 = 0
            r4 = 0
            r5 = 1
            if (r2 != 0) goto L_0x0016
            boolean r6 = r13 instanceof com.google.gson.JsonObject
            if (r6 == 0) goto L_0x0010
            goto L_0x0016
        L_0x0010:
            java.lang.String r11 = r12.getErrStr()
            goto L_0x0194
        L_0x0016:
            if (r2 == 0) goto L_0x001c
            r2 = r13
            okhttp3.ResponseBody r2 = (okhttp3.ResponseBody) r2
            goto L_0x001d
        L_0x001c:
            r2 = r4
        L_0x001d:
            r6 = -1
            if (r2 == 0) goto L_0x0029
            java.lang.String r13 = r2.string()     // Catch:{ Exception -> 0x017f }
            com.google.gson.JsonObject r13 = com.pokerstars.mf.w1.G(r13)     // Catch:{ Exception -> 0x017f }
            goto L_0x002b
        L_0x0029:
            com.google.gson.JsonObject r13 = (com.google.gson.JsonObject) r13     // Catch:{ Exception -> 0x017f }
        L_0x002b:
            java.lang.String r2 = "content"
            java.lang.String r2 = com.pokerstars.mf.w1.z(r13, r2)     // Catch:{ Exception -> 0x017f }
            int r7 = r13.size()     // Catch:{ Exception -> 0x0180 }
            if (r7 <= 0) goto L_0x0173
            java.lang.String r7 = "id"
            int r6 = com.pokerstars.mf.w1.r(r13, r7, r3)     // Catch:{ Exception -> 0x0180 }
            com.pokerstars.mf.o9 r7 = com.pokerstars.mf.o9.n()     // Catch:{ Exception -> 0x0180 }
            java.lang.String r7 = r7.l(r6)     // Catch:{ Exception -> 0x0180 }
            boolean r8 = we.p1.u(r7)     // Catch:{ Exception -> 0x0180 }
            if (r8 == 0) goto L_0x004c
            r2 = r7
        L_0x004c:
            boolean r7 = we.p1.u(r2)     // Catch:{ Exception -> 0x0180 }
            if (r7 != 0) goto L_0x006d
            java.lang.String r7 = "TXTCLI_Internal_Error_XN0_N1XX_Please_ELL"
            java.lang.String r8 = java.lang.String.valueOf(r6)     // Catch:{ Exception -> 0x0180 }
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0180 }
            r9.<init>()     // Catch:{ Exception -> 0x0180 }
            java.lang.String r10 = "LAUNCH:"
            r9.append(r10)     // Catch:{ Exception -> 0x0180 }
            r9.append(r14)     // Catch:{ Exception -> 0x0180 }
            java.lang.String r9 = r9.toString()     // Catch:{ Exception -> 0x0180 }
            java.lang.String r2 = com.pokerstars.mpsrv.Translation.translate(r7, r8, r9)     // Catch:{ Exception -> 0x0180 }
        L_0x006d:
            java.lang.String r7 = java.lang.String.valueOf(r6)     // Catch:{ Exception -> 0x0180 }
            sd.c r8 = sd.c.f28159a     // Catch:{ Exception -> 0x0180 }
            java.lang.String r9 = X(r7)     // Catch:{ Exception -> 0x0180 }
            java.lang.String r10 = "gameLaunch"
            r8.w(r9, r0, r0, r10)     // Catch:{ Exception -> 0x0180 }
            td.d r0 = new td.d     // Catch:{ Exception -> 0x0180 }
            int r7 = java.lang.Integer.parseInt(r7)     // Catch:{ Exception -> 0x0180 }
            java.lang.String r8 = r12.getErrStr()     // Catch:{ Exception -> 0x0180 }
            r0.<init>(r7, r8)     // Catch:{ Exception -> 0x0180 }
            M1(r0)     // Catch:{ Exception -> 0x0180 }
            switch(r6) {
                case 1: goto L_0x0173;
                case 2: goto L_0x0173;
                case 3: goto L_0x0173;
                case 4: goto L_0x0167;
                case 5: goto L_0x0167;
                case 6: goto L_0x0167;
                case 7: goto L_0x0173;
                case 8: goto L_0x0167;
                case 9: goto L_0x0167;
                case 10: goto L_0x0173;
                case 11: goto L_0x009d;
                case 12: goto L_0x009d;
                case 13: goto L_0x0173;
                case 14: goto L_0x0173;
                case 15: goto L_0x008f;
                case 16: goto L_0x008f;
                case 17: goto L_0x008f;
                case 18: goto L_0x008f;
                case 19: goto L_0x0167;
                case 20: goto L_0x0093;
                case 21: goto L_0x0173;
                case 22: goto L_0x0173;
                case 23: goto L_0x0173;
                default: goto L_0x008f;
            }     // Catch:{ Exception -> 0x0180 }
        L_0x008f:
            com.pokerstars.mf.a3 r11 = com.pokerstars.mf.a3.f30956a     // Catch:{ Exception -> 0x0180 }
            goto L_0x0169
        L_0x0093:
            java.lang.String[] r11 = new java.lang.String[r5]     // Catch:{ Exception -> 0x0180 }
            r11[r3] = r14     // Catch:{ Exception -> 0x0180 }
            java.lang.String r2 = we.p1.l(r2, r11)     // Catch:{ Exception -> 0x0180 }
            goto L_0x0173
        L_0x009d:
            if (r15 != 0) goto L_0x014c
            java.lang.String r15 = "data"
            com.google.gson.JsonElement r13 = com.pokerstars.mf.w1.s(r13, r15)     // Catch:{ Exception -> 0x0180 }
            boolean r15 = r13.isJsonArray()     // Catch:{ Exception -> 0x0180 }
            if (r15 == 0) goto L_0x00b0
            com.google.gson.JsonArray r15 = r13.getAsJsonArray()     // Catch:{ Exception -> 0x0180 }
            goto L_0x00b1
        L_0x00b0:
            r15 = r4
        L_0x00b1:
            boolean r0 = r13.isJsonObject()     // Catch:{ Exception -> 0x0180 }
            if (r0 == 0) goto L_0x00bc
            com.google.gson.JsonObject r13 = r13.getAsJsonObject()     // Catch:{ Exception -> 0x0180 }
            goto L_0x00bd
        L_0x00bc:
            r13 = r4
        L_0x00bd:
            r0 = 12
            if (r0 != r6) goto L_0x00c3
            r0 = 1
            goto L_0x00c4
        L_0x00c3:
            r0 = 0
        L_0x00c4:
            if (r15 == 0) goto L_0x00ea
            com.google.gson.JsonElement r13 = com.pokerstars.mf.w1.i(r15)     // Catch:{ Exception -> 0x0180 }
            com.google.gson.JsonObject r13 = com.pokerstars.mf.w1.L(r13)     // Catch:{ Exception -> 0x0180 }
            int r15 = r13.size()     // Catch:{ Exception -> 0x0180 }
            if (r15 <= 0) goto L_0x00d6
            r15 = 1
            goto L_0x00d7
        L_0x00d6:
            r15 = 0
        L_0x00d7:
            we.j.f(r15)     // Catch:{ Exception -> 0x0180 }
            int r15 = r13.size()     // Catch:{ Exception -> 0x0180 }
            if (r15 <= 0) goto L_0x0141
            we.j.f(r0)     // Catch:{ Exception -> 0x0180 }
            r11.o(r5)     // Catch:{ Exception -> 0x0180 }
            r11.m(r13)     // Catch:{ Exception -> 0x0180 }
            goto L_0x0140
        L_0x00ea:
            java.lang.Object[] r15 = new java.lang.Object[r5]     // Catch:{ Exception -> 0x0180 }
            r15[r3] = r13     // Catch:{ Exception -> 0x0180 }
            we.j.e(r15)     // Catch:{ Exception -> 0x0180 }
            java.lang.String r15 = "liveT"
            com.google.gson.JsonArray r15 = com.pokerstars.mf.w1.n(r13, r15)     // Catch:{ Exception -> 0x0180 }
            java.lang.String r0 = "intGms"
            com.google.gson.JsonArray r0 = com.pokerstars.mf.w1.n(r13, r0)     // Catch:{ Exception -> 0x0180 }
            int r7 = r0.size()     // Catch:{ Exception -> 0x0180 }
            if (r7 <= 0) goto L_0x0118
            com.google.gson.JsonElement r13 = com.pokerstars.mf.w1.i(r0)     // Catch:{ Exception -> 0x0180 }
            com.google.gson.JsonObject r13 = com.pokerstars.mf.w1.L(r13)     // Catch:{ Exception -> 0x0180 }
            int r15 = r13.size()     // Catch:{ Exception -> 0x0180 }
            if (r15 <= 0) goto L_0x0141
            r11.m(r13)     // Catch:{ Exception -> 0x0180 }
            r11.o(r5)     // Catch:{ Exception -> 0x0180 }
            goto L_0x0140
        L_0x0118:
            int r0 = r15.size()     // Catch:{ Exception -> 0x0180 }
            r7 = 2
            if (r0 <= 0) goto L_0x0134
            com.google.gson.JsonElement r13 = com.pokerstars.mf.w1.i(r15)     // Catch:{ Exception -> 0x0180 }
            com.google.gson.JsonObject r13 = com.pokerstars.mf.w1.L(r13)     // Catch:{ Exception -> 0x0180 }
            int r15 = r13.size()     // Catch:{ Exception -> 0x0180 }
            if (r15 <= 0) goto L_0x0141
            r11.m(r13)     // Catch:{ Exception -> 0x0180 }
            r11.o(r7)     // Catch:{ Exception -> 0x0180 }
            goto L_0x0140
        L_0x0134:
            int r15 = r13.size()     // Catch:{ Exception -> 0x0180 }
            if (r15 <= 0) goto L_0x0141
            r11.m(r13)     // Catch:{ Exception -> 0x0180 }
            r11.o(r7)     // Catch:{ Exception -> 0x0180 }
        L_0x0140:
            r2 = r4
        L_0x0141:
            if (r2 != 0) goto L_0x0173
            se.j r13 = new se.j     // Catch:{ Exception -> 0x0180 }
            r13.<init>(r11, r14)     // Catch:{ Exception -> 0x0180 }
            D1(r11, r13)     // Catch:{ Exception -> 0x0180 }
            goto L_0x0173
        L_0x014c:
            com.pokerstars.mf.a3 r11 = com.pokerstars.mf.a3.f30956a     // Catch:{ Exception -> 0x0180 }
            com.pokerstars.mf.f r13 = com.pokerstars.mf.f.UGC     // Catch:{ Exception -> 0x0180 }
            se.k r14 = new se.k     // Catch:{ Exception -> 0x0180 }
            r14.<init>()     // Catch:{ Exception -> 0x0180 }
            r11.i(r1, r13, r14)     // Catch:{ Exception -> 0x0180 }
            java.lang.String r11 = we.p1.C(r2)     // Catch:{ Exception -> 0x0180 }
            java.lang.String r13 = "%0"
            java.lang.String r14 = java.lang.String.valueOf(r5)     // Catch:{ Exception -> 0x0180 }
            java.lang.String r2 = r11.replaceAll(r13, r14)     // Catch:{ Exception -> 0x0180 }
            goto L_0x0173
        L_0x0167:
            r3 = 1
            goto L_0x0173
        L_0x0169:
            com.pokerstars.mf.f r13 = com.pokerstars.mf.f.UGC     // Catch:{ Exception -> 0x0180 }
            se.i r14 = new se.i     // Catch:{ Exception -> 0x0180 }
            r14.<init>(r6)     // Catch:{ Exception -> 0x0180 }
            r11.i(r1, r13, r14)     // Catch:{ Exception -> 0x0180 }
        L_0x0173:
            com.pokerstars.mf.a3 r11 = com.pokerstars.mf.a3.f30956a
            com.pokerstars.mf.f r13 = com.pokerstars.mf.f.UGC
            se.l r14 = new se.l
            r14.<init>(r6, r12)
            goto L_0x0190
        L_0x017d:
            r11 = move-exception
            goto L_0x01c9
        L_0x017f:
            r2 = r4
        L_0x0180:
            java.lang.String r11 = r12.getErrStr()     // Catch:{ all -> 0x017d }
            we.h.g(r11, r4, r5)     // Catch:{ all -> 0x017d }
            com.pokerstars.mf.a3 r11 = com.pokerstars.mf.a3.f30956a
            com.pokerstars.mf.f r13 = com.pokerstars.mf.f.UGC
            se.l r14 = new se.l
            r14.<init>(r6, r12)
        L_0x0190:
            r11.H(r1, r13, r14)
            r11 = r2
        L_0x0194:
            com.pokerstars.mf.z2 r12 = com.pokerstars.mf.z2.f31909a
            java.lang.String r11 = r12.t(r11)
            if (r3 == 0) goto L_0x01bc
            com.pokerstars.mf.a3 r12 = com.pokerstars.mf.a3.f30956a
            com.pokerstars.mf.f r13 = com.pokerstars.mf.f.UGC
            se.m r14 = new se.m
            r14.<init>()
            r12.P(r1, r13, r14)
            com.pokerstars.mf.MfRAMService r12 = com.pokerstars.mf.MfRAMService.R1()
            r12.X5()
            V()
            boolean r12 = we.p1.u(r11)
            if (r12 == 0) goto L_0x01c8
            we.h.g(r11, r4, r5)
            goto L_0x01c8
        L_0x01bc:
            boolean r12 = we.p1.u(r11)
            if (r12 == 0) goto L_0x01c5
            we.h.g(r11, r4, r5)
        L_0x01c5:
            V()
        L_0x01c8:
            return
        L_0x01c9:
            com.pokerstars.mf.a3 r13 = com.pokerstars.mf.a3.f30956a
            com.pokerstars.mf.f r14 = com.pokerstars.mf.f.UGC
            se.l r15 = new se.l
            r15.<init>(r6, r12)
            r13.H(r1, r14, r15)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: se.r0.C0(com.pokerstars.mf.m1, com.pokerstars.mpsrv.Error, java.lang.Object, java.lang.String, boolean):void");
    }

    private static void C1(@NonNull JsonObject jsonObject, @NonNull String str, int i10) {
        Map<String, String> o10 = o9.n().o();
        if (o10.isEmpty()) {
            r0(new g(o10, jsonObject, str, i10));
        } else {
            o9.n().w(jsonObject, str, i10, H1());
        }
    }

    private static String D0(@Nullable m1 m1Var, @Nullable JsonObject jsonObject, int i10, @Nullable String str, @Nullable String str2, boolean z10) {
        JsonArray jsonArray;
        JsonObject jsonObject2;
        boolean z11;
        if (!z10) {
            JsonElement s10 = w1.s(jsonObject, "data");
            if (s10 != null) {
                if (s10.isJsonArray()) {
                    jsonArray = s10.getAsJsonArray();
                } else {
                    jsonArray = null;
                }
                if (s10.isJsonObject()) {
                    jsonObject2 = s10.getAsJsonObject();
                } else {
                    jsonObject2 = null;
                }
                boolean z12 = false;
                if (12 == i10) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (m1Var != null) {
                    if (jsonArray != null) {
                        JsonObject L = w1.L(w1.i(jsonArray));
                        if (L.size() > 0) {
                            z12 = true;
                        }
                        we.j.f(z12);
                        if (L.size() > 0) {
                            we.j.f(z11);
                            m1Var.o(1);
                            m1Var.m(L);
                        }
                    } else {
                        we.j.e(jsonObject2);
                        if (jsonObject2 != null) {
                            JsonArray n10 = w1.n(jsonObject2, "liveT");
                            JsonArray n11 = w1.n(jsonObject2, "intGms");
                            if (n11.size() > 0) {
                                JsonObject L2 = w1.L(w1.i(n11));
                                if (L2.size() > 0) {
                                    m1Var.m(L2);
                                    m1Var.o(1);
                                }
                            } else if (n10.size() > 0) {
                                JsonObject L3 = w1.L(w1.i(n10));
                                if (L3.size() > 0) {
                                    m1Var.m(L3);
                                    m1Var.o(2);
                                }
                            } else if (jsonObject2.size() > 0) {
                                m1Var.m(jsonObject2);
                                m1Var.o(2);
                            }
                        }
                    }
                    str2 = null;
                }
            }
            if (str2 != null || m1Var == null) {
                return str2;
            }
            D1(m1Var, new f0(m1Var, str));
            return str2;
        }
        a3.f30956a.i(r0.class, com.pokerstars.mf.f.UGC, new g0());
        return p1.C(str2).replaceAll("%0", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
    }

    public static void D1(@NonNull m1 m1Var, @NonNull a1 a1Var) {
        String str;
        int g10 = m1Var.g();
        boolean z10 = true;
        long j10 = 0;
        if (g10 == 0) {
            str = "ttId";
            j10 = w1.w(m1Var.e(), str, 0);
        } else if (g10 != 1) {
            str = null;
        } else {
            str = "tId";
            j10 = w1.w(m1Var.e(), str, 0);
        }
        Map<String, String> d02 = d0(m1Var.b(), j10, str);
        if (g10 == 1) {
            d02.put("_jr", String.valueOf(3));
            E1(d02, m1Var, a1Var);
        } else if (g10 != 2) {
            d02.put("_jr", String.valueOf(0));
            if (m1Var.g() != 0) {
                z10 = false;
            }
            we.j.f(z10);
            G1(d02, m1Var, a1Var);
        } else {
            d02.put("_jr", String.valueOf(0));
            F1(d02, m1Var, (String) null, a1Var);
        }
        z.b(new e0());
    }

    private static void E0(String str, o3 o3Var, long j10, td.d dVar) {
        MfAppHealthClient o10 = MfAppHealthClient.o();
        if (o10.p()) {
            Locale locale = Locale.ROOT;
            o10.y(com.pokerstars.casinog.analytics.reporting.b.LaunchGame, new td.c(str.toLowerCase(locale), o3Var.k(), o3Var.H(), o3Var.h().toLowerCase(locale), o3Var.l(), Long.valueOf(j10)), dVar);
        }
    }

    /* access modifiers changed from: private */
    public static void E1(@NonNull Map<String, String> map, @NonNull m1 m1Var, @NonNull a1 a1Var) {
        a3.f30956a.t(r0.class, com.pokerstars.mf.f.UGC, new j0(map));
        JsonObject e10 = m1Var.e();
        String str = "";
        if (e10 != null) {
            str = w1.O(e10.get("xtk"), str);
        }
        f0().l(map).enqueue(new j(m1Var, str, a1Var));
    }

    /* access modifiers changed from: private */
    public static void F0() {
        OkHttpClient f10 = we.n0.f();
        String uri = MfRAMService.R1().C1().toString();
        f28275k = uri;
        we.j.f(p1.u(uri));
        f28271g = (g1) new v.b().g(f10).b(wo.k.f()).b(uo.a.g(new GsonBuilder().setLenient().create())).c(f28275k).e().b(g1.class);
    }

    /* access modifiers changed from: private */
    public static void F1(@NonNull Map<String, String> map, @NonNull m1 m1Var, @Nullable String str, @NonNull a1 a1Var) {
        a3.f30956a.t(r0.class, com.pokerstars.mf.f.UGC, new h0(map));
        if (TextUtils.isEmpty(str)) {
            JsonObject e10 = m1Var.e();
            if (e10 != null) {
                str = w1.O(e10.get("xtk"), "");
            } else {
                str = "";
            }
        }
        o9.n().x(m1Var, str, a1Var);
    }

    private static void G0(@Nullable m1 m1Var, @Nullable Error error, Object obj) {
        Class<r0> cls = r0.class;
        if (m1Var != null) {
            a1 a10 = m1Var.a();
            if (a10 != null) {
                a10.a((Object) null, obj, error);
                if (error != null) {
                    a3.f30956a.H(cls, com.pokerstars.mf.f.UGC, new r(error));
                } else {
                    a3.f30956a.H(cls, com.pokerstars.mf.f.UGC, new s(obj));
                }
            } else if (error != null) {
                a3.f30956a.H(cls, com.pokerstars.mf.f.UGC, new t(error));
            } else {
                a3.f30956a.H(cls, com.pokerstars.mf.f.UGC, new u(obj));
            }
        } else if (error != null) {
            a3.f30956a.H(cls, com.pokerstars.mf.f.UGC, new v(error));
        } else {
            a3.f30956a.H(cls, com.pokerstars.mf.f.UGC, new w(obj));
        }
    }

    private static void G1(@NonNull Map<String, String> map, @NonNull m1 m1Var, @NonNull a1 a1Var) {
        U(map, m1Var, a1Var);
    }

    private static boolean H0(long j10) {
        JsonArray O0 = MfLobbyService.n1().O0();
        for (int i10 = 0; i10 < O0.size(); i10++) {
            if (O0.get(i10).getAsLong() == j10) {
                return false;
            }
        }
        return true;
    }

    @NonNull
    private static a1 H1() {
        return new n();
    }

    public static void I0(@NonNull Map<String, String> map, @NonNull a1 a1Var) {
        f0().q(map).enqueue(new c(a1Var));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String J0(int i10) {
        return "MF - catEnum2Id - Could not classify: " + i10;
    }

    public static void J1(@NonNull Map<String, String> map, @NonNull a1 a1Var) {
        f0().t(map).enqueue(new e(a1Var));
    }

    private static void K1(n1 n1Var, o3 o3Var) {
        f28277m = o3Var;
        f28276l = n1Var;
        n1Var.d(System.currentTimeMillis());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void L0(o3 o3Var, a1 a1Var, Object obj, Object obj2, Error error) {
        if (error == null) {
            JsonObject G = w1.G((String) obj2);
            e1 f10 = o3Var.f();
            if (f10 == null) {
                f10 = e1.USD;
            }
            Map<String, String> d02 = d0(G, 0, (String) null);
            d02.put("tableId", String.valueOf(o3Var.D()));
            d02.put("currency", f10.name());
            f0().u(d02).enqueue(new m(a1Var));
            return;
        }
        a1Var.a((Object) null, (Object) null, (Error) null);
    }

    private static void L1(String str, retrofit2.d<JsonObject> dVar, String str2, String str3, a1 a1Var) {
        MfRAMService.R1().v1(PYRWebTokenType.PYRT_RationalWebServices, true, new f(str, str2, dVar, a1Var));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void M0(a1 a1Var, Object obj, Object obj2, Error error) {
        if (error == null) {
            f0().n(d0(w1.G((String) obj2), 0, (String) null)).enqueue(new l(a1Var));
            return;
        }
        a1Var.a((Object) null, (Object) null, error);
    }

    public static void M1(@Nullable td.d dVar) {
        o3 o3Var = f28277m;
        if (o3Var != null && f28276l != null) {
            E0(o3Var.o().k(), f28277m, f28276l.c(), dVar);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String N0(String str) {
        return "NGProxy routing for: " + str;
    }

    private static void N1() {
        f28274j = true;
    }

    private void O1(@Nullable n1 n1Var, int i10) {
        this.f28279a = n1Var;
        this.f28280b = i10;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String P0() {
        return "Mf - UGC - handleError() Request Logout due to an error condition.";
    }

    private static void P1(@Nullable m1 m1Var, @Nullable String str, int i10) {
        String str2;
        Locale locale = Locale.ROOT;
        Object[] objArr = new Object[3];
        objArr[0] = str;
        objArr[1] = Integer.valueOf(i10);
        if (m1Var == null) {
            str2 = "";
        } else {
            str2 = m1Var.d();
        }
        objArr[2] = str2;
        we.h.g(String.format(locale, "%s\n[%d:%s]", objArr), (Fragment) null, true);
    }

    public static void Q(@NonNull Map<String, String> map, @NonNull a1 a1Var) {
        f0().a(map).enqueue(new r(a1Var));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String Q0(int i10) {
        return "Mf - UGC - handleError() Casino Game Launch failed |FORCE LOGOUT| due to missing error description ERROR - CODE: " + i10;
    }

    private static void Q1(p0 p0Var, n1 n1Var) {
        String str;
        x n22;
        String a10 = n1Var.a();
        boolean on2 = k1.LOBBY_BAR.on();
        if (!on2 || (n22 = x.n2()) == null) {
            str = "sn.casino";
        } else {
            str = n22.a2();
        }
        String n10 = g3.n();
        if (a10 != null) {
            if (!str.isEmpty() && !a10.equalsIgnoreCase("internal.search")) {
                if (on2) {
                    n10 = "lobby-bar-" + str;
                } else {
                    n10 = str;
                }
                a10 = str;
                sd.c cVar = sd.c.f28159a;
                cVar.r("Launch Game", cVar.l(cVar.d(p0Var), cVar.g(a10, n10)));
            } else if (n10 == null || !n10.contains("sn.all-games-")) {
                if (a10.equalsIgnoreCase("internal.search")) {
                    n10 = "list";
                } else if (a10.contains("internal.races-widget")) {
                    n10 = "casino-race";
                }
                sd.c cVar2 = sd.c.f28159a;
                cVar2.r("Launch Game", cVar2.l(cVar2.d(p0Var), cVar2.g(a10, n10)));
            } else {
                if (n10.contains("sn.all-games-filter-")) {
                    String replace = n10.replace("sn.all-games-filter-", "");
                    if (!e.a(replace) || !(g3.m() instanceof com.pokerstars.casinog.fragments.q)) {
                        a10 = replace;
                    } else {
                        n10 = ((com.pokerstars.casinog.fragments.q) g3.m()).getScreenName();
                        a10 = n10.replace("sn.all-games-filter-", "");
                    }
                } else {
                    a10 = n10.replace("sn.all-games-", "");
                }
                sd.c cVar22 = sd.c.f28159a;
                cVar22.r("Launch Game", cVar22.l(cVar22.d(p0Var), cVar22.g(a10, n10)));
            }
        }
        n10 = "swimlane";
        sd.c cVar222 = sd.c.f28159a;
        cVar222.r("Launch Game", cVar222.l(cVar222.d(p0Var), cVar222.g(a10, n10)));
    }

    @NonNull
    public static h1 R(int i10) {
        h1 h1Var = f28278n.get(Integer.valueOf(i10));
        if (h1Var == null) {
            return h1.unknownError;
        }
        return h1Var;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String R0(int i10, String str) {
        return "Mf - UGC - handleError() Casino Game Launch failed due to ERROR - CODE: " + i10 + " | DESCRIPTION: " + str;
    }

    @NonNull
    private static String R1(@NonNull String str, @NonNull Map<String, String> map) {
        String str2 = "?";
        if (str.contains(str2)) {
            str2 = "&";
        }
        StringBuilder sb2 = new StringBuilder(str);
        for (Map.Entry next : map.entrySet()) {
            String str3 = (String) next.getValue();
            try {
                if (we.j.d(str3, new Object[0])) {
                    String encode = URLEncoder.encode(str3, p1.r());
                    sb2.append(str2);
                    sb2.append((String) next.getKey());
                    sb2.append("=");
                    sb2.append(encode);
                    str2 = "&";
                }
            } catch (UnsupportedEncodingException unused) {
            }
        }
        return sb2.toString();
    }

    @NonNull
    public static String S(int i10) {
        boolean z10 = true;
        if (i10 != 1) {
            if (i10 == 2) {
                return "table_games";
            }
            if (i10 == 3) {
                return "video_poker";
            }
            if (i10 == 4) {
                return "live_dealer";
            }
            if (i10 == 5) {
                return "web_poker";
            }
            a3.f30956a.P(r0.class, com.pokerstars.mf.f.CCMS, new k0(i10));
        }
        if (1 != i10) {
            z10 = false;
        }
        we.j.f(z10);
        return "slots";
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String S0(int i10) {
        return "Mf - UGC - handleError() Casino Game Launch failed WITH missing error description ERROR - CODE: " + i10;
    }

    private static synchronized int T(@NonNull String str) {
        int i10;
        synchronized (r0.class) {
            i10 = 1;
            if (f28272h == null) {
                HashMap<String, Integer> hashMap = new HashMap<>();
                f28272h = hashMap;
                hashMap.put("slots", 1);
                f28272h.put("table_games", 2);
                f28272h.put("video_poker", 3);
                f28272h.put("live_dealer", 4);
                f28272h.put("web_poker", 5);
                f28272h.put("casinoraces", 6);
            }
            Integer num = f28272h.get(p1.C(str));
            if (num != null) {
                i10 = num.intValue();
            }
        }
        return i10;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String T0(int i10, String str) {
        return "Mf - UGC - handleError() - ErrorCode: " + i10 + " ErrorMessage: " + str;
    }

    private static void U(@NonNull Map<String, String> map, @NonNull m1 m1Var, @NonNull a1 a1Var) {
        f28270f.f28281c.g(p0(map, m1Var, a1Var));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String U0(int i10, String str) {
        return "Mf - UGC - handleError() |Unknown Error Type| - ErrorCode: " + i10 + " ErrorMessage: " + str;
    }

    public static void V() {
        f28274j = false;
        f28270f.f28281c.h();
    }

    private static HashMap<Integer, h1> W() {
        HashMap<Integer, h1> hashMap = new HashMap<>();
        for (h1 h1Var : h1.values()) {
            hashMap.put(Integer.valueOf(h1Var.getValue()), h1Var);
        }
        return hashMap;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void W0(m1 m1Var, String str, Object obj, Object obj2, Error error) {
        if (error != null) {
            A0(m1Var, error, obj2, str, true);
            return;
        }
        a1 a10 = m1Var.a();
        if (a10 != null) {
            a10.a(obj, obj2, (Error) null);
        }
    }

    public static String X(String str) {
        return "kErrCasinoMT_" + MfLobbyService.n1().i2(str);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String X0() {
        return "Mf - UGC - Already Playing a Game . Your game will be restored...";
    }

    private static boolean Y(@NonNull o3 o3Var) {
        boolean z10;
        MfRAMService R1 = MfRAMService.R1();
        boolean B3 = R1.B3();
        boolean z11 = false;
        if (B3 && R1.C3()) {
            jf.l.j0().d0();
            B3 = false;
        }
        if (k1.CANADA_FIX.on() && B3) {
            long k10 = o3Var.k();
            if (k1.CANADA_LOCATION_RULE.on() && com.pokerstars.mf.b2.B() && !H0(k10)) {
                String k11 = o3Var.o().k();
                if (p1.u(k11)) {
                    f0.N1(z2.o("TXTWCL_N0_is_not_available_in_your_lo_ELL", k11), 1);
                }
                B3 = false;
            }
        }
        if (!B3) {
            return B3;
        }
        int w10 = (int) w1.w(o3Var.B(), f28269e, 0);
        boolean h32 = R1.h3();
        if (w10 == 5 || h32) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 && w10 == 4) {
            z10 = R1.c3();
        }
        LinkedList<String> linkedList = new LinkedList<>();
        String str = "TXTCLI_Real_money_casino_games_are_no_ELL";
        if (!z10) {
            if (h32) {
                str = "TXTCLI_WeXre_sorryX_casino_games_are__ELL";
            }
            linkedList.add(str);
        } else if (!o3Var.A()) {
            if (!Regulator.checkAccountValidationMessageOnOpenGame()) {
                if (!R1.b4()) {
                    hf.i.H(new q0());
                } else if (R1.Q3()) {
                    linkedList.add(str);
                } else if (!R1.p3()) {
                    hf.i.j().g((Fragment) null, u0.J("sn.verify-email", y6.b.ADAPT));
                }
            }
            z10 = false;
        }
        if (z10 && R1.S3()) {
            linkedList.add("TXTCLI_Please_note_that_your_account__ELL");
            linkedList.add("TXTCLI_You_are_only_able_to_access_yo_ELL");
            z10 = false;
        }
        if (z10 && (R1.T3() || uf.e.f40058a.g())) {
            linkedList.add("TXTCLI_Your_account_is_currently_unde_ELL_1");
            z10 = false;
        }
        if (!z10 || !R1.R3() || !hf.i.F()) {
            z11 = z10;
        }
        LinkedList linkedList2 = new LinkedList();
        for (String n10 : linkedList) {
            linkedList2.add(z2.n(n10));
        }
        String join = TextUtils.join("\n\n", linkedList2);
        if (p1.u(join)) {
            we.h.g(join, (Fragment) null, true);
        }
        return z11;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String Y0(int i10, Error error) {
        return "Mf - UGC - handleError() - ErrorCode: " + i10 + " ErrorMessage: " + error.getErrStr();
    }

    public static void Z(@NonNull Map<String, String> map, @NonNull a1 a1Var) {
        f0().y(map).enqueue(new s(a1Var));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String Z0() {
        return "Mf - UGC - Request Logout due to an error condition.";
    }

    public static void a0(@NonNull Map<String, String> map, @NonNull a1 a1Var) {
        f0().m(map).enqueue(new a(a1Var));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void a1(m1 m1Var, String str, Object obj, Object obj2, Error error) {
        if (error != null) {
            A0(m1Var, error, obj2, str, true);
            return;
        }
        a1 a10 = m1Var.a();
        if (a10 != null) {
            a10.a(obj, obj2, (Error) null);
        }
    }

    public static void b0(@NonNull Map<String, String> map, @NonNull String str, @NonNull a1 a1Var) {
        f0().w(map, str).enqueue(new o(a1Var));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String b1() {
        return "Mf - UGC - handleError() Already Playing a Game . Your game will be restored...";
    }

    @Nullable
    public static ArrayList<String> c0(@Nullable JsonObject jsonObject) {
        ArrayList<String> arrayList = new ArrayList<>();
        if (jsonObject != null && jsonObject.size() > 0) {
            Iterator<JsonElement> it = w1.H(w1.n(jsonObject, "data")).iterator();
            while (it.hasNext()) {
                Iterator<JsonElement> it2 = w1.n(it.next(), "gv").iterator();
                while (it2.hasNext()) {
                    JsonElement next = it2.next();
                    for (String next2 : s1.y(w1.w(next, "gId", 0), w1.w(next, "vId", 0))) {
                        if (s1.p(next2) != null) {
                            arrayList.add(next2);
                        }
                    }
                }
            }
        }
        if (arrayList.size() > 0) {
            return arrayList;
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String c1(Error error) {
        return "Mf - UGC - handleError() Complete with GameLaunchArguments - ErrorCode: " + error.getCode() + " ErrorMessage: " + error.getErrStr();
    }

    @NonNull
    public static Map<String, String> d0(JsonObject jsonObject, long j10, @Nullable String str) {
        HashMap hashMap = new HashMap();
        int swigValue = Configuration.getSiteId().swigValue();
        hashMap.put("platform", Integer.toString(4));
        hashMap.put(Attributes.COUNTRY, MfRAMService.R1().M1());
        hashMap.put("locale", f0.E0());
        hashMap.put(CmcdHeadersFactory.STREAM_TYPE_LIVE, f0.E0());
        hashMap.put("u", p1.C(w1.z(jsonObject, "u")));
        hashMap.put(CmcdHeadersFactory.STREAMING_FORMAT_HLS, Integer.toString(l0.a()));
        hashMap.put("site", Integer.toString(swigValue));
        hashMap.put("token", p1.C(w1.z(jsonObject, "token")));
        hashMap.put("signature", p1.C(w1.z(jsonObject, "signature")));
        if (p1.u(str) && j10 != 0) {
            hashMap.put(str, Long.toString(j10));
        }
        String t02 = t0();
        if (p1.u(t02)) {
            hashMap.put("pathname", t02);
        }
        return hashMap;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String d1(Object obj) {
        return "Mf - UGC - handleError() Complete with GameLaunchArguments - ERROR Response: " + obj;
    }

    public static synchronized int e0(@NonNull JsonObject jsonObject) {
        int i10;
        synchronized (r0.class) {
            i10 = 1;
            int i11 = 0;
            if (we.j.e(jsonObject)) {
                int i02 = i0(jsonObject);
                Iterator<Map.Entry<Integer, ArrayList<Integer>>> it = j0().entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Map.Entry next = it.next();
                    if (((List) next.getValue()).contains(Integer.valueOf(i02))) {
                        i11 = ((Integer) next.getKey()).intValue();
                        break;
                    }
                }
            }
            if (i11 != 0) {
                i10 = i11;
            }
        }
        return i10;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String e1(Error error) {
        return "Mf - UGC - handleError() GameLaunchArguments.completionFn is NULL - ErrorCode: " + error.getCode() + " ErrorMessage: " + error.getErrStr();
    }

    public static g1 f0() {
        if (f28271g == null) {
            synchronized (a.class) {
                if (f28271g == null) {
                    F0();
                }
            }
        }
        return f28271g;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String f1(Object obj) {
        return "Mf - UGC - handleError() GameLaunchArguments.completionFn is NULL - ERROR Response: " + obj;
    }

    private static void g0(@NonNull o3 o3Var, @NonNull a1 a1Var) {
        if (MfRAMService.R1().B3()) {
            MfRAMService.R1().v1(PYRWebTokenType.PYRT_RationalWebServices, true, new p0(o3Var, a1Var));
        } else {
            a1Var.a((Object) null, (Object) null, (Error) null);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String g1(Error error) {
        return "Mf - UGC - handleError() GameLaunchArguments is NULL - ErrorCode: " + error.getCode() + " ErrorMessage: " + error.getErrStr();
    }

    public static void h0(@NonNull a1 a1Var) {
        if (MfRAMService.R1().B3()) {
            MfRAMService.R1().v1(PYRWebTokenType.PYRT_RationalWebServices, true, new a0(a1Var));
        } else {
            a1Var.a((Object) null, new JsonObject(), (Error) null);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String h1(Object obj) {
        return "Mf - UGC - handleError() GameLaunchArguments is NULL - ERROR: " + obj;
    }

    private static int i0(@NonNull JsonObject jsonObject) {
        return (int) w1.w(jsonObject, "gType", 0);
    }

    private static synchronized HashMap<Integer, ArrayList<Integer>> j0() {
        HashMap<Integer, ArrayList<Integer>> hashMap;
        synchronized (r0.class) {
            if (f28273i == null) {
                f28273i = new HashMap<>();
                for (Map.Entry next : MfLobbyService.n1().y0().entrySet()) {
                    int T = T((String) next.getKey());
                    JsonArray H = w1.H((JsonElement) next.getValue());
                    ArrayList arrayList = new ArrayList();
                    Iterator<JsonElement> it = H.iterator();
                    while (it.hasNext()) {
                        int K = w1.K(it.next(), -1);
                        if (K != -1) {
                            arrayList.add(Integer.valueOf(K));
                        }
                    }
                    f28273i.put(Integer.valueOf(T), arrayList);
                }
            }
            hashMap = f28273i;
        }
        return hashMap;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void j1(m1 m1Var, Object obj, Object obj2, Error error) {
        a1 a10 = m1Var.a();
        if (a10 != null) {
            a10.a(obj, obj2, (Error) null);
        }
    }

    @NonNull
    public static String k0(@NonNull JsonObject jsonObject) {
        return p1.C(w1.z(jsonObject, "ttRName"));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void k1(o3 o3Var, JsonObject jsonObject, Object obj, Object obj2, Error error) {
        String E = o3Var.E();
        String k10 = o3Var.o().k();
        if (k10 == null) {
            k10 = "";
        }
        o9.n().y(E, jsonObject);
        m1 m1Var = new m1(o3Var.I(), k10, 0, H1());
        m1Var.m(m1Var.c());
        m1Var.k(w1.L(MfRAMService.R1().w1(PYRWebTokenType.PYRT_RationalWebServices)));
        if (error == null) {
            o9.n().x(m1Var, "", new h(m1Var));
        } else {
            A0(m1Var, error, obj2, k10, false);
        }
    }

    public static void l0(String str, String str2, a1 a1Var) {
        String str3;
        String str4;
        if (!o8.v()) {
            String t02 = t0();
            String replace = str2.replace("query.", "");
            if (MfRAMService.R1().a7()) {
                str3 = "DE";
            } else {
                str3 = MfRAMService.R1().M1().toUpperCase(Locale.ROOT);
            }
            n nVar = new n(replace, a1Var);
            if (!str.contains("_rc_")) {
                if (com.pokerstars.mf.b2.C(str2)) {
                    a3.f30956a.t(r0.class, com.pokerstars.mf.f.CCMS, new m0(str2));
                    m0(str, nVar);
                    return;
                }
                if (str2.equals("query.casino-live-games-stream")) {
                    str4 = "livecasino";
                } else {
                    str4 = "all";
                }
                if (str4.equals("livecasino")) {
                    f0().x(str, str3, t02).enqueue(nVar);
                } else {
                    f0().o(str, str3, t02).enqueue(nVar);
                }
            } else if (MfRAMService.R1().B3()) {
                L1(str, nVar, str3, t02, a1Var);
            } else {
                a1Var.a((Object) null, (Object) null, new Error(-1, ""));
            }
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void l1(boolean z10, boolean z11, o3 o3Var, Object obj, Object obj2, Error error) {
        JsonObject jsonObject;
        if (obj2 instanceof JsonObject) {
            jsonObject = (JsonObject) obj2;
        } else {
            jsonObject = null;
        }
        if (error != null || jsonObject == null) {
            v1(o3Var);
            return;
        }
        JsonArray H = w1.H(jsonObject.get("data"));
        if (H.size() > 0) {
            JsonObject L = w1.L(H.get(0));
            if (!z10 || !z11) {
                hf.i.j().g((Fragment) null, o0.b2(L, o3Var.E()));
            } else {
                x1(o3Var, L);
            }
        } else {
            v1(o3Var);
        }
    }

    private static void m0(String str, retrofit2.d<JsonObject> dVar) {
        Map<String, String> c10 = MfLobbyServiceExt.c();
        c10.put("config", str);
        f0().s(MfLobbyServiceExt.h(), c10).enqueue(dVar);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void m1(n1 n1Var, Object obj, Object obj2, Error error) {
        boolean z10;
        o3 b10 = n1Var.b();
        if (error != null || !(obj2 instanceof JsonObject)) {
            v1(b10);
            return;
        }
        JsonElement i10 = w1.i(w1.n((JsonObject) obj2, "data"));
        JsonArray n10 = w1.n(i10, "liveT");
        JsonArray n11 = w1.n(i10, "intGms");
        if (n10.size() == 0 && n11.size() == 0) {
            boolean equals = "internal.races-widget".equals(n1Var.a());
            if (!k1.FREE_SPINS_PROMPT.on() || equals) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!b10.F || !z10) {
                v1(b10);
                return;
            }
            g0(b10, new n0("free_spin_bonuses".equals(n1Var.a()), k1.FREE_SPINS_DIRECT.on(), b10));
            return;
        }
        v1(b10);
    }

    public static r0 n0() {
        return f28270f;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void n1(Map map, JsonObject jsonObject, String str, int i10, Object obj, Object obj2, Error error) {
        if (error == null && (obj2 instanceof JsonObject)) {
            Iterator<JsonElement> it = w1.n((JsonObject) obj2, "data").iterator();
            while (it.hasNext()) {
                JsonElement next = it.next();
                String z10 = w1.z(next, "key");
                String z11 = w1.z(next, "value");
                if (!(z10 == null || z11 == null)) {
                    map.put(z10, z11);
                }
            }
        }
        o9.n().w(jsonObject, str, i10, H1());
    }

    public static void o0(@NonNull String str, @NonNull Map<String, String> map, @NonNull a1 a1Var) {
        f0().s(str, map).enqueue(new b(a1Var));
    }

    private static a1 p0(@NonNull Map<String, String> map, @NonNull m1 m1Var, @NonNull a1 a1Var) {
        return new h(map, a1Var, m1Var);
    }

    public static boolean q0() {
        return f28274j;
    }

    private static void r0(@NonNull a1 a1Var) {
        f0().f().enqueue(new g(a1Var));
    }

    public static int s0(@NonNull JsonObject jsonObject) {
        int w10 = (int) w1.w(jsonObject, "pType", 1);
        if (w10 == 1 || w10 == 2 || w10 == 3) {
            return w10;
        }
        we.j.f(false);
        return 1;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void s1(Map map, m1 m1Var, Object obj, Object obj2, Error error) {
        V();
        if (error == null) {
            String str = (String) obj2;
            MfRAMService.R1().K6(UrlUtils.safeParseUri("CCMSConfigurationClient", str));
            k0.t(R1(str, map), m1Var);
            return;
        }
        M1(new td.d(error.getErrCode(), error.getErrStr()));
        we.h.g(error.getErrStr(), (Fragment) null, true);
        a3.f30956a.j(com.pokerstars.mf.f.UGC, new i0());
    }

    @NonNull
    public static String t0() {
        String str;
        if (MfRAMService.R1().W6()) {
            str = "ccms_vegas_path";
        } else {
            str = "ccms_path";
        }
        String z10 = w1.z(MfLobbyService.n1().t0(), str);
        if (z10 == null || !p1.u(z10)) {
            return "/";
        }
        return z10;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void t1(Object obj, Object obj2, Error error) {
        if (error == null) {
            we.j.f(obj instanceof m1);
            m1 m1Var = (m1) obj;
            if (we.j.f(obj2 instanceof Map)) {
                g9.n().z("mc_casino_container", PYRWebTokenType.PYRT_RationalWebServices, true, new x((Map) obj2, m1Var));
                return;
            }
            return;
        }
        M1(new td.d(error.getErrCode(), error.getErrStr()));
        V();
    }

    public static void u0(@NonNull Map<String, String> map, @NonNull a1 a1Var) {
        f0().i(map).enqueue(new q(a1Var));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void u1(String str, String str2, retrofit2.d dVar, a1 a1Var, Object obj, Object obj2, Error error) {
        if (error == null) {
            JsonObject G = w1.G(str);
            String z10 = w1.z(G, "_rc_");
            String z11 = w1.z(G, FirebaseAnalytics.Param.METHOD);
            String jsonElement = w1.u(G, "d").toString();
            if (f28275k == null) {
                f0();
            }
            String str3 = f28275k;
            String substring = str3.substring(0, str3.length() - 1);
            Map<String, String> d02 = d0(w1.G((String) obj2), 0, (String) null);
            d02.put("config", jsonElement);
            d02.put(Attributes.COUNTRY, str2);
            String str4 = substring + z10;
            if (z11 == null || (!z11.equals("get") && !z11.equals("post"))) {
                z11 = "get";
            }
            if (z11.toLowerCase(Locale.ROOT).equals("get")) {
                f0().s(str4, d02).enqueue(dVar);
            } else {
                f0().g(str4, d02).enqueue(dVar);
            }
        } else {
            a1Var.a((Object) null, (Object) null, new Error(-1, ""));
        }
    }

    public static void v0(@NonNull Map<String, String> map, @NonNull a1 a1Var) {
        f0().p(map).enqueue(new d(a1Var));
    }

    public static void v1(@NonNull o3 o3Var) {
        w1(o3Var, (Map<String, String>) null);
    }

    public static void w1(@NonNull o3 o3Var, @Nullable Map<String, String> map) {
        n0().O1((n1) null, 0);
        JsonObject I = o3Var.I();
        if (map != null) {
            for (Map.Entry next : map.entrySet()) {
                I.addProperty((String) next.getKey(), (String) next.getValue());
            }
        }
        String k10 = o3Var.o().k();
        a3.f30956a.t(r0.class, com.pokerstars.mf.f.UGC, new o0(o3Var, k10));
        if (Y(o3Var)) {
            C1(I, k10, 0);
        } else {
            V();
        }
    }

    public static void x0(@NonNull Map<String, String> map, @NonNull String str, @NonNull a1 a1Var) {
        f0().d(map, str).enqueue(new p(a1Var));
    }

    public static void x1(@NonNull o3 o3Var, @NonNull JsonObject jsonObject) {
        f28270f.f28281c.g(new l0(o3Var, jsonObject));
    }

    public static long y0(@NonNull JsonObject jsonObject) {
        return w1.w(jsonObject, "vId", 0);
    }

    public static void y1(@NonNull n1 n1Var) {
        B1(n1Var, (Map<String, String>) null);
        K1(n1Var, n1Var.b());
    }

    @VisibleForTesting
    public static void z0(@Nullable m1 m1Var, @Nullable Error error, @Nullable JsonObject jsonObject, @Nullable String str, boolean z10) {
        String str2;
        m1 m1Var2 = m1Var;
        JsonObject jsonObject2 = jsonObject;
        String str3 = str;
        Class<r0> cls = r0.class;
        String z11 = w1.z(jsonObject, "content");
        String str4 = "";
        if (error == null) {
            str2 = str4;
        } else {
            str2 = error.getErrStr();
        }
        if (z11 == null) {
            z11 = str2;
        }
        int r10 = w1.r(jsonObject, TtmlNode.ATTR_ID, -3);
        if (r10 == -3 && error != null) {
            r10 = error.getCode();
        }
        int i10 = r10;
        String l10 = o9.n().l(i10);
        if (p1.u(l10)) {
            z11 = l10;
        }
        if (!p1.u(z11)) {
            String valueOf = String.valueOf(i10);
            z11 = Translation.translate("TXTCLI_Internal_Error_XN0_N1XX_Please_ELL", valueOf, "LAUNCH:" + str);
        }
        String str5 = z11;
        String valueOf2 = String.valueOf(i10);
        sd.c.f28159a.w(X(valueOf2), str4, str4, "gameLaunch");
        M1(new td.d(Integer.parseInt(valueOf2), str2));
        h1 R = R(i10);
        boolean z12 = true;
        boolean z13 = false;
        switch (k.f28299a[R.ordinal()]) {
            case 1:
                if (str5 != null) {
                    str4 = str5;
                }
                str5 = p1.l(str4, str3);
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                break;
            case 13:
                str5 = f28270f.f28281c.j(str5, jsonObject);
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                break;
            case 20:
            case 21:
                str5 = D0(m1Var, jsonObject, i10, str, str5, z10);
                break;
            case 22:
                z12 = false;
                z13 = true;
                break;
            default:
                a3.f30956a.i(cls, com.pokerstars.mf.f.UGC, new y(i10, R));
                break;
        }
        z12 = false;
        String t10 = z2.f31909a.t(str5);
        if (!t10.isEmpty()) {
            str5 = t10;
        }
        if (z12) {
            a3 a3Var = a3.f30956a;
            com.pokerstars.mf.f fVar = com.pokerstars.mf.f.UGC;
            a3Var.P(cls, fVar, new z());
            MfRAMService.R1().X5();
            V();
            if (p1.u(str5)) {
                P1(m1Var, str5, i10);
                G0(m1Var, error, jsonObject);
            } else {
                P1(m1Var, str2, i10);
                a3Var.E(fVar, new b0(i10));
            }
        } else if (!z13) {
            if (p1.u(str5)) {
                P1(m1Var, str5, i10);
                a3.f30956a.E(com.pokerstars.mf.f.UGC, new c0(i10, str5));
                G0(m1Var, error, jsonObject);
            } else {
                P1(m1Var, str2, i10);
                a3.f30956a.E(com.pokerstars.mf.f.UGC, new d0(i10));
            }
        }
        V();
    }

    public static void z1(@NonNull Map<String, String> map, @NonNull a1 a1Var) {
        f0().c(map).enqueue(new f(a1Var));
    }

    public void I1(int i10) {
        boolean z10;
        n1 n1Var = this.f28279a;
        if (MfRAMService.R1().B3()) {
            if (n1Var == null || this.f28280b != i10) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                O1((n1) null, 0);
                y1(n1Var);
            }
        }
    }

    @Nullable
    public n1 w0() {
        return this.f28279a;
    }
}

package com.pokerstars.mf;

import android.graphics.Point;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.gms.actions.SearchIntents;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.internal.bind.JsonTreeReader;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonWriter;
import com.pokerstars.casinog.analytics.reporting.MfAppHealthClient;
import com.pokerstars.mpbba.api.components.WebRamFragment;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpsrv.PYRLicense;
import com.pokerstars.mpsrv.mpsrvConstants;
import com.urbanairship.AirshipConfigOptions;
import com.urbanairship.actions.FetchDeviceInfoAction;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import ld.f0;
import ld.q1;
import le.b0;
import le.v0;
import le.w;
import le.z;
import retrofit2.u;
import se.r0;
import tf.a0;
import tf.c0;
import tf.q;
import vf.t;
import we.g0;
import we.p1;
import we.x0;

public class MfLobbyService extends i3<w2> {

    /* renamed from: y  reason: collision with root package name */
    private static MfLobbyService f30729y;

    /* renamed from: c  reason: collision with root package name */
    private final String f30730c;

    /* renamed from: d  reason: collision with root package name */
    private final String f30731d;

    /* renamed from: e  reason: collision with root package name */
    private final String f30732e;

    /* renamed from: f  reason: collision with root package name */
    ArrayList<Runnable> f30733f = new ArrayList<>();
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public le.a f30734g;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    public le.o f30735h;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    public w f30736i;

    /* renamed from: j  reason: collision with root package name */
    protected v0 f30737j;

    /* renamed from: k  reason: collision with root package name */
    protected int f30738k = 0;

    /* renamed from: l  reason: collision with root package name */
    protected int f30739l;

    /* renamed from: m  reason: collision with root package name */
    private le.a f30740m;

    /* renamed from: n  reason: collision with root package name */
    private JsonObject f30741n;
    @Deprecated(since = "Do not access directly, use method instead")

    /* renamed from: o  reason: collision with root package name */
    private JsonObject f30742o;

    /* renamed from: p  reason: collision with root package name */
    private HashSet<Long> f30743p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public int f30744q;

    /* renamed from: r  reason: collision with root package name */
    private int f30745r;

    /* renamed from: s  reason: collision with root package name */
    private int f30746s;

    /* renamed from: t  reason: collision with root package name */
    private String f30747t;

    /* renamed from: u  reason: collision with root package name */
    private uj.b f30748u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f30749v;

    /* renamed from: w  reason: collision with root package name */
    private int f30750w;

    /* renamed from: x  reason: collision with root package name */
    private int f30751x;

    class a extends i3<w2>.a {
        a() {
            super();
        }

        /* renamed from: b */
        public void a(@NonNull w2 w2Var) {
            w2Var.i();
        }
    }

    class b extends i3<w2>.a {
        b() {
            super();
        }

        /* renamed from: b */
        public void a(@NonNull w2 w2Var) {
            w2Var.d();
        }
    }

    class c implements retrofit2.d<JsonObject> {
        c() {
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ String b(u uVar) {
            return "Mf - query.onAuxStateUpdated success: " + uVar.f();
        }

        public void onFailure(@NonNull retrofit2.b<JsonObject> bVar, @NonNull Throwable th2) {
            MfLobbyService.this._jumpStartRequestAuxUpdate();
        }

        public void onResponse(@NonNull retrofit2.b<JsonObject> bVar, @NonNull u<JsonObject> uVar) {
            boolean z10;
            a3.f30956a.e(this, new u2(uVar));
            if (uVar.f()) {
                JsonArray n10 = w1.n(uVar.a(), "data");
                if (n10.size() > 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (we.j.f(z10)) {
                    MfLobbyService.this.n3(w1.K(n10.get(0), MfLobbyService.this.f30744q));
                }
            }
            MfLobbyService.this._jumpStartRequestAuxUpdate();
        }
    }

    class d extends TypeToken<le.o> {
        d() {
        }
    }

    class e extends TypeToken<w> {
        e() {
        }
    }

    class f extends TypeToken<ArrayList<b0>> {
        f() {
        }
    }

    class g implements retrofit2.d<le.o> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f30758a;

        g(String str) {
            this.f30758a = str;
        }

        public void onFailure(@NonNull retrofit2.b<le.o> bVar, @NonNull Throwable th2) {
        }

        public void onResponse(@NonNull retrofit2.b<le.o> bVar, @NonNull u<le.o> uVar) {
            le.o a10;
            if (uVar.f() && (a10 = uVar.a()) != null && a10.c() != null) {
                if (MfLobbyService.this.f30735h == null || !this.f30758a.equalsIgnoreCase(a10.c())) {
                    MfLobbyService.this.f30735h = zf.p.i(a10);
                    MfLobbyService.this.t3();
                }
            }
        }
    }

    class h implements retrofit2.d<w> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f30760a;

        h(String str) {
            this.f30760a = str;
        }

        public void onFailure(@NonNull retrofit2.b<w> bVar, @NonNull Throwable th2) {
            MfLobbyService.this.k2("legalDoc", false, false);
        }

        public void onResponse(@NonNull retrofit2.b<w> bVar, @NonNull u<w> uVar) {
            boolean z10;
            w a10;
            boolean f10 = uVar.f();
            if (!uVar.f() || (a10 = uVar.a()) == null || a10.b() == null || ((MfLobbyService.this.f30736i != null && this.f30760a.equalsIgnoreCase(a10.b())) || a10.a().a() == null)) {
                z10 = false;
            } else {
                MfLobbyService.this.f30736i = a10;
                MfLobbyService.this.s3();
                MfLobbyService.this.M2();
                z10 = true;
            }
            MfLobbyService.this.k2("legalDoc", f10, z10);
        }
    }

    class i implements retrofit2.d<le.a> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f30762a;

        class a extends TypeToken<le.a> {
            a() {
            }
        }

        i(String str) {
            this.f30762a = str;
        }

        public void onFailure(@NonNull retrofit2.b<le.a> bVar, @NonNull Throwable th2) {
            MfLobbyService.this.K2(true);
            MfLobbyService.this.k2("legalDoc", false, false);
        }

        public void onResponse(@NonNull retrofit2.b<le.a> bVar, @NonNull u<le.a> uVar) {
            boolean f10 = uVar.f();
            boolean z10 = false;
            boolean z11 = true;
            if (uVar.f()) {
                le.a a10 = uVar.a();
                if (a10 == null || a10.c() == null || (MfLobbyService.this.f30734g != null && this.f30762a.equalsIgnoreCase(a10.c()))) {
                    MfLobbyService.this.t2(true);
                } else {
                    MfLobbyService.this.f30734g = a10;
                    try {
                        File D = MfLobbyService.this.w0();
                        D.createNewFile();
                        JsonWriter jsonWriter = new JsonWriter(new OutputStreamWriter(new FileOutputStream(D)));
                        new Gson().toJson((Object) MfLobbyService.this.f30734g, new a().getType(), jsonWriter);
                        jsonWriter.close();
                    } catch (Exception unused) {
                        z11 = false;
                    }
                    MfLobbyService.this.e3(false);
                    s1.g();
                    if (MfRAMService.R1().O4()) {
                        t1.f31678a.j();
                    }
                    z10 = z11;
                }
            } else {
                MfLobbyService.this.t2(true);
            }
            MfLobbyService.this.k2("mainDoc", f10, z10);
        }
    }

    class j extends i3<w2>.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f30765b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        j(boolean z10) {
            super();
            this.f30765b = z10;
        }

        /* renamed from: b */
        public void a(@NonNull w2 w2Var) {
            w2Var.g(this.f30765b);
            a3.f30956a.N();
        }
    }

    class k extends i3<w2>.a {
        k() {
            super();
        }

        /* renamed from: b */
        public void a(@NonNull w2 w2Var) {
            w2Var.j();
        }
    }

    class l extends i3<w2>.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ JsonObject f30768b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        l(JsonObject jsonObject) {
            super();
            this.f30768b = jsonObject;
        }

        /* renamed from: b */
        public void a(@NonNull w2 w2Var) {
            w2Var.h(this.f30768b);
        }
    }

    class m extends i3<w2>.a {
        m() {
            super();
        }

        /* renamed from: b */
        public void a(@NonNull w2 w2Var) {
            w2Var.f();
        }
    }

    class n extends i3<w2>.a {
        n() {
            super();
        }

        /* renamed from: b */
        public void a(@NonNull w2 w2Var) {
            w2Var.e();
        }
    }

    public enum o {
        kGRM_MT,
        kGRM_Location,
        kGRM_Both
    }

    public static class p {

        /* renamed from: a  reason: collision with root package name */
        private final float f30772a;

        /* renamed from: b  reason: collision with root package name */
        private final String f30773b;

        p(float f10, @NonNull String str) {
            this.f30772a = f10;
            this.f30773b = str;
        }

        public float a() {
            return this.f30772a;
        }

        @NonNull
        public String b() {
            return this.f30773b;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v7, resolved type: le.v0} */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x00ff, code lost:
        if (r0.isJsonObject() == false) goto L_0x0101;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x015f  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0166  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0171  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x018b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private MfLobbyService() {
        /*
            r11 = this;
            java.lang.Class<com.google.gson.JsonObject> r0 = com.google.gson.JsonObject.class
            r11.<init>()
            r1 = 4
            java.lang.Object[] r2 = new java.lang.Object[r1]
            java.lang.String r3 = "274BABF0F386404F920FED50C572AEE3"
            r4 = 0
            r2[r4] = r3
            tf.q r3 = tf.q.f39879u0
            java.lang.String r5 = r3.o()
            r6 = 1
            r2[r6] = r5
            java.lang.String r5 = com.pokerstars.mf.w.r()
            r7 = 2
            r2[r7] = r5
            int r5 = com.pokerstars.mf.w.q()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r8 = 3
            r2[r8] = r5
            java.lang.String r5 = "_"
            java.lang.String r2 = android.text.TextUtils.join(r5, r2)
            r11.f30730c = r2
            java.lang.Object[] r2 = new java.lang.Object[r1]
            java.lang.String r9 = "C859EC53FE3647959A9CEAC41EFA04E8"
            r2[r4] = r9
            java.lang.String r9 = r3.o()
            r2[r6] = r9
            java.lang.String r9 = com.pokerstars.mf.w.r()
            r2[r7] = r9
            int r9 = com.pokerstars.mf.w.q()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r2[r8] = r9
            java.lang.String r2 = android.text.TextUtils.join(r5, r2)
            r11.f30731d = r2
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r2 = "38988209E6D54921B6A017387E2D5E8D"
            r1[r4] = r2
            java.lang.String r2 = r3.o()
            r1[r6] = r2
            java.lang.String r2 = com.pokerstars.mf.w.r()
            r1[r7] = r2
            int r2 = com.pokerstars.mf.w.q()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1[r8] = r2
            java.lang.String r1 = android.text.TextUtils.join(r5, r1)
            r11.f30732e = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r11.f30733f = r1
            r11.f30738k = r4
            r1 = 0
            r11.f30743p = r1
            r11.f30744q = r4
            r11.f30745r = r4
            r11.f30746s = r4
            java.lang.String r2 = ""
            r11.f30747t = r2
            r11.f30749v = r4
            r2 = 900(0x384, float:1.261E-42)
            r11.f30750w = r2
            r2 = 300(0x12c, float:4.2E-43)
            r11.f30751x = r2
            boolean r2 = com.pokerstars.mf.g.y()
            if (r2 == 0) goto L_0x009d
            r11.x0()
        L_0x009d:
            le.a r2 = r11.f30734g
            if (r2 != 0) goto L_0x0193
            com.google.gson.JsonObject r2 = new com.google.gson.JsonObject
            r2.<init>()
            int r3 = ld.q1.foundation_layouts     // Catch:{ UnsupportedEncodingException -> 0x0133 }
            java.lang.Object r3 = V2(r3, r0)     // Catch:{ UnsupportedEncodingException -> 0x0133 }
            com.google.gson.JsonObject r3 = (com.google.gson.JsonObject) r3     // Catch:{ UnsupportedEncodingException -> 0x0133 }
            if (r3 == 0) goto L_0x00dd
            boolean r5 = r3.isJsonObject()     // Catch:{ UnsupportedEncodingException -> 0x0133 }
            if (r5 == 0) goto L_0x00dd
            int r5 = ld.q1.foundation_layouts_app     // Catch:{ UnsupportedEncodingException -> 0x0133 }
            M(r3, r5)     // Catch:{ UnsupportedEncodingException -> 0x0133 }
            ld.f0 r5 = ld.f0.A0()     // Catch:{ UnsupportedEncodingException -> 0x0133 }
            java.util.List r5 = r5.u0()     // Catch:{ UnsupportedEncodingException -> 0x0133 }
            java.util.Iterator r5 = r5.iterator()     // Catch:{ UnsupportedEncodingException -> 0x0133 }
        L_0x00c7:
            boolean r7 = r5.hasNext()     // Catch:{ UnsupportedEncodingException -> 0x0133 }
            if (r7 == 0) goto L_0x00dd
            java.lang.Object r7 = r5.next()     // Catch:{ UnsupportedEncodingException -> 0x0133 }
            java.lang.Integer r7 = (java.lang.Integer) r7     // Catch:{ UnsupportedEncodingException -> 0x0133 }
            int r7 = r7.intValue()     // Catch:{ UnsupportedEncodingException -> 0x0133 }
            if (r7 == 0) goto L_0x00c7
            M(r3, r7)     // Catch:{ UnsupportedEncodingException -> 0x0133 }
            goto L_0x00c7
        L_0x00dd:
            java.lang.String r5 = "layout"
            r2.add(r5, r3)     // Catch:{ UnsupportedEncodingException -> 0x0133 }
            int r3 = ld.q1.vertical_casino     // Catch:{ UnsupportedEncodingException -> 0x0133 }
            M(r2, r3)     // Catch:{ UnsupportedEncodingException -> 0x0133 }
            int r3 = ld.q1.vertical_poker     // Catch:{ UnsupportedEncodingException -> 0x0133 }
            M(r2, r3)     // Catch:{ UnsupportedEncodingException -> 0x0133 }
            int r3 = ld.q1.config_app     // Catch:{ UnsupportedEncodingException -> 0x0133 }
            M(r2, r3)     // Catch:{ UnsupportedEncodingException -> 0x0133 }
            int r3 = ld.q1.base_stylesheet     // Catch:{ UnsupportedEncodingException -> 0x0133 }
            java.lang.Object r0 = V2(r3, r0)     // Catch:{ UnsupportedEncodingException -> 0x0133 }
            com.google.gson.JsonObject r0 = (com.google.gson.JsonObject) r0     // Catch:{ UnsupportedEncodingException -> 0x0133 }
            if (r0 == 0) goto L_0x0101
            boolean r3 = r0.isJsonObject()     // Catch:{ UnsupportedEncodingException -> 0x012e }
            if (r3 != 0) goto L_0x0107
        L_0x0101:
            com.google.gson.JsonObject r3 = new com.google.gson.JsonObject     // Catch:{ UnsupportedEncodingException -> 0x012e }
            r3.<init>()     // Catch:{ UnsupportedEncodingException -> 0x012e }
            r0 = r3
        L_0x0107:
            int r3 = ld.q1.stylesheets     // Catch:{ UnsupportedEncodingException -> 0x012e }
            M(r0, r3)     // Catch:{ UnsupportedEncodingException -> 0x012e }
            ld.f0 r3 = ld.f0.A0()     // Catch:{ UnsupportedEncodingException -> 0x012e }
            java.util.List r3 = r3.v0()     // Catch:{ UnsupportedEncodingException -> 0x012e }
            java.util.Iterator r3 = r3.iterator()     // Catch:{ UnsupportedEncodingException -> 0x012e }
        L_0x0118:
            boolean r5 = r3.hasNext()     // Catch:{ UnsupportedEncodingException -> 0x012e }
            if (r5 == 0) goto L_0x0140
            java.lang.Object r5 = r3.next()     // Catch:{ UnsupportedEncodingException -> 0x012e }
            java.lang.Integer r5 = (java.lang.Integer) r5     // Catch:{ UnsupportedEncodingException -> 0x012e }
            int r5 = r5.intValue()     // Catch:{ UnsupportedEncodingException -> 0x012e }
            if (r5 == 0) goto L_0x0118
            M(r0, r5)     // Catch:{ UnsupportedEncodingException -> 0x012e }
            goto L_0x0118
        L_0x012e:
            r3 = move-exception
            r10 = r3
            r3 = r0
            r0 = r10
            goto L_0x0135
        L_0x0133:
            r0 = move-exception
            r3 = r2
        L_0x0135:
            com.pokerstars.mf.a3 r5 = com.pokerstars.mf.a3.f30956a
            com.pokerstars.mf.l2 r7 = new com.pokerstars.mf.l2
            r7.<init>(r0)
            r5.e(r11, r7)
            r0 = r3
        L_0x0140:
            le.a r3 = new le.a
            le.z r5 = new le.z
            r5.<init>((com.google.gson.JsonObject) r2)
            le.q0 r2 = new le.q0
            r2.<init>((com.google.gson.JsonObject) r0)
            r3.<init>(r5, r2)
            r11.f30734g = r3
            com.google.gson.JsonObject r0 = r11.t0()
            java.lang.Object[] r2 = new java.lang.Object[r6]
            r2[r4] = r0
            boolean r2 = we.j.e(r2)
            if (r2 == 0) goto L_0x0166
            java.lang.String r2 = "mp4-tiles"
            com.google.gson.JsonObject r0 = com.pokerstars.mf.w1.u(r0, r2)
            goto L_0x0167
        L_0x0166:
            r0 = r1
        L_0x0167:
            java.lang.Object[] r2 = new java.lang.Object[r6]
            r2[r4] = r0
            boolean r2 = we.j.e(r2)
            if (r2 == 0) goto L_0x017f
            com.google.gson.Gson r1 = new com.google.gson.Gson
            r1.<init>()
            java.lang.Class<le.v0> r2 = le.v0.class
            java.lang.Object r0 = r1.fromJson((com.google.gson.JsonElement) r0, r2)
            r1 = r0
            le.v0 r1 = (le.v0) r1
        L_0x017f:
            r11.f30737j = r1
            java.lang.Object[] r0 = new java.lang.Object[r6]
            r0[r4] = r1
            boolean r0 = we.j.e(r0)
            if (r0 == 0) goto L_0x0191
            le.v0 r0 = r11.f30737j
            int r4 = r0.b()
        L_0x0191:
            r11.f30739l = r4
        L_0x0193:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mf.MfLobbyService.<init>():void");
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String A2() {
        return "User is busy with important screen or app is in background -> ACMS auto-refresh is rescheduled";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B2() {
        this.f30746s--;
        if (this.f30733f.size() > 0) {
            P();
        }
        if (this.f30746s > 0) {
            k3();
        }
    }

    @NonNull
    private File D0() {
        return new File(f0.y0().getCacheDir().getPath(), this.f30732e);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String D2() {
        return "Initiating ACMS Documents Download";
    }

    @Nullable
    private w E0() {
        if (!g.y()) {
            return null;
        }
        try {
            return (w) W2(D0(), w.class);
        } catch (Exception unused) {
            return null;
        }
    }

    @NonNull
    private Map<String, String> E1(@NonNull String str, @NonNull String str2) {
        MfRAMService R1 = MfRAMService.R1();
        Point o10 = g0.o();
        String M1 = R1.M1();
        String N1 = R1.N1();
        if (p1.u(N1)) {
            M1 = M1 + "-" + N1;
        }
        String format = new SimpleDateFormat("z", Locale.getDefault()).format(Calendar.getInstance(TimeZone.getTimeZone("GMT"), Locale.getDefault()).getTime());
        HashMap hashMap = new HashMap();
        hashMap.put("license", q.l().o());
        Locale locale = Locale.US;
        hashMap.put("platform", String.format(locale, "android%d", new Object[]{Integer.valueOf(Build.VERSION.SDK_INT)}));
        hashMap.put("appv", w.r());
        hashMap.put("mem", String.valueOf(x0.a()));
        hashMap.put("kind", str2);
        hashMap.put("md5", str);
        hashMap.put("size", String.format(locale, "%1$dx%2$d", new Object[]{Integer.valueOf(o10.x), Integer.valueOf(o10.y)}));
        hashMap.put("language", f0.D0());
        hashMap.put("iso3166", M1);
        hashMap.put("tz", format);
        if (w.t()) {
            hashMap.put("env", "staging");
            a3.f30956a.e(this, new g2("Mf - Staging Enabled! IMPORTANT: This version MUST NOT be deployed to production!"));
            f0.N1("Mf - Staging Enabled! IMPORTANT: This version MUST NOT be deployed to production!", 1);
        }
        if (R1.B3()) {
            hashMap.put("starsid", R1.x2());
        }
        return hashMap;
    }

    @Nullable
    private JsonObject F0() {
        le.o oVar = this.f30735h;
        if (oVar != null) {
            return oVar.b();
        }
        le.o e12 = e1();
        this.f30735h = e12;
        if (e12 != null) {
            return e12.b();
        }
        return null;
    }

    @NonNull
    private File G0() {
        return new File(f0.y0().getCacheDir().getPath(), this.f30731d);
    }

    @NonNull
    private synchronized JsonObject I0(@NonNull String str) {
        if (this.f30741n == null) {
            f3();
        }
        return w1.u(this.f30741n, str);
    }

    @NonNull
    private JsonArray J2(@NonNull JsonArray jsonArray) {
        int i10 = 0;
        if (we.j.e(jsonArray) && jsonArray.size() > 2) {
            JsonArray jsonArray2 = new JsonArray();
            if (!g0.D()) {
                i10 = 2;
            }
            int size = jsonArray.size();
            jsonArray2.add(jsonArray.get(i10 % size));
            jsonArray2.add(jsonArray.get((i10 + 1) % size));
            jsonArray = jsonArray2;
        }
        return w1.H(jsonArray);
    }

    /* access modifiers changed from: private */
    public void K2(boolean z10) {
        f0.M.postDelayed(new r2(this, z10), 125);
    }

    @NonNull
    private synchronized String L0(@NonNull String str, @NonNull String str2) {
        if (this.f30741n == null) {
            f3();
        }
        return w1.O(this.f30741n.get(str), str2);
    }

    private static void M(@NonNull JsonObject jsonObject, int i10) throws UnsupportedEncodingException {
        JsonObject jsonObject2 = (JsonObject) V2(i10, JsonObject.class);
        if (jsonObject2 != null) {
            for (Map.Entry next : jsonObject2.entrySet()) {
                jsonObject.add((String) next.getKey(), (JsonElement) next.getValue());
            }
        }
    }

    @NonNull
    private JsonObject M0() {
        return I0("uuidMapping");
    }

    private void O() {
        uj.b bVar = this.f30748u;
        if (bVar != null && !bVar.isDisposed()) {
            this.f30748u.dispose();
        }
    }

    @NonNull
    private JsonObject Q1() {
        return w1.L(t0().get(FirebaseAnalytics.Event.SEARCH));
    }

    /* access modifiers changed from: private */
    /* renamed from: R2 */
    public void o2(o3 o3Var, long j10) {
        Locale locale = Locale.ROOT;
        sd.a.f("user", ("spin." + z.f31853c.q().getCode()).toLowerCase(locale), p1.C(o3Var.o().k()).toLowerCase(locale), j10);
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x001c A[SYNTHETIC, Splitter:B:14:0x001c] */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static <T> T V2(int r1, @androidx.annotation.NonNull java.lang.Class<T> r2) throws java.io.UnsupportedEncodingException {
        /*
            android.content.Context r0 = ld.f0.y0()
            android.content.res.Resources r0 = r0.getResources()
            java.io.InputStream r1 = r0.openRawResource(r1)     // Catch:{ all -> 0x0018 }
            java.lang.Object r2 = X2(r1, r2)     // Catch:{ all -> 0x0016 }
            if (r1 == 0) goto L_0x0015
            r1.close()     // Catch:{ IOException -> 0x0015 }
        L_0x0015:
            return r2
        L_0x0016:
            r2 = move-exception
            goto L_0x001a
        L_0x0018:
            r2 = move-exception
            r1 = 0
        L_0x001a:
            if (r1 == 0) goto L_0x001f
            r1.close()     // Catch:{ IOException -> 0x001f }
        L_0x001f:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mf.MfLobbyService.V2(int, java.lang.Class):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0014 A[SYNTHETIC, Splitter:B:13:0x0014] */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static <T> T W2(@androidx.annotation.NonNull java.io.File r2, @androidx.annotation.NonNull java.lang.Class<T> r3) throws java.io.UnsupportedEncodingException, java.io.FileNotFoundException {
        /*
            r0 = 0
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch:{ all -> 0x0011 }
            r1.<init>(r2)     // Catch:{ all -> 0x0011 }
            java.lang.Object r2 = X2(r1, r3)     // Catch:{ all -> 0x000e }
            r1.close()     // Catch:{ IOException -> 0x000d }
        L_0x000d:
            return r2
        L_0x000e:
            r2 = move-exception
            r0 = r1
            goto L_0x0012
        L_0x0011:
            r2 = move-exception
        L_0x0012:
            if (r0 == 0) goto L_0x0017
            r0.close()     // Catch:{ IOException -> 0x0017 }
        L_0x0017:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mf.MfLobbyService.W2(java.io.File, java.lang.Class):java.lang.Object");
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(9:3|4|5|6|7|8|9|10|11) */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0016 */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0023 A[SYNTHETIC, Splitter:B:19:0x0023] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x002a A[SYNTHETIC, Splitter:B:23:0x002a] */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static <T> T X2(@androidx.annotation.NonNull java.io.InputStream r3, @androidx.annotation.NonNull java.lang.Class<T> r4) throws java.io.UnsupportedEncodingException {
        /*
            r0 = 0
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch:{ all -> 0x001f }
            java.lang.String r2 = we.p1.r()     // Catch:{ all -> 0x001f }
            r1.<init>(r3, r2)     // Catch:{ all -> 0x001f }
            com.google.gson.stream.JsonReader r3 = new com.google.gson.stream.JsonReader     // Catch:{ all -> 0x001d }
            r3.<init>(r1)     // Catch:{ all -> 0x001d }
            java.lang.Object r4 = com.pokerstars.mf.w1.k(r3, r4)     // Catch:{ all -> 0x001a }
            r3.close()     // Catch:{ IOException -> 0x0016 }
        L_0x0016:
            r1.close()     // Catch:{ IOException -> 0x0019 }
        L_0x0019:
            return r4
        L_0x001a:
            r4 = move-exception
            r0 = r3
            goto L_0x0021
        L_0x001d:
            r4 = move-exception
            goto L_0x0021
        L_0x001f:
            r4 = move-exception
            r1 = r0
        L_0x0021:
            if (r0 == 0) goto L_0x0028
            r0.close()     // Catch:{ IOException -> 0x0027 }
            goto L_0x0028
        L_0x0027:
        L_0x0028:
            if (r1 == 0) goto L_0x002d
            r1.close()     // Catch:{ IOException -> 0x002d }
        L_0x002d:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mf.MfLobbyService.X2(java.io.InputStream, java.lang.Class):java.lang.Object");
    }

    @Nullable
    private JsonElement Y0(@NonNull String str) {
        String str2 = "licenses." + str;
        JsonObject t02 = t0();
        if (we.j.e(t02)) {
            return w1.s(t02, str2);
        }
        return null;
    }

    private void Z() {
        String C = p1.C(this.f30734g.c());
        se.a.a().b(E1(C, "casinoand")).enqueue(new i(C));
    }

    /* access modifiers changed from: private */
    public void _jumpStartRequestAuxUpdate() {
        boolean z10 = true;
        if (1 != this.f30745r) {
            z10 = false;
        }
        we.j.f(z10);
        this.f30745r = 0;
        i3();
    }

    private void a0() {
        String str;
        le.o oVar = this.f30735h;
        if (oVar == null || oVar.c() == null) {
            str = "";
        } else {
            str = this.f30735h.c();
        }
        se.a.a().a(E1(str, "gameloader")).enqueue(new g(str));
    }

    private void b0() {
        String str;
        w wVar = this.f30736i;
        if (wVar == null || wVar.b() == null) {
            str = "";
        } else {
            str = this.f30736i.b();
        }
        se.a.a().c(E1(str, "legal")).enqueue(new h(str));
    }

    /* access modifiers changed from: private */
    public void d3() {
        if (we.j.e(MfRAMService.R1().C1())) {
            r0.f0().k().enqueue(new c());
        } else {
            _jumpStartRequestAuxUpdate();
        }
    }

    @Nullable
    private le.o e1() {
        try {
            return zf.p.i(new le.o(new z((JsonObject) V2(q1.movie_loaders, JsonObject.class)), (String) null));
        } catch (UnsupportedEncodingException e10) {
            d1.f(e10);
            return null;
        }
    }

    @NonNull
    private JsonObject e2(@NonNull String str) {
        String str2;
        JsonObject I0 = I0("tt_altV2");
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1850522255:
                if (str.equals("icnStandard")) {
                    c10 = 0;
                    break;
                }
                break;
            case 1260690641:
                if (str.equals("icnSquare")) {
                    c10 = 1;
                    break;
                }
                break;
            case 1637175175:
                if (str.equals("icnWide")) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                str2 = "2x1";
                break;
            case 1:
                str2 = "1x1";
                break;
            case 2:
                str2 = "16x9";
                break;
            default:
                str2 = null;
                break;
        }
        return w1.L(w1.L(I0.get(str2)).get("mp4"));
    }

    /* access modifiers changed from: private */
    public void e3(boolean z10) {
        this.f30741n = null;
        JsonObject u10 = w1.u(this.f30734g.b().a(), "cfg");
        this.f30742o = u10;
        boolean z11 = true;
        boolean g10 = b2.g(u10, "transformersOptimization", true);
        if (!g10) {
            P();
            zf.p.j(false);
            this.f30740m = this.f30734g;
        }
        z2.f31909a.y();
        this.f30740m = zf.p.h(this.f30734g);
        this.f30742o = null;
        if (!g10) {
            P();
        } else {
            if (this.f30741n != null) {
                z11 = false;
            }
            we.j.g(z11, "Dynamic Transformation called inside static transformation");
        }
        y7.e().l(this.f30740m.e());
        if (MfRAMService.R1().P4()) {
            t.c(I0("poker_config"), I0("poker_styling"));
        }
        if (!z10 && k1.PERSONALIZED_LOBBY_MSG.on()) {
            f0.N1(z2.n("TXTMOB_Creating_your_personalized_lob_ELL"), 0);
        }
        gf.j k10 = ff.a.c().k();
        if (k10 != null) {
            k10.a();
        }
        K2(false);
    }

    @Nullable
    public static JsonElement j2(@Nullable JsonElement jsonElement, @NonNull String str) {
        JsonElement s10 = w1.s(jsonElement, str);
        if (s10 == null) {
            return w1.s(jsonElement, StyleConstants.SpecialSymbols.WILD_CARD);
        }
        return s10;
    }

    private void j3(boolean z10) {
        int i10;
        if (this.f30749v) {
            O();
            if (z10) {
                i10 = this.f30751x;
            } else {
                i10 = this.f30750w;
            }
            a3.f30956a.u(this, new e2(i10));
            this.f30748u = rj.j.n((long) i10, TimeUnit.SECONDS).x(ok.a.b()).q(tj.a.a()).t(new f2(this));
        }
    }

    /* access modifiers changed from: private */
    public void k2(String str, boolean z10, boolean z11) {
        MfAppHealthClient.r(new j2(new td.a(z10, z11, str)));
    }

    private void k3() {
        f0.M.postDelayed(new t2(this), 5000);
    }

    private void m3() {
        JsonElement s10;
        if (g.y() && k1.ACMS_AUTO_REFRESH.on()) {
            this.f30749v = true;
            JsonElement jsonElement = t0().get("acms");
            if (jsonElement != null && (s10 = w1.s(jsonElement, "auto_refresh")) != null) {
                this.f30750w = w1.r(s10, "interval", 900);
                this.f30751x = w1.r(s10, "reschedule", 300);
            }
        }
    }

    @NonNull
    public static MfLobbyService n1() {
        if (f30729y == null) {
            MfLobbyService mfLobbyService = new MfLobbyService();
            f30729y = mfLobbyService;
            mfLobbyService.e3(true);
            f30729y.m3();
        }
        return f30729y;
    }

    /* access modifiers changed from: private */
    public void n3(int i10) {
        if (i10 == this.f30744q) {
            return;
        }
        if (i10 == 1 || i10 == 3) {
            this.f30744q = i10;
            b(new b());
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String p2(float f10, String str) {
        return "Mf - loader desc: " + f10 + ", path: " + str;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String q2(String str) {
        return str;
    }

    @Nullable
    private w r1() {
        w E0 = E0();
        if (E0 != null) {
            return E0;
        }
        try {
            return new w(new z((JsonObject) V2(q1.legal_doc, JsonObject.class)), (String) null);
        } catch (UnsupportedEncodingException e10) {
            d1.f(e10);
            return E0;
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String s2(UnsupportedEncodingException unsupportedEncodingException) {
        return "Mf - Exception fatal: " + unsupportedEncodingException;
    }

    /* access modifiers changed from: private */
    public void s3() {
        try {
            File D0 = D0();
            D0.createNewFile();
            JsonWriter jsonWriter = new JsonWriter(new OutputStreamWriter(new FileOutputStream(D0)));
            new Gson().toJson((Object) this.f30736i, new e().getType(), jsonWriter);
            jsonWriter.close();
        } catch (Exception unused) {
        }
    }

    /* access modifiers changed from: private */
    public void t3() {
        try {
            File G0 = G0();
            G0.createNewFile();
            JsonWriter jsonWriter = new JsonWriter(new OutputStreamWriter(new FileOutputStream(G0)));
            new Gson().toJson((Object) this.f30735h, new d().getType(), jsonWriter);
            jsonWriter.close();
        } catch (Exception unused) {
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u2() {
        b(new n());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v2() {
        b(new m());
    }

    /* access modifiers changed from: private */
    @NonNull
    public File w0() {
        return new File(f0.y0().getCacheDir().getPath(), this.f30730c);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w2(boolean z10) {
        if (!z10) {
            P();
        }
        b(new j(z10));
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:2:0x000e */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void x0() {
        /*
            r2 = this;
            java.io.File r0 = r2.w0()     // Catch:{ Exception -> 0x000e }
            java.lang.Class<le.a> r1 = le.a.class
            java.lang.Object r0 = W2(r0, r1)     // Catch:{ Exception -> 0x000e }
            le.a r0 = (le.a) r0     // Catch:{ Exception -> 0x000e }
            r2.f30734g = r0     // Catch:{ Exception -> 0x000e }
        L_0x000e:
            java.io.File r0 = r2.G0()     // Catch:{ Exception -> 0x001c }
            java.lang.Class<le.o> r1 = le.o.class
            java.lang.Object r0 = W2(r0, r1)     // Catch:{ Exception -> 0x001c }
            le.o r0 = (le.o) r0     // Catch:{ Exception -> 0x001c }
            r2.f30735h = r0     // Catch:{ Exception -> 0x001c }
        L_0x001c:
            le.w r0 = r2.r1()
            r2.f30736i = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mf.MfLobbyService.x0():void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x2(Long l10) throws Exception {
        boolean z10 = !f0.A0().isApplicationResumed();
        if (b2.z() || z10) {
            a3.f30956a.u(this, new i2());
            j3(true);
            return;
        }
        a3.f30956a.u(this, new h2());
        r3();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String y2(int i10) {
        return "Setting ACMS auto-refresh with interval of " + i10 + " sec";
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String z2() {
        return "ACMS auto-refresh - Calling startACMSConfigRefresh()";
    }

    @NonNull
    public JsonArray A0() {
        return o0("games");
    }

    public int A1() {
        return w1.K(w1.L(w1.u(t0(), "my_games")).get("max"), Integer.MAX_VALUE);
    }

    @NonNull
    public JsonObject B0() {
        return I0("l10n");
    }

    @Nullable
    public List<b0> B1(Boolean bool) {
        String str;
        if (g0.F()) {
            str = "navigation-bar-tablet";
        } else {
            str = StyleConstants.StyleNames.NAVIGATION_BAR;
        }
        if (q.l() instanceof a0) {
            if (g0.F()) {
                str = "navigation-bar-tabletV2";
            } else {
                str = "navigation-barV2";
            }
        }
        if (bool.booleanValue()) {
            g3(str);
        }
        return S1(str);
    }

    @NonNull
    public JsonObject C0() {
        return I0(TtmlNode.TAG_LAYOUT);
    }

    @NonNull
    public synchronized JsonArray C1() {
        if (this.f30741n == null) {
            f3();
        }
        return w1.n(this.f30741n, "stackedLayout");
    }

    @Nullable
    public String D1(@NonNull String str) {
        JsonObject u10 = w1.u(t0(), "one-link");
        String f10 = l1.f();
        if (str.equals(tf.b0.F0.o()) && "SC".equals(f10)) {
            if (k1.UNICLIENT_USNJ_CASINO_FIX.on()) {
                str = c0.F0.o();
            }
            f10 = "PS";
        }
        return w1.z(w1.s(u10, f10), str);
    }

    public int E2() {
        return w1.r(J0(new String[0]), "maxNumberOfCasinoGames", 1);
    }

    public JsonObject F1() {
        return I0("deeplinks.pr_hub_links");
    }

    public int F2() {
        return w1.r(J0(new String[0]), "maxNumberOfPokerGames", 3);
    }

    @Nullable
    public JsonObject G1(@Nullable String str) {
        if (str == null) {
            return null;
        }
        String replace = str.replace("poker-", "");
        JsonObject I0 = I0("poker-game-info");
        if (I0.has(replace)) {
            return I0.getAsJsonObject(replace);
        }
        return null;
    }

    public int G2() {
        int i10;
        int i11 = 0;
        int r10 = w1.r(J0(new String[0]), "maxNumberOfTotalGames", 4);
        MfRAMService R1 = MfRAMService.R1();
        if (R1.g3()) {
            i10 = E2();
        } else {
            i10 = 0;
        }
        if (R1.P4()) {
            i11 = F2();
        }
        return Math.min(r10, i10 + i11 + (R1.C4() ? 1 : 0));
    }

    @NonNull
    public synchronized String H0(@NonNull String str, @NonNull String str2) {
        if (this.f30741n == null) {
            f3();
        }
        String z10 = w1.z(this.f30741n, str);
        if (z10 != null) {
            str2 = z10;
        }
        return str2;
    }

    public JsonObject H1() {
        return I0("poker_progressive_plus");
    }

    public long H2() {
        return w1.M(b2.n("plpv2", "threshold"), 100);
    }

    @NonNull
    public String I1() {
        return new Gson().toJson((JsonElement) w1.u(t0(), "promo")).replace("\"true\"", mpsrvConstants.PYRC2LTrue).replace("\"false\"", mpsrvConstants.PYRC2LFalse).replace("\"%s\"", "%s");
    }

    public boolean I2() {
        List<b0> B1 = B1(Boolean.TRUE);
        if (B1 != null) {
            for (int i10 = 0; i10 < B1.size(); i10++) {
                List<le.a0> b10 = B1.get(i10).b();
                if (b10 != null) {
                    for (int i11 = 0; i11 < b10.size(); i11++) {
                        le.a0 a0Var = b10.get(i11);
                        if (a0Var.v() != null && a0Var.v().equals("casinoraces")) {
                            return true;
                        }
                    }
                    continue;
                }
            }
        }
        return false;
    }

    @NonNull
    public synchronized JsonObject J0(@NonNull String... strArr) {
        if (this.f30741n == null) {
            f3();
        }
        return w1.v(this.f30741n, strArr);
    }

    public float J1() {
        return w1.q(w1.u(t0(), "rate_my_app"), "percentGain", 7.5f);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public JsonObject K0() {
        return I0(SearchIntents.EXTRA_QUERY);
    }

    public int K1() {
        return w1.r(w1.u(t0(), "rate_my_app"), "quota", 30);
    }

    public void L() {
        this.f30746s = 3;
        k3();
    }

    public long L1() {
        return w1.w(w1.u(t0(), "rate_my_app"), "totalGain", 250);
    }

    public void L2() {
        f0.M.post(new d2(this));
    }

    @NonNull
    public ArrayList<String> M1() {
        return w1.c(w1.H(w1.t(t0(), "vegas_rtw", l1.f())));
    }

    public void M2() {
        f0.M.post(new k2(this));
    }

    public JsonObject N() {
        return w1.u(w1.u(t0(), "canada_fix"), "rules");
    }

    @NonNull
    public JsonObject N0() {
        return I0("vendor_bmbtn_vpos");
    }

    @NonNull
    public JsonArray N1() {
        return w1.n(t0(), "regulatory");
    }

    /* renamed from: N2 */
    public void t2(boolean z10) {
        f0.M.post(new c2(this, z10));
    }

    public JsonArray O0() {
        return N().getAsJsonArray("gType");
    }

    @Nullable
    public String O1() {
        return w1.z(t0(), "resolveURLRegex");
    }

    public void O2() {
        b(new a());
    }

    @Deprecated
    public synchronized void P() {
        this.f30741n = null;
        this.f30742o = null;
        Iterator<Runnable> it = this.f30733f.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
        this.f30733f.clear();
    }

    @NonNull
    public String P0() {
        String z10 = w1.z(w1.u(t0(), "casinoDisabled"), "banner_language");
        if (z10 != null) {
            return z10;
        }
        return "en";
    }

    public JsonObject P1() {
        return w1.L(w1.u(n1().t0(), "responsibleGamingInfo"));
    }

    public void P2() {
        b(new k());
    }

    public synchronized void Q(Runnable runnable) {
        if (this.f30746s > 0) {
            if (zf.p.g()) {
                this.f30733f.add(runnable);
            }
        }
        P();
        runnable.run();
    }

    public int Q0() {
        return w1.r(w1.u(t0(), "casinoDisabled"), "updateIntervalMax", 10);
    }

    public void Q2() {
        e3(false);
    }

    public int R(int i10) {
        JsonObject jsonObject;
        JsonObject t02 = t0();
        if (we.j.e(t02)) {
            jsonObject = w1.u(t02, "starsWidgetHeight");
        } else {
            jsonObject = null;
        }
        if (!w1.C(jsonObject) || !b2.h("starsWidgetHeight")) {
            return i10;
        }
        int w10 = (int) w1.w(jsonObject, "min", (long) i10);
        return Math.min(Math.max(w10, i10), (int) w1.w(jsonObject, "max", (long) w10));
    }

    public String R0() {
        return w1.z(w1.u(t0(), "casinoDisabled"), "casino-outage-description");
    }

    public String R1() {
        return this.f30747t;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public List<j3> S() {
        j3 h10;
        ArrayList arrayList = new ArrayList();
        if (MfRAMService.R1().O4()) {
            arrayList.add(l3.j());
            Iterator<JsonElement> it = A0().iterator();
            while (it.hasNext()) {
                for (Map.Entry next : w1.L(it.next()).entrySet()) {
                    String str = (String) next.getKey();
                    JsonElement jsonElement = (JsonElement) next.getValue();
                    if (ag.g.a(w1.s(jsonElement, "visibility")) && (h10 = j3.h(str, jsonElement)) != null) {
                        arrayList.add(h10);
                    }
                }
            }
        }
        return arrayList;
    }

    public int S0() {
        return w1.r(w1.u(t0(), "casinoDisabled"), "updateIntervalMin", 1);
    }

    @NonNull
    public List<b0> S1(String str) {
        JsonArray H = w1.H(C0().get(str));
        List<b0> list = (List) w1.k(new JsonTreeReader(H), new f().getType());
        if (list != null) {
            return list;
        }
        return new ArrayList();
    }

    /* access modifiers changed from: package-private */
    public void S2() {
        e3(false);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public List<j3> T() {
        ArrayList arrayList = new ArrayList();
        List<j3> S = S();
        Iterator<JsonElement> it = w1.n(Q1(), "priority").iterator();
        while (it.hasNext()) {
            String N = w1.N(it.next());
            if (p1.u(N)) {
                for (j3 next : S) {
                    if (next.a().equals(N)) {
                        arrayList.add(next);
                    }
                }
            }
        }
        return arrayList;
    }

    public int T0() {
        return w1.r(t0(), "casino_tags_limit", 1);
    }

    @NonNull
    public String T1(@NonNull String str) {
        return p1.E(w1.z(w1.u(t0(), "sumSub"), "tokenPath"), str);
    }

    /* access modifiers changed from: package-private */
    public void T2() {
        e3(false);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public List<j3> U() {
        ArrayList arrayList = new ArrayList();
        List<j3> S = S();
        Iterator<JsonElement> it = w1.n(Q1(), "sticky").iterator();
        while (it.hasNext()) {
            String N = w1.N(it.next());
            if (p1.u(N)) {
                for (j3 next : S) {
                    if (next.a().equals(N)) {
                        arrayList.add(next);
                    }
                }
            }
        }
        return arrayList;
    }

    @NonNull
    public List<String> U0() {
        ArrayList arrayList = new ArrayList();
        if (MfRAMService.R1().O4()) {
            arrayList.add("free_spin_bonuses");
            Iterator<JsonElement> it = A0().iterator();
            while (it.hasNext()) {
                for (Map.Entry<String, JsonElement> key : w1.L(it.next()).entrySet()) {
                    arrayList.add((String) key.getKey());
                }
            }
        }
        return arrayList;
    }

    public int U1() {
        return w1.r(t0(), "sumSub.retryNumber", 0);
    }

    public boolean U2() {
        return w1.p(t0(), "lm-pending-games", false);
    }

    public String V() {
        return p1.E(w1.z(w1.u(t0(), "deep_touch_info"), "root"), "https://deep-info-client-staging.firebaseapp.com/");
    }

    @Nullable
    public String V0(@NonNull String str) {
        return w1.N(B0().get(str));
    }

    public String V1() {
        return w1.z(f0(), "webTag");
    }

    /* access modifiers changed from: package-private */
    public String W() {
        String A = w1.A(t0(), "acms", "endpoint");
        if (p1.u(A)) {
            return A;
        }
        return "https://acms.acms-flutter.com/content/v1/doc";
    }

    @NonNull
    public String W0() {
        String z10 = w1.z(t0(), "cdnBuildNumber");
        return z10 == null ? IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE : z10;
    }

    public int W1() {
        return w1.r(t0(), "tourney-push.threshold", 900) * 1000;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public String X() {
        return w1.z(t0(), "ngc_cmt");
    }

    @Nullable
    public String X0(String str) {
        return w1.N(w1.s(t0(), str));
    }

    public int X1() {
        return w1.r(t0(), "tourney-push.trigger", 60) * 1000;
    }

    public void Y(@NonNull o3 o3Var, long j10) {
        f0.M.postDelayed(new q2(this, o3Var, j10), 1250);
    }

    public u9 Y1() {
        return new u9(t0());
    }

    public float Y2() {
        return w1.q(t0(), "pin-effects.pinCollapsingDuration", 0.5f);
    }

    @Nullable
    public String Z0() {
        return w1.z(t0(), "elapsedPlayedTime");
    }

    @NonNull
    public String Z1() {
        return p1.E(w1.z(w1.u(t0(), "snowplow"), "databricks-endpoint"), "com-starsgroup-qa1.collector.snplow.net");
    }

    public String Z2() {
        return w1.O(b2.n("plpv2", "zone"), "POKERSTARSCASINONGTOPV2");
    }

    public String a1(String str) {
        return w1.z(w1.L(w1.u(f0(), "extendedErrorDescriptions")), str);
    }

    @NonNull
    public String a2() {
        return p1.E(w1.z(w1.u(t0(), "snowplow"), "prod-endpoint"), "com-starsgroup-prod1.collector.snplow.net");
    }

    @NonNull
    public String a3() {
        if (MfRAMService.R1().P3()) {
            return "rows_poker_home";
        }
        return L0("rows_poker_home", "rows_poker_home");
    }

    @Nullable
    public String b1() {
        return w1.z(n1().h2("new_games"), "uri");
    }

    public float b2() {
        return w1.q(w1.u(t0(), "snowplow"), "detailsHandlerCleanupDelay", 2.5f);
    }

    @Nullable
    public String[] b3(@NonNull String str) {
        String str2;
        if (MfRAMService.R1().P3()) {
            str2 = "play";
        } else {
            str2 = "real";
        }
        return w1.y(I0("native_poker"), str2, str);
    }

    public void c0(@NonNull JsonObject jsonObject) {
        b(new l(jsonObject));
    }

    @Nullable
    public String c1() {
        return w1.z(n1().h2("fsb_use_prompt"), "uri");
    }

    @NonNull
    public String c2() {
        return p1.E(w1.z(w1.u(t0(), "snowplow"), "kibana-endpoint"), "com-starsgroup-prod1.mini.snplow.net");
    }

    public int c3() {
        return w1.r(I0("native_poker"), "slider_threshold", 12);
    }

    /* JADX WARNING: Removed duplicated region for block: B:36:0x00b9  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00c0  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00a6 A[EDGE_INSN: B:45:0x00a6->B:30:0x00a6 ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int d0(boolean r18, @androidx.annotation.NonNull com.pokerstars.mf.o3 r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = 1
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r2 = 0
            r1[r2] = r19
            boolean r1 = we.j.e(r1)
            if (r1 == 0) goto L_0x00de
            long r3 = r19.G()
            com.google.gson.JsonObject r1 = r17.N0()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            com.google.gson.JsonObject r1 = com.pokerstars.mf.w1.u(r1, r3)
            boolean r3 = com.pokerstars.mf.w1.C(r1)
            if (r3 == 0) goto L_0x00de
            java.lang.String r3 = r19.E()
            java.lang.String r3 = we.p1.C(r3)
            java.lang.String r3 = com.pokerstars.mf.o3.U(r3)
            boolean r4 = we.p1.u(r3)
            r5 = 0
            if (r4 == 0) goto L_0x003c
            com.google.gson.JsonElement r3 = com.pokerstars.mf.w1.s(r1, r3)
            goto L_0x003d
        L_0x003c:
            r3 = r5
        L_0x003d:
            if (r3 != 0) goto L_0x00c1
            long r6 = r19.H()
            r8 = 0
            int r4 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r4 == 0) goto L_0x00b6
            java.lang.String r3 = "vType"
            com.google.gson.JsonObject r3 = com.pokerstars.mf.w1.u(r1, r3)
            boolean r4 = com.pokerstars.mf.w1.C(r3)
            if (r4 == 0) goto L_0x00b6
            java.lang.String r4 = "ar"
            com.google.gson.JsonArray r4 = com.pokerstars.mf.w1.n(r3, r4)
            java.util.Iterator r4 = r4.iterator()
            r10 = r5
        L_0x0060:
            boolean r11 = r4.hasNext()
            if (r11 == 0) goto L_0x00a6
            java.lang.Object r11 = r4.next()
            com.google.gson.JsonElement r11 = (com.google.gson.JsonElement) r11
            boolean r12 = com.pokerstars.mf.w1.B(r11)
            if (r12 == 0) goto L_0x009b
            com.google.gson.JsonArray r12 = r11.getAsJsonArray()
            com.google.gson.JsonArray r12 = r0.J2(r12)
            com.google.gson.JsonElement r13 = com.pokerstars.mf.w1.i(r12)
            long r13 = com.pokerstars.mf.w1.M(r13, r8)
            com.google.gson.JsonElement r12 = com.pokerstars.mf.w1.E(r12)
            long r15 = com.pokerstars.mf.w1.M(r12, r13)
            int r12 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
            if (r12 <= 0) goto L_0x00a4
            int r12 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r12 >= 0) goto L_0x00a4
            int r12 = (r6 > r13 ? 1 : (r6 == r13 ? 0 : -1))
            if (r12 < 0) goto L_0x00a4
            int r12 = (r6 > r15 ? 1 : (r6 == r15 ? 0 : -1))
            if (r12 > 0) goto L_0x00a4
            goto L_0x00a3
        L_0x009b:
            long r12 = com.pokerstars.mf.w1.M(r11, r8)
            int r14 = (r12 > r6 ? 1 : (r12 == r6 ? 0 : -1))
            if (r14 != 0) goto L_0x00a4
        L_0x00a3:
            r10 = r11
        L_0x00a4:
            if (r10 == 0) goto L_0x0060
        L_0x00a6:
            if (r10 == 0) goto L_0x00b6
            java.lang.String r4 = "d"
            com.google.gson.JsonElement r3 = com.pokerstars.mf.w1.s(r3, r4)
            boolean r4 = com.pokerstars.mf.w1.B(r3)
            if (r4 != 0) goto L_0x00b5
            goto L_0x00b7
        L_0x00b5:
            r1 = r5
        L_0x00b6:
            r5 = r3
        L_0x00b7:
            if (r1 == 0) goto L_0x00c0
            java.lang.String r3 = "*"
            com.google.gson.JsonElement r3 = com.pokerstars.mf.w1.s(r1, r3)
            goto L_0x00c1
        L_0x00c0:
            r3 = r5
        L_0x00c1:
            boolean r1 = com.pokerstars.mf.w1.B(r3)
            if (r1 == 0) goto L_0x00de
            com.google.gson.JsonArray r1 = com.pokerstars.mf.w1.H(r3)
            com.google.gson.JsonArray r1 = r0.J2(r1)
            if (r18 == 0) goto L_0x00d6
            com.google.gson.JsonElement r1 = com.pokerstars.mf.w1.i(r1)
            goto L_0x00da
        L_0x00d6:
            com.google.gson.JsonElement r1 = com.pokerstars.mf.w1.E(r1)
        L_0x00da:
            int r2 = com.pokerstars.mf.w1.K(r1, r2)
        L_0x00de:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mf.MfLobbyService.d0(boolean, com.pokerstars.mf.o3):int");
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public String d1(long j10, @Nullable String str) {
        String N = w1.N(M0().get(str));
        if (p1.u(N)) {
            return N;
        }
        for (Map.Entry next : y0().entrySet()) {
            Iterator<JsonElement> it = w1.H((JsonElement) next.getValue()).iterator();
            while (true) {
                if (it.hasNext()) {
                    if (w1.M(it.next(), -1) == j10) {
                        return (String) next.getKey();
                    }
                }
            }
        }
        if (y0().has("slots")) {
            return "slots";
        }
        return null;
    }

    public long d2() {
        return w1.w(w1.u(t0(), "snowplow"), "timeoutInMinutes", 10);
    }

    @Nullable
    public j3 e0(@NonNull String str) {
        for (j3 next : S()) {
            if (next.a().equalsIgnoreCase(str)) {
                return next;
            }
        }
        return null;
    }

    public JsonObject f0() {
        return w1.L(w1.u(n1().t0(), "dialogAamsErrorExtendedInfo"));
    }

    public String f1() {
        return w1.z(t0(), "help_center_resolver_tag");
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public String f2(String str, @NonNull String str2) {
        return w1.N(e2(str2).get(str));
    }

    public synchronized void f3() {
        le.a aVar = this.f30740m;
        if (aVar != null) {
            JsonObject f10 = w1.f(aVar.b().a());
            this.f30741n = f10;
            zf.p.k(w1.u(f10, "dyn"), true, false);
            zf.p.k(w1.u(f10, "cfg"), true, false);
            zf.p.k(f10, true, false);
            zf.p.m(f10);
        } else {
            le.a aVar2 = this.f30734g;
            if (aVar2 != null) {
                this.f30741n = aVar2.b().a();
            }
        }
    }

    public String g0() {
        return w1.z(t0(), "anj_contact_url");
    }

    @NonNull
    public Map<String, String> g1() {
        HashMap hashMap = new HashMap();
        JsonObject asJsonObject = t0().getAsJsonObject("i18n");
        if (we.j.e(asJsonObject)) {
            hashMap.putAll(w1.x(asJsonObject.get(StyleConstants.SpecialSymbols.WILD_CARD)));
            if (MfRAMService.R1().a7()) {
                hashMap.putAll(w1.x(w1.t(asJsonObject, "brand", "VS")));
            }
            hashMap.putAll(w1.x(asJsonObject.get(q.l().o())));
        }
        return hashMap;
    }

    /* access modifiers changed from: package-private */
    public ArrayList<String> g2(@NonNull String str) {
        Iterator<JsonElement> it = A0().iterator();
        JsonArray jsonArray = null;
        JsonObject jsonObject = null;
        while (it.hasNext()) {
            JsonElement next = it.next();
            if (next.getAsJsonObject().has(str)) {
                jsonObject = w1.L(w1.L(next).get(str));
            }
        }
        if (w1.C(jsonObject)) {
            jsonArray = w1.n(jsonObject, "data");
        }
        return w1.c(jsonArray);
    }

    public synchronized void g3(String str) {
        JsonArray asJsonArray;
        if (this.f30740m != null) {
            JsonObject jsonObject = this.f30741n;
            if (jsonObject != null) {
                if (jsonObject.has(TtmlNode.TAG_LAYOUT)) {
                    JsonObject a10 = this.f30740m.b().a();
                    if (!(a10 == null || (asJsonArray = a10.getAsJsonObject(TtmlNode.TAG_LAYOUT).getAsJsonArray(str)) == null)) {
                        JsonArray e10 = w1.e(asJsonArray);
                        JsonObject jsonObject2 = new JsonObject();
                        jsonObject2.add(str, e10);
                        zf.p.k(jsonObject2, true, false);
                        JsonObject jsonObject3 = this.f30741n;
                        if (jsonObject3 != null) {
                            jsonObject3.getAsJsonObject(TtmlNode.TAG_LAYOUT).add(str, e10);
                        }
                    }
                }
            }
            f3();
        }
    }

    public long h0() {
        float f10;
        if (l1.j()) {
            f10 = 20.0f;
        } else {
            f10 = 10.0f;
        }
        return (long) Math.floor((double) (Math.max(0.0f, w1.q(I0("cfg"), "auto_logout", f10)) * 60.0f * 1000.0f));
    }

    public String h1(String str) {
        return p1.E(w1.z(w1.u(t0(), "IDP"), "endpoint"), str);
    }

    @NonNull
    public JsonObject h2(@NonNull String str) {
        return w1.u(I0("web-popup"), str);
    }

    public synchronized void h3(@Nullable String str) {
        JsonObject jsonObject;
        JsonArray asJsonArray;
        if (this.f30740m != null) {
            if (!(str == null || (jsonObject = this.f30741n) == null)) {
                if (jsonObject.has(str)) {
                    JsonObject a10 = this.f30740m.b().a();
                    if (!(a10 == null || (asJsonArray = a10.getAsJsonArray(str)) == null)) {
                        JsonArray e10 = w1.e(asJsonArray);
                        JsonObject jsonObject2 = new JsonObject();
                        jsonObject2.add(str, e10);
                        zf.p.k(jsonObject2, true, false);
                        this.f30741n.add(str, e10);
                    }
                }
            }
            f3();
        }
    }

    public int i0() {
        return this.f30744q;
    }

    public String i1(String str) {
        return p1.E(w1.z(w1.u(t0(), "IDP"), mpsrvConstants.PYRInfoParamPath), str);
    }

    public String i2(String str) {
        String A = w1.A(w1.s(t0(), "webviewCASCodes"), "errors", str);
        if (p1.u(A)) {
            return A;
        }
        return str;
    }

    public void i3() {
        if (MfRAMService.R1().O4()) {
            int i10 = this.f30745r;
            int i11 = i10 + 1;
            this.f30745r = i11;
            if (i10 != 0) {
                this.f30745r = i11 - 1;
            } else if (f0.A0().w0() == 0) {
                f0.M.postDelayed(new m2(this), (long) j0());
            } else {
                f0.M.postDelayed(new n2(this), 1000);
            }
        }
    }

    public int j0() {
        return w1.r(t0(), "casino-aux-state.time", 10) * 1000;
    }

    public Long j1(Long l10) {
        return Long.valueOf(w1.w(t0(), "IDP.refreshOffset", l10.longValue()));
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public String k0() {
        return w1.O(w1.s(t0(), "avatar_service"), "https://res.ps.im/psutils/mvc/avatar/");
    }

    @NonNull
    public String k1(@NonNull o3 o3Var, int i10) {
        boolean z10 = true;
        if (!(i10 == 1 || i10 == 2 || i10 == 0)) {
            z10 = false;
        }
        we.j.f(z10);
        return p1.C(o3Var.o().c(i10));
    }

    public JsonObject l0() {
        return I0("poker_branded_lobbies");
    }

    public long l1() {
        return w1.w(t0(), "tourn_in_play_players_list_updates_delay", 1000);
    }

    /* access modifiers changed from: protected */
    public boolean l2(String str, String str2) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH.mm", Locale.getDefault());
        try {
            Date parse = simpleDateFormat.parse(str);
            Date parse2 = simpleDateFormat.parse(str2);
            Date parse3 = simpleDateFormat.parse(Calendar.getInstance().get(11) + "." + Calendar.getInstance().get(12));
            if (!parse3.before(parse2) || !parse3.after(parse)) {
                return false;
            }
            return true;
        } catch (ParseException e10) {
            if (!a3.f30957b) {
                return false;
            }
            e10.printStackTrace();
            return false;
        }
    }

    public WebRamFragment l3(String str, JsonObject jsonObject) {
        return new p002if.a().d(str, jsonObject, t0());
    }

    public String m0(String str) {
        String z10 = w1.z(w1.u(t0().get(AirshipConfigOptions.FEATURE_ANALYTICS), "screen"), str.replace(".", "-"));
        if (z10 != null) {
            str = z10;
        }
        return str.replace("sn.", "");
    }

    public long m1() {
        return w1.w(t0(), "tourn_in_play_updates_delay", 1000);
    }

    public int m2() {
        return w1.r(t0(), "ppp-info-data.players", 4);
    }

    public List<String> n0() {
        return w1.c(w1.n(w1.u(t0(), "with-poker-portrait"), "buttons-priority"));
    }

    public String n2() {
        return p1.E(w1.z(t0(), "ppp-info-data.target"), "$100.00");
    }

    @NonNull
    public synchronized JsonArray o0(@NonNull String str) {
        if (this.f30741n == null) {
            f3();
        }
        return w1.n(this.f30741n, str);
    }

    @NonNull
    public String o1() {
        return p1.E(w1.z(I0("cfg"), "jackpot_must_go_url"), "");
    }

    public void o3(String str) {
        this.f30747t = str;
    }

    @NonNull
    public synchronized JsonArray p0(@NonNull String... strArr) {
        if (this.f30741n == null) {
            f3();
        }
        return w1.o(this.f30741n, strArr);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public String p1() {
        return p1.C(w1.z(J0("cfg", FetchDeviceInfoAction.TAGS_KEY), "adult"));
    }

    public boolean p3() {
        if (jf.l.j0().v() || !k1.ONE_TRUST.on()) {
            we.z.b(new p2());
            return false;
        }
        gf.j k10 = ff.a.c().k();
        if (k10 != null) {
            return k10.f();
        }
        return false;
    }

    @NonNull
    public JsonObject q0() {
        return I0(mpsrvConstants.PYRErrorContextBdua);
    }

    @Nullable
    public w q1() {
        if (this.f30736i == null) {
            this.f30736i = r1();
        }
        return this.f30736i;
    }

    @Nullable
    public String q3() {
        return w1.z(n1().h2("sports_na"), "uri");
    }

    @NonNull
    public JsonArray r0() {
        return o0("category_casino_filters");
    }

    public void r3() {
        if (!g.y()) {
            K2(true);
        } else {
            a3.f30956a.t(this, f.ACMS, new s2());
            j3(false);
            Z();
        }
        if (MfRAMService.R1().O4() && MfRAMService.R1().B3()) {
            y3();
        }
    }

    @NonNull
    public JsonArray s0() {
        return o0("casino_game_category_legal_footers");
    }

    @Nullable
    public JsonObject s1() {
        w q12 = q1();
        if (q12 == null || q12.a().a() == null) {
            return null;
        }
        JsonObject deepCopy = q12.a().a().deepCopy();
        zf.p.k(deepCopy, true, true);
        String o10 = q.l().o();
        if (deepCopy.has(o10)) {
            return w1.u(deepCopy, o10);
        }
        return null;
    }

    @NonNull
    public synchronized JsonObject t0() {
        if (this.f30742o == null) {
            this.f30742o = I0("cfg");
        }
        return this.f30742o;
    }

    public PYRLicense t1(@NonNull String str, @Nullable String str2) {
        String C = p1.C(str);
        Locale locale = Locale.ROOT;
        String upperCase = C.toUpperCase(locale);
        String upperCase2 = p1.C(str2).toUpperCase(locale);
        PYRLicense pYRLicense = PYRLicense.PYRL_NONE;
        JsonElement Y0 = Y0(upperCase);
        String N = w1.N(Y0);
        if (N == null && w1.C(Y0)) {
            JsonObject L = w1.L(Y0);
            if (!TextUtils.isEmpty(upperCase) && (N = w1.z(L, upperCase2)) == null) {
                N = w1.z(L, StyleConstants.SpecialSymbols.WILD_CARD);
            }
        }
        if (TextUtils.isEmpty(N)) {
            return pYRLicense;
        }
        return PYRLicense.valueOf("PYRL_" + N);
    }

    @NonNull
    public JsonObject u0() {
        return w1.u(t0(), "tier1-countries");
    }

    public JsonObject u1() {
        return w1.u(t0(), "licenses");
    }

    public boolean u3() {
        String str;
        List<b0> S1 = S1("pkr-lobby-menu");
        for (int i10 = 0; i10 < S1.size(); i10++) {
            List<le.a0> b10 = S1.get(i10).b();
            if (b10 != null) {
                for (int i11 = 0; i11 < b10.size(); i11++) {
                    le.a0 a0Var = b10.get(i11);
                    if (a0Var == null || a0Var.a() == null) {
                        str = null;
                    } else {
                        str = a0Var.a().c();
                    }
                    if ("sn.casinoraces".equals(str) && a0Var.g()) {
                        return true;
                    }
                }
                continue;
            }
        }
        return false;
    }

    @NonNull
    public JsonObject v0() {
        return I0("deeplinks");
    }

    @NonNull
    public p v1(JsonObject jsonObject, boolean z10, boolean z11) {
        JsonObject F0 = F0();
        JsonObject jsonObject2 = new JsonObject();
        if (!(F0 == null || F0.size() == 0)) {
            String lowerCase = r0.k0(jsonObject).toLowerCase(Locale.US);
            if (p1.u(lowerCase)) {
                if (!z11) {
                    JsonObject u10 = w1.u(F0, o3.d(lowerCase));
                    if (u10.size() == 0) {
                        u10 = l0.f31316a.b(F0, jsonObject);
                    }
                    if (z10) {
                        u10 = w1.u(u10, "portrait");
                    }
                    jsonObject2 = u10;
                }
                if (!p1.u(w1.z(jsonObject2, "uri"))) {
                    jsonObject2 = w1.u(w1.L(F0), r0.S(r0.e0(jsonObject)));
                    if (z10) {
                        jsonObject2 = w1.u(jsonObject2, "portrait");
                    }
                }
            }
        }
        float q10 = w1.q(jsonObject2, "duration", 4.0f);
        String z12 = w1.z(jsonObject2, "uri");
        a3.f30956a.e(this, new o2(q10, z12));
        return new p(q10, p1.C(z12));
    }

    public float v3() {
        return w1.q(t0(), "table_swipe.threshold", 300.0f);
    }

    @Nullable
    public String w1(String str, String str2) {
        return w1.z(w1.u(w1.u(t0(), str2), "licences"), str);
    }

    public float w3() {
        return w1.q(t0(), "table_swipe.velocityThreshold", 300.0f);
    }

    @Nullable
    public String x1(@NonNull q qVar) {
        String o10 = qVar.o();
        return w1.A(t0(), "migration", o10);
    }

    public void x3(JsonObject jsonObject) {
        this.f30742o = jsonObject;
    }

    @NonNull
    public JsonObject y0() {
        return I0("gTypeMapping");
    }

    @Nullable
    public String y1(@NonNull q qVar, @NonNull String str) {
        String o10 = qVar.o();
        return w1.A(n1().h2(str), "migration", o10);
    }

    public void y3() {
        if (this.f30735h == null) {
            this.f30735h = e1();
        }
        if (g.y()) {
            a0();
        }
    }

    @NonNull
    public JsonObject z0() {
        return I0("classifications");
    }

    public int z1(int i10) {
        return w1.r(t0(), "webViewSettings.minChromiumVersionForHwAcceleration", i10);
    }

    public void z3() {
        if (this.f30736i == null) {
            this.f30736i = r1();
        }
        if (g.y()) {
            b0();
        }
    }
}

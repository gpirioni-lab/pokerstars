package com.pokerstars.mf;

import com.google.android.exoplayer2.DefaultLoadControl;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.urbanairship.actions.FetchDeviceInfoAction;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.m;
import tf.q;
import we.h;
import we.j;
import we.n0;
import we.p1;

public final class m3 {
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public static final a f31367j = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final JsonObject f31368a;

    /* renamed from: b  reason: collision with root package name */
    private String f31369b;

    /* renamed from: c  reason: collision with root package name */
    private final String f31370c;

    /* renamed from: d  reason: collision with root package name */
    private final JsonElement f31371d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final List<o3> f31372e = new LinkedList();

    /* renamed from: f  reason: collision with root package name */
    private int f31373f;

    /* renamed from: g  reason: collision with root package name */
    private final JsonElement f31374g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final m f31375h = o.a(new c(this));
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final m f31376i = o.a(new b(this));

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static final class b extends t implements Function0<HashSet<s3>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ m3 f31377l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(m3 m3Var) {
            super(0);
            this.f31377l = m3Var;
        }

        @NotNull
        /* renamed from: b */
        public final HashSet<s3> invoke() {
            HashSet<s3> hashSet = new HashSet<>();
            for (JsonElement a10 : w1.n(this.f31377l.g(), FetchDeviceInfoAction.TAGS_KEY)) {
                s3 a11 = s3.f31650c.a(a10);
                if (a11 != null) {
                    hashSet.add(a11);
                }
            }
            return hashSet;
        }
    }

    static final class c extends t implements Function0<HashSet<String>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ m3 f31378l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(m3 m3Var) {
            super(0);
            this.f31378l = m3Var;
        }

        @NotNull
        /* renamed from: b */
        public final HashSet<String> invoke() {
            HashSet<String> hashSet = new HashSet<>();
            for (JsonElement N : w1.n(this.f31378l.g(), FetchDeviceInfoAction.TAGS_KEY)) {
                String N2 = w1.N(N);
                if (N2 != null) {
                    hashSet.add(N2);
                }
            }
            return hashSet;
        }
    }

    public m3(JsonObject jsonObject) {
        this.f31368a = jsonObject;
        this.f31370c = w1.z(jsonObject, "vName");
        this.f31371d = w1.u(jsonObject, "images");
        this.f31374g = w1.u(jsonObject, "statusMeta");
        this.f31373f = w1.r(jsonObject, "numOf", 0);
        Iterator<JsonElement> it = w1.n(jsonObject, TtmlNode.TAG_TT).iterator();
        while (it.hasNext()) {
            JsonElement next = it.next();
            if (j.f(next.isJsonObject()) && this.f31368a != null) {
                o3 o3Var = new o3(this, this.f31368a, w1.L(next));
                this.f31369b = w1.z(next, "ttRName");
                this.f31372e.add(o3Var);
            }
        }
    }

    private final String b(int i10) {
        Class<m3> cls = m3.class;
        String str = "icnStandard";
        if (i10 != 0) {
            if (i10 == 1) {
                str = "icnSquare";
            } else if (i10 == 2) {
                str = "icnWide";
            } else if (i10 == 3) {
                str = "icnPoster";
            } else if (i10 != 4) {
                h.w("An Invalid Aspect Ration is given", cls.getSimpleName(), (String) null);
            } else {
                str = "icnLive";
            }
        }
        if (r.E(str)) {
            h.w("ImgKey is BLANK", cls.getSimpleName(), (String) null);
        }
        return str;
    }

    private final Set<s3> f() {
        return (Set) this.f31376i.getValue();
    }

    private final String h(int i10) {
        String C = p1.C(w1.z(this.f31368a, "img"));
        String b10 = b(i10);
        String o10 = o(b10);
        if (!p1.u(o10) && !Intrinsics.a("icnStandard", b10)) {
            o10 = o("icnStandard");
        }
        if (!p1.u(o10) && !Intrinsics.a("icnSquare", b10)) {
            o10 = o("icnSquare");
        }
        if (!p1.u(o10) && !Intrinsics.a("icnWide", b10)) {
            o10 = o("icnWide");
        }
        if (p1.u(o10)) {
            C = o10;
        }
        return n0.d(p1.C(C), "https");
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0055  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x005a  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0061  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.String o(java.lang.String r5) {
        /*
            r4 = this;
            com.google.gson.JsonObject r0 = new com.google.gson.JsonObject
            r0.<init>()
            com.pokerstars.mf.k1 r1 = com.pokerstars.mf.k1.IMGS_CASINO_SUPPORT
            boolean r1 = r1.on()
            if (r1 == 0) goto L_0x0015
            com.google.gson.JsonObject r0 = r4.f31368a
            java.lang.String r1 = "imgs"
            com.google.gson.JsonObject r0 = com.pokerstars.mf.w1.u(r0, r1)
        L_0x0015:
            int r1 = r0.size()
            if (r1 != 0) goto L_0x0023
            com.google.gson.JsonObject r0 = r4.f31368a
            java.lang.String r1 = "images"
            com.google.gson.JsonObject r0 = com.pokerstars.mf.w1.u(r0, r1)
        L_0x0023:
            int r1 = r0.size()
            r2 = 0
            if (r1 <= 0) goto L_0x00a7
            com.google.gson.JsonElement r5 = com.pokerstars.mf.w1.s(r0, r5)
            if (r5 == 0) goto L_0x004b
            boolean r0 = r5.isJsonPrimitive()
            if (r0 == 0) goto L_0x003f
            com.google.gson.JsonArray r0 = new com.google.gson.JsonArray
            r0.<init>()
            r0.add((com.google.gson.JsonElement) r5)
            goto L_0x004c
        L_0x003f:
            boolean r0 = r5.isJsonArray()
            if (r0 == 0) goto L_0x004b
            com.google.gson.JsonArray r5 = com.pokerstars.mf.w1.H(r5)
            r0 = r5
            goto L_0x004c
        L_0x004b:
            r0 = r2
        L_0x004c:
            r5 = 0
            if (r0 == 0) goto L_0x005a
            int r1 = r0.size()
            if (r1 <= 0) goto L_0x005a
            com.google.gson.JsonElement r0 = r0.get(r5)
            goto L_0x005b
        L_0x005a:
            r0 = r2
        L_0x005b:
            java.lang.String r0 = com.pokerstars.mf.w1.N(r0)
            if (r0 == 0) goto L_0x00a6
            int r1 = r0.length()
            if (r1 != 0) goto L_0x0069
            r1 = 1
            goto L_0x006a
        L_0x0069:
            r1 = 0
        L_0x006a:
            if (r1 != 0) goto L_0x00a6
            java.lang.String r1 = "&"
            r3 = 2
            boolean r1 = kotlin.text.r.R(r0, r1, r5, r3, r2)
            if (r1 != 0) goto L_0x00a6
            java.lang.String r1 = "//"
            boolean r1 = kotlin.text.r.R(r0, r1, r5, r3, r2)
            if (r1 != 0) goto L_0x00a6
            java.lang.String r1 = "http"
            boolean r5 = kotlin.text.r.R(r0, r1, r5, r3, r2)
            if (r5 != 0) goto L_0x00a6
            com.pokerstars.mf.MfRAMService r5 = com.pokerstars.mf.MfRAMService.R1()
            android.net.Uri r5 = r5.C1()
            java.lang.String r5 = r5.toString()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r5)
            java.lang.String r5 = "clbservice/"
            r1.append(r5)
            r1.append(r0)
            java.lang.String r2 = r1.toString()
            goto L_0x00a7
        L_0x00a6:
            r2 = r0
        L_0x00a7:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mf.m3.o(java.lang.String):java.lang.String");
    }

    public final JsonElement a() {
        return this.f31371d;
    }

    @NotNull
    public final String c(int i10) {
        return h(i10);
    }

    public final long d() {
        T t10;
        Iterator<T> it = this.f31372e.iterator();
        if (!it.hasNext()) {
            t10 = null;
        } else {
            T next = it.next();
            if (!it.hasNext()) {
                t10 = next;
            } else {
                long v10 = ((o3) next).v();
                do {
                    T next2 = it.next();
                    long v11 = ((o3) next2).v();
                    if (v10 < v11) {
                        next = next2;
                        v10 = v11;
                    }
                } while (it.hasNext());
            }
            t10 = next;
        }
        o3 o3Var = (o3) t10;
        if (o3Var != null) {
            return o3Var.v();
        }
        return 0;
    }

    public final long e() {
        T t10;
        Iterator<T> it = this.f31372e.iterator();
        if (!it.hasNext()) {
            t10 = null;
        } else {
            T next = it.next();
            if (!it.hasNext()) {
                t10 = next;
            } else {
                long x10 = ((o3) next).x();
                do {
                    T next2 = it.next();
                    long x11 = ((o3) next2).x();
                    if (x10 > x11) {
                        next = next2;
                        x10 = x11;
                    }
                } while (it.hasNext());
            }
            t10 = next;
        }
        o3 o3Var = (o3) t10;
        if (o3Var != null) {
            return o3Var.x();
        }
        return 0;
    }

    public boolean equals(Object obj) {
        boolean z10;
        boolean z11 = true;
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof m3)) {
            return false;
        }
        JsonObject jsonObject = this.f31368a;
        if (jsonObject == null ? ((m3) obj).f31368a == null : Intrinsics.a(jsonObject, ((m3) obj).f31368a)) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            return false;
        }
        String str = this.f31370c;
        if (str == null ? ((m3) obj).f31370c == null : Intrinsics.a(str, ((m3) obj).f31370c)) {
            z11 = false;
        }
        if (z11) {
            return false;
        }
        m3 m3Var = (m3) obj;
        if (!Intrinsics.a(this.f31372e, m3Var.f31372e)) {
            return false;
        }
        return Intrinsics.a(f(), m3Var.f());
    }

    public final JsonObject g() {
        return this.f31368a;
    }

    public int hashCode() {
        int i10;
        JsonObject jsonObject = this.f31368a;
        int i11 = 0;
        if (jsonObject != null) {
            i10 = jsonObject.hashCode();
        } else {
            i10 = 0;
        }
        int i12 = i10 * 31;
        String str = this.f31370c;
        if (str != null) {
            i11 = str.hashCode();
        }
        return ((((i12 + i11) * 31) + this.f31372e.hashCode()) * 31) + f().hashCode();
    }

    public final JsonElement i() {
        return this.f31374g;
    }

    @NotNull
    public final Set<String> j() {
        return (Set) this.f31375h.getValue();
    }

    public final String k() {
        return this.f31370c;
    }

    @NotNull
    public final List<o3> l() {
        return this.f31372e;
    }

    public final String m(int i10) {
        return MfLobbyService.n1().f2(this.f31369b, b(i10));
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x003a A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean n(@org.jetbrains.annotations.NotNull java.util.Set<java.lang.String> r6) {
        /*
            r5 = this;
            java.lang.String r0 = "*"
            boolean r0 = r6.contains(r0)
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L_0x003b
            java.util.Set r0 = r5.j()
            boolean r3 = r0 instanceof java.util.Collection
            if (r3 == 0) goto L_0x001a
            boolean r3 = r0.isEmpty()
            if (r3 == 0) goto L_0x001a
        L_0x0018:
            r6 = 0
            goto L_0x0037
        L_0x001a:
            java.util.Iterator r0 = r0.iterator()
        L_0x001e:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x0018
            java.lang.Object r3 = r0.next()
            java.lang.String r3 = (java.lang.String) r3
            java.util.Locale r4 = java.util.Locale.ROOT
            java.lang.String r3 = r3.toLowerCase(r4)
            boolean r3 = r6.contains(r3)
            if (r3 == 0) goto L_0x001e
            r6 = 1
        L_0x0037:
            if (r6 == 0) goto L_0x003a
            goto L_0x003b
        L_0x003a:
            r1 = 0
        L_0x003b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mf.m3.n(java.util.Set):boolean");
    }

    public final boolean p(@NotNull String str) {
        String b10;
        for (s3 next : f()) {
            if (r.B(next.c(), str, true) && ((b10 = next.b()) == null || r.B(b10, q.f39874p0.c().o(), true))) {
                return true;
            }
        }
        return false;
    }

    public final boolean q() {
        List<o3> list = this.f31372e;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (o3 N : list) {
            if (N.N()) {
                return true;
            }
        }
        return false;
    }

    public final int r() {
        Set<String> j10 = j();
        boolean z10 = false;
        if (!(j10 instanceof Collection) || !j10.isEmpty()) {
            Iterator<T> it = j10.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (s.W((String) it.next(), "multiplier", false, 2, (Object) null)) {
                        z10 = true;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        if (!z10) {
            return -1;
        }
        if (p("multiplier100")) {
            return 100;
        }
        if (p("multiplier300")) {
            return 300;
        }
        if (p("multiplier500")) {
            return 500;
        }
        if (p("multiplier10000")) {
            return 10000;
        }
        if (p("multiplier20000")) {
            return 20000;
        }
        if (p("multiplier2500")) {
            return DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS;
        }
        if (p("multiplier5000")) {
            return 5000;
        }
        if (p("multiplier7500")) {
            return 7500;
        }
        if (p("multiplier15000")) {
            return 15000;
        }
        return -1;
    }

    public final void s(int i10) {
        this.f31373f = i10;
    }
}

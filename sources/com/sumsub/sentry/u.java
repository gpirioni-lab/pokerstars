package com.sumsub.sentry;

import com.sumsub.sentry.b;
import com.sumsub.sentry.d;
import com.sumsub.sentry.q0;
import com.sumsub.sentry.s;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import sk.m;
import sk.q;
import wn.c;
import wn.f;
import wn.j;
import yn.d;

@Metadata(bv = {}, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010!\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b!\u0018\u0000 [2\u00020\u0001:\u0001\u0017B\t\b\u0004¢\u0006\u0004\bU\u0010\u0014B½\u0001\b\u0017\u0012\u0006\u0010W\u001a\u00020V\u0012\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0001\u0010\u001d\u001a\u0004\u0018\u00010\u0016\u0012\u0016\b\u0001\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001e\u0012\n\b\u0001\u0010,\u001a\u0004\u0018\u00010\r\u0012\n\b\u0001\u00100\u001a\u0004\u0018\u00010\r\u0012\n\b\u0001\u00103\u001a\u0004\u0018\u00010\r\u0012\n\b\u0001\u0010;\u001a\u0004\u0018\u000104\u0012\n\b\u0001\u0010>\u001a\u0004\u0018\u00010\r\u0012\n\b\u0001\u0010A\u001a\u0004\u0018\u00010\r\u0012\u0010\b\u0001\u0010H\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010B\u0012\u0016\b\u0001\u0010K\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001e\u0012\b\u0010Y\u001a\u0004\u0018\u00010X¢\u0006\u0004\bU\u0010ZJ!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\b\u0010\n\u001a\u0004\u0018\u00010\tJ\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bJ\u0010\u0010\b\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\rR \u0010\u0015\u001a\u00020\u000f8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0010\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R*\u0010\u001d\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b\u0017\u0010\u0018\u0012\u0004\b\u001c\u0010\u0014\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\b\u0010\u001bR6\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u001e8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b\u001f\u0010 \u0012\u0004\b$\u0010\u0014\u001a\u0004\b!\u0010\"\"\u0004\b\u0017\u0010#R*\u0010,\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b\u0011\u0010&\u0012\u0004\b+\u0010\u0014\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R*\u00100\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b-\u0010&\u0012\u0004\b/\u0010\u0014\u001a\u0004\b.\u0010(\"\u0004\b\u001f\u0010*R*\u00103\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b)\u0010&\u0012\u0004\b2\u0010\u0014\u001a\u0004\b1\u0010(\"\u0004\b-\u0010*R*\u0010;\u001a\u0004\u0018\u0001048\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b5\u00106\u0012\u0004\b:\u0010\u0014\u001a\u0004\b7\u00108\"\u0004\b\b\u00109R*\u0010>\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b.\u0010&\u0012\u0004\b=\u0010\u0014\u001a\u0004\b<\u0010(\"\u0004\b5\u0010*R*\u0010A\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b?\u0010&\u0012\u0004\b@\u0010\u0014\u001a\u0004\b)\u0010(\"\u0004\b\u0017\u0010*R0\u0010H\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010B8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\bC\u0010D\u0012\u0004\bG\u0010\u0014\u001a\u0004\b\u0017\u0010E\"\u0004\b\b\u0010FR6\u0010K\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001e8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\bI\u0010 \u0012\u0004\bJ\u0010\u0014\u001a\u0004\bI\u0010\"\"\u0004\b\b\u0010#R*\u0010R\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\bL\u0010M\u0012\u0004\bQ\u0010\u0014\u001a\u0004\bN\u0010O\"\u0004\b\b\u0010PR%\u0010T\u001a\u00020S8&@&X¦\u000eø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\u001a\u0004\bC\u0010(\"\u0004\b\u0011\u0010*\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\\"}, d2 = {"Lcom/sumsub/sentry/u;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "w", "Lcom/sumsub/sentry/b;", "breadcrumb", "", "message", "Lcom/sumsub/sentry/d;", "Lcom/sumsub/sentry/d;", "d", "()Lcom/sumsub/sentry/d;", "getContexts$annotations", "()V", "contexts", "Lcom/sumsub/sentry/s;", "b", "Lcom/sumsub/sentry/s;", "q", "()Lcom/sumsub/sentry/s;", "(Lcom/sumsub/sentry/s;)V", "getSdk$annotations", "sdk", "", "c", "Ljava/util/Map;", "u", "()Ljava/util/Map;", "(Ljava/util/Map;)V", "getTags$annotations", "tags", "Ljava/lang/String;", "o", "()Ljava/lang/String;", "f", "(Ljava/lang/String;)V", "getRelease$annotations", "release", "e", "h", "getEnvironment$annotations", "environment", "m", "getPlatform$annotations", "platform", "Lcom/sumsub/sentry/q0;", "g", "Lcom/sumsub/sentry/q0;", "z", "()Lcom/sumsub/sentry/q0;", "(Lcom/sumsub/sentry/q0;)V", "getUser$annotations", "user", "s", "getServerName$annotations", "serverName", "i", "getDist$annotations", "dist", "", "j", "Ljava/util/List;", "()Ljava/util/List;", "(Ljava/util/List;)V", "getBreadcrumbs$annotations", "breadcrumbs", "k", "getExtra$annotations", "extra", "l", "Ljava/lang/Throwable;", "x", "()Ljava/lang/Throwable;", "(Ljava/lang/Throwable;)V", "getThrowableMechanism$annotations", "throwableMechanism", "Lcom/sumsub/sentry/d0;", "eventId", "<init>", "", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILcom/sumsub/sentry/d;Lcom/sumsub/sentry/s;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/sumsub/sentry/q0;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public abstract class u {
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public static final String f32985m = "java";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public static final m<c<Object>> f32986n = o.b(q.PUBLICATION, a.f32999a);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final d f32987a;

    /* renamed from: b  reason: collision with root package name */
    private s f32988b;

    /* renamed from: c  reason: collision with root package name */
    private Map<String, String> f32989c;

    /* renamed from: d  reason: collision with root package name */
    private String f32990d;

    /* renamed from: e  reason: collision with root package name */
    private String f32991e;

    /* renamed from: f  reason: collision with root package name */
    private String f32992f;

    /* renamed from: g  reason: collision with root package name */
    private q0 f32993g;

    /* renamed from: h  reason: collision with root package name */
    private String f32994h;

    /* renamed from: i  reason: collision with root package name */
    private String f32995i;

    /* renamed from: j  reason: collision with root package name */
    private List<b> f32996j;

    /* renamed from: k  reason: collision with root package name */
    private Map<String, Object> f32997k;

    /* renamed from: l  reason: collision with root package name */
    private Throwable f32998l;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    static final class a extends t implements Function0<c<Object>> {

        /* renamed from: a  reason: collision with root package name */
        public static final a f32999a = new a();

        a() {
            super(0);
        }

        @NotNull
        /* renamed from: a */
        public final c<Object> invoke() {
            return new f(n0.b(u.class), new Annotation[0]);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001R\u0014\u0010\u0006\u001a\u00020\u00058\u0000XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/sumsub/sentry/u$b;", "", "Lwn/c;", "Lcom/sumsub/sentry/u;", "serializer", "", "DEFAULT_PLATFORM", "Ljava/lang/String;", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final /* synthetic */ m a() {
            return u.f32986n;
        }

        @NotNull
        public final c<u> serializer() {
            return (c) a().getValue();
        }
    }

    protected u() {
        this.f32987a = new d();
        this.f32989c = new LinkedHashMap();
    }

    public static /* synthetic */ void A() {
    }

    public static /* synthetic */ void c() {
    }

    public static /* synthetic */ void e() {
    }

    public static /* synthetic */ void g() {
    }

    public static /* synthetic */ void i() {
    }

    public static /* synthetic */ void l() {
    }

    public static /* synthetic */ void n() {
    }

    public static /* synthetic */ void p() {
    }

    public static /* synthetic */ void r() {
    }

    public static /* synthetic */ void t() {
    }

    public static /* synthetic */ void v() {
    }

    public static /* synthetic */ void y() {
    }

    public final void b(Map<String, String> map) {
        this.f32989c = map;
    }

    public final void c(String str) {
        this.f32991e = str;
    }

    @NotNull
    public final d d() {
        return this.f32987a;
    }

    public abstract void d(@NotNull String str);

    public final void e(String str) {
        this.f32992f = str;
    }

    public final void f(String str) {
        this.f32990d = str;
    }

    public final void g(String str) {
        this.f32994h = str;
    }

    public final String h() {
        return this.f32991e;
    }

    @NotNull
    public abstract String j();

    public final Map<String, Object> k() {
        return this.f32997k;
    }

    public final String m() {
        return this.f32992f;
    }

    public final String o() {
        return this.f32990d;
    }

    public final s q() {
        return this.f32988b;
    }

    public final String s() {
        return this.f32994h;
    }

    public final Map<String, String> u() {
        return this.f32989c;
    }

    public final Throwable w() {
        i iVar;
        Throwable c10;
        Throwable th2 = this.f32998l;
        if (th2 instanceof i) {
            iVar = (i) th2;
        } else {
            iVar = null;
        }
        if (iVar == null || (c10 = iVar.c()) == null) {
            return th2;
        }
        return c10;
    }

    public final Throwable x() {
        return this.f32998l;
    }

    public final q0 z() {
        return this.f32993g;
    }

    public static final void a(@NotNull u uVar, @NotNull d dVar, @NotNull kotlinx.serialization.descriptors.f fVar) {
        boolean z10 = true;
        if (dVar.z(fVar, 0) || !Intrinsics.a(uVar.f32987a, new d())) {
            dVar.e(fVar, 0, d.b.f32797a, uVar.f32987a);
        }
        if (dVar.z(fVar, 1) || uVar.f32988b != null) {
            dVar.i(fVar, 1, s.a.f32978a, uVar.f32988b);
        }
        if (dVar.z(fVar, 2) || !Intrinsics.a(uVar.f32989c, new LinkedHashMap())) {
            e2 e2Var = e2.f43502a;
            dVar.i(fVar, 2, new v0(e2Var, e2Var), uVar.f32989c);
        }
        if (dVar.z(fVar, 3) || uVar.f32990d != null) {
            dVar.i(fVar, 3, e2.f43502a, uVar.f32990d);
        }
        if (dVar.z(fVar, 4) || uVar.f32991e != null) {
            dVar.i(fVar, 4, e2.f43502a, uVar.f32991e);
        }
        if (dVar.z(fVar, 5) || uVar.f32992f != null) {
            dVar.i(fVar, 5, e2.f43502a, uVar.f32992f);
        }
        if (dVar.z(fVar, 6) || uVar.f32993g != null) {
            dVar.i(fVar, 6, q0.a.f32966a, uVar.f32993g);
        }
        if (dVar.z(fVar, 7) || uVar.f32994h != null) {
            dVar.i(fVar, 7, e2.f43502a, uVar.f32994h);
        }
        if (dVar.z(fVar, 8) || uVar.f32995i != null) {
            dVar.i(fVar, 8, e2.f43502a, uVar.f32995i);
        }
        if (dVar.z(fVar, 9) || uVar.f32996j != null) {
            dVar.i(fVar, 9, new kotlinx.serialization.internal.f(b.a.f32779a), uVar.f32996j);
        }
        if (!dVar.z(fVar, 10) && uVar.f32997k == null) {
            z10 = false;
        }
        if (z10) {
            dVar.i(fVar, 10, new v0(e2.f43502a, new wn.a(n0.b(Object.class), (c) null, new c[0])), uVar.f32997k);
        }
    }

    public final void b(String str) {
        this.f32995i = str;
    }

    public final String f() {
        return this.f32995i;
    }

    public final List<b> b() {
        return this.f32996j;
    }

    public /* synthetic */ u(int i10, d dVar, s sVar, Map map, String str, String str2, String str3, q0 q0Var, String str4, String str5, List list, Map map2, z1 z1Var) {
        this.f32987a = (i10 & 1) == 0 ? new d() : dVar;
        if ((i10 & 2) == 0) {
            this.f32988b = null;
        } else {
            this.f32988b = sVar;
        }
        if ((i10 & 4) == 0) {
            this.f32989c = new LinkedHashMap();
        } else {
            this.f32989c = map;
        }
        if ((i10 & 8) == 0) {
            this.f32990d = null;
        } else {
            this.f32990d = str;
        }
        if ((i10 & 16) == 0) {
            this.f32991e = null;
        } else {
            this.f32991e = str2;
        }
        if ((i10 & 32) == 0) {
            this.f32992f = null;
        } else {
            this.f32992f = str3;
        }
        if ((i10 & 64) == 0) {
            this.f32993g = null;
        } else {
            this.f32993g = q0Var;
        }
        if ((i10 & 128) == 0) {
            this.f32994h = null;
        } else {
            this.f32994h = str4;
        }
        if ((i10 & 256) == 0) {
            this.f32995i = null;
        } else {
            this.f32995i = str5;
        }
        if ((i10 & 512) == 0) {
            this.f32996j = null;
        } else {
            this.f32996j = list;
        }
        if ((i10 & 1024) == 0) {
            this.f32997k = null;
        } else {
            this.f32997k = map2;
        }
        this.f32998l = null;
    }

    public final void a(s sVar) {
        this.f32988b = sVar;
    }

    public final void a(q0 q0Var) {
        this.f32993g = q0Var;
    }

    public final void a(List<b> list) {
        this.f32996j = list;
    }

    public final void a(Map<String, Object> map) {
        this.f32997k = map;
    }

    public final void a(Throwable th2) {
        this.f32998l = th2;
    }

    public final void a(@NotNull b bVar) {
        if (this.f32996j == null) {
            this.f32996j = new ArrayList();
        }
        List<b> list = this.f32996j;
        if (list != null) {
            list.add(bVar);
        }
    }

    public final void a(String str) {
        a(new b((Date) null, str, (String) null, (Map) null, (String) null, (SentryLevel) null, 61, (DefaultConstructorMarker) null));
    }
}

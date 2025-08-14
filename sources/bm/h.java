package bm;

import am.g;
import bn.i;
import bn.m;
import em.u;
import gm.r;
import gm.s;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.reflect.l;
import mm.e;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import rl.z;
import sk.y;
import um.d;

public final class h extends z {

    /* renamed from: o  reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f41337o;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public final u f41338g;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final g f41339h;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public final e f41340i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final i f41341j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final d f41342k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final i<List<nm.c>> f41343l;
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final kotlin.reflect.jvm.internal.impl.descriptors.annotations.g f41344m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final i f41345n;

    static final class a extends t implements Function0<Map<String, ? extends s>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ h f41346l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(h hVar) {
            super(0);
            this.f41346l = hVar;
        }

        @NotNull
        public final Map<String, s> invoke() {
            List<String> a10 = this.f41346l.f41339h.a().o().a(this.f41346l.f().b());
            h hVar = this.f41346l;
            ArrayList arrayList = new ArrayList();
            for (String str : a10) {
                s b10 = r.b(hVar.f41339h.a().j(), nm.b.m(d.d(str).e()), hVar.f41340i);
                Pair a11 = b10 != null ? y.a(str, b10) : null;
                if (a11 != null) {
                    arrayList.add(a11);
                }
            }
            return n0.t(arrayList);
        }
    }

    static final class b extends t implements Function0<HashMap<d, d>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ h f41347l;

        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f41348a;

            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
            static {
                /*
                    hm.a$a[] r0 = hm.a.C0757a.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    hm.a$a r1 = hm.a.C0757a.MULTIFILE_CLASS_PART     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r2 = 1
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    hm.a$a r1 = hm.a.C0757a.FILE_FACADE     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r2 = 2
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    f41348a = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: bm.h.b.a.<clinit>():void");
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(h hVar) {
            super(0);
            this.f41347l = hVar;
        }

        @NotNull
        public final HashMap<d, d> invoke() {
            HashMap<d, d> hashMap = new HashMap<>();
            for (Map.Entry next : this.f41347l.L0().entrySet()) {
                d d10 = d.d((String) next.getKey());
                hm.a c10 = ((s) next.getValue()).c();
                int i10 = a.f41348a[c10.c().ordinal()];
                if (i10 == 1) {
                    String e10 = c10.e();
                    if (e10 != null) {
                        hashMap.put(d10, d.d(e10));
                    }
                } else if (i10 == 2) {
                    hashMap.put(d10, d10);
                }
            }
            return hashMap;
        }
    }

    static final class c extends t implements Function0<List<? extends nm.c>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ h f41349l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(h hVar) {
            super(0);
            this.f41349l = hVar;
        }

        @NotNull
        public final List<nm.c> invoke() {
            Collection<u> u10 = this.f41349l.f41338g.u();
            ArrayList arrayList = new ArrayList(s.u(u10, 10));
            for (u f10 : u10) {
                arrayList.add(f10.f());
            }
            return arrayList;
        }
    }

    static {
        Class<h> cls = h.class;
        f41337o = new l[]{n0.j(new e0(n0.b(cls), "binaryClasses", "getBinaryClasses$descriptors_jvm()Ljava/util/Map;")), n0.j(new e0(n0.b(cls), "partToFacade", "getPartToFacade()Ljava/util/HashMap;"))};
    }

    public h(@NotNull g gVar, @NotNull u uVar) {
        super(gVar.d(), uVar.f());
        kotlin.reflect.jvm.internal.impl.descriptors.annotations.g gVar2;
        this.f41338g = uVar;
        g d10 = am.a.d(gVar, this, (em.z) null, 0, 6, (Object) null);
        this.f41339h = d10;
        this.f41340i = jn.c.a(gVar.a().b().d().g());
        this.f41341j = d10.e().c(new a(this));
        this.f41342k = new d(d10, uVar, this);
        this.f41343l = d10.e().b(new c(this), r.j());
        if (d10.a().i().b()) {
            gVar2 = kotlin.reflect.jvm.internal.impl.descriptors.annotations.g.W.b();
        } else {
            gVar2 = am.e.a(d10, uVar);
        }
        this.f41344m = gVar2;
        this.f41345n = d10.e().c(new b(this));
    }

    public final pl.e K0(@NotNull em.g gVar) {
        return this.f41342k.j().P(gVar);
    }

    @NotNull
    public final Map<String, s> L0() {
        return (Map) m.a(this.f41341j, this, f41337o[0]);
    }

    @NotNull
    /* renamed from: M0 */
    public d m() {
        return this.f41342k;
    }

    @NotNull
    public final List<nm.c> N0() {
        return (List) this.f41343l.invoke();
    }

    @NotNull
    public kotlin.reflect.jvm.internal.impl.descriptors.annotations.g getAnnotations() {
        return this.f41344m;
    }

    @NotNull
    public a1 getSource() {
        return new gm.t(this);
    }

    @NotNull
    public String toString() {
        return "Lazy Java package fragment: " + f() + " of module " + this.f41339h.a().m();
    }
}

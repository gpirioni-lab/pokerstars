package ao;

import bo.d;
import kotlin.Metadata;
import kotlinx.serialization.json.JsonElement;
import org.jetbrains.annotations.NotNull;
import wn.g;
import yn.b;
import zn.f;
import zn.j;
import zn.l;

@Metadata(bv = {}, d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B1\u0012\u0006\u00104\u001a\u00020\u0007\u0012\u0006\u00109\u001a\u000205\u0012\u0006\u0010<\u001a\u00020:\u0012\u0010\u0010?\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010=¢\u0006\u0004\bM\u0010NB1\b\u0010\u0012\u0006\u0010P\u001a\u00020O\u0012\u0006\u00109\u001a\u000205\u0012\u0006\u0010<\u001a\u00020:\u0012\u000e\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010=¢\u0006\u0004\bM\u0010QJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016J\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\fH\u0016J+\u0010\u0014\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0018\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\fH\u0016JA\u0010\u001b\u001a\u00020\u0005\"\b\b\u0000\u0010\u0010*\u00020\u001a2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112\b\u0010\u0013\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u001f\u001a\u00020\u0005H\u0016J\u0010\u0010 \u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u000eH\u0016J\u0010\u0010\"\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020!H\u0016J\u0010\u0010$\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020#H\u0016J\u0010\u0010%\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\fH\u0016J\u0010\u0010'\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020&H\u0016J\u0010\u0010)\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020(H\u0016J\u0010\u0010+\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020*H\u0016J\u0010\u0010-\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020,H\u0016J\u0010\u0010/\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020.H\u0016J\u0018\u00101\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\fH\u0016R\u0014\u00104\u001a\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001a\u00109\u001a\u0002058\u0016X\u0004¢\u0006\f\n\u0004\b\u0017\u00106\u001a\u0004\b7\u00108R\u0014\u0010<\u001a\u00020:8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010;R\u001e\u0010?\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010=8\u0002X\u0004¢\u0006\u0006\n\u0004\b7\u0010>R\u001a\u0010D\u001a\u00020@8\u0016X\u0004¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\b2\u0010CR\u0014\u0010H\u001a\u00020E8\u0002X\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010J\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010IR\u0018\u0010L\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010K¨\u0006R"}, d2 = {"Lao/t0;", "Lzn/l;", "Lyn/b;", "Lkotlinx/serialization/descriptors/f;", "descriptor", "", "L", "Lao/k;", "K", "Lkotlinx/serialization/json/JsonElement;", "element", "A", "", "index", "", "z", "T", "Lwn/l;", "serializer", "value", "C", "(Lwn/l;Ljava/lang/Object;)V", "Lyn/d;", "b", "c", "H", "", "i", "(Lkotlinx/serialization/descriptors/f;ILwn/l;Ljava/lang/Object;)V", "Lyn/f;", "l", "o", "r", "", "h", "", "q", "B", "", "m", "", "t", "", "g", "", "u", "", "G", "enumDescriptor", "k", "a", "Lao/k;", "composer", "Lzn/a;", "Lzn/a;", "d", "()Lzn/a;", "json", "Lao/z0;", "Lao/z0;", "mode", "", "[Lzn/l;", "modeReuseCache", "Lbo/d;", "e", "Lbo/d;", "()Lbo/d;", "serializersModule", "Lzn/f;", "f", "Lzn/f;", "configuration", "Z", "forceQuoting", "Ljava/lang/String;", "polymorphicDiscriminator", "<init>", "(Lao/k;Lzn/a;Lao/z0;[Lzn/l;)V", "Lao/p0;", "output", "(Lao/p0;Lzn/a;Lao/z0;[Lzn/l;)V", "kotlinx-serialization-json"}, k = 1, mv = {1, 7, 1})
public final class t0 extends b implements l {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final k f41246a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final zn.a f41247b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final z0 f41248c;

    /* renamed from: d  reason: collision with root package name */
    private final l[] f41249d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final d f41250e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final f f41251f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f41252g;

    /* renamed from: h  reason: collision with root package name */
    private String f41253h;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f41254a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                ao.z0[] r0 = ao.z0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                ao.z0 r1 = ao.z0.LIST     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                ao.z0 r1 = ao.z0.MAP     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                ao.z0 r1 = ao.z0.POLY_OBJ     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f41254a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: ao.t0.a.<clinit>():void");
        }
    }

    public t0(@NotNull k kVar, @NotNull zn.a aVar, @NotNull z0 z0Var, l[] lVarArr) {
        this.f41246a = kVar;
        this.f41247b = aVar;
        this.f41248c = z0Var;
        this.f41249d = lVarArr;
        this.f41250e = d().a();
        this.f41251f = d().f();
        int ordinal = z0Var.ordinal();
        if (lVarArr != null) {
            l lVar = lVarArr[ordinal];
            if (lVar != null || lVar != this) {
                lVarArr[ordinal] = this;
            }
        }
    }

    private final k K() {
        k kVar = this.f41246a;
        if (kVar instanceof r) {
            return kVar;
        }
        return new r(kVar.f41206a, this.f41252g);
    }

    private final void L(kotlinx.serialization.descriptors.f fVar) {
        this.f41246a.c();
        G(this.f41253h);
        this.f41246a.e(':');
        this.f41246a.o();
        G(fVar.h());
    }

    public void A(@NotNull JsonElement jsonElement) {
        C(j.f47169a, jsonElement);
    }

    public void B(int i10) {
        if (this.f41252g) {
            G(String.valueOf(i10));
        } else {
            this.f41246a.h(i10);
        }
    }

    public <T> void C(@NotNull wn.l<? super T> lVar, T t10) {
        if (!(lVar instanceof kotlinx.serialization.internal.b) || d().f().k()) {
            lVar.serialize(this, t10);
            return;
        }
        kotlinx.serialization.internal.b bVar = (kotlinx.serialization.internal.b) lVar;
        String c10 = q0.c(lVar.getDescriptor(), d());
        wn.l b10 = g.b(bVar, this, t10);
        q0.f(bVar, b10, c10);
        q0.b(b10.getDescriptor().getKind());
        this.f41253h = c10;
        b10.serialize(this, t10);
    }

    public void G(@NotNull String str) {
        this.f41246a.m(str);
    }

    public boolean H(@NotNull kotlinx.serialization.descriptors.f fVar, int i10) {
        int i11 = a.f41254a[this.f41248c.ordinal()];
        if (i11 != 1) {
            boolean z10 = false;
            if (i11 != 2) {
                if (i11 != 3) {
                    if (!this.f41246a.a()) {
                        this.f41246a.e(',');
                    }
                    this.f41246a.c();
                    G(fVar.e(i10));
                    this.f41246a.e(':');
                    this.f41246a.o();
                } else {
                    if (i10 == 0) {
                        this.f41252g = true;
                    }
                    if (i10 == 1) {
                        this.f41246a.e(',');
                        this.f41246a.o();
                        this.f41252g = false;
                    }
                }
            } else if (!this.f41246a.a()) {
                if (i10 % 2 == 0) {
                    this.f41246a.e(',');
                    this.f41246a.c();
                    z10 = true;
                } else {
                    this.f41246a.e(':');
                    this.f41246a.o();
                }
                this.f41252g = z10;
            } else {
                this.f41252g = true;
                this.f41246a.c();
            }
        } else {
            if (!this.f41246a.a()) {
                this.f41246a.e(',');
            }
            this.f41246a.c();
        }
        return true;
    }

    @NotNull
    public d a() {
        return this.f41250e;
    }

    @NotNull
    public yn.d b(@NotNull kotlinx.serialization.descriptors.f fVar) {
        l lVar;
        z0 b10 = a1.b(d(), fVar);
        char c10 = b10.begin;
        if (c10 != 0) {
            this.f41246a.e(c10);
            this.f41246a.b();
        }
        if (this.f41253h != null) {
            L(fVar);
            this.f41253h = null;
        }
        if (this.f41248c == b10) {
            return this;
        }
        l[] lVarArr = this.f41249d;
        if (lVarArr == null || (lVar = lVarArr[b10.ordinal()]) == null) {
            return new t0(this.f41246a, d(), b10, this.f41249d);
        }
        return lVar;
    }

    public void c(@NotNull kotlinx.serialization.descriptors.f fVar) {
        if (this.f41248c.end != 0) {
            this.f41246a.p();
            this.f41246a.c();
            this.f41246a.e(this.f41248c.end);
        }
    }

    @NotNull
    public zn.a d() {
        return this.f41247b;
    }

    public void g(double d10) {
        boolean z10;
        if (this.f41252g) {
            G(String.valueOf(d10));
        } else {
            this.f41246a.f(d10);
        }
        if (!this.f41251f.a()) {
            if (Double.isInfinite(d10) || Double.isNaN(d10)) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10) {
                throw b0.b(Double.valueOf(d10), this.f41246a.f41206a.toString());
            }
        }
    }

    public void h(byte b10) {
        if (this.f41252g) {
            G(String.valueOf(b10));
        } else {
            this.f41246a.d(b10);
        }
    }

    public <T> void i(@NotNull kotlinx.serialization.descriptors.f fVar, int i10, @NotNull wn.l<? super T> lVar, T t10) {
        if (t10 != null || this.f41251f.f()) {
            super.i(fVar, i10, lVar, t10);
        }
    }

    public void k(@NotNull kotlinx.serialization.descriptors.f fVar, int i10) {
        G(fVar.e(i10));
    }

    @NotNull
    public yn.f l(@NotNull kotlinx.serialization.descriptors.f fVar) {
        if (u0.a(fVar)) {
            return new t0(K(), d(), this.f41248c, (l[]) null);
        }
        return super.l(fVar);
    }

    public void m(long j10) {
        if (this.f41252g) {
            G(String.valueOf(j10));
        } else {
            this.f41246a.i(j10);
        }
    }

    public void o() {
        this.f41246a.j("null");
    }

    public void q(short s10) {
        if (this.f41252g) {
            G(String.valueOf(s10));
        } else {
            this.f41246a.k(s10);
        }
    }

    public void r(boolean z10) {
        if (this.f41252g) {
            G(String.valueOf(z10));
        } else {
            this.f41246a.l(z10);
        }
    }

    public void t(float f10) {
        boolean z10;
        if (this.f41252g) {
            G(String.valueOf(f10));
        } else {
            this.f41246a.g(f10);
        }
        if (!this.f41251f.a()) {
            if (Float.isInfinite(f10) || Float.isNaN(f10)) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10) {
                throw b0.b(Float.valueOf(f10), this.f41246a.f41206a.toString());
            }
        }
    }

    public void u(char c10) {
        G(String.valueOf(c10));
    }

    public boolean z(@NotNull kotlinx.serialization.descriptors.f fVar, int i10) {
        return this.f41251f.e();
    }

    public t0(@NotNull p0 p0Var, @NotNull zn.a aVar, @NotNull z0 z0Var, @NotNull l[] lVarArr) {
        this(t.a(p0Var, aVar), aVar, z0Var, lVarArr);
    }
}

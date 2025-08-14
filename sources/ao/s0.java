package ao;

import bo.d;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.i;
import kotlinx.serialization.json.JsonElement;
import org.jetbrains.annotations.NotNull;
import sk.i;
import yn.c;
import yn.e;
import zn.f;
import zn.g;

@Metadata(bv = {}, d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0010\u0018\u00002\u00020\u00012\u00020\u0002:\u0001;B1\u0012\u0006\u0010?\u001a\u00020:\u0012\u0006\u0010B\u001a\u00020@\u0012\u0006\u0010E\u001a\u00020C\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010N\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\bU\u0010VJ\u0016\u0010\u0007\u001a\u00020\u0006*\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002J\b\u0010\f\u001a\u00020\nH\u0002J\b\u0010\u000e\u001a\u00020\rH\u0002J\u0018\u0010\u0010\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\rH\u0002J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0004H\u0002J\b\u0010\u0014\u001a\u00020\rH\u0002J\b\u0010\u0015\u001a\u00020\u0004H\u0002J\b\u0010\u0017\u001a\u00020\u0016H\u0016J#\u0010\u001b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\u001f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016J\b\u0010 \u001a\u00020\u0006H\u0016J\n\u0010\"\u001a\u0004\u0018\u00010!H\u0016J=\u0010$\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00182\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\r2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u00192\b\u0010#\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\bH\u0016J\b\u0010'\u001a\u00020\u0006H\u0016J\b\u0010)\u001a\u00020(H\u0016J\b\u0010+\u001a\u00020*H\u0016J\b\u0010,\u001a\u00020\rH\u0016J\b\u0010.\u001a\u00020-H\u0016J\b\u00100\u001a\u00020/H\u0016J\b\u00102\u001a\u000201H\u0016J\b\u00104\u001a\u000203H\u0016J\b\u00105\u001a\u00020\u0004H\u0016J\u0010\u00107\u001a\u0002062\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u00109\u001a\u00020\r2\u0006\u00108\u001a\u00020\bH\u0016R\u0017\u0010?\u001a\u00020:8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0014\u0010B\u001a\u00020@8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010AR\u0014\u0010E\u001a\u00020C8\u0000X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010DR\u001a\u0010I\u001a\u00020F8\u0016X\u0004¢\u0006\f\n\u0004\b=\u0010G\u001a\u0004\b;\u0010HR\u0016\u0010K\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010JR\u0018\u0010N\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010Q\u001a\u00020O8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010PR\u0016\u0010T\u001a\u0004\u0018\u00010R8\u0002X\u0004¢\u0006\u0006\n\u0004\b,\u0010S¨\u0006W"}, d2 = {"Lao/s0;", "Lzn/g;", "Lyn/a;", "Lao/s0$a;", "", "unknownKey", "", "S", "Lkotlinx/serialization/descriptors/f;", "descriptor", "", "R", "K", "", "N", "index", "L", "O", "key", "Q", "M", "P", "Lkotlinx/serialization/json/JsonElement;", "g", "T", "Lwn/b;", "deserializer", "s", "(Lwn/b;)Ljava/lang/Object;", "Lyn/c;", "b", "c", "E", "", "j", "previousValue", "z", "(Lkotlinx/serialization/descriptors/f;ILwn/b;Ljava/lang/Object;)Ljava/lang/Object;", "n", "x", "", "H", "", "t", "h", "", "l", "", "u", "", "w", "", "y", "A", "Lyn/e;", "q", "enumDescriptor", "e", "Lzn/a;", "a", "Lzn/a;", "d", "()Lzn/a;", "json", "Lao/z0;", "Lao/z0;", "mode", "Lao/a;", "Lao/a;", "lexer", "Lbo/d;", "Lbo/d;", "()Lbo/d;", "serializersModule", "I", "currentIndex", "f", "Lao/s0$a;", "discriminatorHolder", "Lzn/f;", "Lzn/f;", "configuration", "Lao/y;", "Lao/y;", "elementMarker", "<init>", "(Lzn/a;Lao/z0;Lao/a;Lkotlinx/serialization/descriptors/f;Lao/s0$a;)V", "kotlinx-serialization-json"}, k = 1, mv = {1, 7, 1})
public class s0 extends yn.a implements g {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final zn.a f41236a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final z0 f41237b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final a f41238c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final d f41239d;

    /* renamed from: e  reason: collision with root package name */
    private int f41240e = -1;

    /* renamed from: f  reason: collision with root package name */
    private a f41241f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final f f41242g;

    /* renamed from: h  reason: collision with root package name */
    private final y f41243h;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\b"}, d2 = {"Lao/s0$a;", "", "", "a", "Ljava/lang/String;", "discriminatorToSkip", "<init>", "(Ljava/lang/String;)V", "kotlinx-serialization-json"}, k = 1, mv = {1, 7, 1})
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public String f41244a;

        public a(String str) {
            this.f41244a = str;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f41245a;

        /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|3|4|5|6|7|8|9|11) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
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
                ao.z0 r1 = ao.z0.OBJ     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                f41245a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: ao.s0.b.<clinit>():void");
        }
    }

    public s0(@NotNull zn.a aVar, @NotNull z0 z0Var, @NotNull a aVar2, @NotNull kotlinx.serialization.descriptors.f fVar, a aVar3) {
        y yVar;
        this.f41236a = aVar;
        this.f41237b = z0Var;
        this.f41238c = aVar2;
        this.f41239d = aVar.a();
        this.f41241f = aVar3;
        f f10 = aVar.f();
        this.f41242g = f10;
        if (f10.f()) {
            yVar = null;
        } else {
            yVar = new y(fVar);
        }
        this.f41243h = yVar;
    }

    private final void K() {
        if (this.f41238c.E() == 4) {
            a.y(this.f41238c, "Unexpected leading comma", 0, (String) null, 6, (Object) null);
            throw new i();
        }
    }

    private final boolean L(kotlinx.serialization.descriptors.f fVar, int i10) {
        String F;
        zn.a aVar = this.f41236a;
        kotlinx.serialization.descriptors.f g10 = fVar.g(i10);
        if (g10.b() || !(!this.f41238c.M())) {
            if (!Intrinsics.a(g10.getKind(), i.b.f43443a) || (F = this.f41238c.F(this.f41242g.l())) == null || c0.d(g10, aVar, F) != -3) {
                return false;
            }
            this.f41238c.q();
        }
        return true;
    }

    private final int M() {
        boolean L = this.f41238c.L();
        if (this.f41238c.f()) {
            int i10 = this.f41240e;
            if (i10 == -1 || L) {
                int i11 = i10 + 1;
                this.f41240e = i11;
                return i11;
            }
            a.y(this.f41238c, "Expected end of the array or comma", 0, (String) null, 6, (Object) null);
            throw new sk.i();
        } else if (!L) {
            return -1;
        } else {
            a.y(this.f41238c, "Unexpected trailing comma", 0, (String) null, 6, (Object) null);
            throw new sk.i();
        }
    }

    private final int N() {
        boolean z10;
        int i10 = this.f41240e;
        boolean z11 = false;
        if (i10 % 2 != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            this.f41238c.o(':');
        } else if (i10 != -1) {
            z11 = this.f41238c.L();
        }
        if (this.f41238c.f()) {
            if (z10) {
                if (this.f41240e == -1) {
                    a aVar = this.f41238c;
                    boolean z12 = !z11;
                    int a10 = aVar.f41169a;
                    if (!z12) {
                        a.y(aVar, "Unexpected trailing comma", a10, (String) null, 4, (Object) null);
                        throw new sk.i();
                    }
                } else {
                    a aVar2 = this.f41238c;
                    int a11 = aVar2.f41169a;
                    if (!z11) {
                        a.y(aVar2, "Expected comma after the key-value pair", a11, (String) null, 4, (Object) null);
                        throw new sk.i();
                    }
                }
            }
            int i11 = this.f41240e + 1;
            this.f41240e = i11;
            return i11;
        } else if (!z11) {
            return -1;
        } else {
            a.y(this.f41238c, "Expected '}', but had ',' instead", 0, (String) null, 6, (Object) null);
            throw new sk.i();
        }
    }

    private final int O(kotlinx.serialization.descriptors.f fVar) {
        boolean z10;
        boolean L = this.f41238c.L();
        while (this.f41238c.f()) {
            String P = P();
            this.f41238c.o(':');
            int d10 = c0.d(fVar, this.f41236a, P);
            boolean z11 = false;
            if (d10 == -3) {
                z10 = false;
                z11 = true;
            } else if (!this.f41242g.d() || !L(fVar, d10)) {
                y yVar = this.f41243h;
                if (yVar != null) {
                    yVar.c(d10);
                }
                return d10;
            } else {
                z10 = this.f41238c.L();
            }
            if (z11) {
                L = Q(P);
            } else {
                L = z10;
            }
        }
        if (!L) {
            y yVar2 = this.f41243h;
            if (yVar2 != null) {
                return yVar2.d();
            }
            return -1;
        }
        a.y(this.f41238c, "Unexpected trailing comma", 0, (String) null, 6, (Object) null);
        throw new sk.i();
    }

    private final String P() {
        if (this.f41242g.l()) {
            return this.f41238c.t();
        }
        return this.f41238c.k();
    }

    private final boolean Q(String str) {
        if (this.f41242g.g() || S(this.f41241f, str)) {
            this.f41238c.H(this.f41242g.l());
        } else {
            this.f41238c.A(str);
        }
        return this.f41238c.L();
    }

    private final void R(kotlinx.serialization.descriptors.f fVar) {
        do {
        } while (n(fVar) != -1);
    }

    private final boolean S(a aVar, String str) {
        if (aVar == null || !Intrinsics.a(aVar.f41244a, str)) {
            return false;
        }
        aVar.f41244a = null;
        return true;
    }

    @NotNull
    public String A() {
        if (this.f41242g.l()) {
            return this.f41238c.t();
        }
        return this.f41238c.q();
    }

    public boolean E() {
        y yVar = this.f41243h;
        return !(yVar != null ? yVar.b() : false) && this.f41238c.M();
    }

    public byte H() {
        long p10 = this.f41238c.p();
        byte b10 = (byte) ((int) p10);
        if (p10 == ((long) b10)) {
            return b10;
        }
        a aVar = this.f41238c;
        a.y(aVar, "Failed to parse byte for input '" + p10 + '\'', 0, (String) null, 6, (Object) null);
        throw new sk.i();
    }

    @NotNull
    public d a() {
        return this.f41239d;
    }

    @NotNull
    public c b(@NotNull kotlinx.serialization.descriptors.f fVar) {
        z0 b10 = a1.b(this.f41236a, fVar);
        this.f41238c.f41170b.c(fVar);
        this.f41238c.o(b10.begin);
        K();
        int i10 = b.f41245a[b10.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            return new s0(this.f41236a, b10, this.f41238c, fVar, this.f41241f);
        } else if (this.f41237b == b10 && this.f41236a.f().f()) {
            return this;
        } else {
            return new s0(this.f41236a, b10, this.f41238c, fVar, this.f41241f);
        }
    }

    public void c(@NotNull kotlinx.serialization.descriptors.f fVar) {
        if (this.f41236a.f().g() && fVar.d() == 0) {
            R(fVar);
        }
        this.f41238c.o(this.f41237b.end);
        this.f41238c.f41170b.b();
    }

    @NotNull
    public final zn.a d() {
        return this.f41236a;
    }

    public int e(@NotNull kotlinx.serialization.descriptors.f fVar) {
        zn.a aVar = this.f41236a;
        String A = A();
        return c0.e(fVar, aVar, A, " at path " + this.f41238c.f41170b.a());
    }

    @NotNull
    public JsonElement g() {
        return new o0(this.f41236a.f(), this.f41238c).e();
    }

    public int h() {
        long p10 = this.f41238c.p();
        int i10 = (int) p10;
        if (p10 == ((long) i10)) {
            return i10;
        }
        a aVar = this.f41238c;
        a.y(aVar, "Failed to parse int for input '" + p10 + '\'', 0, (String) null, 6, (Object) null);
        throw new sk.i();
    }

    public Void j() {
        return null;
    }

    public long l() {
        return this.f41238c.p();
    }

    public int n(@NotNull kotlinx.serialization.descriptors.f fVar) {
        int i10;
        int i11 = b.f41245a[this.f41237b.ordinal()];
        if (i11 == 2) {
            i10 = N();
        } else if (i11 != 4) {
            i10 = M();
        } else {
            i10 = O(fVar);
        }
        if (this.f41237b != z0.MAP) {
            this.f41238c.f41170b.g(i10);
        }
        return i10;
    }

    @NotNull
    public e q(@NotNull kotlinx.serialization.descriptors.f fVar) {
        if (u0.a(fVar)) {
            return new w(this.f41238c, this.f41236a);
        }
        return super.q(fVar);
    }

    public <T> T s(@NotNull wn.b<T> bVar) {
        try {
            if (bVar instanceof kotlinx.serialization.internal.b) {
                if (!this.f41236a.f().k()) {
                    String c10 = q0.c(bVar.getDescriptor(), this.f41236a);
                    String l10 = this.f41238c.l(c10, this.f41242g.l());
                    wn.b bVar2 = null;
                    if (l10 != null) {
                        bVar2 = ((kotlinx.serialization.internal.b) bVar).c(this, l10);
                    }
                    if (bVar2 == null) {
                        return q0.d(this, bVar);
                    }
                    this.f41241f = new a(c10);
                    return bVar2.deserialize(this);
                }
            }
            return bVar.deserialize(this);
        } catch (wn.d e10) {
            List<String> a10 = e10.a();
            throw new wn.d(a10, e10.getMessage() + " at path: " + this.f41238c.f41170b.a(), e10);
        }
    }

    public short t() {
        long p10 = this.f41238c.p();
        short s10 = (short) ((int) p10);
        if (p10 == ((long) s10)) {
            return s10;
        }
        a aVar = this.f41238c;
        a.y(aVar, "Failed to parse short for input '" + p10 + '\'', 0, (String) null, 6, (Object) null);
        throw new sk.i();
    }

    public float u() {
        boolean z10;
        a aVar = this.f41238c;
        String s10 = aVar.s();
        try {
            float parseFloat = Float.parseFloat(s10);
            if (!this.f41236a.f().a()) {
                if (Float.isInfinite(parseFloat) || Float.isNaN(parseFloat)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (!z10) {
                    b0.j(this.f41238c, Float.valueOf(parseFloat));
                    throw new sk.i();
                }
            }
            return parseFloat;
        } catch (IllegalArgumentException unused) {
            a.y(aVar, "Failed to parse type '" + "float" + "' for input '" + s10 + '\'', 0, (String) null, 6, (Object) null);
            throw new sk.i();
        }
    }

    public double w() {
        boolean z10;
        a aVar = this.f41238c;
        String s10 = aVar.s();
        try {
            double parseDouble = Double.parseDouble(s10);
            if (!this.f41236a.f().a()) {
                if (Double.isInfinite(parseDouble) || Double.isNaN(parseDouble)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (!z10) {
                    b0.j(this.f41238c, Double.valueOf(parseDouble));
                    throw new sk.i();
                }
            }
            return parseDouble;
        } catch (IllegalArgumentException unused) {
            a.y(aVar, "Failed to parse type '" + "double" + "' for input '" + s10 + '\'', 0, (String) null, 6, (Object) null);
            throw new sk.i();
        }
    }

    public boolean x() {
        if (this.f41242g.l()) {
            return this.f41238c.i();
        }
        return this.f41238c.g();
    }

    public char y() {
        String s10 = this.f41238c.s();
        if (s10.length() == 1) {
            return s10.charAt(0);
        }
        a aVar = this.f41238c;
        a.y(aVar, "Expected single char, but got '" + s10 + '\'', 0, (String) null, 6, (Object) null);
        throw new sk.i();
    }

    public <T> T z(@NotNull kotlinx.serialization.descriptors.f fVar, int i10, @NotNull wn.b<T> bVar, T t10) {
        boolean z10;
        if (this.f41237b == z0.MAP && (i10 & 1) == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            this.f41238c.f41170b.d();
        }
        T z11 = super.z(fVar, i10, bVar, t10);
        if (z10) {
            this.f41238c.f41170b.f(z11);
        }
        return z11;
    }
}

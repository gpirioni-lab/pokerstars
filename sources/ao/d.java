package ao;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlinx.serialization.descriptors.e;
import kotlinx.serialization.descriptors.i;
import kotlinx.serialization.descriptors.j;
import kotlinx.serialization.internal.g1;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import org.jetbrains.annotations.NotNull;
import sk.a0;
import sk.c0;
import sk.e0;
import sk.h0;
import wn.g;
import zn.f;
import zn.j;
import zn.l;
import zn.o;

@Metadata(bv = {}, d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b3\u0018\u00002\u00020\u00012\u00020\u0002B%\b\u0004\u0012\u0006\u0010:\u001a\u000206\u0012\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050;¢\u0006\u0004\bI\u0010JJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016J\u0018\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0014J\u0018\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0013\u001a\u00020\u0003H&J\b\u0010\u0014\u001a\u00020\u0005H\u0016J\b\u0010\u0015\u001a\u00020\u0005H\u0016J\u0010\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\rH\u0014J\u0018\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\tH\u0014J\u0018\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u001aH\u0014J\u0018\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u001cH\u0014J\u0018\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u001eH\u0014J\u0018\u0010!\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020 H\u0014J+\u0010%\u001a\u00020\u0005\"\u0004\b\u0000\u0010\"2\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000#2\u0006\u0010\u0018\u001a\u00028\u0000H\u0016¢\u0006\u0004\b%\u0010&J\u0018\u0010(\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020'H\u0014J\u0018\u0010)\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u000bH\u0014J\u0018\u0010+\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020*H\u0014J\u0018\u0010,\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\rH\u0014J \u0010/\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010-\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\tH\u0014J\u0018\u00102\u001a\u0002012\u0006\u0010\u0016\u001a\u00020\r2\u0006\u00100\u001a\u00020\u0007H\u0015J\u0010\u00104\u001a\u0002032\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u00105\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0014R\u0017\u0010:\u001a\u0002068\u0006¢\u0006\f\n\u0004\b4\u00107\u001a\u0004\b8\u00109R \u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050;8\u0002X\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010A\u001a\u00020?8\u0004X\u0004¢\u0006\u0006\n\u0004\b8\u0010@R\u0018\u0010D\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0011\u0010H\u001a\u00020E8F¢\u0006\u0006\u001a\u0004\bF\u0010G\u0001\u0003KLM¨\u0006N"}, d2 = {"Lao/d;", "Lkotlinx/serialization/internal/g1;", "Lzn/l;", "Lkotlinx/serialization/json/JsonElement;", "element", "", "A", "Lkotlinx/serialization/descriptors/f;", "descriptor", "", "index", "", "z", "", "parentName", "childName", "a0", "key", "s0", "r0", "v", "o", "tag", "o0", "value", "m0", "", "g0", "", "p0", "", "n0", "", "k0", "T", "Lwn/l;", "serializer", "C", "(Lwn/l;Ljava/lang/Object;)V", "", "i0", "f0", "", "h0", "q0", "enumDescriptor", "ordinal", "j0", "inlineDescriptor", "Lyn/f;", "l0", "Lyn/d;", "b", "U", "Lzn/a;", "Lzn/a;", "d", "()Lzn/a;", "json", "Lkotlin/Function1;", "c", "Lkotlin/jvm/functions/Function1;", "nodeConsumer", "Lzn/f;", "Lzn/f;", "configuration", "e", "Ljava/lang/String;", "polymorphicDiscriminator", "Lbo/d;", "a", "()Lbo/d;", "serializersModule", "<init>", "(Lzn/a;Lkotlin/jvm/functions/Function1;)V", "Lao/f0;", "Lao/j0;", "Lao/l0;", "kotlinx-serialization-json"}, k = 1, mv = {1, 7, 1})
abstract class d extends g1 implements l {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final zn.a f41177b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Function1<JsonElement, Unit> f41178c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    protected final f f41179d;

    /* renamed from: e  reason: collision with root package name */
    private String f41180e;

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/serialization/json/JsonElement;", "node", "", "a", "(Lkotlinx/serialization/json/JsonElement;)V"}, k = 3, mv = {1, 7, 1})
    static final class a extends t implements Function1<JsonElement, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ d f41181l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(d dVar) {
            super(1);
            this.f41181l = dVar;
        }

        public final void a(@NotNull JsonElement jsonElement) {
            d dVar = this.f41181l;
            dVar.s0(d.e0(dVar), jsonElement);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((JsonElement) obj);
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u00007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\tH\u0016J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u000bH\u0016J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\rH\u0016R\u001a\u0010\u0013\u001a\u00020\u000f8\u0016X\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0014"}, d2 = {"ao/d$b", "Lyn/b;", "", "s", "", "K", "", "value", "B", "", "m", "", "h", "", "q", "Lbo/d;", "a", "Lbo/d;", "()Lbo/d;", "serializersModule", "kotlinx-serialization-json"}, k = 1, mv = {1, 7, 1})
    public static final class b extends yn.b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final bo.d f41182a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ d f41183b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f41184c;

        b(d dVar, String str) {
            this.f41183b = dVar;
            this.f41184c = str;
            this.f41182a = dVar.d().a();
        }

        public void B(int i10) {
            K(g.a(c0.c(i10), 10));
        }

        public final void K(@NotNull String str) {
            this.f41183b.s0(this.f41184c, new o(str, false));
        }

        @NotNull
        public bo.d a() {
            return this.f41182a;
        }

        public void h(byte b10) {
            K(a0.l(a0.c(b10)));
        }

        public void m(long j10) {
            K(h.a(e0.c(j10), 10));
        }

        public void q(short s10) {
            K(h0.l(h0.c(s10)));
        }
    }

    private d(zn.a aVar, Function1<? super JsonElement, Unit> function1) {
        this.f41177b = aVar;
        this.f41178c = function1;
        this.f41179d = aVar.f();
    }

    public /* synthetic */ d(zn.a aVar, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, function1);
    }

    public static final /* synthetic */ String e0(d dVar) {
        return (String) dVar.V();
    }

    public void A(@NotNull JsonElement jsonElement) {
        C(j.f47169a, jsonElement);
    }

    public <T> void C(@NotNull wn.l<? super T> lVar, T t10) {
        if (W() == null && y0.b(a1.a(lVar.getDescriptor(), a()))) {
            f0 f0Var = new f0(this.f41177b, this.f41178c);
            f0Var.C(lVar, t10);
            f0Var.U(lVar.getDescriptor());
        } else if (!(lVar instanceof kotlinx.serialization.internal.b) || d().f().k()) {
            lVar.serialize(this, t10);
        } else {
            kotlinx.serialization.internal.b bVar = (kotlinx.serialization.internal.b) lVar;
            String c10 = q0.c(lVar.getDescriptor(), d());
            wn.l b10 = g.b(bVar, this, t10);
            q0.f(bVar, b10, c10);
            q0.b(b10.getDescriptor().getKind());
            this.f41180e = c10;
            b10.serialize(this, t10);
        }
    }

    /* access modifiers changed from: protected */
    public void U(@NotNull kotlinx.serialization.descriptors.f fVar) {
        this.f41178c.invoke(r0());
    }

    @NotNull
    public final bo.d a() {
        return this.f41177b.a();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String a0(@NotNull String str, @NotNull String str2) {
        return str2;
    }

    @NotNull
    public yn.d b(@NotNull kotlinx.serialization.descriptors.f fVar) {
        Function1 function1;
        boolean z10;
        d dVar;
        if (W() == null) {
            function1 = this.f41178c;
        } else {
            function1 = new a(this);
        }
        i kind = fVar.getKind();
        if (Intrinsics.a(kind, j.b.f43445a)) {
            z10 = true;
        } else {
            z10 = kind instanceof kotlinx.serialization.descriptors.d;
        }
        if (z10) {
            dVar = new l0(this.f41177b, function1);
        } else if (Intrinsics.a(kind, j.c.f43446a)) {
            zn.a aVar = this.f41177b;
            kotlinx.serialization.descriptors.f a10 = a1.a(fVar.g(0), aVar.a());
            i kind2 = a10.getKind();
            if ((kind2 instanceof e) || Intrinsics.a(kind2, i.b.f43443a)) {
                dVar = new n0(this.f41177b, function1);
            } else if (aVar.f().b()) {
                dVar = new l0(this.f41177b, function1);
            } else {
                throw b0.d(a10);
            }
        } else {
            dVar = new j0(this.f41177b, function1);
        }
        String str = this.f41180e;
        if (str != null) {
            dVar.s0(str, zn.i.c(fVar.h()));
            this.f41180e = null;
        }
        return dVar;
    }

    @NotNull
    public final zn.a d() {
        return this.f41177b;
    }

    /* access modifiers changed from: protected */
    /* renamed from: f0 */
    public void J(@NotNull String str, boolean z10) {
        s0(str, zn.i.a(Boolean.valueOf(z10)));
    }

    /* access modifiers changed from: protected */
    /* renamed from: g0 */
    public void K(@NotNull String str, byte b10) {
        s0(str, zn.i.b(Byte.valueOf(b10)));
    }

    /* access modifiers changed from: protected */
    /* renamed from: h0 */
    public void L(@NotNull String str, char c10) {
        s0(str, zn.i.c(String.valueOf(c10)));
    }

    /* access modifiers changed from: protected */
    /* renamed from: i0 */
    public void M(@NotNull String str, double d10) {
        boolean z10;
        s0(str, zn.i.b(Double.valueOf(d10)));
        if (!this.f41179d.a()) {
            if (Double.isInfinite(d10) || Double.isNaN(d10)) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10) {
                throw b0.c(Double.valueOf(d10), str, r0().toString());
            }
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: j0 */
    public void N(@NotNull String str, @NotNull kotlinx.serialization.descriptors.f fVar, int i10) {
        s0(str, zn.i.c(fVar.e(i10)));
    }

    /* access modifiers changed from: protected */
    /* renamed from: k0 */
    public void O(@NotNull String str, float f10) {
        boolean z10;
        s0(str, zn.i.b(Float.valueOf(f10)));
        if (!this.f41179d.a()) {
            if (Float.isInfinite(f10) || Float.isNaN(f10)) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10) {
                throw b0.c(Float.valueOf(f10), str, r0().toString());
            }
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: l0 */
    public yn.f P(@NotNull String str, @NotNull kotlinx.serialization.descriptors.f fVar) {
        if (u0.a(fVar)) {
            return new b(this, str);
        }
        return super.P(str, fVar);
    }

    /* access modifiers changed from: protected */
    /* renamed from: m0 */
    public void Q(@NotNull String str, int i10) {
        s0(str, zn.i.b(Integer.valueOf(i10)));
    }

    /* access modifiers changed from: protected */
    /* renamed from: n0 */
    public void R(@NotNull String str, long j10) {
        s0(str, zn.i.b(Long.valueOf(j10)));
    }

    public void o() {
        String str = (String) W();
        if (str == null) {
            this.f41178c.invoke(JsonNull.INSTANCE);
        } else {
            o0(str);
        }
    }

    /* access modifiers changed from: protected */
    public void o0(@NotNull String str) {
        s0(str, JsonNull.INSTANCE);
    }

    /* access modifiers changed from: protected */
    /* renamed from: p0 */
    public void S(@NotNull String str, short s10) {
        s0(str, zn.i.b(Short.valueOf(s10)));
    }

    /* access modifiers changed from: protected */
    /* renamed from: q0 */
    public void T(@NotNull String str, @NotNull String str2) {
        s0(str, zn.i.c(str2));
    }

    @NotNull
    public abstract JsonElement r0();

    public abstract void s0(@NotNull String str, @NotNull JsonElement jsonElement);

    public void v() {
    }

    public boolean z(@NotNull kotlinx.serialization.descriptors.f fVar, int i10) {
        return this.f41179d.e();
    }
}

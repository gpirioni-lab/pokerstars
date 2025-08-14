package ao;

import bo.d;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlinx.serialization.descriptors.e;
import kotlinx.serialization.descriptors.i;
import kotlinx.serialization.descriptors.j;
import kotlinx.serialization.internal.f1;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;
import wn.b;
import zn.a;
import zn.f;
import zn.g;
import zn.o;

@Metadata(bv = {}, d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\b\u0004\u0012\u0006\u0010:\u001a\u000206\u0012\u0006\u0010>\u001a\u00020\u0003¢\u0006\u0004\bG\u0010HJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0014\u0010\f\u001a\u00020\u000b*\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0002J\b\u0010\r\u001a\u00020\u0003H\u0016J#\u0010\u0011\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005H\u0014J\u0010\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0016J\u0010\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016J\b\u0010\u001d\u001a\u00020\u001cH\u0016J\u0010\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u0005H\u0004J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0005H$J\u0018\u0010#\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0016H\u0014J\u0010\u0010$\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0005H\u0014J\u0010\u0010&\u001a\u00020%2\u0006\u0010\u001e\u001a\u00020\u0005H\u0014J\u0010\u0010(\u001a\u00020'2\u0006\u0010\u001e\u001a\u00020\u0005H\u0014J\u0010\u0010)\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u0005H\u0014J\u0010\u0010+\u001a\u00020*2\u0006\u0010\u001e\u001a\u00020\u0005H\u0014J\u0010\u0010-\u001a\u00020,2\u0006\u0010\u001e\u001a\u00020\u0005H\u0014J\u0010\u0010/\u001a\u00020.2\u0006\u0010\u001e\u001a\u00020\u0005H\u0014J\u0010\u00101\u001a\u0002002\u0006\u0010\u001e\u001a\u00020\u0005H\u0014J\u0010\u00102\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0005H\u0014J\u0018\u00105\u001a\u0002042\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u00103\u001a\u00020\u0016H\u0014R\u001a\u0010:\u001a\u0002068\u0016X\u0004¢\u0006\f\n\u0004\b\u001b\u00107\u001a\u0004\b8\u00109R\u001a\u0010>\u001a\u00020\u00038\u0016X\u0004¢\u0006\f\n\u0004\b8\u0010;\u001a\u0004\b<\u0010=R\u0014\u0010B\u001a\u00020?8\u0004X\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010F\u001a\u00020C8VX\u0004¢\u0006\u0006\u001a\u0004\bD\u0010E\u0001\u0003IJK¨\u0006L"}, d2 = {"Lao/c;", "Lkotlinx/serialization/internal/f1;", "Lzn/g;", "Lkotlinx/serialization/json/JsonElement;", "f0", "", "primitive", "", "t0", "Lkotlinx/serialization/json/JsonPrimitive;", "type", "Lzn/o;", "d0", "g", "T", "Lwn/b;", "deserializer", "s", "(Lwn/b;)Ljava/lang/Object;", "parentName", "childName", "Z", "Lkotlinx/serialization/descriptors/f;", "descriptor", "Lyn/c;", "b", "", "c", "", "E", "tag", "r0", "e0", "enumDescriptor", "", "k0", "g0", "", "h0", "", "p0", "n0", "", "o0", "", "l0", "", "j0", "", "i0", "q0", "inlineDescriptor", "Lyn/e;", "m0", "Lzn/a;", "Lzn/a;", "d", "()Lzn/a;", "json", "Lkotlinx/serialization/json/JsonElement;", "s0", "()Lkotlinx/serialization/json/JsonElement;", "value", "Lzn/f;", "e", "Lzn/f;", "configuration", "Lbo/d;", "a", "()Lbo/d;", "serializersModule", "<init>", "(Lzn/a;Lkotlinx/serialization/json/JsonElement;)V", "Lao/e0;", "Lao/i0;", "Lao/k0;", "kotlinx-serialization-json"}, k = 1, mv = {1, 7, 1})
abstract class c extends f1 implements g {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final a f41173c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final JsonElement f41174d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    protected final f f41175e;

    private c(a aVar, JsonElement jsonElement) {
        this.f41173c = aVar;
        this.f41174d = jsonElement;
        this.f41175e = d().f();
    }

    public /* synthetic */ c(a aVar, JsonElement jsonElement, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, jsonElement);
    }

    private final o d0(JsonPrimitive jsonPrimitive, String str) {
        o oVar = jsonPrimitive instanceof o ? (o) jsonPrimitive : null;
        if (oVar != null) {
            return oVar;
        }
        throw b0.e(-1, "Unexpected 'null' when " + str + " was expected");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0008, code lost:
        r0 = e0(r0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final kotlinx.serialization.json.JsonElement f0() {
        /*
            r1 = this;
            java.lang.Object r0 = r1.U()
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L_0x000e
            kotlinx.serialization.json.JsonElement r0 = r1.e0(r0)
            if (r0 != 0) goto L_0x0012
        L_0x000e:
            kotlinx.serialization.json.JsonElement r0 = r1.s0()
        L_0x0012:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ao.c.f0():kotlinx.serialization.json.JsonElement");
    }

    private final Void t0(String str) {
        throw b0.f(-1, "Failed to parse '" + str + '\'', f0().toString());
    }

    public boolean E() {
        return !(f0() instanceof JsonNull);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String Z(@NotNull String str, @NotNull String str2) {
        return str2;
    }

    @NotNull
    public d a() {
        return d().a();
    }

    @NotNull
    public yn.c b(@NotNull kotlinx.serialization.descriptors.f fVar) {
        boolean z10;
        JsonElement f02 = f0();
        i kind = fVar.getKind();
        if (Intrinsics.a(kind, j.b.f43445a)) {
            z10 = true;
        } else {
            z10 = kind instanceof kotlinx.serialization.descriptors.d;
        }
        if (z10) {
            a d10 = d();
            if (f02 instanceof JsonArray) {
                return new k0(d10, (JsonArray) f02);
            }
            throw b0.e(-1, "Expected " + n0.b(JsonArray.class) + " as the serialized body of " + fVar.h() + ", but had " + n0.b(f02.getClass()));
        } else if (Intrinsics.a(kind, j.c.f43446a)) {
            a d11 = d();
            kotlinx.serialization.descriptors.f a10 = a1.a(fVar.g(0), d11.a());
            i kind2 = a10.getKind();
            if ((kind2 instanceof e) || Intrinsics.a(kind2, i.b.f43443a)) {
                a d12 = d();
                if (f02 instanceof JsonObject) {
                    return new m0(d12, (JsonObject) f02);
                }
                throw b0.e(-1, "Expected " + n0.b(JsonObject.class) + " as the serialized body of " + fVar.h() + ", but had " + n0.b(f02.getClass()));
            } else if (d11.f().b()) {
                a d13 = d();
                if (f02 instanceof JsonArray) {
                    return new k0(d13, (JsonArray) f02);
                }
                throw b0.e(-1, "Expected " + n0.b(JsonArray.class) + " as the serialized body of " + fVar.h() + ", but had " + n0.b(f02.getClass()));
            } else {
                throw b0.d(a10);
            }
        } else {
            a d14 = d();
            if (f02 instanceof JsonObject) {
                return new i0(d14, (JsonObject) f02, (String) null, (kotlinx.serialization.descriptors.f) null, 12, (DefaultConstructorMarker) null);
            }
            throw b0.e(-1, "Expected " + n0.b(JsonObject.class) + " as the serialized body of " + fVar.h() + ", but had " + n0.b(f02.getClass()));
        }
    }

    public void c(@NotNull kotlinx.serialization.descriptors.f fVar) {
    }

    @NotNull
    public a d() {
        return this.f41173c;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract JsonElement e0(@NotNull String str);

    @NotNull
    public JsonElement g() {
        return f0();
    }

    /* access modifiers changed from: protected */
    /* renamed from: g0 */
    public boolean J(@NotNull String str) {
        JsonPrimitive r02 = r0(str);
        if (d().f().l() || !d0(r02, "boolean").c()) {
            try {
                Boolean e10 = zn.i.e(r02);
                if (e10 != null) {
                    return e10.booleanValue();
                }
                throw new IllegalArgumentException();
            } catch (IllegalArgumentException unused) {
                t0("boolean");
                throw new sk.i();
            }
        } else {
            throw b0.f(-1, "Boolean literal for key '" + str + "' should be unquoted.\nUse 'isLenient = true' in 'Json {}` builder to accept non-compliant JSON.", f0().toString());
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: h0 */
    public byte K(@NotNull String str) {
        Byte b10;
        try {
            int j10 = zn.i.j(r0(str));
            boolean z10 = false;
            if (-128 <= j10 && j10 <= 127) {
                z10 = true;
            }
            if (z10) {
                b10 = Byte.valueOf((byte) j10);
            } else {
                b10 = null;
            }
            if (b10 != null) {
                return b10.byteValue();
            }
            t0("byte");
            throw new sk.i();
        } catch (IllegalArgumentException unused) {
            t0("byte");
            throw new sk.i();
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: i0 */
    public char L(@NotNull String str) {
        try {
            return u.z1(r0(str).b());
        } catch (IllegalArgumentException unused) {
            t0("char");
            throw new sk.i();
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: j0 */
    public double M(@NotNull String str) {
        boolean z10;
        try {
            double g10 = zn.i.g(r0(str));
            if (!d().f().a()) {
                if (Double.isInfinite(g10) || Double.isNaN(g10)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (!z10) {
                    throw b0.a(Double.valueOf(g10), str, f0().toString());
                }
            }
            return g10;
        } catch (IllegalArgumentException unused) {
            t0("double");
            throw new sk.i();
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: k0 */
    public int N(@NotNull String str, @NotNull kotlinx.serialization.descriptors.f fVar) {
        return c0.f(fVar, d(), r0(str).b(), (String) null, 4, (Object) null);
    }

    /* access modifiers changed from: protected */
    /* renamed from: l0 */
    public float O(@NotNull String str) {
        boolean z10;
        try {
            float i10 = zn.i.i(r0(str));
            if (!d().f().a()) {
                if (Float.isInfinite(i10) || Float.isNaN(i10)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (!z10) {
                    throw b0.a(Float.valueOf(i10), str, f0().toString());
                }
            }
            return i10;
        } catch (IllegalArgumentException unused) {
            t0("float");
            throw new sk.i();
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: m0 */
    public yn.e P(@NotNull String str, @NotNull kotlinx.serialization.descriptors.f fVar) {
        if (u0.a(fVar)) {
            return new w(new v0(r0(str).b()), d());
        }
        return super.P(str, fVar);
    }

    /* access modifiers changed from: protected */
    /* renamed from: n0 */
    public int Q(@NotNull String str) {
        try {
            return zn.i.j(r0(str));
        } catch (IllegalArgumentException unused) {
            t0("int");
            throw new sk.i();
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: o0 */
    public long R(@NotNull String str) {
        try {
            return zn.i.m(r0(str));
        } catch (IllegalArgumentException unused) {
            t0("long");
            throw new sk.i();
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: p0 */
    public short S(@NotNull String str) {
        Short sh2;
        try {
            int j10 = zn.i.j(r0(str));
            boolean z10 = false;
            if (-32768 <= j10 && j10 <= 32767) {
                z10 = true;
            }
            if (z10) {
                sh2 = Short.valueOf((short) j10);
            } else {
                sh2 = null;
            }
            if (sh2 != null) {
                return sh2.shortValue();
            }
            t0("short");
            throw new sk.i();
        } catch (IllegalArgumentException unused) {
            t0("short");
            throw new sk.i();
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: q0 */
    public String T(@NotNull String str) {
        JsonPrimitive r02 = r0(str);
        if (!d().f().l() && !d0(r02, "string").c()) {
            throw b0.f(-1, "String literal for key '" + str + "' should be quoted.\nUse 'isLenient = true' in 'Json {}` builder to accept non-compliant JSON.", f0().toString());
        } else if (!(r02 instanceof JsonNull)) {
            return r02.b();
        } else {
            throw b0.f(-1, "Unexpected 'null' value instead of string literal", f0().toString());
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final JsonPrimitive r0(@NotNull String str) {
        JsonPrimitive jsonPrimitive;
        JsonElement e02 = e0(str);
        if (e02 instanceof JsonPrimitive) {
            jsonPrimitive = (JsonPrimitive) e02;
        } else {
            jsonPrimitive = null;
        }
        if (jsonPrimitive != null) {
            return jsonPrimitive;
        }
        throw b0.f(-1, "Expected JsonPrimitive at " + str + ", found " + e02, f0().toString());
    }

    public <T> T s(@NotNull b<T> bVar) {
        return q0.d(this, bVar);
    }

    @NotNull
    public abstract JsonElement s0();
}

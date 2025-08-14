package ao;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.p;
import kotlinx.serialization.descriptors.d;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.descriptors.i;
import kotlinx.serialization.internal.s0;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;
import yn.c;
import zn.v;

@Metadata(bv = {}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0012\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010(\u001a\u00020'\u0012\u0006\u0010\u001a\u001a\u00020\u0015\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b)\u0010*J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0018\u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\f\u001a\u00020\bH\u0016J\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0014J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0014J\u0010\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u001a\u0010\u001a\u001a\u00020\u00158\u0016X\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u0004\u0018\u00010\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010#\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010&\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006+"}, d2 = {"Lao/i0;", "Lao/c;", "Lkotlinx/serialization/descriptors/f;", "descriptor", "", "index", "", "tag", "", "v0", "u0", "n", "E", "desc", "a0", "Lkotlinx/serialization/json/JsonElement;", "e0", "Lyn/c;", "b", "", "c", "Lkotlinx/serialization/json/JsonObject;", "f", "Lkotlinx/serialization/json/JsonObject;", "w0", "()Lkotlinx/serialization/json/JsonObject;", "value", "g", "Ljava/lang/String;", "polyDiscriminator", "h", "Lkotlinx/serialization/descriptors/f;", "polyDescriptor", "i", "I", "position", "j", "Z", "forceNull", "Lzn/a;", "json", "<init>", "(Lzn/a;Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;Lkotlinx/serialization/descriptors/f;)V", "kotlinx-serialization-json"}, k = 1, mv = {1, 7, 1})
class i0 extends c {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final JsonObject f41197f;

    /* renamed from: g  reason: collision with root package name */
    private final String f41198g;

    /* renamed from: h  reason: collision with root package name */
    private final f f41199h;

    /* renamed from: i  reason: collision with root package name */
    private int f41200i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f41201j;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class a extends p implements Function0<Map<String, ? extends Integer>> {
        a(Object obj) {
            super(0, obj, c0.class, "buildAlternativeNamesMap", "buildAlternativeNamesMap(Lkotlinx/serialization/descriptors/SerialDescriptor;)Ljava/util/Map;", 1);
        }

        @NotNull
        /* renamed from: j */
        public final Map<String, Integer> invoke() {
            return c0.a((f) this.receiver);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i0(zn.a aVar, JsonObject jsonObject, String str, f fVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, jsonObject, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : fVar);
    }

    private final boolean u0(f fVar, int i10) {
        boolean z10;
        if (d().f().f() || fVar.i(i10) || !fVar.g(i10).b()) {
            z10 = false;
        } else {
            z10 = true;
        }
        this.f41201j = z10;
        return z10;
    }

    private final boolean v0(f fVar, int i10, String str) {
        JsonPrimitive jsonPrimitive;
        zn.a d10 = d();
        f g10 = fVar.g(i10);
        if (!g10.b() && (e0(str) instanceof JsonNull)) {
            return true;
        }
        if (Intrinsics.a(g10.getKind(), i.b.f43443a)) {
            JsonElement e02 = e0(str);
            String str2 = null;
            if (e02 instanceof JsonPrimitive) {
                jsonPrimitive = (JsonPrimitive) e02;
            } else {
                jsonPrimitive = null;
            }
            if (jsonPrimitive != null) {
                str2 = zn.i.f(jsonPrimitive);
            }
            if (str2 != null && c0.d(g10, d10, str2) == -3) {
                return true;
            }
        }
        return false;
    }

    public boolean E() {
        return !this.f41201j && super.E();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public String a0(@NotNull f fVar, int i10) {
        T t10;
        boolean z10;
        String e10 = fVar.e(i10);
        if (!this.f41175e.j() || s0().keySet().contains(e10)) {
            return e10;
        }
        Map map = (Map) v.a(d()).b(fVar, c0.c(), new a(fVar));
        Iterator<T> it = s0().keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                t10 = null;
                break;
            }
            t10 = it.next();
            Integer num = (Integer) map.get((String) t10);
            if (num != null && num.intValue() == i10) {
                z10 = true;
                continue;
            } else {
                z10 = false;
                continue;
            }
            if (z10) {
                break;
            }
        }
        String str = (String) t10;
        if (str == null) {
            return e10;
        }
        return str;
    }

    @NotNull
    public c b(@NotNull f fVar) {
        if (fVar == this.f41199h) {
            return this;
        }
        return super.b(fVar);
    }

    public void c(@NotNull f fVar) {
        Set<String> set;
        Set set2;
        if (!this.f41175e.g() && !(fVar.getKind() instanceof d)) {
            if (!this.f41175e.j()) {
                set = s0.a(fVar);
            } else {
                Set<String> a10 = s0.a(fVar);
                Map map = (Map) v.a(d()).a(fVar, c0.c());
                if (map != null) {
                    set2 = map.keySet();
                } else {
                    set2 = null;
                }
                if (set2 == null) {
                    set2 = t0.e();
                }
                set = u0.l(a10, set2);
            }
            for (String next : s0().keySet()) {
                if (!set.contains(next) && !Intrinsics.a(next, this.f41198g)) {
                    throw b0.g(next, s0().toString());
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    public JsonElement e0(@NotNull String str) {
        return (JsonElement) n0.j(s0(), str);
    }

    public int n(@NotNull f fVar) {
        while (this.f41200i < fVar.d()) {
            int i10 = this.f41200i;
            this.f41200i = i10 + 1;
            String b02 = V(fVar, i10);
            int i11 = this.f41200i - 1;
            this.f41201j = false;
            if ((s0().containsKey(b02) || u0(fVar, i11)) && (!this.f41175e.d() || !v0(fVar, i11, b02))) {
                return i11;
            }
        }
        return -1;
    }

    @NotNull
    /* renamed from: w0 */
    public JsonObject s0() {
        return this.f41197f;
    }

    public i0(@NotNull zn.a aVar, @NotNull JsonObject jsonObject, String str, f fVar) {
        super(aVar, jsonObject, (DefaultConstructorMarker) null);
        this.f41197f = jsonObject;
        this.f41198g = str;
        this.f41199h = fVar;
    }
}

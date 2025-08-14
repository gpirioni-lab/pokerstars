package zn;

import ao.b0;
import kotlin.Metadata;
import kotlin.jvm.internal.n0;
import kotlin.text.y;
import kotlinx.serialization.descriptors.e;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.descriptors.h;
import kotlinx.serialization.json.JsonElement;
import org.jetbrains.annotations.NotNull;
import sk.e0;
import wn.c;
import xn.a;

@Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÂ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016R\u001a\u0010\u000f\u001a\u00020\u000b8\u0016X\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lzn/p;", "Lwn/c;", "Lzn/o;", "Lyn/f;", "encoder", "value", "", "b", "Lyn/e;", "decoder", "a", "Lkotlinx/serialization/descriptors/f;", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "kotlinx-serialization-json"}, k = 1, mv = {1, 7, 1})
final class p implements c<o> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final p f47180a = new p();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final f f47181b = h.a("kotlinx.serialization.json.JsonLiteral", e.i.f43434a);

    private p() {
    }

    @NotNull
    /* renamed from: a */
    public o deserialize(@NotNull yn.e eVar) {
        JsonElement g10 = k.d(eVar).g();
        if (g10 instanceof o) {
            return (o) g10;
        }
        throw b0.f(-1, "Unexpected JSON element, expected JsonLiteral, had " + n0.b(g10.getClass()), g10.toString());
    }

    /* renamed from: b */
    public void serialize(@NotNull yn.f fVar, @NotNull o oVar) {
        k.h(fVar);
        if (oVar.c()) {
            fVar.G(oVar.b());
            return;
        }
        Long n10 = i.n(oVar);
        if (n10 != null) {
            fVar.m(n10.longValue());
            return;
        }
        e0 h10 = y.h(oVar.b());
        if (h10 != null) {
            fVar.l(a.H(e0.f39767b).getDescriptor()).m(h10.m());
            return;
        }
        Double h11 = i.h(oVar);
        if (h11 != null) {
            fVar.g(h11.doubleValue());
            return;
        }
        Boolean e10 = i.e(oVar);
        if (e10 != null) {
            fVar.r(e10.booleanValue());
        } else {
            fVar.G(oVar.b());
        }
    }

    @NotNull
    public f getDescriptor() {
        return f47181b;
    }
}

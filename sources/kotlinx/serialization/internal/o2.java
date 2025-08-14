package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.r;
import kotlinx.serialization.descriptors.f;
import org.jetbrains.annotations.NotNull;
import sk.c0;
import wn.c;
import xn.a;
import yn.e;

@Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0007\u0010\bJ \u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016ø\u0001\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0011\u001a\u00020\r8\u0016X\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010ø\u0001\u0001\u0002\u000f\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019\n\u0002\b!¨\u0006\u0014"}, d2 = {"Lkotlinx/serialization/internal/o2;", "Lwn/c;", "Lsk/c0;", "Lyn/f;", "encoder", "value", "", "b", "(Lyn/f;I)V", "Lyn/e;", "decoder", "a", "(Lyn/e;)I", "Lkotlinx/serialization/descriptors/f;", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public final class o2 implements c<c0> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final o2 f43564a = new o2();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final f f43565b = o0.a("kotlin.UInt", a.B(r.f39153a));

    private o2() {
    }

    public int a(@NotNull e eVar) {
        return c0.c(eVar.q(getDescriptor()).h());
    }

    public void b(@NotNull yn.f fVar, int i10) {
        fVar.l(getDescriptor()).B(i10);
    }

    public /* bridge */ /* synthetic */ Object deserialize(e eVar) {
        return c0.a(a(eVar));
    }

    @NotNull
    public f getDescriptor() {
        return f43565b;
    }

    public /* bridge */ /* synthetic */ void serialize(yn.f fVar, Object obj) {
        b(fVar, ((c0) obj).m());
    }
}

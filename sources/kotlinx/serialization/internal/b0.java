package kotlinx.serialization.internal;

import kn.a;
import kotlin.Metadata;
import kotlinx.serialization.descriptors.e;
import kotlinx.serialization.descriptors.f;
import org.jetbrains.annotations.NotNull;
import wn.c;

@Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0007\u0010\bJ \u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016ø\u0001\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0011\u001a\u00020\r8\u0016X\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010ø\u0001\u0001\u0002\u000f\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019\n\u0002\b!¨\u0006\u0014"}, d2 = {"Lkotlinx/serialization/internal/b0;", "Lwn/c;", "Lkn/a;", "Lyn/f;", "encoder", "value", "", "b", "(Lyn/f;J)V", "Lyn/e;", "decoder", "a", "(Lyn/e;)J", "Lkotlinx/serialization/descriptors/f;", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public final class b0 implements c<a> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final b0 f43466a = new b0();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final f f43467b = new v1("kotlin.time.Duration", e.i.f43434a);

    private b0() {
    }

    public long a(@NotNull yn.e eVar) {
        return a.f42521b.c(eVar.A());
    }

    public void b(@NotNull yn.f fVar, long j10) {
        fVar.G(a.K(j10));
    }

    public /* bridge */ /* synthetic */ Object deserialize(yn.e eVar) {
        return a.l(a(eVar));
    }

    @NotNull
    public f getDescriptor() {
        return f43467b;
    }

    public /* bridge */ /* synthetic */ void serialize(yn.f fVar, Object obj) {
        b(fVar, ((a) obj).O());
    }
}

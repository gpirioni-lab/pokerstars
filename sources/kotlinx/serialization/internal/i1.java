package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlinx.serialization.descriptors.f;
import org.jetbrains.annotations.NotNull;
import wn.c;
import yn.e;

@Metadata(bv = {}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0003B\u0015\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0016R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u001b\u001a\u00020\u00168\u0016X\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lkotlinx/serialization/internal/i1;", "", "T", "Lwn/c;", "Lyn/f;", "encoder", "value", "", "serialize", "(Lyn/f;Ljava/lang/Object;)V", "Lyn/e;", "decoder", "deserialize", "(Lyn/e;)Ljava/lang/Object;", "other", "", "equals", "", "hashCode", "a", "Lwn/c;", "serializer", "Lkotlinx/serialization/descriptors/f;", "b", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "(Lwn/c;)V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public final class i1<T> implements c<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final c<T> f43531a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final f f43532b;

    public i1(@NotNull c<T> cVar) {
        this.f43531a = cVar;
        this.f43532b = new y1(cVar.getDescriptor());
    }

    public T deserialize(@NotNull e eVar) {
        return eVar.E() ? eVar.s(this.f43531a) : eVar.j();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.a(n0.b(i1.class), n0.b(obj.getClass())) || !Intrinsics.a(this.f43531a, ((i1) obj).f43531a)) {
            return false;
        }
        return true;
    }

    @NotNull
    public f getDescriptor() {
        return this.f43532b;
    }

    public int hashCode() {
        return this.f43531a.hashCode();
    }

    public void serialize(@NotNull yn.f fVar, T t10) {
        if (t10 != null) {
            fVar.v();
            fVar.C(this.f43531a, t10);
            return;
        }
        fVar.o();
    }
}

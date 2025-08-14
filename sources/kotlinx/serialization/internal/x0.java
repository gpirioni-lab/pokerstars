package kotlinx.serialization.internal;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlinx.serialization.descriptors.f;
import org.jetbrains.annotations.NotNull;
import wn.c;

@Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012*\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00028\u00000\u0004j\b\u0012\u0004\u0012\u00028\u0000`\u00050\u0002B\u0015\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0004j\b\u0012\u0004\u0012\u00028\u0000`\u0005H\u0014J\u001c\u0010\b\u001a\u00020\u0007*\u0012\u0012\u0004\u0012\u00028\u00000\u0004j\b\u0012\u0004\u0012\u00028\u0000`\u0005H\u0014J\"\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003*\u0012\u0012\u0004\u0012\u00028\u00000\u0004j\b\u0012\u0004\u0012\u00028\u0000`\u0005H\u0014J\"\u0010\n\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0004j\b\u0012\u0004\u0012\u00028\u0000`\u0005*\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0014J$\u0010\r\u001a\u00020\f*\u0012\u0012\u0004\u0012\u00028\u00000\u0004j\b\u0012\u0004\u0012\u00028\u0000`\u00052\u0006\u0010\u000b\u001a\u00020\u0007H\u0014J3\u0010\u0010\u001a\u00020\f*\u0012\u0012\u0004\u0012\u00028\u00000\u0004j\b\u0012\u0004\u0012\u00028\u0000`\u00052\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0017\u001a\u00020\u00128\u0016X\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001c"}, d2 = {"Lkotlinx/serialization/internal/x0;", "E", "Lkotlinx/serialization/internal/v;", "", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "q", "", "r", "v", "u", "size", "", "s", "index", "element", "t", "(Ljava/util/LinkedHashSet;ILjava/lang/Object;)V", "Lkotlinx/serialization/descriptors/f;", "b", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "Lwn/c;", "eSerializer", "<init>", "(Lwn/c;)V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public final class x0<E> extends v<E, Set<? extends E>, LinkedHashSet<E>> {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final f f43607b;

    public x0(@NotNull c<E> cVar) {
        super(cVar);
        this.f43607b = new w0(cVar.getDescriptor());
    }

    @NotNull
    public f getDescriptor() {
        return this.f43607b;
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: q */
    public LinkedHashSet<E> a() {
        return new LinkedHashSet<>();
    }

    /* access modifiers changed from: protected */
    /* renamed from: r */
    public int b(@NotNull LinkedHashSet<E> linkedHashSet) {
        return linkedHashSet.size();
    }

    /* access modifiers changed from: protected */
    /* renamed from: s */
    public void c(@NotNull LinkedHashSet<E> linkedHashSet, int i10) {
    }

    /* access modifiers changed from: protected */
    /* renamed from: t */
    public void n(@NotNull LinkedHashSet<E> linkedHashSet, int i10, E e10) {
        linkedHashSet.add(e10);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: u */
    public LinkedHashSet<E> k(@NotNull Set<? extends E> set) {
        LinkedHashSet<E> linkedHashSet = set instanceof LinkedHashSet ? (LinkedHashSet) set : null;
        return linkedHashSet == null ? new LinkedHashSet<>(set) : linkedHashSet;
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: v */
    public Set<E> l(@NotNull LinkedHashSet<E> linkedHashSet) {
        return linkedHashSet;
    }
}

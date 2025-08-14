package kotlinx.serialization.internal;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import wn.c;

@Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012*\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00028\u00000\u0004j\b\u0012\u0004\u0012\u00028\u0000`\u00050\u0002B\u0015\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0004j\b\u0012\u0004\u0012\u00028\u0000`\u0005H\u0014J\u001c\u0010\b\u001a\u00020\u0007*\u0012\u0012\u0004\u0012\u00028\u00000\u0004j\b\u0012\u0004\u0012\u00028\u0000`\u0005H\u0014J\"\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003*\u0012\u0012\u0004\u0012\u00028\u00000\u0004j\b\u0012\u0004\u0012\u00028\u0000`\u0005H\u0014J\"\u0010\n\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0004j\b\u0012\u0004\u0012\u00028\u0000`\u0005*\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0014J$\u0010\r\u001a\u00020\f*\u0012\u0012\u0004\u0012\u00028\u00000\u0004j\b\u0012\u0004\u0012\u00028\u0000`\u00052\u0006\u0010\u000b\u001a\u00020\u0007H\u0014J3\u0010\u0010\u001a\u00020\f*\u0012\u0012\u0004\u0012\u00028\u00000\u0004j\b\u0012\u0004\u0012\u00028\u0000`\u00052\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0017\u001a\u00020\u00128\u0016X\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001b"}, d2 = {"Lkotlinx/serialization/internal/f;", "E", "Lkotlinx/serialization/internal/v;", "", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "q", "", "r", "v", "u", "size", "", "s", "index", "element", "t", "(Ljava/util/ArrayList;ILjava/lang/Object;)V", "Lkotlinx/serialization/descriptors/f;", "b", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "Lwn/c;", "<init>", "(Lwn/c;)V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public final class f<E> extends v<E, List<? extends E>, ArrayList<E>> {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final kotlinx.serialization.descriptors.f f43504b;

    public f(@NotNull c<E> cVar) {
        super(cVar);
        this.f43504b = new e(cVar.getDescriptor());
    }

    @NotNull
    public kotlinx.serialization.descriptors.f getDescriptor() {
        return this.f43504b;
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: q */
    public ArrayList<E> a() {
        return new ArrayList<>();
    }

    /* access modifiers changed from: protected */
    /* renamed from: r */
    public int b(@NotNull ArrayList<E> arrayList) {
        return arrayList.size();
    }

    /* access modifiers changed from: protected */
    /* renamed from: s */
    public void c(@NotNull ArrayList<E> arrayList, int i10) {
        arrayList.ensureCapacity(i10);
    }

    /* access modifiers changed from: protected */
    /* renamed from: t */
    public void n(@NotNull ArrayList<E> arrayList, int i10, E e10) {
        arrayList.add(i10, e10);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: u */
    public ArrayList<E> k(@NotNull List<? extends E> list) {
        ArrayList<E> arrayList = list instanceof ArrayList ? (ArrayList) list : null;
        return arrayList == null ? new ArrayList<>(list) : arrayList;
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: v */
    public List<E> l(@NotNull ArrayList<E> arrayList) {
        return arrayList;
    }
}

package kotlinx.serialization.internal;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.descriptors.f;
import org.jetbrains.annotations.NotNull;
import wn.c;
import yn.c;
import yn.d;

@Metadata(bv = {}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0004B\u0017\b\u0004\u0012\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b¢\u0006\u0004\b#\u0010$J#\u0010\t\u001a\u00020\b*\u00028\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u0000H$¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00028\u00022\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005H\u0004¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00028\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0014¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010!\u0001\u0003%&'¨\u0006("}, d2 = {"Lkotlinx/serialization/internal/u;", "Element", "Collection", "Builder", "Lkotlinx/serialization/internal/a;", "", "index", "element", "", "n", "(Ljava/lang/Object;ILjava/lang/Object;)V", "Lyn/f;", "encoder", "value", "serialize", "(Lyn/f;Ljava/lang/Object;)V", "Lyn/c;", "decoder", "builder", "startIndex", "size", "g", "(Lyn/c;Ljava/lang/Object;II)V", "", "checkIndex", "h", "(Lyn/c;ILjava/lang/Object;Z)V", "Lwn/c;", "a", "Lwn/c;", "elementSerializer", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "(Lwn/c;)V", "Lkotlinx/serialization/internal/v;", "Lkotlinx/serialization/internal/u1;", "Lkotlinx/serialization/internal/x1;", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public abstract class u<Element, Collection, Builder> extends a<Element, Collection, Builder> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final c<Element> f43593a;

    private u(c<Element> cVar) {
        super((DefaultConstructorMarker) null);
        this.f43593a = cVar;
    }

    public /* synthetic */ u(c cVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar);
    }

    /* access modifiers changed from: protected */
    public final void g(@NotNull yn.c cVar, Builder builder, int i10, int i11) {
        boolean z10;
        if (i11 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            for (int i12 = 0; i12 < i11; i12++) {
                h(cVar, i10 + i12, builder, false);
            }
            return;
        }
        throw new IllegalArgumentException("Size must be known in advance when using READ_ALL".toString());
    }

    @NotNull
    public abstract f getDescriptor();

    /* access modifiers changed from: protected */
    public void h(@NotNull yn.c cVar, int i10, Builder builder, boolean z10) {
        n(builder, i10, c.a.c(cVar, getDescriptor(), i10, this.f43593a, (Object) null, 8, (Object) null));
    }

    /* access modifiers changed from: protected */
    public abstract void n(Builder builder, int i10, Element element);

    public void serialize(@NotNull yn.f fVar, Collection collection) {
        int e10 = e(collection);
        f descriptor = getDescriptor();
        d j10 = fVar.j(descriptor, e10);
        Iterator d10 = d(collection);
        for (int i10 = 0; i10 < e10; i10++) {
            j10.e(getDescriptor(), i10, this.f43593a, d10.next());
        }
        j10.c(descriptor);
    }
}

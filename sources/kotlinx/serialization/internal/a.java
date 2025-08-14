package kotlinx.serialization.internal;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import wn.c;
import yn.e;

@Metadata(bv = {}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010(\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u00028\u00010\u0004B\t\b\u0004¢\u0006\u0004\b(\u0010)J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u0002H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u000b\u001a\u00020\b*\u00028\u0001H$¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r*\u00028\u0001H$¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00028\u0002H$¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\b*\u00028\u0002H$¢\u0006\u0004\b\u0012\u0010\fJ\u0013\u0010\u0013\u001a\u00028\u0001*\u00028\u0002H$¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0015\u001a\u00028\u0002*\u00028\u0001H$¢\u0006\u0004\b\u0015\u0010\u0014J\u001b\u0010\u0018\u001a\u00020\u0017*\u00028\u00022\u0006\u0010\u0016\u001a\u00020\bH$¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001c\u001a\u00028\u00012\u0006\u0010\u0006\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00018\u0001H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00028\u00012\u0006\u0010\u0006\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ1\u0010#\u001a\u00020\u00172\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\b2\u0006\u0010\u0007\u001a\u00028\u00022\b\b\u0002\u0010\"\u001a\u00020!H$¢\u0006\u0004\b#\u0010$J/\u0010&\u001a\u00020\u00172\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u00022\u0006\u0010%\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\bH$¢\u0006\u0004\b&\u0010'\u0001\u0002*+¨\u0006,"}, d2 = {"Lkotlinx/serialization/internal/a;", "Element", "Collection", "Builder", "Lwn/c;", "Lyn/c;", "decoder", "builder", "", "j", "(Lyn/c;Ljava/lang/Object;)I", "e", "(Ljava/lang/Object;)I", "", "d", "(Ljava/lang/Object;)Ljava/util/Iterator;", "a", "()Ljava/lang/Object;", "b", "l", "(Ljava/lang/Object;)Ljava/lang/Object;", "k", "size", "", "c", "(Ljava/lang/Object;I)V", "Lyn/e;", "previous", "f", "(Lyn/e;Ljava/lang/Object;)Ljava/lang/Object;", "deserialize", "(Lyn/e;)Ljava/lang/Object;", "index", "", "checkIndex", "h", "(Lyn/c;ILjava/lang/Object;Z)V", "startIndex", "g", "(Lyn/c;Ljava/lang/Object;II)V", "<init>", "()V", "Lkotlinx/serialization/internal/u;", "Lkotlinx/serialization/internal/e1;", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public abstract class a<Element, Collection, Builder> implements c<Collection> {
    private a() {
    }

    public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ void i(a aVar, yn.c cVar, int i10, Object obj, boolean z10, int i11, Object obj2) {
        if (obj2 == null) {
            if ((i11 & 8) != 0) {
                z10 = true;
            }
            aVar.h(cVar, i10, obj, z10);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readElement");
    }

    private final int j(yn.c cVar, Builder builder) {
        int k10 = cVar.k(getDescriptor());
        c(builder, k10);
        return k10;
    }

    /* access modifiers changed from: protected */
    public abstract Builder a();

    /* access modifiers changed from: protected */
    public abstract int b(Builder builder);

    /* access modifiers changed from: protected */
    public abstract void c(Builder builder, int i10);

    /* access modifiers changed from: protected */
    @NotNull
    public abstract Iterator<Element> d(Collection collection);

    public Collection deserialize(@NotNull e eVar) {
        return f(eVar, (Object) null);
    }

    /* access modifiers changed from: protected */
    public abstract int e(Collection collection);

    public final Collection f(@NotNull e eVar, Collection collection) {
        Object obj;
        if (collection == null || (obj = k(collection)) == null) {
            obj = a();
        }
        int b10 = b(obj);
        yn.c b11 = eVar.b(getDescriptor());
        if (!b11.o()) {
            while (true) {
                int n10 = b11.n(getDescriptor());
                if (n10 == -1) {
                    break;
                }
                i(this, b11, b10 + n10, obj, false, 8, (Object) null);
            }
        } else {
            g(b11, obj, b10, j(b11, obj));
        }
        b11.c(getDescriptor());
        return l(obj);
    }

    /* access modifiers changed from: protected */
    public abstract void g(@NotNull yn.c cVar, Builder builder, int i10, int i11);

    /* access modifiers changed from: protected */
    public abstract void h(@NotNull yn.c cVar, int i10, Builder builder, boolean z10);

    /* access modifiers changed from: protected */
    public abstract Builder k(Collection collection);

    /* access modifiers changed from: protected */
    public abstract Collection l(Builder builder);
}

package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import wn.c;
import wn.k;
import yn.c;
import yn.d;
import yn.e;
import yn.f;

@Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u00028\u00020\u0004B%\b\u0004\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u0007\u001a\u00028\u00022\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u0001H$¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00028\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00028\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0004X\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R \u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0004X\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015R\u0018\u0010\u0005\u001a\u00028\u0000*\u00028\u00028$X¤\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u001aR\u0018\u0010\u0006\u001a\u00028\u0001*\u00028\u00028$X¤\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u001a\u0001\u0002\u001d\u001e¨\u0006\u001f"}, d2 = {"Lkotlinx/serialization/internal/t0;", "K", "V", "R", "Lwn/c;", "key", "value", "c", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "Lyn/f;", "encoder", "", "serialize", "(Lyn/f;Ljava/lang/Object;)V", "Lyn/e;", "decoder", "deserialize", "(Lyn/e;)Ljava/lang/Object;", "a", "Lwn/c;", "getKeySerializer", "()Lwn/c;", "keySerializer", "b", "getValueSerializer", "valueSerializer", "(Ljava/lang/Object;)Ljava/lang/Object;", "<init>", "(Lwn/c;Lwn/c;)V", "Lkotlinx/serialization/internal/c1;", "Lkotlinx/serialization/internal/k1;", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public abstract class t0<K, V, R> implements c<R> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final c<K> f43589a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final c<V> f43590b;

    private t0(c<K> cVar, c<V> cVar2) {
        this.f43589a = cVar;
        this.f43590b = cVar2;
    }

    public /* synthetic */ t0(c cVar, c cVar2, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, cVar2);
    }

    /* access modifiers changed from: protected */
    public abstract K a(R r10);

    /* access modifiers changed from: protected */
    public abstract V b(R r10);

    /* access modifiers changed from: protected */
    public abstract R c(K k10, V v10);

    public R deserialize(@NotNull e eVar) {
        yn.c b10 = eVar.b(getDescriptor());
        if (b10.o()) {
            yn.c cVar = b10;
            return c(c.a.c(cVar, getDescriptor(), 0, this.f43589a, (Object) null, 8, (Object) null), c.a.c(cVar, getDescriptor(), 1, this.f43590b, (Object) null, 8, (Object) null));
        }
        Object a10 = i2.f43533a;
        Object a11 = i2.f43533a;
        while (true) {
            int n10 = b10.n(getDescriptor());
            if (n10 == -1) {
                b10.c(getDescriptor());
                if (a10 == i2.f43533a) {
                    throw new k("Element 'key' is missing");
                } else if (a11 != i2.f43533a) {
                    return c(a10, a11);
                } else {
                    throw new k("Element 'value' is missing");
                }
            } else if (n10 == 0) {
                a10 = c.a.c(b10, getDescriptor(), 0, this.f43589a, (Object) null, 8, (Object) null);
            } else if (n10 == 1) {
                a11 = c.a.c(b10, getDescriptor(), 1, this.f43590b, (Object) null, 8, (Object) null);
            } else {
                throw new k("Invalid index: " + n10);
            }
        }
    }

    public void serialize(@NotNull f fVar, R r10) {
        d b10 = fVar.b(getDescriptor());
        b10.e(getDescriptor(), 0, this.f43589a, a(r10));
        b10.e(getDescriptor(), 1, this.f43590b, b(r10));
        b10.c(getDescriptor());
    }
}

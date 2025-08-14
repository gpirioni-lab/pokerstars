package kotlinx.serialization.internal;

import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.a;
import kotlinx.serialization.descriptors.e;
import kotlinx.serialization.descriptors.f;
import org.jetbrains.annotations.NotNull;
import wn.c;
import yn.c;
import yn.d;

@Metadata(bv = {}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u0003*\u0014\b\u0003\u0010\u0005*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042 \u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0006B%\b\u0004\u0012\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001b\u0012\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00010\u001b¢\u0006\u0004\b(\u0010)J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u00032\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0004¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00028\u00032\u0006\u0010\u0013\u001a\u00020\u0012H\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00028\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00010\u001b8\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u001fR\u0014\u0010'\u001a\u00020$8&X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&\u0001\u0002*+¨\u0006,"}, d2 = {"Lkotlinx/serialization/internal/e1;", "Key", "Value", "Collection", "", "Builder", "Lkotlinx/serialization/internal/a;", "", "Lyn/c;", "decoder", "builder", "", "startIndex", "size", "", "o", "(Lyn/c;Ljava/util/Map;II)V", "index", "", "checkIndex", "p", "(Lyn/c;ILjava/util/Map;Z)V", "Lyn/f;", "encoder", "value", "serialize", "(Lyn/f;Ljava/lang/Object;)V", "Lwn/c;", "a", "Lwn/c;", "m", "()Lwn/c;", "keySerializer", "b", "n", "valueSerializer", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "(Lwn/c;Lwn/c;)V", "Lkotlinx/serialization/internal/k0;", "Lkotlinx/serialization/internal/v0;", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public abstract class e1<Key, Value, Collection, Builder extends Map<Key, Value>> extends a<Map.Entry<? extends Key, ? extends Value>, Collection, Builder> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final c<Key> f43500a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final c<Value> f43501b;

    private e1(c<Key> cVar, c<Value> cVar2) {
        super((DefaultConstructorMarker) null);
        this.f43500a = cVar;
        this.f43501b = cVar2;
    }

    public /* synthetic */ e1(c cVar, c cVar2, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, cVar2);
    }

    @NotNull
    public abstract f getDescriptor();

    @NotNull
    public final c<Key> m() {
        return this.f43500a;
    }

    @NotNull
    public final c<Value> n() {
        return this.f43501b;
    }

    /* access modifiers changed from: protected */
    /* renamed from: o */
    public final void g(@NotNull yn.c cVar, @NotNull Builder builder, int i10, int i11) {
        boolean z10;
        if (i11 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            a q10 = m.q(m.r(0, i11 * 2), 2);
            int d10 = q10.d();
            int e10 = q10.e();
            int f10 = q10.f();
            if ((f10 > 0 && d10 <= e10) || (f10 < 0 && e10 <= d10)) {
                while (true) {
                    h(cVar, i10 + d10, builder, false);
                    if (d10 != e10) {
                        d10 += f10;
                    } else {
                        return;
                    }
                }
            }
        } else {
            throw new IllegalArgumentException("Size must be known in advance when using READ_ALL".toString());
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: p */
    public final void h(@NotNull yn.c cVar, int i10, @NotNull Builder builder, boolean z10) {
        int i11;
        Value value;
        Object c10 = c.a.c(cVar, getDescriptor(), i10, this.f43500a, (Object) null, 8, (Object) null);
        boolean z11 = true;
        if (z10) {
            i11 = cVar.n(getDescriptor());
            if (i11 != i10 + 1) {
                z11 = false;
            }
            if (!z11) {
                throw new IllegalArgumentException(("Value must follow key in a map, index for key: " + i10 + ", returned index for value: " + i11).toString());
            }
        } else {
            i11 = i10 + 1;
        }
        int i12 = i11;
        if (!builder.containsKey(c10) || (this.f43501b.getDescriptor().getKind() instanceof e)) {
            value = c.a.c(cVar, getDescriptor(), i12, this.f43501b, (Object) null, 8, (Object) null);
        } else {
            value = cVar.z(getDescriptor(), i12, this.f43501b, n0.j(builder, c10));
        }
        builder.put(c10, value);
    }

    public void serialize(@NotNull yn.f fVar, Collection collection) {
        int e10 = e(collection);
        f descriptor = getDescriptor();
        d j10 = fVar.j(descriptor, e10);
        Iterator d10 = d(collection);
        int i10 = 0;
        while (d10.hasNext()) {
            Map.Entry entry = (Map.Entry) d10.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i11 = i10 + 1;
            j10.e(getDescriptor(), i10, m(), key);
            j10.e(getDescriptor(), i11, n(), value);
            i10 = i11 + 1;
        }
        j10.c(descriptor);
    }
}

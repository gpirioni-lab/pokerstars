package kotlinx.serialization.internal;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.s1;
import org.jetbrains.annotations.NotNull;
import wn.c;
import yn.d;
import yn.e;

@Metadata(bv = {}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b!\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u000e\b\u0002\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00010\u00032\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0005B\u0017\b\u0000\u0012\f\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000-¢\u0006\u0004\b/\u00100J\u0013\u0010\u0007\u001a\u00020\u0006*\u00028\u0002H\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\t\u001a\u00028\u0001*\u00028\u0002H\u0004¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\r\u001a\u00020\f*\u00028\u00022\u0006\u0010\u000b\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f*\u00028\u0001H\u0004¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0014\u001a\u00020\f*\u00028\u00022\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00028\u0002H\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00028\u0001H$¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00028\u00012\u0006\u0010\u000b\u001a\u00020\u0006H$¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010!\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001f2\u0006\u0010 \u001a\u00028\u0001¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00028\u00012\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&R\u0017\u0010,\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+¨\u00061"}, d2 = {"Lkotlinx/serialization/internal/u1;", "Element", "Array", "Lkotlinx/serialization/internal/s1;", "Builder", "Lkotlinx/serialization/internal/u;", "", "p", "(Lkotlinx/serialization/internal/s1;)I", "t", "(Lkotlinx/serialization/internal/s1;)Ljava/lang/Object;", "size", "", "q", "(Lkotlinx/serialization/internal/s1;I)V", "", "d", "(Ljava/lang/Object;)Ljava/util/Iterator;", "index", "element", "s", "(Lkotlinx/serialization/internal/s1;ILjava/lang/Object;)V", "o", "()Lkotlinx/serialization/internal/s1;", "r", "()Ljava/lang/Object;", "Lyn/d;", "encoder", "content", "u", "(Lyn/d;Ljava/lang/Object;I)V", "Lyn/f;", "value", "serialize", "(Lyn/f;Ljava/lang/Object;)V", "Lyn/e;", "decoder", "deserialize", "(Lyn/e;)Ljava/lang/Object;", "Lkotlinx/serialization/descriptors/f;", "b", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "Lwn/c;", "primitiveSerializer", "<init>", "(Lwn/c;)V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public abstract class u1<Element, Array, Builder extends s1<Array>> extends u<Element, Array, Builder> {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final f f43594b;

    public u1(@NotNull c<Element> cVar) {
        super(cVar, (DefaultConstructorMarker) null);
        this.f43594b = new t1(cVar.getDescriptor());
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final Iterator<Element> d(Array array) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead".toString());
    }

    public final Array deserialize(@NotNull e eVar) {
        return f(eVar, null);
    }

    @NotNull
    public final f getDescriptor() {
        return this.f43594b;
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: o */
    public final Builder a() {
        return (s1) k(r());
    }

    /* access modifiers changed from: protected */
    /* renamed from: p */
    public final int b(@NotNull Builder builder) {
        return builder.d();
    }

    /* access modifiers changed from: protected */
    /* renamed from: q */
    public final void c(@NotNull Builder builder, int i10) {
        builder.b(i10);
    }

    /* access modifiers changed from: protected */
    public abstract Array r();

    /* access modifiers changed from: protected */
    /* renamed from: s */
    public final void n(@NotNull Builder builder, int i10, Element element) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead".toString());
    }

    public final void serialize(@NotNull yn.f fVar, Array array) {
        int e10 = e(array);
        f fVar2 = this.f43594b;
        d j10 = fVar.j(fVar2, e10);
        u(j10, array, e10);
        j10.c(fVar2);
    }

    /* access modifiers changed from: protected */
    /* renamed from: t */
    public final Array l(@NotNull Builder builder) {
        return builder.a();
    }

    /* access modifiers changed from: protected */
    public abstract void u(@NotNull d dVar, Array array, int i10);
}

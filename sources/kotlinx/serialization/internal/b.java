package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.m0;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;
import wn.c;
import wn.g;
import wn.k;
import wn.l;
import yn.c;
import yn.e;
import yn.f;

@Metadata(bv = {}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\t\b\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J$\u0010\u0015\u001a\f\u0012\u0006\b\u0001\u0012\u00028\u0000\u0018\u00010\u00142\u0006\u0010\u000f\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0017J'\u0010\u0017\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00162\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u0000H\u0017¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u00198&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Lkotlinx/serialization/internal/b;", "", "T", "Lwn/c;", "Lyn/c;", "compositeDecoder", "b", "(Lyn/c;)Ljava/lang/Object;", "Lyn/f;", "encoder", "value", "", "serialize", "(Lyn/f;Ljava/lang/Object;)V", "Lyn/e;", "decoder", "deserialize", "(Lyn/e;)Ljava/lang/Object;", "", "klassName", "Lwn/b;", "c", "Lwn/l;", "d", "(Lyn/f;Ljava/lang/Object;)Lwn/l;", "Lkotlin/reflect/d;", "e", "()Lkotlin/reflect/d;", "baseClass", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public abstract class b<T> implements c<T> {
    /* access modifiers changed from: private */
    public final T b(yn.c cVar) {
        return c.a.c(cVar, getDescriptor(), 1, g.a(this, cVar, cVar.m(getDescriptor(), 0)), (Object) null, 8, (Object) null);
    }

    public wn.b<? extends T> c(@NotNull yn.c cVar, String str) {
        return cVar.a().d(e(), str);
    }

    public l<T> d(@NotNull f fVar, @NotNull T t10) {
        return fVar.a().e(e(), t10);
    }

    @NotNull
    public final T deserialize(@NotNull e eVar) {
        T t10;
        kotlinx.serialization.descriptors.f descriptor = getDescriptor();
        yn.c b10 = eVar.b(descriptor);
        m0 m0Var = new m0();
        if (b10.o()) {
            t10 = b(b10);
        } else {
            t10 = null;
            while (true) {
                int n10 = b10.n(getDescriptor());
                if (n10 != -1) {
                    if (n10 == 0) {
                        m0Var.f39149a = b10.m(getDescriptor(), n10);
                    } else if (n10 != 1) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Invalid index in polymorphic deserialization of ");
                        String str = (String) m0Var.f39149a;
                        if (str == null) {
                            str = "unknown class";
                        }
                        sb2.append(str);
                        sb2.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                        sb2.append(n10);
                        throw new k(sb2.toString());
                    } else {
                        T t11 = m0Var.f39149a;
                        if (t11 != null) {
                            m0Var.f39149a = t11;
                            wn.b a10 = g.a(this, b10, (String) t11);
                            t10 = c.a.c(b10, getDescriptor(), n10, a10, (Object) null, 8, (Object) null);
                        } else {
                            throw new IllegalArgumentException("Cannot read polymorphic value before its type token".toString());
                        }
                    }
                } else if (t10 == null) {
                    throw new IllegalArgumentException(("Polymorphic value has not been read for class " + ((String) m0Var.f39149a)).toString());
                }
            }
        }
        b10.c(descriptor);
        return t10;
    }

    @NotNull
    public abstract d<T> e();

    public final void serialize(@NotNull f fVar, @NotNull T t10) {
        l b10 = g.b(this, fVar, t10);
        kotlinx.serialization.descriptors.f descriptor = getDescriptor();
        yn.d b11 = fVar.b(descriptor);
        b11.y(getDescriptor(), 0, b10.getDescriptor().h());
        b11.e(getDescriptor(), 1, b10, t10);
        b11.c(descriptor);
    }
}

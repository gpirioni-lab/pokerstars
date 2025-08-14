package wn;

import kotlin.Metadata;
import kotlin.jvm.internal.n0;
import kotlinx.serialization.internal.b;
import org.jetbrains.annotations.NotNull;
import sk.i;
import yn.c;
import yn.f;

@Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a6\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007\u001a9\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"", "T", "Lkotlinx/serialization/internal/b;", "Lyn/c;", "decoder", "", "klassName", "Lwn/b;", "a", "Lyn/f;", "encoder", "value", "Lwn/l;", "b", "(Lkotlinx/serialization/internal/b;Lyn/f;Ljava/lang/Object;)Lwn/l;", "kotlinx-serialization-core"}, k = 2, mv = {1, 7, 1})
public final class g {
    @NotNull
    public static final <T> b<? extends T> a(@NotNull b<T> bVar, @NotNull c cVar, String str) {
        b<? extends T> c10 = bVar.c(cVar, str);
        if (c10 != null) {
            return c10;
        }
        kotlinx.serialization.internal.c.a(str, bVar.e());
        throw new i();
    }

    @NotNull
    public static final <T> l<T> b(@NotNull b<T> bVar, @NotNull f fVar, @NotNull T t10) {
        l<T> d10 = bVar.d(fVar, t10);
        if (d10 != null) {
            return d10;
        }
        kotlinx.serialization.internal.c.b(n0.b(t10.getClass()), bVar.e());
        throw new i();
    }
}

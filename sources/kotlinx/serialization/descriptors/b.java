package kotlinx.serialization.descriptors;

import java.util.List;
import kotlin.Metadata;
import kotlin.reflect.d;
import kotlinx.serialization.internal.y1;
import org.jetbrains.annotations.NotNull;
import wn.c;

@Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007\u001a\u0018\u0010\u0006\u001a\u00020\u0001*\u00020\u00012\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0000\"$\u0010\u000b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0004*\u00020\u00018FX\u0004¢\u0006\f\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lbo/d;", "Lkotlinx/serialization/descriptors/f;", "descriptor", "b", "Lkotlin/reflect/d;", "context", "c", "a", "(Lkotlinx/serialization/descriptors/f;)Lkotlin/reflect/d;", "getCapturedKClass$annotations", "(Lkotlinx/serialization/descriptors/f;)V", "capturedKClass", "kotlinx-serialization-core"}, k = 2, mv = {1, 7, 1})
public final class b {
    public static final d<?> a(@NotNull f fVar) {
        if (fVar instanceof c) {
            return ((c) fVar).f43422b;
        }
        if (fVar instanceof y1) {
            return a(((y1) fVar).j());
        }
        return null;
    }

    public static final f b(@NotNull bo.d dVar, @NotNull f fVar) {
        c c10;
        d<?> a10 = a(fVar);
        if (a10 == null || (c10 = bo.d.c(dVar, a10, (List) null, 2, (Object) null)) == null) {
            return null;
        }
        return c10.getDescriptor();
    }

    @NotNull
    public static final f c(@NotNull f fVar, @NotNull d<?> dVar) {
        return new c(fVar, dVar);
    }
}

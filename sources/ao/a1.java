package ao;

import bo.d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.b;
import kotlinx.serialization.descriptors.e;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.descriptors.i;
import kotlinx.serialization.descriptors.j;
import org.jetbrains.annotations.NotNull;
import zn.a;

@Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0014\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u001a\u0014\u0010\u0007\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¨\u0006\b"}, d2 = {"Lzn/a;", "Lkotlinx/serialization/descriptors/f;", "desc", "Lao/z0;", "b", "Lbo/d;", "module", "a", "kotlinx-serialization-json"}, k = 2, mv = {1, 7, 1})
public final class a1 {
    @NotNull
    public static final f a(@NotNull f fVar, @NotNull d dVar) {
        f a10;
        if (Intrinsics.a(fVar.getKind(), i.a.f43442a)) {
            f b10 = b.b(dVar, fVar);
            if (b10 == null || (a10 = a(b10, dVar)) == null) {
                return fVar;
            }
            return a10;
        } else if (fVar.isInline()) {
            return a(fVar.g(0), dVar);
        } else {
            return fVar;
        }
    }

    @NotNull
    public static final z0 b(@NotNull a aVar, @NotNull f fVar) {
        i kind = fVar.getKind();
        if (kind instanceof kotlinx.serialization.descriptors.d) {
            return z0.POLY_OBJ;
        }
        if (Intrinsics.a(kind, j.b.f43445a)) {
            return z0.LIST;
        }
        if (!Intrinsics.a(kind, j.c.f43446a)) {
            return z0.OBJ;
        }
        f a10 = a(fVar.g(0), aVar.a());
        i kind2 = a10.getKind();
        if ((kind2 instanceof e) || Intrinsics.a(kind2, i.b.f43443a)) {
            return z0.MAP;
        }
        if (aVar.f().b()) {
            return z0.LIST;
        }
        throw b0.d(a10);
    }
}

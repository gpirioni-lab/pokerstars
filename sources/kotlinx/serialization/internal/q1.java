package kotlinx.serialization.internal;

import java.util.Arrays;
import java.util.Iterator;
import kotlin.Metadata;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.descriptors.g;
import kotlinx.serialization.descriptors.i;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a!\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00000\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lkotlinx/serialization/descriptors/f;", "", "typeParams", "", "a", "(Lkotlinx/serialization/descriptors/f;[Lkotlinx/serialization/descriptors/f;)I", "kotlinx-serialization-core"}, k = 2, mv = {1, 7, 1})
public final class q1 {
    public static final int a(@NotNull f fVar, @NotNull f[] fVarArr) {
        int i10;
        int hashCode = (fVar.h().hashCode() * 31) + Arrays.hashCode(fVarArr);
        Iterable<f> a10 = g.a(fVar);
        Iterator<f> it = a10.iterator();
        int i11 = 1;
        int i12 = 1;
        while (true) {
            int i13 = 0;
            if (!it.hasNext()) {
                break;
            }
            int i14 = i12 * 31;
            String h10 = it.next().h();
            if (h10 != null) {
                i13 = h10.hashCode();
            }
            i12 = i14 + i13;
        }
        for (f kind : a10) {
            int i15 = i11 * 31;
            i kind2 = kind.getKind();
            if (kind2 != null) {
                i10 = kind2.hashCode();
            } else {
                i10 = 0;
            }
            i11 = i15 + i10;
        }
        return (((hashCode * 31) + i12) * 31) + i11;
    }
}

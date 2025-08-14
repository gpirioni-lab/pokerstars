package kotlinx.serialization.internal;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.reflect.d;
import kotlin.reflect.e;
import kotlin.reflect.p;
import kotlin.reflect.q;
import kotlinx.serialization.descriptors.f;
import org.jetbrains.annotations.NotNull;
import wn.k;

@Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a\u0012\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0000\u001a!\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005*\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0010\u0010\n\u001a\u00020\t*\u0006\u0012\u0002\b\u00030\bH\u0000\u001a\u0012\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\b*\u00020\u000bH\u0000\" \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00000\u00058\u0002X\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u0012\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lkotlinx/serialization/descriptors/f;", "", "", "a", "", "", "b", "(Ljava/util/List;)[Lkotlinx/serialization/descriptors/f;", "Lkotlin/reflect/d;", "", "d", "Lkotlin/reflect/p;", "", "c", "[Lkotlinx/serialization/descriptors/f;", "getEMPTY_DESCRIPTOR_ARRAY$annotations", "()V", "EMPTY_DESCRIPTOR_ARRAY", "kotlinx-serialization-core"}, k = 2, mv = {1, 7, 1})
public final class o1 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final f[] f43563a = new f[0];

    @NotNull
    public static final Set<String> a(@NotNull f fVar) {
        if (fVar instanceof n) {
            return ((n) fVar).a();
        }
        HashSet hashSet = new HashSet(fVar.d());
        int d10 = fVar.d();
        for (int i10 = 0; i10 < d10; i10++) {
            hashSet.add(fVar.e(i10));
        }
        return hashSet;
    }

    @NotNull
    public static final f[] b(List<? extends f> list) {
        boolean z10;
        f[] fVarArr;
        if (list == null || list.isEmpty()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            list = null;
        }
        if (list == null || (fVarArr = (f[]) list.toArray(new f[0])) == null) {
            return f43563a;
        }
        return fVarArr;
    }

    @NotNull
    public static final d<Object> c(@NotNull p pVar) {
        e c10 = pVar.c();
        if (c10 instanceof d) {
            return (d) c10;
        }
        if (c10 instanceof q) {
            throw new IllegalStateException(("Captured type paramerer " + c10 + " from generic non-reified function. Such functionality cannot be supported as " + c10 + " is erased, either specify serializer explicitly or make calling function inline with reified " + c10).toString());
        }
        throw new IllegalStateException(("Only KClass supported as classifier, got " + c10).toString());
    }

    @NotNull
    public static final Void d(@NotNull d<?> dVar) {
        throw new k("Serializer for class '" + dVar.n() + "' is not found.\nMark the class as @Serializable or provide the serializer explicitly.");
    }
}

package ao;

import java.util.Set;
import kotlin.Metadata;
import kotlinx.serialization.descriptors.f;
import org.jetbrains.annotations.NotNull;
import sk.a0;
import sk.c0;
import sk.e0;
import sk.h0;
import xn.a;

@Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\" \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0002X\u0004¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u0012\u0004\b\u0004\u0010\u0005\"\u0018\u0010\t\u001a\u00020\u0007*\u00020\u00018@X\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\b¨\u0006\n"}, d2 = {"", "Lkotlinx/serialization/descriptors/f;", "a", "Ljava/util/Set;", "getUnsignedNumberDescriptors$annotations", "()V", "unsignedNumberDescriptors", "", "(Lkotlinx/serialization/descriptors/f;)Z", "isUnsignedNumber", "kotlinx-serialization-json"}, k = 2, mv = {1, 7, 1})
public final class u0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final Set<f> f41255a = t0.i(a.G(c0.f39758b).getDescriptor(), a.H(e0.f39767b).getDescriptor(), a.F(a0.f39752b).getDescriptor(), a.I(h0.f39774b).getDescriptor());

    public static final boolean a(@NotNull f fVar) {
        return fVar.isInline() && f41255a.contains(fVar);
    }
}

package kotlinx.serialization.internal;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.f;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0013\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002R\u001a\u0010\n\u001a\u00020\u00068\u0016XD¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\u0012"}, d2 = {"Lkotlinx/serialization/internal/n0;", "Lkotlinx/serialization/internal/PluginGeneratedSerialDescriptor;", "", "hashCode", "", "other", "", "equals", "m", "Z", "isInline", "()Z", "", "name", "Lkotlinx/serialization/internal/i0;", "generatedSerializer", "<init>", "(Ljava/lang/String;Lkotlinx/serialization/internal/i0;)V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public final class n0 extends PluginGeneratedSerialDescriptor {

    /* renamed from: m  reason: collision with root package name */
    private final boolean f43559m = true;

    public n0(@NotNull String str, @NotNull i0<?> i0Var) {
        super(str, i0Var, 1);
    }

    public boolean equals(Object obj) {
        boolean z10;
        if (this == obj) {
            return true;
        }
        if (obj instanceof n0) {
            f fVar = (f) obj;
            if (Intrinsics.a(h(), fVar.h())) {
                n0 n0Var = (n0) obj;
                if (!n0Var.isInline() || !Arrays.equals(o(), n0Var.o())) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10 && d() == fVar.d()) {
                    int d10 = d();
                    int i10 = 0;
                    while (i10 < d10) {
                        if (Intrinsics.a(g(i10).h(), fVar.g(i10).h()) && Intrinsics.a(g(i10).getKind(), fVar.g(i10).getKind())) {
                            i10++;
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return super.hashCode() * 31;
    }

    public boolean isInline() {
        return this.f43559m;
    }
}

package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.r;
import org.jetbrains.annotations.NotNull;
import xn.a;
import yn.c;
import yn.d;

@Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\f\u0010\u0006\u001a\u00020\u0004*\u00020\u0002H\u0014J\f\u0010\u0007\u001a\u00020\u0005*\u00020\u0002H\u0014J\b\u0010\b\u001a\u00020\u0002H\u0014J(\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0014J \u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0004H\u0014¨\u0006\u0018"}, d2 = {"Lkotlinx/serialization/internal/q0;", "Lwn/c;", "", "Lkotlinx/serialization/internal/u1;", "", "Lkotlinx/serialization/internal/p0;", "v", "y", "w", "Lyn/c;", "decoder", "index", "builder", "", "checkIndex", "", "x", "Lyn/d;", "encoder", "content", "size", "z", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public final class q0 extends u1<Integer, int[], p0> {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final q0 f43573c = new q0();

    private q0() {
        super(a.B(r.f39153a));
    }

    /* access modifiers changed from: protected */
    /* renamed from: v */
    public int e(@NotNull int[] iArr) {
        return iArr.length;
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: w */
    public int[] r() {
        return new int[0];
    }

    /* access modifiers changed from: protected */
    /* renamed from: x */
    public void h(@NotNull c cVar, int i10, @NotNull p0 p0Var, boolean z10) {
        p0Var.e(cVar.i(getDescriptor(), i10));
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: y */
    public p0 k(@NotNull int[] iArr) {
        return new p0(iArr);
    }

    /* access modifiers changed from: protected */
    /* renamed from: z */
    public void u(@NotNull d dVar, @NotNull int[] iArr, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            dVar.w(getDescriptor(), i11, iArr[i11]);
        }
    }
}

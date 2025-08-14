package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import xn.a;
import yn.c;
import yn.d;

@Metadata(bv = {}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\f\u0010\u0007\u001a\u00020\u0006*\u00020\u0002H\u0014J\f\u0010\b\u001a\u00020\u0005*\u00020\u0002H\u0014J\b\u0010\t\u001a\u00020\u0002H\u0014J(\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH\u0014J \u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0006H\u0014¨\u0006\u0019"}, d2 = {"Lkotlinx/serialization/internal/g0;", "Lwn/c;", "", "Lkotlinx/serialization/internal/u1;", "", "Lkotlinx/serialization/internal/f0;", "", "v", "y", "w", "Lyn/c;", "decoder", "index", "builder", "", "checkIndex", "", "x", "Lyn/d;", "encoder", "content", "size", "z", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public final class g0 extends u1<Float, float[], f0> {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final g0 f43517c = new g0();

    private g0() {
        super(a.A(l.f39147a));
    }

    /* access modifiers changed from: protected */
    /* renamed from: v */
    public int e(@NotNull float[] fArr) {
        return fArr.length;
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: w */
    public float[] r() {
        return new float[0];
    }

    /* access modifiers changed from: protected */
    /* renamed from: x */
    public void h(@NotNull c cVar, int i10, @NotNull f0 f0Var, boolean z10) {
        f0Var.e(cVar.v(getDescriptor(), i10));
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: y */
    public f0 k(@NotNull float[] fArr) {
        return new f0(fArr);
    }

    /* access modifiers changed from: protected */
    /* renamed from: z */
    public void u(@NotNull d dVar, @NotNull float[] fArr, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            dVar.s(getDescriptor(), i11, fArr[i11]);
        }
    }
}

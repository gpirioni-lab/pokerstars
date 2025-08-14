package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.d;
import org.jetbrains.annotations.NotNull;
import xn.a;
import yn.c;

@Metadata(bv = {}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\f\u0010\u0007\u001a\u00020\u0006*\u00020\u0002H\u0014J\f\u0010\b\u001a\u00020\u0005*\u00020\u0002H\u0014J\b\u0010\t\u001a\u00020\u0002H\u0014J(\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0004H\u0014J \u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0006H\u0014¨\u0006\u0018"}, d2 = {"Lkotlinx/serialization/internal/h;", "Lwn/c;", "", "Lkotlinx/serialization/internal/u1;", "", "Lkotlinx/serialization/internal/g;", "", "v", "y", "w", "Lyn/c;", "decoder", "index", "builder", "checkIndex", "", "x", "Lyn/d;", "encoder", "content", "size", "z", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public final class h extends u1<Boolean, boolean[], g> {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final h f43519c = new h();

    private h() {
        super(a.w(d.f39130a));
    }

    /* access modifiers changed from: protected */
    /* renamed from: v */
    public int e(@NotNull boolean[] zArr) {
        return zArr.length;
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: w */
    public boolean[] r() {
        return new boolean[0];
    }

    /* access modifiers changed from: protected */
    /* renamed from: x */
    public void h(@NotNull c cVar, int i10, @NotNull g gVar, boolean z10) {
        gVar.e(cVar.D(getDescriptor(), i10));
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: y */
    public g k(@NotNull boolean[] zArr) {
        return new g(zArr);
    }

    /* access modifiers changed from: protected */
    /* renamed from: z */
    public void u(@NotNull yn.d dVar, @NotNull boolean[] zArr, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            dVar.x(getDescriptor(), i11, zArr[i11]);
        }
    }
}

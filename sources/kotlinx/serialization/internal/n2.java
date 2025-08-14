package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import sk.c0;
import sk.d0;
import xn.a;
import yn.c;
import yn.d;

@Metadata(bv = {}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u0007\u001a\u00020\u0006*\u00020\u0002H\u0014ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u0005*\u00020\u0002H\u0014ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\u0002H\u0014ø\u0001\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\fJ(\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0014J-\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0006H\u0014ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0019\u0010\u001aø\u0001\u0001\u0002\u000f\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019\n\u0002\b!¨\u0006\u001d"}, d2 = {"Lkotlinx/serialization/internal/n2;", "Lwn/c;", "Lsk/d0;", "Lkotlinx/serialization/internal/u1;", "Lsk/c0;", "Lkotlinx/serialization/internal/m2;", "", "v", "([I)I", "y", "([I)Lkotlinx/serialization/internal/m2;", "w", "()[I", "Lyn/c;", "decoder", "index", "builder", "", "checkIndex", "", "x", "Lyn/d;", "encoder", "content", "size", "z", "(Lyn/d;[II)V", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public final class n2 extends u1<c0, d0, m2> {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final n2 f43560c = new n2();

    private n2() {
        super(a.G(c0.f39758b));
    }

    public /* bridge */ /* synthetic */ int e(Object obj) {
        return v(((d0) obj).s());
    }

    public /* bridge */ /* synthetic */ Object k(Object obj) {
        return y(((d0) obj).s());
    }

    public /* bridge */ /* synthetic */ Object r() {
        return d0.b(w());
    }

    public /* bridge */ /* synthetic */ void u(d dVar, Object obj, int i10) {
        z(dVar, ((d0) obj).s(), i10);
    }

    /* access modifiers changed from: protected */
    public int v(@NotNull int[] iArr) {
        return d0.k(iArr);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public int[] w() {
        return d0.c(0);
    }

    /* access modifiers changed from: protected */
    /* renamed from: x */
    public void h(@NotNull c cVar, int i10, @NotNull m2 m2Var, boolean z10) {
        m2Var.e(c0.c(cVar.r(getDescriptor(), i10).h()));
    }

    /* access modifiers changed from: protected */
    @NotNull
    public m2 y(@NotNull int[] iArr) {
        return new m2(iArr, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: protected */
    public void z(@NotNull d dVar, @NotNull int[] iArr, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            dVar.f(getDescriptor(), i11).B(d0.i(iArr, i11));
        }
    }
}

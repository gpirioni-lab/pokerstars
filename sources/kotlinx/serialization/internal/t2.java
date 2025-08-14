package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import sk.h0;
import sk.i0;
import xn.a;
import yn.c;
import yn.d;

@Metadata(bv = {}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u0007\u001a\u00020\u0006*\u00020\u0002H\u0014ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u0005*\u00020\u0002H\u0014ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\u0002H\u0014ø\u0001\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\fJ(\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0014J-\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0006H\u0014ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0019\u0010\u001aø\u0001\u0001\u0002\u000f\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019\n\u0002\b!¨\u0006\u001d"}, d2 = {"Lkotlinx/serialization/internal/t2;", "Lwn/c;", "Lsk/i0;", "Lkotlinx/serialization/internal/u1;", "Lsk/h0;", "Lkotlinx/serialization/internal/s2;", "", "v", "([S)I", "y", "([S)Lkotlinx/serialization/internal/s2;", "w", "()[S", "Lyn/c;", "decoder", "index", "builder", "", "checkIndex", "", "x", "Lyn/d;", "encoder", "content", "size", "z", "(Lyn/d;[SI)V", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public final class t2 extends u1<h0, i0, s2> {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final t2 f43592c = new t2();

    private t2() {
        super(a.I(h0.f39774b));
    }

    public /* bridge */ /* synthetic */ int e(Object obj) {
        return v(((i0) obj).s());
    }

    public /* bridge */ /* synthetic */ Object k(Object obj) {
        return y(((i0) obj).s());
    }

    public /* bridge */ /* synthetic */ Object r() {
        return i0.b(w());
    }

    public /* bridge */ /* synthetic */ void u(d dVar, Object obj, int i10) {
        z(dVar, ((i0) obj).s(), i10);
    }

    /* access modifiers changed from: protected */
    public int v(@NotNull short[] sArr) {
        return i0.k(sArr);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public short[] w() {
        return i0.c(0);
    }

    /* access modifiers changed from: protected */
    /* renamed from: x */
    public void h(@NotNull c cVar, int i10, @NotNull s2 s2Var, boolean z10) {
        s2Var.e(h0.c(cVar.r(getDescriptor(), i10).t()));
    }

    /* access modifiers changed from: protected */
    @NotNull
    public s2 y(@NotNull short[] sArr) {
        return new s2(sArr, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: protected */
    public void z(@NotNull d dVar, @NotNull short[] sArr, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            dVar.f(getDescriptor(), i11).q(i0.i(sArr, i11));
        }
    }
}

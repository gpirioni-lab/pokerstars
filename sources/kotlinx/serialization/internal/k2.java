package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import sk.a0;
import sk.b0;
import xn.a;
import yn.c;
import yn.d;

@Metadata(bv = {}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u0007\u001a\u00020\u0006*\u00020\u0002H\u0014ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u0005*\u00020\u0002H\u0014ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\u0002H\u0014ø\u0001\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\fJ(\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0014J-\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0006H\u0014ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0019\u0010\u001aø\u0001\u0001\u0002\u000f\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019\n\u0002\b!¨\u0006\u001d"}, d2 = {"Lkotlinx/serialization/internal/k2;", "Lwn/c;", "Lsk/b0;", "Lkotlinx/serialization/internal/u1;", "Lsk/a0;", "Lkotlinx/serialization/internal/j2;", "", "v", "([B)I", "y", "([B)Lkotlinx/serialization/internal/j2;", "w", "()[B", "Lyn/c;", "decoder", "index", "builder", "", "checkIndex", "", "x", "Lyn/d;", "encoder", "content", "size", "z", "(Lyn/d;[BI)V", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public final class k2 extends u1<a0, b0, j2> {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final k2 f43549c = new k2();

    private k2() {
        super(a.F(a0.f39752b));
    }

    public /* bridge */ /* synthetic */ int e(Object obj) {
        return v(((b0) obj).s());
    }

    public /* bridge */ /* synthetic */ Object k(Object obj) {
        return y(((b0) obj).s());
    }

    public /* bridge */ /* synthetic */ Object r() {
        return b0.b(w());
    }

    public /* bridge */ /* synthetic */ void u(d dVar, Object obj, int i10) {
        z(dVar, ((b0) obj).s(), i10);
    }

    /* access modifiers changed from: protected */
    public int v(@NotNull byte[] bArr) {
        return b0.k(bArr);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public byte[] w() {
        return b0.c(0);
    }

    /* access modifiers changed from: protected */
    /* renamed from: x */
    public void h(@NotNull c cVar, int i10, @NotNull j2 j2Var, boolean z10) {
        j2Var.e(a0.c(cVar.r(getDescriptor(), i10).H()));
    }

    /* access modifiers changed from: protected */
    @NotNull
    public j2 y(@NotNull byte[] bArr) {
        return new j2(bArr, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: protected */
    public void z(@NotNull d dVar, @NotNull byte[] bArr, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            dVar.f(getDescriptor(), i11).h(b0.i(bArr, i11));
        }
    }
}

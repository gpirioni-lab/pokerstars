package kotlinx.serialization.internal;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import sk.d0;

@Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0014\b\u0000\u0012\u0006\u0010\u0015\u001a\u00020\u0002ø\u0001\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0010¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0018\u0010\u000b\u001a\u00020\u0002H\u0010ø\u0001\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\fR\u001f\u0010\u000f\u001a\u00020\u00028\u0002@\u0002X\u000eø\u0001\u0001ø\u0001\u0000ø\u0001\u0002¢\u0006\u0006\n\u0004\b\r\u0010\u000eR$\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00038\u0010@RX\u000e¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013ø\u0001\u0001\u0002\u000f\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019\n\u0002\b!¨\u0006\u0018"}, d2 = {"Lkotlinx/serialization/internal/m2;", "Lkotlinx/serialization/internal/s1;", "Lsk/d0;", "", "requiredCapacity", "", "b", "(I)V", "Lsk/c0;", "c", "e", "f", "()[I", "a", "[I", "buffer", "<set-?>", "I", "d", "()I", "position", "bufferWithData", "<init>", "([ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public final class m2 extends s1<d0> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private int[] f43557a;

    /* renamed from: b  reason: collision with root package name */
    private int f43558b;

    private m2(int[] iArr) {
        this.f43557a = iArr;
        this.f43558b = d0.k(iArr);
        b(10);
    }

    public /* synthetic */ m2(int[] iArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(iArr);
    }

    public /* bridge */ /* synthetic */ Object a() {
        return d0.b(f());
    }

    public void b(int i10) {
        if (d0.k(this.f43557a) < i10) {
            int[] iArr = this.f43557a;
            this.f43557a = d0.d(Arrays.copyOf(iArr, m.d(i10, d0.k(iArr) * 2)));
        }
    }

    public int d() {
        return this.f43558b;
    }

    public final void e(int i10) {
        s1.c(this, 0, 1, (Object) null);
        int[] iArr = this.f43557a;
        int d10 = d();
        this.f43558b = d10 + 1;
        d0.q(iArr, d10, i10);
    }

    @NotNull
    public int[] f() {
        return d0.d(Arrays.copyOf(this.f43557a, d()));
    }
}

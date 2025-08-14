package kotlinx.serialization.internal;

import java.util.Arrays;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0010¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\t\u0010\u0007J\u000f\u0010\n\u001a\u00020\u0002H\u0010¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u000e\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR$\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00038\u0010@RX\u000e¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0017"}, d2 = {"Lkotlinx/serialization/internal/p0;", "Lkotlinx/serialization/internal/s1;", "", "", "requiredCapacity", "", "b", "(I)V", "c", "e", "f", "()[I", "a", "[I", "buffer", "<set-?>", "I", "d", "()I", "position", "bufferWithData", "<init>", "([I)V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public final class p0 extends s1<int[]> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private int[] f43568a;

    /* renamed from: b  reason: collision with root package name */
    private int f43569b;

    public p0(@NotNull int[] iArr) {
        this.f43568a = iArr;
        this.f43569b = iArr.length;
        b(10);
    }

    public void b(int i10) {
        int[] iArr = this.f43568a;
        if (iArr.length < i10) {
            this.f43568a = Arrays.copyOf(iArr, m.d(i10, iArr.length * 2));
        }
    }

    public int d() {
        return this.f43569b;
    }

    public final void e(int i10) {
        s1.c(this, 0, 1, (Object) null);
        int[] iArr = this.f43568a;
        int d10 = d();
        this.f43569b = d10 + 1;
        iArr[d10] = i10;
    }

    @NotNull
    /* renamed from: f */
    public int[] a() {
        return Arrays.copyOf(this.f43568a, d());
    }
}

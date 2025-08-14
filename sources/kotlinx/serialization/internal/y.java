package kotlinx.serialization.internal;

import java.util.Arrays;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0013\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0011\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0016\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0010¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0010¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u0010\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR$\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00038\u0010@RX\u000e¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0019"}, d2 = {"Lkotlinx/serialization/internal/y;", "Lkotlinx/serialization/internal/s1;", "", "", "requiredCapacity", "", "b", "(I)V", "", "c", "e", "(D)V", "f", "()[D", "a", "[D", "buffer", "<set-?>", "I", "d", "()I", "position", "bufferWithData", "<init>", "([D)V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public final class y extends s1<double[]> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private double[] f43610a;

    /* renamed from: b  reason: collision with root package name */
    private int f43611b;

    public y(@NotNull double[] dArr) {
        this.f43610a = dArr;
        this.f43611b = dArr.length;
        b(10);
    }

    public void b(int i10) {
        double[] dArr = this.f43610a;
        if (dArr.length < i10) {
            this.f43610a = Arrays.copyOf(dArr, m.d(i10, dArr.length * 2));
        }
    }

    public int d() {
        return this.f43611b;
    }

    public final void e(double d10) {
        s1.c(this, 0, 1, (Object) null);
        double[] dArr = this.f43610a;
        int d11 = d();
        this.f43611b = d11 + 1;
        dArr[d11] = d10;
    }

    @NotNull
    /* renamed from: f */
    public double[] a() {
        return Arrays.copyOf(this.f43610a, d());
    }
}

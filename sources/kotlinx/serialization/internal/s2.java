package kotlinx.serialization.internal;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import sk.i0;

@Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0014\b\u0000\u0012\u0006\u0010\u0016\u001a\u00020\u0002ø\u0001\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0010¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\f\u001a\u00020\u0002H\u0010ø\u0001\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\f\u0010\rR\u001f\u0010\u0010\u001a\u00020\u00028\u0002@\u0002X\u000eø\u0001\u0001ø\u0001\u0000ø\u0001\u0002¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR$\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00038\u0010@RX\u000e¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014ø\u0001\u0001\u0002\u000f\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019\n\u0002\b!¨\u0006\u0019"}, d2 = {"Lkotlinx/serialization/internal/s2;", "Lkotlinx/serialization/internal/s1;", "Lsk/i0;", "", "requiredCapacity", "", "b", "(I)V", "Lsk/h0;", "c", "e", "(S)V", "f", "()[S", "a", "[S", "buffer", "<set-?>", "I", "d", "()I", "position", "bufferWithData", "<init>", "([SLkotlin/jvm/internal/DefaultConstructorMarker;)V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public final class s2 extends s1<i0> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private short[] f43585a;

    /* renamed from: b  reason: collision with root package name */
    private int f43586b;

    private s2(short[] sArr) {
        this.f43585a = sArr;
        this.f43586b = i0.k(sArr);
        b(10);
    }

    public /* synthetic */ s2(short[] sArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(sArr);
    }

    public /* bridge */ /* synthetic */ Object a() {
        return i0.b(f());
    }

    public void b(int i10) {
        if (i0.k(this.f43585a) < i10) {
            short[] sArr = this.f43585a;
            this.f43585a = i0.d(Arrays.copyOf(sArr, m.d(i10, i0.k(sArr) * 2)));
        }
    }

    public int d() {
        return this.f43586b;
    }

    public final void e(short s10) {
        s1.c(this, 0, 1, (Object) null);
        short[] sArr = this.f43585a;
        int d10 = d();
        this.f43586b = d10 + 1;
        i0.q(sArr, d10, s10);
    }

    @NotNull
    public short[] f() {
        return i0.d(Arrays.copyOf(this.f43585a, d()));
    }
}

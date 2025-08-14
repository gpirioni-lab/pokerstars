package kotlin.ranges;

import hl.g;
import kotlin.collections.h0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import xk.c;

public class a implements Iterable<Integer>, dl.a {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final C0684a f39172d = new C0684a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final int f39173a;

    /* renamed from: b  reason: collision with root package name */
    private final int f39174b;

    /* renamed from: c  reason: collision with root package name */
    private final int f39175c;

    /* renamed from: kotlin.ranges.a$a  reason: collision with other inner class name */
    public static final class C0684a {
        private C0684a() {
        }

        public /* synthetic */ C0684a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final a a(int i10, int i11, int i12) {
            return new a(i10, i11, i12);
        }
    }

    public a(int i10, int i11, int i12) {
        if (i12 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        } else if (i12 != Integer.MIN_VALUE) {
            this.f39173a = i10;
            this.f39174b = c.c(i10, i11, i12);
            this.f39175c = i12;
        } else {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
    }

    public final int d() {
        return this.f39173a;
    }

    public final int e() {
        return this.f39174b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            if (!isEmpty() || !((a) obj).isEmpty()) {
                a aVar = (a) obj;
                if (!(this.f39173a == aVar.f39173a && this.f39174b == aVar.f39174b && this.f39175c == aVar.f39175c)) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public final int f() {
        return this.f39175c;
    }

    @NotNull
    /* renamed from: g */
    public h0 iterator() {
        return new g(this.f39173a, this.f39174b, this.f39175c);
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f39173a * 31) + this.f39174b) * 31) + this.f39175c;
    }

    public boolean isEmpty() {
        if (this.f39175c > 0) {
            if (this.f39173a > this.f39174b) {
                return true;
            }
        } else if (this.f39173a < this.f39174b) {
            return true;
        }
        return false;
    }

    @NotNull
    public String toString() {
        int i10;
        StringBuilder sb2;
        if (this.f39175c > 0) {
            sb2 = new StringBuilder();
            sb2.append(this.f39173a);
            sb2.append("..");
            sb2.append(this.f39174b);
            sb2.append(" step ");
            i10 = this.f39175c;
        } else {
            sb2 = new StringBuilder();
            sb2.append(this.f39173a);
            sb2.append(" downTo ");
            sb2.append(this.f39174b);
            sb2.append(" step ");
            i10 = -this.f39175c;
        }
        sb2.append(i10);
        return sb2.toString();
    }
}

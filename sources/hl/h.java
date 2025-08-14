package hl;

import kotlin.collections.i0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import xk.c;

public class h implements Iterable<Long>, dl.a {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f38723d = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final long f38724a;

    /* renamed from: b  reason: collision with root package name */
    private final long f38725b;

    /* renamed from: c  reason: collision with root package name */
    private final long f38726c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final h a(long j10, long j11, long j12) {
            return new h(j10, j11, j12);
        }
    }

    public h(long j10, long j11, long j12) {
        if (j12 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        } else if (j12 != Long.MIN_VALUE) {
            this.f38724a = j10;
            this.f38725b = c.d(j10, j11, j12);
            this.f38726c = j12;
        } else {
            throw new IllegalArgumentException("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
        }
    }

    public final long d() {
        return this.f38724a;
    }

    public final long e() {
        return this.f38725b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof h) {
            if (!isEmpty() || !((h) obj).isEmpty()) {
                h hVar = (h) obj;
                if (!(this.f38724a == hVar.f38724a && this.f38725b == hVar.f38725b && this.f38726c == hVar.f38726c)) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    @NotNull
    /* renamed from: f */
    public i0 iterator() {
        return new i(this.f38724a, this.f38725b, this.f38726c);
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j10 = (long) 31;
        long j11 = this.f38724a;
        long j12 = this.f38725b;
        long j13 = j10 * (((j11 ^ (j11 >>> 32)) * j10) + (j12 ^ (j12 >>> 32)));
        long j14 = this.f38726c;
        return (int) (j13 + (j14 ^ (j14 >>> 32)));
    }

    public boolean isEmpty() {
        int i10 = (this.f38726c > 0 ? 1 : (this.f38726c == 0 ? 0 : -1));
        long j10 = this.f38724a;
        long j11 = this.f38725b;
        if (i10 > 0) {
            if (j10 > j11) {
                return true;
            }
        } else if (j10 < j11) {
            return true;
        }
        return false;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2;
        long j10;
        if (this.f38726c > 0) {
            sb2.append(this.f38724a);
            sb2.append("..");
            sb2.append(this.f38725b);
            sb2.append(" step ");
            j10 = this.f38726c;
        } else {
            sb2 = new StringBuilder();
            sb2.append(this.f38724a);
            sb2.append(" downTo ");
            sb2.append(this.f38725b);
            sb2.append(" step ");
            j10 = -this.f38726c;
        }
        sb2.append(j10);
        return sb2.toString();
    }
}

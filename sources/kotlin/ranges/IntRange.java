package kotlin.ranges;

import hl.f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class IntRange extends a implements f<Integer> {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f39170e = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final IntRange f39171f = new IntRange(1, 0);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final IntRange a() {
            return IntRange.f39171f;
        }
    }

    public IntRange(int i10, int i11) {
        super(i10, i11, 1);
    }

    public boolean equals(Object obj) {
        if (obj instanceof IntRange) {
            if (!isEmpty() || !((IntRange) obj).isEmpty()) {
                IntRange intRange = (IntRange) obj;
                if (!(d() == intRange.d() && e() == intRange.e())) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (d() * 31) + e();
    }

    public boolean i(int i10) {
        return d() <= i10 && i10 <= e();
    }

    public boolean isEmpty() {
        return d() > e();
    }

    @NotNull
    /* renamed from: j */
    public Integer c() {
        return Integer.valueOf(e());
    }

    @NotNull
    /* renamed from: k */
    public Integer getStart() {
        return Integer.valueOf(d());
    }

    @NotNull
    public String toString() {
        return d() + ".." + e();
    }
}

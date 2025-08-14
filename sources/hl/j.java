package hl;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class j extends h implements f<Long> {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f38731e = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final j f38732f = new j(1, 0);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public j(long j10, long j11) {
        super(j10, j11, 1);
    }

    public boolean equals(Object obj) {
        if (obj instanceof j) {
            if (!isEmpty() || !((j) obj).isEmpty()) {
                j jVar = (j) obj;
                if (!(d() == jVar.d() && e() == jVar.e())) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public boolean g(long j10) {
        return d() <= j10 && j10 <= e();
    }

    @NotNull
    /* renamed from: h */
    public Long c() {
        return Long.valueOf(e());
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (int) ((((long) 31) * (d() ^ (d() >>> 32))) + (e() ^ (e() >>> 32)));
    }

    @NotNull
    /* renamed from: i */
    public Long getStart() {
        return Long.valueOf(d());
    }

    public boolean isEmpty() {
        return d() > e();
    }

    @NotNull
    public String toString() {
        return d() + ".." + e();
    }
}

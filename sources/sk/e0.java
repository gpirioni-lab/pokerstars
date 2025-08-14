package sk;

import androidx.privacysandbox.ads.adservices.topics.d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class e0 implements Comparable<e0> {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f39767b = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final long f39768a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private /* synthetic */ e0(long j10) {
        this.f39768a = j10;
    }

    public static final /* synthetic */ e0 a(long j10) {
        return new e0(j10);
    }

    public static long c(long j10) {
        return j10;
    }

    public static boolean d(long j10, Object obj) {
        return (obj instanceof e0) && j10 == ((e0) obj).m();
    }

    public static int g(long j10) {
        return d.a(j10);
    }

    @NotNull
    public static String l(long j10) {
        return l0.d(j10);
    }

    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return l0.b(m(), ((e0) obj).m());
    }

    public boolean equals(Object obj) {
        return d(this.f39768a, obj);
    }

    public int hashCode() {
        return g(this.f39768a);
    }

    public final /* synthetic */ long m() {
        return this.f39768a;
    }

    @NotNull
    public String toString() {
        return l(this.f39768a);
    }
}

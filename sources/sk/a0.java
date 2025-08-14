package sk;

import com.google.common.primitives.UnsignedBytes;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class a0 implements Comparable<a0> {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f39752b = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final byte f39753a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private /* synthetic */ a0(byte b10) {
        this.f39753a = b10;
    }

    public static final /* synthetic */ a0 a(byte b10) {
        return new a0(b10);
    }

    public static byte c(byte b10) {
        return b10;
    }

    public static boolean d(byte b10, Object obj) {
        return (obj instanceof a0) && b10 == ((a0) obj).m();
    }

    public static int g(byte b10) {
        return b10;
    }

    @NotNull
    public static String l(byte b10) {
        return String.valueOf(b10 & UnsignedBytes.MAX_VALUE);
    }

    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return Intrinsics.b(m() & UnsignedBytes.MAX_VALUE, ((a0) obj).m() & UnsignedBytes.MAX_VALUE);
    }

    public boolean equals(Object obj) {
        return d(this.f39753a, obj);
    }

    public int hashCode() {
        return g(this.f39753a);
    }

    public final /* synthetic */ byte m() {
        return this.f39753a;
    }

    @NotNull
    public String toString() {
        return l(this.f39753a);
    }
}

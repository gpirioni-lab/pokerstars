package sk;

import com.pokerstars.mpbba.impl.components.BaseWebViewContainer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class h0 implements Comparable<h0> {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f39774b = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final short f39775a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private /* synthetic */ h0(short s10) {
        this.f39775a = s10;
    }

    public static final /* synthetic */ h0 a(short s10) {
        return new h0(s10);
    }

    public static short c(short s10) {
        return s10;
    }

    public static boolean d(short s10, Object obj) {
        return (obj instanceof h0) && s10 == ((h0) obj).m();
    }

    public static int g(short s10) {
        return s10;
    }

    @NotNull
    public static String l(short s10) {
        return String.valueOf(s10 & BaseWebViewContainer.GENERAL_ERROR_CODE);
    }

    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return Intrinsics.b(m() & BaseWebViewContainer.GENERAL_ERROR_CODE, ((h0) obj).m() & BaseWebViewContainer.GENERAL_ERROR_CODE);
    }

    public boolean equals(Object obj) {
        return d(this.f39775a, obj);
    }

    public int hashCode() {
        return g(this.f39775a);
    }

    public final /* synthetic */ short m() {
        return this.f39775a;
    }

    @NotNull
    public String toString() {
        return l(this.f39775a);
    }
}

package sk;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.asn1.cmc.BodyPartID;
import org.jetbrains.annotations.NotNull;

public final class c0 implements Comparable<c0> {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f39758b = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final int f39759a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private /* synthetic */ c0(int i10) {
        this.f39759a = i10;
    }

    public static final /* synthetic */ c0 a(int i10) {
        return new c0(i10);
    }

    public static int c(int i10) {
        return i10;
    }

    public static boolean d(int i10, Object obj) {
        return (obj instanceof c0) && i10 == ((c0) obj).m();
    }

    public static int g(int i10) {
        return i10;
    }

    @NotNull
    public static String l(int i10) {
        return String.valueOf(((long) i10) & BodyPartID.bodyIdMax);
    }

    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return l0.a(m(), ((c0) obj).m());
    }

    public boolean equals(Object obj) {
        return d(this.f39759a, obj);
    }

    public int hashCode() {
        return g(this.f39759a);
    }

    public final /* synthetic */ int m() {
        return this.f39759a;
    }

    @NotNull
    public String toString() {
        return l(this.f39759a);
    }
}

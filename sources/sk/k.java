package sk;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

public final class k implements Comparable<k> {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f39781e = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final k f39782f = l.a();

    /* renamed from: a  reason: collision with root package name */
    private final int f39783a;

    /* renamed from: b  reason: collision with root package name */
    private final int f39784b;

    /* renamed from: c  reason: collision with root package name */
    private final int f39785c;

    /* renamed from: d  reason: collision with root package name */
    private final int f39786d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public k(int i10, int i11, int i12) {
        this.f39783a = i10;
        this.f39784b = i11;
        this.f39785c = i12;
        this.f39786d = c(i10, i11, i12);
    }

    private final int c(int i10, int i11, int i12) {
        boolean z10 = false;
        if (new IntRange(0, 255).i(i10) && new IntRange(0, 255).i(i11) && new IntRange(0, 255).i(i12)) {
            z10 = true;
        }
        if (z10) {
            return (i10 << 16) + (i11 << 8) + i12;
        }
        throw new IllegalArgumentException(("Version components are out of range: " + i10 + '.' + i11 + '.' + i12).toString());
    }

    /* renamed from: a */
    public int compareTo(@NotNull k kVar) {
        return this.f39786d - kVar.f39786d;
    }

    public boolean equals(Object obj) {
        k kVar;
        if (this == obj) {
            return true;
        }
        if (obj instanceof k) {
            kVar = (k) obj;
        } else {
            kVar = null;
        }
        if (kVar != null && this.f39786d == kVar.f39786d) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.f39786d;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f39783a);
        sb2.append('.');
        sb2.append(this.f39784b);
        sb2.append('.');
        sb2.append(this.f39785c);
        return sb2.toString();
    }

    public k(int i10, int i11) {
        this(i10, i11, 0);
    }
}

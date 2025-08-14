package nm;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import org.jetbrains.annotations.NotNull;

public final class f implements Comparable<f> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f44059a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f44060b;

    private f(@NotNull String str, boolean z10) {
        if (str == null) {
            a(0);
        }
        this.f44059a = str;
        this.f44060b = z10;
    }

    private static /* synthetic */ void a(int i10) {
        String str = (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[((i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) ? 2 : 3)];
        if (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/name/Name";
        } else {
            objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
        }
        if (i10 == 1) {
            objArr[1] = "asString";
        } else if (i10 == 2) {
            objArr[1] = "getIdentifier";
        } else if (i10 == 3 || i10 == 4) {
            objArr[1] = "asStringStripSpecialMarkers";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/name/Name";
        }
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case 4:
                break;
            case 5:
                objArr[2] = "identifier";
                break;
            case 6:
                objArr[2] = "isValidIdentifier";
                break;
            case 7:
                objArr[2] = "special";
                break;
            case 8:
                objArr[2] = "guessByFirstCharacter";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        throw ((i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) ? new IllegalStateException(format) : new IllegalArgumentException(format));
    }

    @NotNull
    public static f l(@NotNull String str) {
        if (str == null) {
            a(8);
        }
        if (str.startsWith("<")) {
            return p(str);
        }
        return m(str);
    }

    @NotNull
    public static f m(@NotNull String str) {
        if (str == null) {
            a(5);
        }
        return new f(str, false);
    }

    public static boolean o(@NotNull String str) {
        if (str == null) {
            a(6);
        }
        if (str.isEmpty() || str.startsWith("<")) {
            return false;
        }
        for (int i10 = 0; i10 < str.length(); i10++) {
            char charAt = str.charAt(i10);
            if (charAt == '.' || charAt == '/' || charAt == '\\') {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public static f p(@NotNull String str) {
        if (str == null) {
            a(7);
        }
        if (str.startsWith("<")) {
            return new f(str, true);
        }
        throw new IllegalArgumentException("special name must start with '<': " + str);
    }

    @NotNull
    public String c() {
        String str = this.f44059a;
        if (str == null) {
            a(1);
        }
        return str;
    }

    /* renamed from: d */
    public int compareTo(f fVar) {
        return this.f44059a.compareTo(fVar.f44059a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f44060b == fVar.f44060b && this.f44059a.equals(fVar.f44059a)) {
            return true;
        }
        return false;
    }

    @NotNull
    public String g() {
        if (!this.f44060b) {
            String c10 = c();
            if (c10 == null) {
                a(2);
            }
            return c10;
        }
        throw new IllegalStateException("not identifier: " + this);
    }

    public int hashCode() {
        return (this.f44059a.hashCode() * 31) + (this.f44060b ? 1 : 0);
    }

    public boolean n() {
        return this.f44060b;
    }

    public String toString() {
        return this.f44059a;
    }
}

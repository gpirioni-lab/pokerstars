package nm;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public final class c {

    /* renamed from: c  reason: collision with root package name */
    public static final c f44048c = new c("");
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final d f44049a;

    /* renamed from: b  reason: collision with root package name */
    private transient c f44050b;

    public c(@NotNull String str) {
        if (str == null) {
            a(1);
        }
        this.f44049a = new d(str, this);
    }

    private static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        Throwable th2;
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 2:
            case 3:
                objArr[0] = "fqName";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/name/FqName";
                break;
            case 8:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                break;
            case 12:
                objArr[0] = "segment";
                break;
            case 13:
                objArr[0] = "shortName";
                break;
            default:
                objArr[0] = "names";
                break;
        }
        switch (i10) {
            case 4:
                objArr[1] = "asString";
                break;
            case 5:
                objArr[1] = "toUnsafe";
                break;
            case 6:
            case 7:
                objArr[1] = "parent";
                break;
            case 9:
                objArr[1] = "shortName";
                break;
            case 10:
                objArr[1] = "shortNameOrSpecial";
                break;
            case 11:
                objArr[1] = "pathSegments";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/name/FqName";
                break;
        }
        switch (i10) {
            case 1:
            case 2:
            case 3:
                objArr[2] = "<init>";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                break;
            case 8:
                objArr[2] = "child";
                break;
            case 12:
                objArr[2] = "startsWith";
                break;
            case 13:
                objArr[2] = "topLevel";
                break;
            default:
                objArr[2] = "fromSegments";
                break;
        }
        String format = String.format(str, objArr);
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                th2 = new IllegalStateException(format);
                break;
            default:
                th2 = new IllegalArgumentException(format);
                break;
        }
        throw th2;
    }

    @NotNull
    public static c k(@NotNull f fVar) {
        if (fVar == null) {
            a(13);
        }
        return new c(d.m(fVar));
    }

    @NotNull
    public String b() {
        String b10 = this.f44049a.b();
        if (b10 == null) {
            a(4);
        }
        return b10;
    }

    @NotNull
    public c c(@NotNull f fVar) {
        if (fVar == null) {
            a(8);
        }
        return new c(this.f44049a.c(fVar), this);
    }

    public boolean d() {
        return this.f44049a.e();
    }

    @NotNull
    public c e() {
        c cVar = this.f44050b;
        if (cVar != null) {
            if (cVar == null) {
                a(6);
            }
            return cVar;
        } else if (!d()) {
            c cVar2 = new c(this.f44049a.g());
            this.f44050b = cVar2;
            return cVar2;
        } else {
            throw new IllegalStateException("root");
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof c) && this.f44049a.equals(((c) obj).f44049a)) {
            return true;
        }
        return false;
    }

    @NotNull
    public List<f> f() {
        List<f> h10 = this.f44049a.h();
        if (h10 == null) {
            a(11);
        }
        return h10;
    }

    @NotNull
    public f g() {
        f i10 = this.f44049a.i();
        if (i10 == null) {
            a(9);
        }
        return i10;
    }

    @NotNull
    public f h() {
        f j10 = this.f44049a.j();
        if (j10 == null) {
            a(10);
        }
        return j10;
    }

    public int hashCode() {
        return this.f44049a.hashCode();
    }

    public boolean i(@NotNull f fVar) {
        if (fVar == null) {
            a(12);
        }
        return this.f44049a.k(fVar);
    }

    @NotNull
    public d j() {
        d dVar = this.f44049a;
        if (dVar == null) {
            a(5);
        }
        return dVar;
    }

    public String toString() {
        return this.f44049a.toString();
    }

    public c(@NotNull d dVar) {
        if (dVar == null) {
            a(2);
        }
        this.f44049a = dVar;
    }

    private c(@NotNull d dVar, c cVar) {
        if (dVar == null) {
            a(3);
        }
        this.f44049a = dVar;
        this.f44050b = cVar;
    }
}

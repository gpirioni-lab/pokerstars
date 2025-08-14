package nm;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import org.jetbrains.annotations.NotNull;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final c f44045a;

    /* renamed from: b  reason: collision with root package name */
    private final c f44046b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f44047c;

    public b(@NotNull c cVar, @NotNull c cVar2, boolean z10) {
        if (cVar == null) {
            a(1);
        }
        if (cVar2 == null) {
            a(2);
        }
        this.f44045a = cVar;
        this.f44046b = cVar2;
        this.f44047c = z10;
    }

    private static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        Throwable th2;
        if (!(i10 == 5 || i10 == 6 || i10 == 7 || i10 == 9)) {
            switch (i10) {
                case 13:
                case 14:
                case 15:
                case 16:
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        }
        str = "@NotNull method %s.%s must not return null";
        if (!(i10 == 5 || i10 == 6 || i10 == 7 || i10 == 9)) {
            switch (i10) {
                case 13:
                case 14:
                case 15:
                case 16:
                    break;
                default:
                    i11 = 3;
                    break;
            }
        }
        i11 = 2;
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 3:
                objArr[0] = "packageFqName";
                break;
            case 2:
                objArr[0] = "relativeClassName";
                break;
            case 4:
                objArr[0] = "topLevelName";
                break;
            case 5:
            case 6:
            case 7:
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/name/ClassId";
                break;
            case 8:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                break;
            case 10:
                objArr[0] = "segment";
                break;
            case 11:
            case 12:
                objArr[0] = "string";
                break;
            default:
                objArr[0] = "topLevelFqName";
                break;
        }
        if (i10 == 5) {
            objArr[1] = "getPackageFqName";
        } else if (i10 == 6) {
            objArr[1] = "getRelativeClassName";
        } else if (i10 == 7) {
            objArr[1] = "getShortClassName";
        } else if (i10 != 9) {
            switch (i10) {
                case 13:
                case 14:
                    objArr[1] = "asString";
                    break;
                case 15:
                case 16:
                    objArr[1] = "asFqNameString";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/name/ClassId";
                    break;
            }
        } else {
            objArr[1] = "asSingleFqName";
        }
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case 4:
                objArr[2] = "<init>";
                break;
            case 5:
            case 6:
            case 7:
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
                break;
            case 8:
                objArr[2] = "createNestedClassId";
                break;
            case 10:
                objArr[2] = "startsWith";
                break;
            case 11:
            case 12:
                objArr[2] = "fromString";
                break;
            default:
                objArr[2] = "topLevel";
                break;
        }
        String format = String.format(str, objArr);
        if (!(i10 == 5 || i10 == 6 || i10 == 7 || i10 == 9)) {
            switch (i10) {
                case 13:
                case 14:
                case 15:
                case 16:
                    break;
                default:
                    th2 = new IllegalArgumentException(format);
                    break;
            }
        }
        th2 = new IllegalStateException(format);
        throw th2;
    }

    @NotNull
    public static b e(@NotNull String str) {
        if (str == null) {
            a(11);
        }
        return f(str, false);
    }

    @NotNull
    public static b f(@NotNull String str, boolean z10) {
        String str2;
        if (str == null) {
            a(12);
        }
        int lastIndexOf = str.lastIndexOf("/");
        if (lastIndexOf == -1) {
            str2 = "";
        } else {
            String replace = str.substring(0, lastIndexOf).replace('/', '.');
            str = str.substring(lastIndexOf + 1);
            str2 = replace;
        }
        return new b(new c(str2), new c(str), z10);
    }

    @NotNull
    public static b m(@NotNull c cVar) {
        if (cVar == null) {
            a(0);
        }
        return new b(cVar.e(), cVar.g());
    }

    @NotNull
    public c b() {
        if (this.f44045a.d()) {
            c cVar = this.f44046b;
            if (cVar == null) {
                a(9);
            }
            return cVar;
        }
        return new c(this.f44045a.b() + "." + this.f44046b.b());
    }

    @NotNull
    public String c() {
        if (this.f44045a.d()) {
            String b10 = this.f44046b.b();
            if (b10 == null) {
                a(13);
            }
            return b10;
        }
        String str = this.f44045a.b().replace('.', '/') + "/" + this.f44046b.b();
        if (str == null) {
            a(14);
        }
        return str;
    }

    @NotNull
    public b d(@NotNull f fVar) {
        if (fVar == null) {
            a(8);
        }
        return new b(h(), this.f44046b.c(fVar), this.f44047c);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (!this.f44045a.equals(bVar.f44045a) || !this.f44046b.equals(bVar.f44046b) || this.f44047c != bVar.f44047c) {
            return false;
        }
        return true;
    }

    public b g() {
        c e10 = this.f44046b.e();
        if (e10.d()) {
            return null;
        }
        return new b(h(), e10, this.f44047c);
    }

    @NotNull
    public c h() {
        c cVar = this.f44045a;
        if (cVar == null) {
            a(5);
        }
        return cVar;
    }

    public int hashCode() {
        return (((this.f44045a.hashCode() * 31) + this.f44046b.hashCode()) * 31) + Boolean.valueOf(this.f44047c).hashCode();
    }

    @NotNull
    public c i() {
        c cVar = this.f44046b;
        if (cVar == null) {
            a(6);
        }
        return cVar;
    }

    @NotNull
    public f j() {
        f g10 = this.f44046b.g();
        if (g10 == null) {
            a(7);
        }
        return g10;
    }

    public boolean k() {
        return this.f44047c;
    }

    public boolean l() {
        return !this.f44046b.e().d();
    }

    public String toString() {
        if (!this.f44045a.d()) {
            return c();
        }
        return "/" + c();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public b(@NotNull c cVar, @NotNull f fVar) {
        this(cVar, c.k(fVar), false);
        if (cVar == null) {
            a(3);
        }
        if (fVar == null) {
            a(4);
        }
    }
}

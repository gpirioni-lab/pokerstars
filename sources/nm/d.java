package nm;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

public final class d {

    /* renamed from: e  reason: collision with root package name */
    private static final f f44051e = f.p("<root>");

    /* renamed from: f  reason: collision with root package name */
    private static final Pattern f44052f = Pattern.compile("\\.");

    /* renamed from: g  reason: collision with root package name */
    private static final Function1<String, f> f44053g = new a();
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f44054a;

    /* renamed from: b  reason: collision with root package name */
    private transient c f44055b;

    /* renamed from: c  reason: collision with root package name */
    private transient d f44056c;

    /* renamed from: d  reason: collision with root package name */
    private transient f f44057d;

    static class a implements Function1<String, f> {
        a() {
        }

        /* renamed from: a */
        public f invoke(String str) {
            return f.l(str);
        }
    }

    d(@NotNull String str, @NotNull c cVar) {
        if (str == null) {
            a(0);
        }
        if (cVar == null) {
            a(1);
        }
        this.f44054a = str;
        this.f44055b = cVar;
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
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 17:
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
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 17:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        if (i10 != 1) {
            switch (i10) {
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 17:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe";
                    break;
                case 9:
                    objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                    break;
                case 15:
                    objArr[0] = "segment";
                    break;
                case 16:
                    objArr[0] = "shortName";
                    break;
                default:
                    objArr[0] = "fqName";
                    break;
            }
        } else {
            objArr[0] = "safe";
        }
        switch (i10) {
            case 4:
                objArr[1] = "asString";
                break;
            case 5:
            case 6:
                objArr[1] = "toSafe";
                break;
            case 7:
            case 8:
                objArr[1] = "parent";
                break;
            case 10:
            case 11:
                objArr[1] = "shortName";
                break;
            case 12:
            case 13:
                objArr[1] = "shortNameOrSpecial";
                break;
            case 14:
                objArr[1] = "pathSegments";
                break;
            case 17:
                objArr[1] = "toString";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe";
                break;
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 17:
                break;
            case 9:
                objArr[2] = "child";
                break;
            case 15:
                objArr[2] = "startsWith";
                break;
            case 16:
                objArr[2] = "topLevel";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 17:
                th2 = new IllegalStateException(format);
                break;
            default:
                th2 = new IllegalArgumentException(format);
                break;
        }
        throw th2;
    }

    private void d() {
        int lastIndexOf = this.f44054a.lastIndexOf(46);
        if (lastIndexOf >= 0) {
            this.f44057d = f.l(this.f44054a.substring(lastIndexOf + 1));
            this.f44056c = new d(this.f44054a.substring(0, lastIndexOf));
            return;
        }
        this.f44057d = f.l(this.f44054a);
        this.f44056c = c.f44048c.j();
    }

    @NotNull
    public static d m(@NotNull f fVar) {
        if (fVar == null) {
            a(16);
        }
        return new d(fVar.c(), c.f44048c.j(), fVar);
    }

    @NotNull
    public String b() {
        String str = this.f44054a;
        if (str == null) {
            a(4);
        }
        return str;
    }

    @NotNull
    public d c(@NotNull f fVar) {
        String str;
        if (fVar == null) {
            a(9);
        }
        if (e()) {
            str = fVar.c();
        } else {
            str = this.f44054a + "." + fVar.c();
        }
        return new d(str, this, fVar);
    }

    public boolean e() {
        return this.f44054a.isEmpty();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof d) && this.f44054a.equals(((d) obj).f44054a)) {
            return true;
        }
        return false;
    }

    public boolean f() {
        return this.f44055b != null || b().indexOf(60) < 0;
    }

    @NotNull
    public d g() {
        d dVar = this.f44056c;
        if (dVar != null) {
            if (dVar == null) {
                a(7);
            }
            return dVar;
        } else if (!e()) {
            d();
            d dVar2 = this.f44056c;
            if (dVar2 == null) {
                a(8);
            }
            return dVar2;
        } else {
            throw new IllegalStateException("root");
        }
    }

    @NotNull
    public List<f> h() {
        List<f> emptyList = e() ? Collections.emptyList() : m.c0(f44052f.split(this.f44054a), f44053g);
        if (emptyList == null) {
            a(14);
        }
        return emptyList;
    }

    public int hashCode() {
        return this.f44054a.hashCode();
    }

    @NotNull
    public f i() {
        f fVar = this.f44057d;
        if (fVar != null) {
            if (fVar == null) {
                a(10);
            }
            return fVar;
        } else if (!e()) {
            d();
            f fVar2 = this.f44057d;
            if (fVar2 == null) {
                a(11);
            }
            return fVar2;
        } else {
            throw new IllegalStateException("root");
        }
    }

    @NotNull
    public f j() {
        if (e()) {
            f fVar = f44051e;
            if (fVar == null) {
                a(12);
            }
            return fVar;
        }
        f i10 = i();
        if (i10 == null) {
            a(13);
        }
        return i10;
    }

    public boolean k(@NotNull f fVar) {
        if (fVar == null) {
            a(15);
        }
        if (e()) {
            return false;
        }
        int indexOf = this.f44054a.indexOf(46);
        String c10 = fVar.c();
        String str = this.f44054a;
        if (indexOf == -1) {
            indexOf = Math.max(str.length(), c10.length());
        }
        return str.regionMatches(0, c10, 0, indexOf);
    }

    @NotNull
    public c l() {
        c cVar = this.f44055b;
        if (cVar != null) {
            if (cVar == null) {
                a(5);
            }
            return cVar;
        }
        c cVar2 = new c(this);
        this.f44055b = cVar2;
        return cVar2;
    }

    @NotNull
    public String toString() {
        String c10 = e() ? f44051e.c() : this.f44054a;
        if (c10 == null) {
            a(17);
        }
        return c10;
    }

    public d(@NotNull String str) {
        if (str == null) {
            a(2);
        }
        this.f44054a = str;
    }

    private d(@NotNull String str, d dVar, f fVar) {
        if (str == null) {
            a(3);
        }
        this.f44054a = str;
        this.f44056c = dVar;
        this.f44057d = fVar;
    }
}

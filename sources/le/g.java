package le;

import com.pokerstars.mpsrv.CityDescription;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.m;

public final class g {

    /* renamed from: a  reason: collision with root package name */
    private final String f26871a;

    /* renamed from: b  reason: collision with root package name */
    private String f26872b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final m f26873c;

    static final class a extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ g f26874l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(g gVar) {
            super(0);
            this.f26874l = gVar;
        }

        public final String invoke() {
            String a10 = this.f26874l.a();
            if (a10 != null) {
                return we.a.f28610a.i(a10);
            }
            return null;
        }
    }

    public g(String str, String str2) {
        this.f26871a = str;
        this.f26872b = str2;
        this.f26873c = o.a(new a(this));
    }

    public final String a() {
        return this.f26871a;
    }

    public final String b() {
        return (String) this.f26873c.getValue();
    }

    public final String c() {
        return this.f26872b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.a(this.f26871a, gVar.f26871a) && Intrinsics.a(this.f26872b, gVar.f26872b);
    }

    public int hashCode() {
        String str = this.f26871a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f26872b;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return hashCode + i10;
    }

    @NotNull
    public String toString() {
        String str = this.f26871a;
        String str2 = this.f26872b;
        return "City(name=" + str + ", regionCode=" + str2 + ")";
    }

    public g(@NotNull CityDescription cityDescription, String str) {
        this(cityDescription.getName(), str);
    }
}

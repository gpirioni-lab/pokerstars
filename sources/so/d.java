package so;

import org.joda.time.f;

public final class d extends f {
    private static final long serialVersionUID = -3513011772763289092L;

    /* renamed from: f  reason: collision with root package name */
    private final String f46500f;

    /* renamed from: g  reason: collision with root package name */
    private final int f46501g;

    /* renamed from: h  reason: collision with root package name */
    private final int f46502h;

    public d(String str, String str2, int i10, int i11) {
        super(str);
        this.f46500f = str2;
        this.f46501g = i10;
        this.f46502h = i11;
    }

    public long A(long j10) {
        return j10;
    }

    public long C(long j10) {
        return j10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (n().equals(dVar.n()) && this.f46502h == dVar.f46502h && this.f46501g == dVar.f46501g) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return n().hashCode() + (this.f46502h * 37) + (this.f46501g * 31);
    }

    public String q(long j10) {
        return this.f46500f;
    }

    public int s(long j10) {
        return this.f46501g;
    }

    public int u(long j10) {
        return this.f46501g;
    }

    public int x(long j10) {
        return this.f46502h;
    }

    public boolean y() {
        return true;
    }
}

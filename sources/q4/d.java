package q4;

import java.util.List;
import s4.p;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private final List<p> f13903a;

    /* renamed from: b  reason: collision with root package name */
    private final char f13904b;

    /* renamed from: c  reason: collision with root package name */
    private final double f13905c;

    /* renamed from: d  reason: collision with root package name */
    private final double f13906d;

    /* renamed from: e  reason: collision with root package name */
    private final String f13907e;

    /* renamed from: f  reason: collision with root package name */
    private final String f13908f;

    public d(List<p> list, char c10, double d10, double d11, String str, String str2) {
        this.f13903a = list;
        this.f13904b = c10;
        this.f13905c = d10;
        this.f13906d = d11;
        this.f13907e = str;
        this.f13908f = str2;
    }

    public static int c(char c10, String str, String str2) {
        return (((c10 * 31) + str.hashCode()) * 31) + str2.hashCode();
    }

    public List<p> a() {
        return this.f13903a;
    }

    public double b() {
        return this.f13906d;
    }

    public int hashCode() {
        return c(this.f13904b, this.f13908f, this.f13907e);
    }
}

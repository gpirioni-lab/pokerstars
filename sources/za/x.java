package za;

import com.liveperson.infra.c;
import lb.e;
import x8.o;

public class x implements c {

    /* renamed from: a  reason: collision with root package name */
    private String f29016a;

    /* renamed from: b  reason: collision with root package name */
    private int f29017b;

    /* renamed from: c  reason: collision with root package name */
    private int f29018c;

    /* renamed from: d  reason: collision with root package name */
    private String f29019d;

    public x(String str, String str2, int i10, int i11) {
        this.f29019d = str;
        this.f29016a = str2;
        this.f29017b = i10;
        this.f29018c = i11;
    }

    public void execute() {
        o.c().j(new e(this.f29019d, this.f29016a, this.f29017b, this.f29018c));
    }
}

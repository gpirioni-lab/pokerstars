package po;

import java.util.Locale;
import org.joda.time.d;
import org.joda.time.h;
import ro.m;

final class o extends m {

    /* renamed from: d  reason: collision with root package name */
    private final c f45784d;

    o(c cVar, h hVar) {
        super(d.B(), hVar);
        this.f45784d = cVar;
    }

    /* access modifiers changed from: protected */
    public int F(String str, Locale locale) {
        return q.h(locale).c(str);
    }

    public int c(long j10) {
        return this.f45784d.h0(j10);
    }

    public String d(int i10, Locale locale) {
        return q.h(locale).d(i10);
    }

    public String g(int i10, Locale locale) {
        return q.h(locale).e(i10);
    }

    public int n(Locale locale) {
        return q.h(locale).i();
    }

    public int o() {
        return 7;
    }

    public int p() {
        return 1;
    }

    public h r() {
        return this.f45784d.H();
    }
}

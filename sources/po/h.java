package po;

import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import java.util.Locale;
import org.joda.time.d;
import org.joda.time.i;
import org.joda.time.j;
import ro.b;
import ro.t;

final class h extends b {

    /* renamed from: b  reason: collision with root package name */
    private final String f45768b;

    h(String str) {
        super(d.D());
        this.f45768b = str;
    }

    public long A(long j10) {
        return Long.MIN_VALUE;
    }

    public long B(long j10) {
        return Long.MIN_VALUE;
    }

    public long C(long j10, int i10) {
        ro.h.h(this, i10, 1, 1);
        return j10;
    }

    public long D(long j10, String str, Locale locale) {
        if (this.f45768b.equals(str) || IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(str)) {
            return j10;
        }
        throw new j(d.D(), str);
    }

    public int c(long j10) {
        return 1;
    }

    public String g(int i10, Locale locale) {
        return this.f45768b;
    }

    public org.joda.time.h l() {
        return t.s(i.c());
    }

    public int n(Locale locale) {
        return this.f45768b.length();
    }

    public int o() {
        return 1;
    }

    public int p() {
        return 1;
    }

    public org.joda.time.h r() {
        return null;
    }

    public boolean u() {
        return false;
    }

    public long x(long j10) {
        return Long.MAX_VALUE;
    }

    public long y(long j10) {
        return Long.MIN_VALUE;
    }

    public long z(long j10) {
        return Long.MIN_VALUE;
    }
}

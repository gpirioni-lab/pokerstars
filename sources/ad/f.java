package ad;

import com.nimbusds.jose.shaded.gson.g;
import com.nimbusds.jose.shaded.gson.i;
import com.nimbusds.jose.shaded.gson.k;
import com.nimbusds.jose.shaded.gson.l;
import com.nimbusds.jose.shaded.gson.n;
import ed.b;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class f extends b {

    /* renamed from: p  reason: collision with root package name */
    private static final Writer f19064p = new a();

    /* renamed from: q  reason: collision with root package name */
    private static final n f19065q = new n("closed");

    /* renamed from: m  reason: collision with root package name */
    private final List<i> f19066m = new ArrayList();

    /* renamed from: n  reason: collision with root package name */
    private String f19067n;

    /* renamed from: o  reason: collision with root package name */
    private i f19068o = k.f21339a;

    class a extends Writer {
        a() {
        }

        public void close() throws IOException {
            throw new AssertionError();
        }

        public void flush() throws IOException {
            throw new AssertionError();
        }

        public void write(char[] cArr, int i10, int i11) {
            throw new AssertionError();
        }
    }

    public f() {
        super(f19064p);
    }

    private i c1() {
        List<i> list = this.f19066m;
        return list.get(list.size() - 1);
    }

    private void d1(i iVar) {
        if (this.f19067n != null) {
            if (!iVar.f() || A()) {
                ((l) c1()).i(this.f19067n, iVar);
            }
            this.f19067n = null;
        } else if (this.f19066m.isEmpty()) {
            this.f19068o = iVar;
        } else {
            i c12 = c1();
            if (c12 instanceof g) {
                ((g) c12).i(iVar);
                return;
            }
            throw new IllegalStateException();
        }
    }

    public b J0(long j10) throws IOException {
        d1(new n((Number) Long.valueOf(j10)));
        return this;
    }

    public b T0(Boolean bool) throws IOException {
        if (bool == null) {
            return X();
        }
        d1(new n(bool));
        return this;
    }

    public b V(String str) throws IOException {
        Objects.requireNonNull(str, "name == null");
        if (this.f19066m.isEmpty() || this.f19067n != null) {
            throw new IllegalStateException();
        } else if (c1() instanceof l) {
            this.f19067n = str;
            return this;
        } else {
            throw new IllegalStateException();
        }
    }

    public b X() throws IOException {
        d1(k.f21339a);
        return this;
    }

    public b X0(Number number) throws IOException {
        if (number == null) {
            return X();
        }
        if (!E()) {
            double doubleValue = number.doubleValue();
            if (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        d1(new n(number));
        return this;
    }

    public b Y0(String str) throws IOException {
        if (str == null) {
            return X();
        }
        d1(new n(str));
        return this;
    }

    public b Z0(boolean z10) throws IOException {
        d1(new n(Boolean.valueOf(z10)));
        return this;
    }

    public i b1() {
        if (this.f19066m.isEmpty()) {
            return this.f19068o;
        }
        throw new IllegalStateException("Expected one JSON element but was " + this.f19066m);
    }

    public void close() throws IOException {
        if (this.f19066m.isEmpty()) {
            this.f19066m.add(f19065q);
            return;
        }
        throw new IOException("Incomplete document");
    }

    public b d() throws IOException {
        g gVar = new g();
        d1(gVar);
        this.f19066m.add(gVar);
        return this;
    }

    public void flush() throws IOException {
    }

    public b g() throws IOException {
        l lVar = new l();
        d1(lVar);
        this.f19066m.add(lVar);
        return this;
    }

    public b p() throws IOException {
        if (this.f19066m.isEmpty() || this.f19067n != null) {
            throw new IllegalStateException();
        } else if (c1() instanceof g) {
            List<i> list = this.f19066m;
            list.remove(list.size() - 1);
            return this;
        } else {
            throw new IllegalStateException();
        }
    }

    public b u() throws IOException {
        if (this.f19066m.isEmpty() || this.f19067n != null) {
            throw new IllegalStateException();
        } else if (c1() instanceof l) {
            List<i> list = this.f19066m;
            list.remove(list.size() - 1);
            return this;
        } else {
            throw new IllegalStateException();
        }
    }

    public b z0(double d10) throws IOException {
        if (E() || (!Double.isNaN(d10) && !Double.isInfinite(d10))) {
            d1(new n((Number) Double.valueOf(d10)));
            return this;
        }
        throw new IllegalArgumentException("JSON forbids NaN and infinities: " + d10);
    }
}

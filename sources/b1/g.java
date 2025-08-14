package b1;

import androidx.annotation.NonNull;
import b1.q;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class g extends q {

    /* renamed from: a  reason: collision with root package name */
    private final n1 f7806a;

    /* renamed from: b  reason: collision with root package name */
    private final a f7807b;

    /* renamed from: c  reason: collision with root package name */
    private final int f7808c;

    static final class b extends q.a {

        /* renamed from: a  reason: collision with root package name */
        private n1 f7809a;

        /* renamed from: b  reason: collision with root package name */
        private a f7810b;

        /* renamed from: c  reason: collision with root package name */
        private Integer f7811c;

        public q a() {
            String str = "";
            if (this.f7809a == null) {
                str = str + " videoSpec";
            }
            if (this.f7810b == null) {
                str = str + " audioSpec";
            }
            if (this.f7811c == null) {
                str = str + " outputFormat";
            }
            if (str.isEmpty()) {
                return new g(this.f7809a, this.f7810b, this.f7811c.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        /* access modifiers changed from: package-private */
        public n1 c() {
            n1 n1Var = this.f7809a;
            if (n1Var != null) {
                return n1Var;
            }
            throw new IllegalStateException("Property \"videoSpec\" has not been set");
        }

        public q.a d(a aVar) {
            if (aVar != null) {
                this.f7810b = aVar;
                return this;
            }
            throw new NullPointerException("Null audioSpec");
        }

        public q.a e(int i10) {
            this.f7811c = Integer.valueOf(i10);
            return this;
        }

        public q.a f(n1 n1Var) {
            if (n1Var != null) {
                this.f7809a = n1Var;
                return this;
            }
            throw new NullPointerException("Null videoSpec");
        }

        b() {
        }

        private b(q qVar) {
            this.f7809a = qVar.d();
            this.f7810b = qVar.b();
            this.f7811c = Integer.valueOf(qVar.c());
        }
    }

    @NonNull
    public a b() {
        return this.f7807b;
    }

    public int c() {
        return this.f7808c;
    }

    @NonNull
    public n1 d() {
        return this.f7806a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        if (!this.f7806a.equals(qVar.d()) || !this.f7807b.equals(qVar.b()) || this.f7808c != qVar.c()) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((this.f7806a.hashCode() ^ 1000003) * 1000003) ^ this.f7807b.hashCode()) * 1000003) ^ this.f7808c;
    }

    public q.a i() {
        return new b(this);
    }

    public String toString() {
        return "MediaSpec{videoSpec=" + this.f7806a + ", audioSpec=" + this.f7807b + ", outputFormat=" + this.f7808c + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }

    private g(n1 n1Var, a aVar, int i10) {
        this.f7806a = n1Var;
        this.f7807b = aVar;
        this.f7808c = i10;
    }
}

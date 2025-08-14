package ao;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.i;

@Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0018\u001a\u00020\u000f¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u0002H\u0016J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0007H\u0016R\u001a\u0010\u0018\u001a\u00020\u000f8\u0014X\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, d2 = {"Lao/v0;", "Lao/a;", "", "position", "G", "", "m", "", "L", "f", "I", "", "expected", "", "o", "", "k", "keyToMatch", "isLenient", "l", "e", "Ljava/lang/String;", "P", "()Ljava/lang/String;", "source", "<init>", "(Ljava/lang/String;)V", "kotlinx-serialization-json"}, k = 1, mv = {1, 7, 1})
public final class v0 extends a {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final String f41257e;

    public v0(@NotNull String str) {
        this.f41257e = str;
    }

    public int G(int i10) {
        if (i10 < C().length()) {
            return i10;
        }
        return -1;
    }

    public int I() {
        int i10 = this.f41169a;
        if (i10 == -1) {
            return i10;
        }
        while (i10 < C().length() && ((r1 = C().charAt(i10)) == ' ' || r1 == 10 || r1 == 13 || r1 == 9)) {
            i10++;
        }
        this.f41169a = i10;
        return i10;
    }

    public boolean L() {
        int I = I();
        if (I == C().length() || I == -1 || C().charAt(I) != ',') {
            return false;
        }
        this.f41169a++;
        return true;
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: P */
    public String C() {
        return this.f41257e;
    }

    public boolean f() {
        int i10 = this.f41169a;
        if (i10 == -1) {
            return false;
        }
        while (i10 < C().length()) {
            char charAt = C().charAt(i10);
            if (charAt == ' ' || charAt == 10 || charAt == 13 || charAt == 9) {
                i10++;
            } else {
                this.f41169a = i10;
                return D(charAt);
            }
        }
        this.f41169a = i10;
        return false;
    }

    @NotNull
    public String k() {
        o('\"');
        int i10 = this.f41169a;
        int k02 = s.k0(C(), '\"', i10, false, 4, (Object) null);
        if (k02 != -1) {
            for (int i11 = i10; i11 < k02; i11++) {
                if (C().charAt(i11) == '\\') {
                    return r(C(), this.f41169a, i11);
                }
            }
            this.f41169a = k02 + 1;
            return C().substring(i10, k02);
        }
        z((byte) 1);
        throw new i();
    }

    public String l(@NotNull String str, boolean z10) {
        String str2;
        String str3;
        int i10 = this.f41169a;
        try {
            if (m() != 6) {
                return null;
            }
            if (z10) {
                str2 = k();
            } else {
                str2 = t();
            }
            if (!Intrinsics.a(str2, str)) {
                this.f41169a = i10;
                return null;
            } else if (m() != 5) {
                this.f41169a = i10;
                return null;
            } else {
                if (z10) {
                    str3 = q();
                } else {
                    str3 = t();
                }
                this.f41169a = i10;
                return str3;
            }
        } finally {
            this.f41169a = i10;
        }
    }

    public byte m() {
        byte a10;
        String P = C();
        do {
            int i10 = this.f41169a;
            if (i10 == -1 || i10 >= P.length()) {
                return 10;
            }
            int i11 = this.f41169a;
            this.f41169a = i11 + 1;
            a10 = b.a(P.charAt(i11));
        } while (a10 == 3);
        return a10;
    }

    public void o(char c10) {
        if (this.f41169a == -1) {
            N(c10);
        }
        String P = C();
        while (this.f41169a < P.length()) {
            int i10 = this.f41169a;
            this.f41169a = i10 + 1;
            char charAt = P.charAt(i10);
            if (!(charAt == ' ' || charAt == 10 || charAt == 13 || charAt == 9)) {
                if (charAt != c10) {
                    N(c10);
                } else {
                    return;
                }
            }
        }
        N(c10);
    }
}

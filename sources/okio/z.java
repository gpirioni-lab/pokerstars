package okio;

import java.security.MessageDigest;
import org.jetbrains.annotations.NotNull;
import p003do.c;

public final class z extends h {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final transient byte[][] f44284f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final transient int[] f44285g;

    public z(@NotNull byte[][] bArr, @NotNull int[] iArr) {
        super(h.f44233e.m());
        this.f44284f = bArr;
        this.f44285g = iArr;
    }

    private final h H() {
        return new h(G());
    }

    private final Object writeReplace() {
        return H();
    }

    @NotNull
    public h B() {
        return H().B();
    }

    public void D(@NotNull e eVar, int i10, int i11) {
        int i12;
        int i13 = i10 + i11;
        int b10 = c.b(this, i10);
        while (i10 < i13) {
            if (b10 == 0) {
                i12 = 0;
            } else {
                i12 = E()[b10 - 1];
            }
            int i14 = E()[F().length + b10];
            int min = Math.min(i13, (E()[b10] - i12) + i12) - i10;
            int i15 = i14 + (i10 - i12);
            x xVar = new x(F()[b10], i15, i15 + min, true, false);
            x xVar2 = eVar.f44221a;
            if (xVar2 == null) {
                xVar.f44278g = xVar;
                xVar.f44277f = xVar;
                eVar.f44221a = xVar;
            } else {
                xVar2.f44278g.c(xVar);
            }
            i10 += min;
            b10++;
        }
        eVar.J0(eVar.size() + ((long) i11));
    }

    @NotNull
    public final int[] E() {
        return this.f44285g;
    }

    @NotNull
    public final byte[][] F() {
        return this.f44284f;
    }

    @NotNull
    public byte[] G() {
        byte[] bArr = new byte[size()];
        int length = F().length;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < length) {
            int i13 = E()[length + i10];
            int i14 = E()[i10];
            int i15 = i14 - i11;
            byte[] unused = l.e(F()[i10], bArr, i12, i13, i13 + i15);
            i12 += i15;
            i10++;
            i11 = i14;
        }
        return bArr;
    }

    @NotNull
    public String a() {
        return H().a();
    }

    @NotNull
    public h d(@NotNull String str) {
        MessageDigest instance = MessageDigest.getInstance(str);
        int length = F().length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int i12 = E()[length + i10];
            int i13 = E()[i10];
            instance.update(F()[i10], i12, i13 - i11);
            i10++;
            i11 = i13;
        }
        return new h(instance.digest());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            return hVar.size() == size() && u(0, hVar, 0, size());
        }
    }

    public int hashCode() {
        int n10 = n();
        if (n10 != 0) {
            return n10;
        }
        int length = F().length;
        int i10 = 0;
        int i11 = 1;
        int i12 = 0;
        while (i10 < length) {
            int i13 = E()[length + i10];
            int i14 = E()[i10];
            byte[] bArr = F()[i10];
            int i15 = (i14 - i12) + i13;
            while (i13 < i15) {
                i11 = (i11 * 31) + bArr[i13];
                i13++;
            }
            i10++;
            i12 = i14;
        }
        w(i11);
        return i11;
    }

    public int o() {
        return E()[F().length - 1];
    }

    @NotNull
    public String q() {
        return H().q();
    }

    @NotNull
    public byte[] r() {
        return G();
    }

    public byte s(int i10) {
        int i11;
        b.b((long) E()[F().length - 1], (long) i10, 1);
        int b10 = c.b(this, i10);
        if (b10 == 0) {
            i11 = 0;
        } else {
            i11 = E()[b10 - 1];
        }
        return F()[b10][(i10 - i11) + E()[F().length + b10]];
    }

    @NotNull
    public String toString() {
        return H().toString();
    }

    public boolean u(int i10, @NotNull h hVar, int i11, int i12) {
        int i13;
        if (i10 < 0 || i10 > size() - i12) {
            return false;
        }
        int i14 = i12 + i10;
        int b10 = c.b(this, i10);
        while (i10 < i14) {
            if (b10 == 0) {
                i13 = 0;
            } else {
                i13 = E()[b10 - 1];
            }
            int i15 = E()[F().length + b10];
            int min = Math.min(i14, (E()[b10] - i13) + i13) - i10;
            if (!hVar.v(i11, F()[b10], i15 + (i10 - i13), min)) {
                return false;
            }
            i11 += min;
            i10 += min;
            b10++;
        }
        return true;
    }

    public boolean v(int i10, @NotNull byte[] bArr, int i11, int i12) {
        int i13;
        if (i10 < 0 || i10 > size() - i12 || i11 < 0 || i11 > bArr.length - i12) {
            return false;
        }
        int i14 = i12 + i10;
        int b10 = c.b(this, i10);
        while (i10 < i14) {
            if (b10 == 0) {
                i13 = 0;
            } else {
                i13 = E()[b10 - 1];
            }
            int i15 = E()[F().length + b10];
            int min = Math.min(i14, (E()[b10] - i13) + i13) - i10;
            if (!b.a(F()[b10], i15 + (i10 - i13), bArr, i11, min)) {
                return false;
            }
            i11 += min;
            i10 += min;
            b10++;
        }
        return true;
    }
}

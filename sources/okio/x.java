package okio;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class x {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final a f44271h = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f44272a;

    /* renamed from: b  reason: collision with root package name */
    public int f44273b;

    /* renamed from: c  reason: collision with root package name */
    public int f44274c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f44275d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f44276e;

    /* renamed from: f  reason: collision with root package name */
    public x f44277f;

    /* renamed from: g  reason: collision with root package name */
    public x f44278g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public x() {
        this.f44272a = new byte[8192];
        this.f44276e = true;
        this.f44275d = false;
    }

    public final void a() {
        boolean z10;
        x xVar = this.f44278g;
        int i10 = 0;
        if (xVar != this) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            throw new IllegalStateException("cannot compact".toString());
        } else if (xVar.f44276e) {
            int i11 = this.f44274c - this.f44273b;
            int i12 = 8192 - this.f44278g.f44274c;
            if (!this.f44278g.f44275d) {
                i10 = this.f44278g.f44273b;
            }
            if (i11 <= i12 + i10) {
                g(this.f44278g, i11);
                b();
                y.b(this);
            }
        }
    }

    public final x b() {
        x xVar = this.f44277f;
        if (xVar == this) {
            xVar = null;
        }
        this.f44278g.f44277f = this.f44277f;
        this.f44277f.f44278g = this.f44278g;
        this.f44277f = null;
        this.f44278g = null;
        return xVar;
    }

    @NotNull
    public final x c(@NotNull x xVar) {
        xVar.f44278g = this;
        xVar.f44277f = this.f44277f;
        this.f44277f.f44278g = xVar;
        this.f44277f = xVar;
        return xVar;
    }

    @NotNull
    public final x d() {
        this.f44275d = true;
        return new x(this.f44272a, this.f44273b, this.f44274c, true, false);
    }

    @NotNull
    public final x e(int i10) {
        boolean z10;
        x xVar;
        if (i10 <= 0 || i10 > this.f44274c - this.f44273b) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            if (i10 >= 1024) {
                xVar = d();
            } else {
                xVar = y.c();
                byte[] bArr = this.f44272a;
                byte[] bArr2 = xVar.f44272a;
                int i11 = this.f44273b;
                byte[] unused = l.g(bArr, bArr2, 0, i11, i11 + i10, 2, (Object) null);
            }
            xVar.f44274c = xVar.f44273b + i10;
            this.f44273b += i10;
            this.f44278g.c(xVar);
            return xVar;
        }
        throw new IllegalArgumentException("byteCount out of range".toString());
    }

    @NotNull
    public final x f() {
        byte[] bArr = this.f44272a;
        return new x(Arrays.copyOf(bArr, bArr.length), this.f44273b, this.f44274c, false, true);
    }

    public final void g(@NotNull x xVar, int i10) {
        if (xVar.f44276e) {
            int i11 = xVar.f44274c;
            if (i11 + i10 > 8192) {
                if (!xVar.f44275d) {
                    int i12 = xVar.f44273b;
                    if ((i11 + i10) - i12 <= 8192) {
                        byte[] bArr = xVar.f44272a;
                        byte[] unused = l.g(bArr, bArr, 0, i12, i11, 2, (Object) null);
                        xVar.f44274c -= xVar.f44273b;
                        xVar.f44273b = 0;
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            byte[] bArr2 = this.f44272a;
            byte[] bArr3 = xVar.f44272a;
            int i13 = xVar.f44274c;
            int i14 = this.f44273b;
            byte[] unused2 = l.e(bArr2, bArr3, i13, i14, i14 + i10);
            xVar.f44274c += i10;
            this.f44273b += i10;
            return;
        }
        throw new IllegalStateException("only owner can write".toString());
    }

    public x(@NotNull byte[] bArr, int i10, int i11, boolean z10, boolean z11) {
        this.f44272a = bArr;
        this.f44273b = i10;
        this.f44274c = i11;
        this.f44275d = z10;
        this.f44276e = z11;
    }
}

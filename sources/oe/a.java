package oe;

import android.text.TextUtils;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import java.util.LinkedHashSet;
import org.jetbrains.annotations.NotNull;
import sk.r;
import we.w0;

public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final c f27599a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final e[] f27600b;

    /* renamed from: oe.a$a  reason: collision with other inner class name */
    public /* synthetic */ class C0408a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f27601a;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        static {
            /*
                oe.c[] r0 = oe.c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                oe.c r1 = oe.c.HORIZONTAL     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                oe.c r1 = oe.c.VERTICAL     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f27601a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: oe.a.C0408a.<clinit>():void");
        }
    }

    public a(@NotNull c cVar, @NotNull String str) {
        this.f27599a = cVar;
        String convertFormat = cVar.convertFormat(str);
        int length = convertFormat.length();
        e[] eVarArr = new e[length];
        for (int i10 = 0; i10 < length; i10++) {
            eVarArr[i10] = e.f27611e.c(convertFormat.charAt(i10));
        }
        this.f27600b = eVarArr;
    }

    @NotNull
    public final b a(int i10, int i11, int i12, boolean z10) {
        int i13;
        int i14 = C0408a.f27601a[this.f27599a.ordinal()];
        int i15 = 2;
        if (i14 == 1) {
            e[] eVarArr = this.f27600b;
            if (!(eVarArr.length == 1 && eVarArr[0].f() == 1 && this.f27600b[0].e() == 1)) {
                i15 = 1;
            }
        } else if (i14 == 2) {
            if (z10) {
                i13 = Math.min(i11, this.f27600b.length);
            } else {
                i13 = this.f27600b.length;
            }
            int i16 = 0;
            for (int i17 = 0; i17 < i13; i17++) {
                i16 += this.f27600b[i17].f();
            }
            i15 = i12 / i16;
        } else {
            throw new r();
        }
        e[] eVarArr2 = this.f27600b;
        return new b(eVarArr2[m.k(i10, m.G(eVarArr2))], i15);
    }

    public final int b() {
        int i10 = C0408a.f27601a[this.f27599a.ordinal()];
        if (i10 == 1) {
            e[] eVarArr = this.f27600b;
            if (eVarArr.length == 1 && eVarArr[0].e() == 1 && 1 < this.f27600b[0].f()) {
                return 1;
            }
            e[] eVarArr2 = this.f27600b;
            if (eVarArr2.length == 1 && eVarArr2[0].e() == 3 && this.f27600b[0].f() == 2) {
                return 3;
            }
            return 2;
        } else if (i10 == 2) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i11 = 0;
            for (e f10 : this.f27600b) {
                i11 += f10.f();
                linkedHashSet.add(Integer.valueOf(i11));
            }
            return w0.f28802a.c(linkedHashSet);
        } else {
            throw new r();
        }
    }

    public final int c() {
        return this.f27600b.length;
    }

    @NotNull
    public final a d(int i10) {
        int i11 = C0408a.f27601a[this.f27599a.ordinal()];
        if (i11 != 1) {
            if (i11 == 2 && i10 < this.f27600b.length) {
                StringBuilder sb2 = new StringBuilder();
                for (int i12 = 0; i12 < i10; i12++) {
                    sb2.append(this.f27600b[i12].toString());
                }
                return new a(this.f27599a, sb2.toString());
            }
        } else if (i10 == 1) {
            return new a(this.f27599a, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        } else {
            if (i10 == 2) {
                return new a(this.f27599a, "22");
            }
            if (i10 == 3) {
                return new a(this.f27599a, "112");
            }
        }
        return this;
    }

    @NotNull
    public String toString() {
        return TextUtils.join("", this.f27600b);
    }
}

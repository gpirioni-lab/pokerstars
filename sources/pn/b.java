package pn;

import java.util.Arrays;
import kotlin.Unit;
import on.l0;
import org.jetbrains.annotations.NotNull;
import pn.d;
import sk.t;

public abstract class b<S extends d<?>> {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public S[] f45604a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public int f45605b;

    /* renamed from: c  reason: collision with root package name */
    private int f45606c;

    /* renamed from: d  reason: collision with root package name */
    private y f45607d;

    @NotNull
    public final l0<Integer> c() {
        y yVar;
        synchronized (this) {
            yVar = this.f45607d;
            if (yVar == null) {
                yVar = new y(this.f45605b);
                this.f45607d = yVar;
            }
        }
        return yVar;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final S g() {
        S s10;
        y yVar;
        synchronized (this) {
            S[] sArr = this.f45604a;
            if (sArr == null) {
                sArr = i(2);
                this.f45604a = sArr;
            } else if (this.f45605b >= sArr.length) {
                S[] copyOf = Arrays.copyOf(sArr, sArr.length * 2);
                this.f45604a = (d[]) copyOf;
                sArr = (d[]) copyOf;
            }
            int i10 = this.f45606c;
            do {
                s10 = sArr[i10];
                if (s10 == null) {
                    s10 = h();
                    sArr[i10] = s10;
                }
                i10++;
                if (i10 >= sArr.length) {
                    i10 = 0;
                }
            } while (!s10.a(this));
            this.f45606c = i10;
            this.f45605b++;
            yVar = this.f45607d;
        }
        if (yVar != null) {
            yVar.a0(1);
        }
        return s10;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract S h();

    /* access modifiers changed from: protected */
    @NotNull
    public abstract S[] i(int i10);

    /* access modifiers changed from: protected */
    public final void l(@NotNull S s10) {
        y yVar;
        int i10;
        kotlin.coroutines.d[] b10;
        synchronized (this) {
            int i11 = this.f45605b - 1;
            this.f45605b = i11;
            yVar = this.f45607d;
            if (i11 == 0) {
                this.f45606c = 0;
            }
            b10 = s10.b(this);
        }
        for (kotlin.coroutines.d dVar : b10) {
            if (dVar != null) {
                t.a aVar = t.f39789b;
                dVar.resumeWith(t.b(Unit.f39065a));
            }
        }
        if (yVar != null) {
            yVar.a0(-1);
        }
    }

    /* access modifiers changed from: protected */
    public final int m() {
        return this.f45605b;
    }

    /* access modifiers changed from: protected */
    public final S[] n() {
        return this.f45604a;
    }
}

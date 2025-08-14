package qn;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import ln.e1;
import ln.j0;
import ln.k2;
import ln.o;
import ln.v0;
import org.jetbrains.annotations.NotNull;
import sk.i;

final class y extends k2 implements v0 {

    /* renamed from: b  reason: collision with root package name */
    private final Throwable f45906b;

    /* renamed from: c  reason: collision with root package name */
    private final String f45907c;

    public y(Throwable th2, String str) {
        this.f45906b = th2;
        this.f45907c = str;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0023, code lost:
        if (r1 == null) goto L_0x0025;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.Void e1() {
        /*
            r4 = this;
            java.lang.Throwable r0 = r4.f45906b
            if (r0 == 0) goto L_0x0036
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Module with the Main dispatcher had failed to initialize"
            r0.append(r1)
            java.lang.String r1 = r4.f45907c
            if (r1 == 0) goto L_0x0025
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = ". "
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            if (r1 != 0) goto L_0x0027
        L_0x0025:
            java.lang.String r1 = ""
        L_0x0027:
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.Throwable r2 = r4.f45906b
            r1.<init>(r0, r2)
            throw r1
        L_0x0036:
            qn.x.d()
            sk.i r0 = new sk.i
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: qn.y.e1():java.lang.Void");
    }

    @NotNull
    public e1 W(long j10, @NotNull Runnable runnable, @NotNull CoroutineContext coroutineContext) {
        e1();
        throw new i();
    }

    public boolean Z0(@NotNull CoroutineContext coroutineContext) {
        e1();
        throw new i();
    }

    @NotNull
    public j0 a1(int i10) {
        e1();
        throw new i();
    }

    @NotNull
    public k2 b1() {
        return this;
    }

    @NotNull
    /* renamed from: d1 */
    public Void X0(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        e1();
        throw new i();
    }

    @NotNull
    /* renamed from: f1 */
    public Void J0(long j10, @NotNull o<? super Unit> oVar) {
        e1();
        throw new i();
    }

    @NotNull
    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Dispatchers.Main[missing");
        if (this.f45906b != null) {
            str = ", cause=" + this.f45906b;
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append(']');
        return sb2.toString();
    }
}

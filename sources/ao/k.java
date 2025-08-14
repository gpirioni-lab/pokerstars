package ao;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0010\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u001f\u001a\u00020\u001c¢\u0006\u0004\b&\u0010'J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0002H\u0016J\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\nJ\u0010\u0010\r\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\fH\u0016J\u0010\u0010\u000f\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u000eH\u0016J\u0010\u0010\u0011\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0010H\u0016J\u0010\u0010\u0013\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0012H\u0016J\u0010\u0010\u0015\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0014H\u0016J\u0010\u0010\u0017\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0016H\u0016J\u0010\u0010\u0019\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0018H\u0016J\u000e\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\nR\u0014\u0010\u001f\u001a\u00020\u001c8\u0000X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR*\u0010%\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u00188\u0006@DX\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010!\u001a\u0004\b\u001d\u0010\"\"\u0004\b#\u0010$¨\u0006("}, d2 = {"Lao/k;", "", "", "b", "p", "c", "o", "", "v", "e", "", "j", "", "g", "", "f", "", "d", "", "k", "", "h", "", "i", "", "l", "value", "m", "Lao/p0;", "a", "Lao/p0;", "writer", "<set-?>", "Z", "()Z", "n", "(Z)V", "writingFirst", "<init>", "(Lao/p0;)V", "kotlinx-serialization-json"}, k = 1, mv = {1, 7, 1})
public class k {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final p0 f41206a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f41207b = true;

    public k(@NotNull p0 p0Var) {
        this.f41206a = p0Var;
    }

    public final boolean a() {
        return this.f41207b;
    }

    public void b() {
        this.f41207b = true;
    }

    public void c() {
        this.f41207b = false;
    }

    public void d(byte b10) {
        this.f41206a.writeLong((long) b10);
    }

    public final void e(char c10) {
        this.f41206a.a(c10);
    }

    public void f(double d10) {
        this.f41206a.c(String.valueOf(d10));
    }

    public void g(float f10) {
        this.f41206a.c(String.valueOf(f10));
    }

    public void h(int i10) {
        this.f41206a.writeLong((long) i10);
    }

    public void i(long j10) {
        this.f41206a.writeLong(j10);
    }

    public final void j(@NotNull String str) {
        this.f41206a.c(str);
    }

    public void k(short s10) {
        this.f41206a.writeLong((long) s10);
    }

    public void l(boolean z10) {
        this.f41206a.c(String.valueOf(z10));
    }

    public final void m(@NotNull String str) {
        this.f41206a.b(str);
    }

    /* access modifiers changed from: protected */
    public final void n(boolean z10) {
        this.f41207b = z10;
    }

    public void o() {
    }

    public void p() {
    }
}

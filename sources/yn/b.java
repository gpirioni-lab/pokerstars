package yn;

import kotlin.Metadata;
import kotlin.jvm.internal.n0;
import kotlinx.serialization.internal.h1;
import org.jetbrains.annotations.NotNull;
import wn.k;
import wn.l;
import yn.d;
import yn.f;

@Metadata(bv = {}, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b3\u00104J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000f\u001a\u00020\u0006H\u0016J\u0010\u0010\u0010\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\nH\u0016J\u0010\u0010\u0012\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0011H\u0016J\u0010\u0010\u0014\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0013H\u0016J\u0010\u0010\u0015\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\bH\u0016J\u0010\u0010\u0017\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0016H\u0016J\u0010\u0010\u0019\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0018H\u0016J\u0010\u0010\u001b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u001aH\u0016J\u0010\u0010\u001d\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u001cH\u0016J\u0010\u0010\u001f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u001eH\u0016J\u0018\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\"\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u001e\u0010#\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\nJ\u001e\u0010$\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0011J\u001e\u0010%\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0013J\u001e\u0010&\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bJ\u001e\u0010'\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0016J\u001e\u0010(\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0018J\u001e\u0010)\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u001aJ\u001e\u0010*\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u001cJ\u001e\u0010+\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u001eJ\u0016\u0010,\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bJ;\u00100\u001a\u00020\u0006\"\u0004\b\u0000\u0010-2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\f\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000.2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b0\u00101JA\u00102\u001a\u00020\u0006\"\b\b\u0000\u0010-*\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\f\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000.2\b\u0010\r\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b2\u00101¨\u00065"}, d2 = {"Lyn/b;", "Lyn/f;", "Lyn/d;", "Lkotlinx/serialization/descriptors/f;", "descriptor", "b", "", "c", "", "index", "", "H", "", "value", "J", "o", "r", "", "h", "", "q", "B", "", "m", "", "t", "", "g", "", "u", "", "G", "enumDescriptor", "k", "l", "x", "p", "D", "w", "F", "s", "E", "n", "y", "f", "T", "Lwn/l;", "serializer", "e", "(Lkotlinx/serialization/descriptors/f;ILwn/l;Ljava/lang/Object;)V", "i", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public abstract class b implements f, d {
    public abstract void B(int i10);

    public <T> void C(@NotNull l<? super T> lVar, T t10) {
        f.a.d(this, lVar, t10);
    }

    public final void D(@NotNull kotlinx.serialization.descriptors.f fVar, int i10, short s10) {
        if (H(fVar, i10)) {
            q(s10);
        }
    }

    public final void E(@NotNull kotlinx.serialization.descriptors.f fVar, int i10, double d10) {
        if (H(fVar, i10)) {
            g(d10);
        }
    }

    public final void F(@NotNull kotlinx.serialization.descriptors.f fVar, int i10, long j10) {
        if (H(fVar, i10)) {
            m(j10);
        }
    }

    public void G(@NotNull String str) {
        J(str);
    }

    public boolean H(@NotNull kotlinx.serialization.descriptors.f fVar, int i10) {
        return true;
    }

    public <T> void I(@NotNull l<? super T> lVar, T t10) {
        f.a.c(this, lVar, t10);
    }

    public void J(@NotNull Object obj) {
        throw new k("Non-serializable " + n0.b(obj.getClass()) + " is not supported by " + n0.b(getClass()) + " encoder");
    }

    @NotNull
    public d b(@NotNull kotlinx.serialization.descriptors.f fVar) {
        return this;
    }

    public void c(@NotNull kotlinx.serialization.descriptors.f fVar) {
    }

    public <T> void e(@NotNull kotlinx.serialization.descriptors.f fVar, int i10, @NotNull l<? super T> lVar, T t10) {
        if (H(fVar, i10)) {
            C(lVar, t10);
        }
    }

    @NotNull
    public final f f(@NotNull kotlinx.serialization.descriptors.f fVar, int i10) {
        return H(fVar, i10) ? l(fVar.g(i10)) : h1.f43522a;
    }

    public void g(double d10) {
        J(Double.valueOf(d10));
    }

    public abstract void h(byte b10);

    public <T> void i(@NotNull kotlinx.serialization.descriptors.f fVar, int i10, @NotNull l<? super T> lVar, T t10) {
        if (H(fVar, i10)) {
            I(lVar, t10);
        }
    }

    @NotNull
    public d j(@NotNull kotlinx.serialization.descriptors.f fVar, int i10) {
        return f.a.a(this, fVar, i10);
    }

    public void k(@NotNull kotlinx.serialization.descriptors.f fVar, int i10) {
        J(Integer.valueOf(i10));
    }

    @NotNull
    public f l(@NotNull kotlinx.serialization.descriptors.f fVar) {
        return this;
    }

    public abstract void m(long j10);

    public final void n(@NotNull kotlinx.serialization.descriptors.f fVar, int i10, char c10) {
        if (H(fVar, i10)) {
            u(c10);
        }
    }

    public void o() {
        throw new k("'null' is not supported by default");
    }

    public final void p(@NotNull kotlinx.serialization.descriptors.f fVar, int i10, byte b10) {
        if (H(fVar, i10)) {
            h(b10);
        }
    }

    public abstract void q(short s10);

    public void r(boolean z10) {
        J(Boolean.valueOf(z10));
    }

    public final void s(@NotNull kotlinx.serialization.descriptors.f fVar, int i10, float f10) {
        if (H(fVar, i10)) {
            t(f10);
        }
    }

    public void t(float f10) {
        J(Float.valueOf(f10));
    }

    public void u(char c10) {
        J(Character.valueOf(c10));
    }

    public void v() {
        f.a.b(this);
    }

    public final void w(@NotNull kotlinx.serialization.descriptors.f fVar, int i10, int i11) {
        if (H(fVar, i10)) {
            B(i11);
        }
    }

    public final void x(@NotNull kotlinx.serialization.descriptors.f fVar, int i10, boolean z10) {
        if (H(fVar, i10)) {
            r(z10);
        }
    }

    public final void y(@NotNull kotlinx.serialization.descriptors.f fVar, int i10, @NotNull String str) {
        if (H(fVar, i10)) {
            G(str);
        }
    }

    public boolean z(@NotNull kotlinx.serialization.descriptors.f fVar, int i10) {
        return d.a.a(this, fVar, i10);
    }
}

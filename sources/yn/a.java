package yn;

import kotlin.Metadata;
import kotlin.jvm.internal.n0;
import kotlinx.serialization.descriptors.f;
import org.jetbrains.annotations.NotNull;
import wn.b;
import wn.k;
import yn.c;
import yn.e;

@Metadata(bv = {}, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0012\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b6\u00107J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\b\u0010\u0015\u001a\u00020\u0014H\u0016J\b\u0010\u0017\u001a\u00020\u0016H\u0016J\b\u0010\u0019\u001a\u00020\u0018H\u0016J\u0010\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016J\u0010\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001aH\u0016J/\u0010#\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000 2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001aH\u0016J\u0010\u0010'\u001a\u00020&2\u0006\u0010\u001d\u001a\u00020\u001aH\u0016J\u0016\u0010)\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u000eJ\u0016\u0010*\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u000eJ\u0016\u0010+\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u000eJ\u0016\u0010,\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u000eJ\u0016\u0010-\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u000eJ\u0016\u0010.\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u000eJ\u0016\u0010/\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u000eJ\u0016\u00100\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u000eJ\u0016\u00101\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u000eJ\u0018\u00102\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u000eH\u0016J=\u00103\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001f2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u000e2\f\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000 2\b\u0010\"\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b3\u00104JC\u00105\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u001f*\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u000e2\u000e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000 2\b\u0010\"\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b5\u00104¨\u00068"}, d2 = {"Lyn/a;", "Lyn/e;", "Lyn/c;", "", "J", "", "E", "", "j", "x", "", "H", "", "t", "", "h", "", "l", "", "u", "", "w", "", "y", "", "A", "Lkotlinx/serialization/descriptors/f;", "enumDescriptor", "e", "descriptor", "q", "T", "Lwn/b;", "deserializer", "previousValue", "I", "(Lwn/b;Ljava/lang/Object;)Ljava/lang/Object;", "b", "", "c", "index", "D", "C", "F", "i", "f", "v", "G", "B", "m", "r", "z", "(Lkotlinx/serialization/descriptors/f;ILwn/b;Ljava/lang/Object;)Ljava/lang/Object;", "p", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public abstract class a implements e, c {
    @NotNull
    public String A() {
        return (String) J();
    }

    public final char B(@NotNull f fVar, int i10) {
        return y();
    }

    public final byte C(@NotNull f fVar, int i10) {
        return H();
    }

    public final boolean D(@NotNull f fVar, int i10) {
        return x();
    }

    public boolean E() {
        return true;
    }

    public final short F(@NotNull f fVar, int i10) {
        return t();
    }

    public final double G(@NotNull f fVar, int i10) {
        return w();
    }

    public abstract byte H();

    public <T> T I(@NotNull b<T> bVar, T t10) {
        return s(bVar);
    }

    @NotNull
    public Object J() {
        throw new k(n0.b(getClass()) + " can't retrieve untyped values");
    }

    @NotNull
    public c b(@NotNull f fVar) {
        return this;
    }

    public void c(@NotNull f fVar) {
    }

    public int e(@NotNull f fVar) {
        return ((Integer) J()).intValue();
    }

    public final long f(@NotNull f fVar, int i10) {
        return l();
    }

    public abstract int h();

    public final int i(@NotNull f fVar, int i10) {
        return h();
    }

    public Void j() {
        return null;
    }

    public int k(@NotNull f fVar) {
        return c.a.a(this, fVar);
    }

    public abstract long l();

    @NotNull
    public final String m(@NotNull f fVar, int i10) {
        return A();
    }

    public boolean o() {
        return c.a.b(this);
    }

    public final <T> T p(@NotNull f fVar, int i10, @NotNull b<T> bVar, T t10) {
        if (bVar.getDescriptor().b() || E()) {
            return I(bVar, t10);
        }
        return j();
    }

    @NotNull
    public e q(@NotNull f fVar) {
        return this;
    }

    @NotNull
    public e r(@NotNull f fVar, int i10) {
        return q(fVar.g(i10));
    }

    public <T> T s(@NotNull b<T> bVar) {
        return e.a.a(this, bVar);
    }

    public abstract short t();

    public float u() {
        return ((Float) J()).floatValue();
    }

    public final float v(@NotNull f fVar, int i10) {
        return u();
    }

    public double w() {
        return ((Double) J()).doubleValue();
    }

    public boolean x() {
        return ((Boolean) J()).booleanValue();
    }

    public char y() {
        return ((Character) J()).charValue();
    }

    public <T> T z(@NotNull f fVar, int i10, @NotNull b<T> bVar, T t10) {
        return I(bVar, t10);
    }
}

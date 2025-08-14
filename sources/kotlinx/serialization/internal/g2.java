package kotlinx.serialization.internal;

import java.util.ArrayList;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import wn.k;
import wn.l;
import yn.d;
import yn.f;

@Metadata(bv = {}, d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b[\u0010\\J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u001b\u0010\n\u001a\u00028\u0000*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H$¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\u0017H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\u001dH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010 \u001a\u00020\u000e2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\bH\u0014¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\"H\u0014¢\u0006\u0004\b#\u0010$J\u001f\u0010&\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020%H\u0014¢\u0006\u0004\b&\u0010'J'\u0010*\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010(\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u0006H\u0014¢\u0006\u0004\b*\u0010+J\u001f\u0010-\u001a\u00020\u00022\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010,\u001a\u00020\u0004H\u0014¢\u0006\u0004\b-\u0010.J\u000e\u00100\u001a\u00020\u00022\u0006\u0010/\u001a\u00020\u0004J\u000e\u00101\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\bJ\u000e\u00102\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0011J\u000e\u00103\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0014J\u000e\u00104\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0006J\u000e\u00105\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0017J\u000e\u00106\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u001aJ\u000e\u00107\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u001dJ\u000e\u00108\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\"J\u000e\u00109\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020%J\u0016\u0010:\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010;\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020\u0004J\u0010\u0010<\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020\u0004H\u0014J\u001e\u0010=\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\bJ\u001e\u0010>\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0011J\u001e\u0010?\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0014J\u001e\u0010@\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006J\u001e\u0010A\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0017J\u001e\u0010B\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u001aJ\u001e\u0010C\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u001dJ\u001e\u0010D\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\"J\u001e\u0010E\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020%J\u0016\u0010F\u001a\u00020\u00022\u0006\u0010/\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J;\u0010I\u001a\u00020\u000e\"\u0004\b\u0001\u0010&2\u0006\u0010/\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010H\u001a\b\u0012\u0004\u0012\u00028\u00010G2\u0006\u0010\r\u001a\u00028\u0001H\u0016¢\u0006\u0004\bI\u0010JJA\u0010L\u001a\u00020\u000e\"\b\b\u0001\u0010&*\u00020K2\u0006\u0010/\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010H\u001a\b\u0012\u0004\u0012\u00028\u00010G2\b\u0010\r\u001a\u0004\u0018\u00018\u0001H\u0016¢\u0006\u0004\bL\u0010JJ\u0017\u0010N\u001a\u00020\u000e2\u0006\u0010M\u001a\u00028\u0000H\u0004¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00028\u0000H\u0004¢\u0006\u0004\bP\u0010QR$\u0010V\u001a\u0012\u0012\u0004\u0012\u00028\u00000Rj\b\u0012\u0004\u0012\u00028\u0000`S8\u0002X\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010X\u001a\u00028\u00008DX\u0004¢\u0006\u0006\u001a\u0004\bW\u0010QR\u0016\u0010Z\u001a\u0004\u0018\u00018\u00008DX\u0004¢\u0006\u0006\u001a\u0004\bY\u0010Q¨\u0006]"}, d2 = {"Lkotlinx/serialization/internal/g2;", "Tag", "Lyn/f;", "Lyn/d;", "Lkotlinx/serialization/descriptors/f;", "desc", "", "index", "", "H", "X", "(Lkotlinx/serialization/descriptors/f;I)Ljava/lang/Object;", "tag", "value", "", "Q", "(Ljava/lang/Object;I)V", "", "K", "(Ljava/lang/Object;B)V", "", "S", "(Ljava/lang/Object;S)V", "", "R", "(Ljava/lang/Object;J)V", "", "O", "(Ljava/lang/Object;F)V", "", "M", "(Ljava/lang/Object;D)V", "J", "(Ljava/lang/Object;Z)V", "", "L", "(Ljava/lang/Object;C)V", "", "T", "(Ljava/lang/Object;Ljava/lang/String;)V", "enumDescriptor", "ordinal", "N", "(Ljava/lang/Object;Lkotlinx/serialization/descriptors/f;I)V", "inlineDescriptor", "P", "(Ljava/lang/Object;Lkotlinx/serialization/descriptors/f;)Lyn/f;", "descriptor", "l", "r", "h", "q", "B", "m", "t", "g", "u", "G", "k", "c", "U", "x", "p", "D", "w", "F", "s", "E", "n", "y", "f", "Lwn/l;", "serializer", "e", "(Lkotlinx/serialization/descriptors/f;ILwn/l;Ljava/lang/Object;)V", "", "i", "name", "Z", "(Ljava/lang/Object;)V", "Y", "()Ljava/lang/Object;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "a", "Ljava/util/ArrayList;", "tagStack", "V", "currentTag", "W", "currentTagOrNull", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public abstract class g2<Tag> implements f, d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<Tag> f43518a = new ArrayList<>();

    private final boolean H(kotlinx.serialization.descriptors.f fVar, int i10) {
        Z(X(fVar, i10));
        return true;
    }

    public final void B(int i10) {
        Q(Y(), i10);
    }

    public abstract <T> void C(@NotNull l<? super T> lVar, T t10);

    public final void D(@NotNull kotlinx.serialization.descriptors.f fVar, int i10, short s10) {
        S(X(fVar, i10), s10);
    }

    public final void E(@NotNull kotlinx.serialization.descriptors.f fVar, int i10, double d10) {
        M(X(fVar, i10), d10);
    }

    public final void F(@NotNull kotlinx.serialization.descriptors.f fVar, int i10, long j10) {
        R(X(fVar, i10), j10);
    }

    public final void G(@NotNull String str) {
        T(Y(), str);
    }

    public <T> void I(@NotNull l<? super T> lVar, T t10) {
        f.a.c(this, lVar, t10);
    }

    /* access modifiers changed from: protected */
    public abstract void J(Tag tag, boolean z10);

    /* access modifiers changed from: protected */
    public abstract void K(Tag tag, byte b10);

    /* access modifiers changed from: protected */
    public abstract void L(Tag tag, char c10);

    /* access modifiers changed from: protected */
    public abstract void M(Tag tag, double d10);

    /* access modifiers changed from: protected */
    public abstract void N(Tag tag, @NotNull kotlinx.serialization.descriptors.f fVar, int i10);

    /* access modifiers changed from: protected */
    public abstract void O(Tag tag, float f10);

    /* access modifiers changed from: protected */
    @NotNull
    public f P(Tag tag, @NotNull kotlinx.serialization.descriptors.f fVar) {
        Z(tag);
        return this;
    }

    /* access modifiers changed from: protected */
    public abstract void Q(Tag tag, int i10);

    /* access modifiers changed from: protected */
    public abstract void R(Tag tag, long j10);

    /* access modifiers changed from: protected */
    public abstract void S(Tag tag, short s10);

    /* access modifiers changed from: protected */
    public abstract void T(Tag tag, @NotNull String str);

    /* access modifiers changed from: protected */
    public abstract void U(@NotNull kotlinx.serialization.descriptors.f fVar);

    /* access modifiers changed from: protected */
    public final Tag V() {
        return z.t0(this.f43518a);
    }

    /* access modifiers changed from: protected */
    public final Tag W() {
        return z.v0(this.f43518a);
    }

    /* access modifiers changed from: protected */
    public abstract Tag X(@NotNull kotlinx.serialization.descriptors.f fVar, int i10);

    /* access modifiers changed from: protected */
    public final Tag Y() {
        if (!this.f43518a.isEmpty()) {
            ArrayList<Tag> arrayList = this.f43518a;
            return arrayList.remove(r.l(arrayList));
        }
        throw new k("No tag in stack for requested element");
    }

    /* access modifiers changed from: protected */
    public final void Z(Tag tag) {
        this.f43518a.add(tag);
    }

    public final void c(@NotNull kotlinx.serialization.descriptors.f fVar) {
        if (!this.f43518a.isEmpty()) {
            Y();
        }
        U(fVar);
    }

    public <T> void e(@NotNull kotlinx.serialization.descriptors.f fVar, int i10, @NotNull l<? super T> lVar, T t10) {
        if (H(fVar, i10)) {
            C(lVar, t10);
        }
    }

    @NotNull
    public final f f(@NotNull kotlinx.serialization.descriptors.f fVar, int i10) {
        return P(X(fVar, i10), fVar.g(i10));
    }

    public final void g(double d10) {
        M(Y(), d10);
    }

    public final void h(byte b10) {
        K(Y(), b10);
    }

    public <T> void i(@NotNull kotlinx.serialization.descriptors.f fVar, int i10, @NotNull l<? super T> lVar, T t10) {
        if (H(fVar, i10)) {
            I(lVar, t10);
        }
    }

    @NotNull
    public d j(@NotNull kotlinx.serialization.descriptors.f fVar, int i10) {
        return f.a.a(this, fVar, i10);
    }

    public final void k(@NotNull kotlinx.serialization.descriptors.f fVar, int i10) {
        N(Y(), fVar, i10);
    }

    @NotNull
    public final f l(@NotNull kotlinx.serialization.descriptors.f fVar) {
        return P(Y(), fVar);
    }

    public final void m(long j10) {
        R(Y(), j10);
    }

    public final void n(@NotNull kotlinx.serialization.descriptors.f fVar, int i10, char c10) {
        L(X(fVar, i10), c10);
    }

    public final void p(@NotNull kotlinx.serialization.descriptors.f fVar, int i10, byte b10) {
        K(X(fVar, i10), b10);
    }

    public final void q(short s10) {
        S(Y(), s10);
    }

    public final void r(boolean z10) {
        J(Y(), z10);
    }

    public final void s(@NotNull kotlinx.serialization.descriptors.f fVar, int i10, float f10) {
        O(X(fVar, i10), f10);
    }

    public final void t(float f10) {
        O(Y(), f10);
    }

    public final void u(char c10) {
        L(Y(), c10);
    }

    public final void w(@NotNull kotlinx.serialization.descriptors.f fVar, int i10, int i11) {
        Q(X(fVar, i10), i11);
    }

    public final void x(@NotNull kotlinx.serialization.descriptors.f fVar, int i10, boolean z10) {
        J(X(fVar, i10), z10);
    }

    public final void y(@NotNull kotlinx.serialization.descriptors.f fVar, int i10, @NotNull String str) {
        T(X(fVar, i10), str);
    }
}

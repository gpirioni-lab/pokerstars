package kotlinx.serialization.internal;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import kotlinx.serialization.descriptors.f;
import org.jetbrains.annotations.NotNull;
import yn.c;
import yn.e;

@Metadata(bv = {}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0001\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b`\u0010aJ+\u0010\b\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00042\u0006\u0010\u0005\u001a\u00028\u00002\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u00028\u0000*\u00020\n2\u0006\u0010\f\u001a\u00020\u000bH$¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020#2\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020&2\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b'\u0010(J\u001f\u0010*\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010)\u001a\u00020\nH\u0014¢\u0006\u0004\b*\u0010+J\u001f\u0010-\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010,\u001a\u00020\nH\u0014¢\u0006\u0004\b-\u0010.J-\u00102\u001a\u00028\u0001\"\u0004\b\u0001\u0010'2\f\u00100\u001a\b\u0012\u0004\u0012\u00028\u00010/2\b\u00101\u001a\u0004\u0018\u00018\u0001H\u0014¢\u0006\u0004\b2\u00103J\u000e\u00105\u001a\u00020\u00022\u0006\u00104\u001a\u00020\nJ\b\u0010\u0004\u001a\u00020\u000fH\u0016J\b\u00107\u001a\u0004\u0018\u000106J\u0006\u00108\u001a\u00020\u000fJ\u0006\u00109\u001a\u00020\u0012J\u0006\u0010:\u001a\u00020\u0015J\u0006\u0010;\u001a\u00020\u000bJ\u0006\u0010<\u001a\u00020\u001aJ\u0006\u0010=\u001a\u00020\u001dJ\u0006\u0010>\u001a\u00020 J\u0006\u0010?\u001a\u00020#J\u0006\u0010@\u001a\u00020&J\u000e\u0010A\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\nJ\u0016\u0010B\u001a\u00020\u000f2\u0006\u00104\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u000bJ\u0016\u0010C\u001a\u00020\u00122\u0006\u00104\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u000bJ\u0016\u0010D\u001a\u00020\u00152\u0006\u00104\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u000bJ\u0016\u0010E\u001a\u00020\u000b2\u0006\u00104\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u000bJ\u0016\u0010F\u001a\u00020\u001a2\u0006\u00104\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u000bJ\u0016\u0010G\u001a\u00020\u001d2\u0006\u00104\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u000bJ\u0016\u0010H\u001a\u00020 2\u0006\u00104\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u000bJ\u0016\u0010I\u001a\u00020#2\u0006\u00104\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u000bJ\u0016\u0010J\u001a\u00020&2\u0006\u00104\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u000bJ\u0016\u0010K\u001a\u00020\u00022\u0006\u00104\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u000bJ;\u0010L\u001a\u00028\u0001\"\u0004\b\u0001\u0010'2\u0006\u00104\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u000b2\f\u00100\u001a\b\u0012\u0004\u0012\u00028\u00010/2\b\u00101\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\bL\u0010MJC\u0010O\u001a\u0004\u0018\u00018\u0001\"\b\b\u0001\u0010'*\u00020N2\u0006\u00104\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u000b2\u000e\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010/2\b\u00101\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\bO\u0010MJ\u0017\u0010R\u001a\u00020Q2\u0006\u0010P\u001a\u00028\u0000H\u0004¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00028\u0000H\u0004¢\u0006\u0004\bT\u0010UR$\u0010Z\u001a\u0012\u0012\u0004\u0012\u00028\u00000Vj\b\u0012\u0004\u0012\u00028\u0000`W8\u0002X\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010]\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010_\u001a\u0004\u0018\u00018\u00008DX\u0004¢\u0006\u0006\u001a\u0004\b^\u0010U¨\u0006b"}, d2 = {"Lkotlinx/serialization/internal/f2;", "Tag", "Lyn/e;", "Lyn/c;", "E", "tag", "Lkotlin/Function0;", "block", "Y", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Lkotlinx/serialization/descriptors/f;", "", "index", "V", "(Lkotlinx/serialization/descriptors/f;I)Ljava/lang/Object;", "", "J", "(Ljava/lang/Object;)Z", "", "K", "(Ljava/lang/Object;)B", "", "S", "(Ljava/lang/Object;)S", "Q", "(Ljava/lang/Object;)I", "", "R", "(Ljava/lang/Object;)J", "", "O", "(Ljava/lang/Object;)F", "", "M", "(Ljava/lang/Object;)D", "", "L", "(Ljava/lang/Object;)C", "", "T", "(Ljava/lang/Object;)Ljava/lang/String;", "enumDescriptor", "N", "(Ljava/lang/Object;Lkotlinx/serialization/descriptors/f;)I", "inlineDescriptor", "P", "(Ljava/lang/Object;Lkotlinx/serialization/descriptors/f;)Lyn/e;", "Lwn/b;", "deserializer", "previousValue", "I", "(Lwn/b;Ljava/lang/Object;)Ljava/lang/Object;", "descriptor", "q", "", "j", "x", "H", "t", "h", "l", "u", "w", "y", "A", "e", "D", "C", "F", "i", "f", "v", "G", "B", "m", "r", "z", "(Lkotlinx/serialization/descriptors/f;ILwn/b;Ljava/lang/Object;)Ljava/lang/Object;", "", "p", "name", "", "X", "(Ljava/lang/Object;)V", "W", "()Ljava/lang/Object;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "a", "Ljava/util/ArrayList;", "tagStack", "b", "Z", "flag", "U", "currentTagOrNull", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public abstract class f2<Tag> implements e, c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<Tag> f43507a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private boolean f43508b;

    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002\"\u0004\b\u0001\u0010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "T", "", "Tag", "invoke", "()Ljava/lang/Object;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class a extends t implements Function0<T> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ f2<Tag> f43509l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ wn.b<T> f43510m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ T f43511n;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(f2<Tag> f2Var, wn.b<T> bVar, T t10) {
            super(0);
            this.f43509l = f2Var;
            this.f43510m = bVar;
            this.f43511n = t10;
        }

        public final T invoke() {
            if (this.f43509l.E()) {
                return this.f43509l.I(this.f43510m, this.f43511n);
            }
            return this.f43509l.j();
        }
    }

    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0005\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "T", "Tag", "invoke", "()Ljava/lang/Object;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class b extends t implements Function0<T> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ f2<Tag> f43512l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ wn.b<T> f43513m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ T f43514n;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(f2<Tag> f2Var, wn.b<T> bVar, T t10) {
            super(0);
            this.f43512l = f2Var;
            this.f43513m = bVar;
            this.f43514n = t10;
        }

        public final T invoke() {
            return this.f43512l.I(this.f43513m, this.f43514n);
        }
    }

    private final <E> E Y(Tag tag, Function0<? extends E> function0) {
        X(tag);
        E invoke = function0.invoke();
        if (!this.f43508b) {
            W();
        }
        this.f43508b = false;
        return invoke;
    }

    @NotNull
    public final String A() {
        return T(W());
    }

    public final char B(@NotNull f fVar, int i10) {
        return L(V(fVar, i10));
    }

    public final byte C(@NotNull f fVar, int i10) {
        return K(V(fVar, i10));
    }

    public final boolean D(@NotNull f fVar, int i10) {
        return J(V(fVar, i10));
    }

    public abstract boolean E();

    public final short F(@NotNull f fVar, int i10) {
        return S(V(fVar, i10));
    }

    public final double G(@NotNull f fVar, int i10) {
        return M(V(fVar, i10));
    }

    public final byte H() {
        return K(W());
    }

    /* access modifiers changed from: protected */
    public <T> T I(@NotNull wn.b<T> bVar, T t10) {
        return s(bVar);
    }

    /* access modifiers changed from: protected */
    public abstract boolean J(Tag tag);

    /* access modifiers changed from: protected */
    public abstract byte K(Tag tag);

    /* access modifiers changed from: protected */
    public abstract char L(Tag tag);

    /* access modifiers changed from: protected */
    public abstract double M(Tag tag);

    /* access modifiers changed from: protected */
    public abstract int N(Tag tag, @NotNull f fVar);

    /* access modifiers changed from: protected */
    public abstract float O(Tag tag);

    /* access modifiers changed from: protected */
    @NotNull
    public e P(Tag tag, @NotNull f fVar) {
        X(tag);
        return this;
    }

    /* access modifiers changed from: protected */
    public abstract int Q(Tag tag);

    /* access modifiers changed from: protected */
    public abstract long R(Tag tag);

    /* access modifiers changed from: protected */
    public abstract short S(Tag tag);

    /* access modifiers changed from: protected */
    @NotNull
    public abstract String T(Tag tag);

    /* access modifiers changed from: protected */
    public final Tag U() {
        return z.v0(this.f43507a);
    }

    /* access modifiers changed from: protected */
    public abstract Tag V(@NotNull f fVar, int i10);

    /* access modifiers changed from: protected */
    public final Tag W() {
        ArrayList<Tag> arrayList = this.f43507a;
        Tag remove = arrayList.remove(r.l(arrayList));
        this.f43508b = true;
        return remove;
    }

    /* access modifiers changed from: protected */
    public final void X(Tag tag) {
        this.f43507a.add(tag);
    }

    public final int e(@NotNull f fVar) {
        return N(W(), fVar);
    }

    public final long f(@NotNull f fVar, int i10) {
        return R(V(fVar, i10));
    }

    public final int h() {
        return Q(W());
    }

    public final int i(@NotNull f fVar, int i10) {
        return Q(V(fVar, i10));
    }

    public final Void j() {
        return null;
    }

    public int k(@NotNull f fVar) {
        return c.a.a(this, fVar);
    }

    public final long l() {
        return R(W());
    }

    @NotNull
    public final String m(@NotNull f fVar, int i10) {
        return T(V(fVar, i10));
    }

    public boolean o() {
        return c.a.b(this);
    }

    public final <T> T p(@NotNull f fVar, int i10, @NotNull wn.b<T> bVar, T t10) {
        return Y(V(fVar, i10), new a(this, bVar, t10));
    }

    @NotNull
    public final e q(@NotNull f fVar) {
        return P(W(), fVar);
    }

    @NotNull
    public final e r(@NotNull f fVar, int i10) {
        return P(V(fVar, i10), fVar.g(i10));
    }

    public abstract <T> T s(@NotNull wn.b<T> bVar);

    public final short t() {
        return S(W());
    }

    public final float u() {
        return O(W());
    }

    public final float v(@NotNull f fVar, int i10) {
        return O(V(fVar, i10));
    }

    public final double w() {
        return M(W());
    }

    public final boolean x() {
        return J(W());
    }

    public final char y() {
        return L(W());
    }

    public final <T> T z(@NotNull f fVar, int i10, @NotNull wn.b<T> bVar, T t10) {
        return Y(V(fVar, i10), new b(this, bVar, t10));
    }
}

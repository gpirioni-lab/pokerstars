package kotlinx.serialization.internal;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.descriptors.h;
import org.jetbrains.annotations.NotNull;
import sk.x;
import wn.c;
import wn.k;
import yn.c;
import yn.d;
import yn.e;

@Metadata(bv = {}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00050\u0004B1\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u001fJ\"\u0010\b\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\"\u0010\t\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J*\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0005H\u0016J\"\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0016R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0013R\u001a\u0010\u001d\u001a\u00020\u00198\u0016X\u0004¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lkotlinx/serialization/internal/h2;", "A", "B", "C", "Lwn/c;", "Lsk/x;", "Lyn/c;", "composite", "d", "e", "Lyn/f;", "encoder", "value", "", "g", "Lyn/e;", "decoder", "f", "a", "Lwn/c;", "aSerializer", "b", "bSerializer", "c", "cSerializer", "Lkotlinx/serialization/descriptors/f;", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "(Lwn/c;Lwn/c;Lwn/c;)V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public final class h2<A, B, C> implements c<x<? extends A, ? extends B, ? extends C>> {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final c<A> f43524a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final c<B> f43525b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final c<C> f43526c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final f f43527d = h.b("kotlin.Triple", new f[0], new a(this));

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002*\u00020\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"A", "B", "C", "Lkotlinx/serialization/descriptors/a;", "", "a", "(Lkotlinx/serialization/descriptors/a;)V"}, k = 3, mv = {1, 7, 1})
    static final class a extends t implements Function1<kotlinx.serialization.descriptors.a, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ h2<A, B, C> f43528l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(h2<A, B, C> h2Var) {
            super(1);
            this.f43528l = h2Var;
        }

        public final void a(@NotNull kotlinx.serialization.descriptors.a aVar) {
            kotlinx.serialization.descriptors.a aVar2 = aVar;
            kotlinx.serialization.descriptors.a.b(aVar2, "first", this.f43528l.f43524a.getDescriptor(), (List) null, false, 12, (Object) null);
            kotlinx.serialization.descriptors.a.b(aVar2, "second", this.f43528l.f43525b.getDescriptor(), (List) null, false, 12, (Object) null);
            kotlinx.serialization.descriptors.a.b(aVar2, "third", this.f43528l.f43526c.getDescriptor(), (List) null, false, 12, (Object) null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((kotlinx.serialization.descriptors.a) obj);
            return Unit.f39065a;
        }
    }

    public h2(@NotNull c<A> cVar, @NotNull c<B> cVar2, @NotNull c<C> cVar3) {
        this.f43524a = cVar;
        this.f43525b = cVar2;
        this.f43526c = cVar3;
    }

    private final x<A, B, C> d(yn.c cVar) {
        Object c10 = c.a.c(cVar, getDescriptor(), 0, this.f43524a, (Object) null, 8, (Object) null);
        Object c11 = c.a.c(cVar, getDescriptor(), 1, this.f43525b, (Object) null, 8, (Object) null);
        Object c12 = c.a.c(cVar, getDescriptor(), 2, this.f43526c, (Object) null, 8, (Object) null);
        cVar.c(getDescriptor());
        return new x<>(c10, c11, c12);
    }

    private final x<A, B, C> e(yn.c cVar) {
        Object a10 = i2.f43533a;
        Object a11 = i2.f43533a;
        Object a12 = i2.f43533a;
        while (true) {
            int n10 = cVar.n(getDescriptor());
            if (n10 == -1) {
                cVar.c(getDescriptor());
                if (a10 == i2.f43533a) {
                    throw new k("Element 'first' is missing");
                } else if (a11 == i2.f43533a) {
                    throw new k("Element 'second' is missing");
                } else if (a12 != i2.f43533a) {
                    return new x<>(a10, a11, a12);
                } else {
                    throw new k("Element 'third' is missing");
                }
            } else if (n10 == 0) {
                a10 = c.a.c(cVar, getDescriptor(), 0, this.f43524a, (Object) null, 8, (Object) null);
            } else if (n10 == 1) {
                a11 = c.a.c(cVar, getDescriptor(), 1, this.f43525b, (Object) null, 8, (Object) null);
            } else if (n10 == 2) {
                a12 = c.a.c(cVar, getDescriptor(), 2, this.f43526c, (Object) null, 8, (Object) null);
            } else {
                throw new k("Unexpected index " + n10);
            }
        }
    }

    @NotNull
    /* renamed from: f */
    public x<A, B, C> deserialize(@NotNull e eVar) {
        yn.c b10 = eVar.b(getDescriptor());
        if (b10.o()) {
            return d(b10);
        }
        return e(b10);
    }

    /* renamed from: g */
    public void serialize(@NotNull yn.f fVar, @NotNull x<? extends A, ? extends B, ? extends C> xVar) {
        d b10 = fVar.b(getDescriptor());
        b10.e(getDescriptor(), 0, this.f43524a, xVar.d());
        b10.e(getDescriptor(), 1, this.f43525b, xVar.e());
        b10.e(getDescriptor(), 2, this.f43526c, xVar.f());
        b10.c(getDescriptor());
    }

    @NotNull
    public f getDescriptor() {
        return this.f43527d;
    }
}

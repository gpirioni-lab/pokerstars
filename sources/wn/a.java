package wn;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import kotlin.reflect.d;
import kotlinx.serialization.descriptors.b;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.descriptors.h;
import kotlinx.serialization.descriptors.i;
import kotlinx.serialization.internal.o1;
import org.jetbrains.annotations.NotNull;
import yn.e;

@Metadata(bv = {}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B7\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\u0012\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003\u0012\u0010\u0010\u001a\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030!¢\u0006\u0004\b\"\u0010#J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0016\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00038\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015R\u001e\u0010\u001a\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010 \u001a\u00020\u001b8\u0016X\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006$"}, d2 = {"Lwn/a;", "", "T", "Lwn/c;", "Lbo/d;", "serializersModule", "b", "Lyn/f;", "encoder", "value", "", "serialize", "(Lyn/f;Ljava/lang/Object;)V", "Lyn/e;", "decoder", "deserialize", "(Lyn/e;)Ljava/lang/Object;", "Lkotlin/reflect/d;", "a", "Lkotlin/reflect/d;", "serializableClass", "Lwn/c;", "fallbackSerializer", "", "c", "Ljava/util/List;", "typeArgumentsSerializers", "Lkotlinx/serialization/descriptors/f;", "d", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "", "<init>", "(Lkotlin/reflect/d;Lwn/c;[Lwn/c;)V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public final class a<T> implements c<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final d<T> f46705a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final c<T> f46706b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final List<c<?>> f46707c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final f f46708d;

    @Metadata(bv = {}, d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "T", "Lkotlinx/serialization/descriptors/a;", "", "a", "(Lkotlinx/serialization/descriptors/a;)V"}, k = 3, mv = {1, 7, 1})
    /* renamed from: wn.a$a  reason: collision with other inner class name */
    static final class C0871a extends t implements Function1<kotlinx.serialization.descriptors.a, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ a<T> f46709l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0871a(a<T> aVar) {
            super(1);
            this.f46709l = aVar;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:2:0x0008, code lost:
            r0 = r0.getDescriptor();
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void a(@org.jetbrains.annotations.NotNull kotlinx.serialization.descriptors.a r2) {
            /*
                r1 = this;
                wn.a<T> r0 = r1.f46709l
                wn.c r0 = r0.f46706b
                if (r0 == 0) goto L_0x0013
                kotlinx.serialization.descriptors.f r0 = r0.getDescriptor()
                if (r0 == 0) goto L_0x0013
                java.util.List r0 = r0.getAnnotations()
                goto L_0x0014
            L_0x0013:
                r0 = 0
            L_0x0014:
                if (r0 != 0) goto L_0x001a
                java.util.List r0 = kotlin.collections.r.j()
            L_0x001a:
                r2.h(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: wn.a.C0871a.a(kotlinx.serialization.descriptors.a):void");
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((kotlinx.serialization.descriptors.a) obj);
            return Unit.f39065a;
        }
    }

    public a(@NotNull d<T> dVar, c<T> cVar, @NotNull c<?>[] cVarArr) {
        this.f46705a = dVar;
        this.f46706b = cVar;
        this.f46707c = l.d(cVarArr);
        this.f46708d = b.c(h.c("kotlinx.serialization.ContextualSerializer", i.a.f43442a, new f[0], new C0871a(this)), dVar);
    }

    private final c<T> b(bo.d dVar) {
        c<T> b10 = dVar.b(this.f46705a, this.f46707c);
        if (b10 != null || (b10 = this.f46706b) != null) {
            return b10;
        }
        o1.d(this.f46705a);
        throw new sk.i();
    }

    @NotNull
    public T deserialize(@NotNull e eVar) {
        return eVar.s(b(eVar.a()));
    }

    @NotNull
    public f getDescriptor() {
        return this.f46708d;
    }

    public void serialize(@NotNull yn.f fVar, @NotNull T t10) {
        fVar.C(b(fVar.a()), t10);
    }
}

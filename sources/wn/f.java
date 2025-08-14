package wn;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.t;
import kotlin.reflect.d;
import kotlinx.serialization.descriptors.d;
import kotlinx.serialization.descriptors.h;
import kotlinx.serialization.descriptors.i;
import kotlinx.serialization.internal.b;
import org.jetbrains.annotations.NotNull;
import sk.m;
import sk.q;

@Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\u0003\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0015\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\u0017\u0010\u0018B%\b\u0011\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\u0019¢\u0006\u0004\b\u0017\u0010\u001bJ\b\u0010\u0005\u001a\u00020\u0004H\u0016R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0016X\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0016\u001a\u00020\u00118VX\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001c"}, d2 = {"Lwn/f;", "", "T", "Lkotlinx/serialization/internal/b;", "", "toString", "Lkotlin/reflect/d;", "a", "Lkotlin/reflect/d;", "e", "()Lkotlin/reflect/d;", "baseClass", "", "", "b", "Ljava/util/List;", "_annotations", "Lkotlinx/serialization/descriptors/f;", "c", "Lsk/m;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "(Lkotlin/reflect/d;)V", "", "classAnnotations", "(Lkotlin/reflect/d;[Ljava/lang/annotation/Annotation;)V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public final class f<T> extends b<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final d<T> f46711a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public List<? extends Annotation> f46712b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final m f46713c;

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "T", "Lkotlinx/serialization/descriptors/f;", "b", "()Lkotlinx/serialization/descriptors/f;"}, k = 3, mv = {1, 7, 1})
    static final class a extends t implements Function0<kotlinx.serialization.descriptors.f> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ f<T> f46714l;

        @Metadata(bv = {}, d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "T", "Lkotlinx/serialization/descriptors/a;", "", "a", "(Lkotlinx/serialization/descriptors/a;)V"}, k = 3, mv = {1, 7, 1})
        /* renamed from: wn.f$a$a  reason: collision with other inner class name */
        static final class C0872a extends t implements Function1<kotlinx.serialization.descriptors.a, Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ f<T> f46715l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0872a(f<T> fVar) {
                super(1);
                this.f46715l = fVar;
            }

            public final void a(@NotNull kotlinx.serialization.descriptors.a aVar) {
                kotlinx.serialization.descriptors.a.b(aVar, SessionDescription.ATTR_TYPE, xn.a.E(s0.f39155a).getDescriptor(), (List) null, false, 12, (Object) null);
                kotlinx.serialization.descriptors.a.b(aVar, "value", h.d("kotlinx.serialization.Polymorphic<" + this.f46715l.e().n() + '>', i.a.f43442a, new kotlinx.serialization.descriptors.f[0], (Function1) null, 8, (Object) null), (List) null, false, 12, (Object) null);
                aVar.h(this.f46715l.f46712b);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((kotlinx.serialization.descriptors.a) obj);
                return Unit.f39065a;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(f<T> fVar) {
            super(0);
            this.f46714l = fVar;
        }

        @NotNull
        /* renamed from: b */
        public final kotlinx.serialization.descriptors.f invoke() {
            return kotlinx.serialization.descriptors.b.c(h.c("kotlinx.serialization.Polymorphic", d.a.f43424a, new kotlinx.serialization.descriptors.f[0], new C0872a(this.f46714l)), this.f46714l.e());
        }
    }

    public f(@NotNull kotlin.reflect.d<T> dVar) {
        this.f46711a = dVar;
        this.f46712b = r.j();
        this.f46713c = o.b(q.PUBLICATION, new a(this));
    }

    @NotNull
    public kotlin.reflect.d<T> e() {
        return this.f46711a;
    }

    @NotNull
    public kotlinx.serialization.descriptors.f getDescriptor() {
        return (kotlinx.serialization.descriptors.f) this.f46713c.getValue();
    }

    @NotNull
    public String toString() {
        return "kotlinx.serialization.PolymorphicSerializer(baseClass: " + e() + ')';
    }

    public f(@NotNull kotlin.reflect.d<T> dVar, @NotNull Annotation[] annotationArr) {
        this(dVar);
        this.f46712b = l.d(annotationArr);
    }
}

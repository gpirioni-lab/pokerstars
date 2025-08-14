package kotlinx.serialization.internal;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.descriptors.h;
import kotlinx.serialization.descriptors.j;
import org.jetbrains.annotations.NotNull;
import sk.m;
import sk.q;
import wn.c;
import wn.k;
import yn.e;

@Metadata(bv = {}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0017\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u0010\u001a\u00028\u0000¢\u0006\u0004\b\u001e\u0010\u001fB'\b\u0011\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u0010\u001a\u00028\u0000\u0012\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00120 ¢\u0006\u0004\b\u001e\u0010\"J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00028\u00008\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001b\u001a\u00020\u00168VX\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006#"}, d2 = {"Lkotlinx/serialization/internal/j1;", "", "T", "Lwn/c;", "Lyn/f;", "encoder", "value", "", "serialize", "(Lyn/f;Ljava/lang/Object;)V", "Lyn/e;", "decoder", "deserialize", "(Lyn/e;)Ljava/lang/Object;", "a", "Ljava/lang/Object;", "objectInstance", "", "", "b", "Ljava/util/List;", "_annotations", "Lkotlinx/serialization/descriptors/f;", "c", "Lsk/m;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "", "serialName", "<init>", "(Ljava/lang/String;Ljava/lang/Object;)V", "", "classAnnotations", "(Ljava/lang/String;Ljava/lang/Object;[Ljava/lang/annotation/Annotation;)V", "kotlinx-serialization-core"}, k = 1, mv = {1, 7, 1})
public final class j1<T> implements c<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final T f43536a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public List<? extends Annotation> f43537b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final m f43538c;

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "T", "Lkotlinx/serialization/descriptors/f;", "b", "()Lkotlinx/serialization/descriptors/f;"}, k = 3, mv = {1, 7, 1})
    static final class a extends t implements Function0<f> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f43539l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ j1<T> f43540m;

        @Metadata(bv = {}, d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "T", "Lkotlinx/serialization/descriptors/a;", "", "a", "(Lkotlinx/serialization/descriptors/a;)V"}, k = 3, mv = {1, 7, 1})
        /* renamed from: kotlinx.serialization.internal.j1$a$a  reason: collision with other inner class name */
        static final class C0804a extends t implements Function1<kotlinx.serialization.descriptors.a, Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ j1<T> f43541l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0804a(j1<T> j1Var) {
                super(1);
                this.f43541l = j1Var;
            }

            public final void a(@NotNull kotlinx.serialization.descriptors.a aVar) {
                aVar.h(this.f43541l.f43537b);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((kotlinx.serialization.descriptors.a) obj);
                return Unit.f39065a;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(String str, j1<T> j1Var) {
            super(0);
            this.f43539l = str;
            this.f43540m = j1Var;
        }

        @NotNull
        /* renamed from: b */
        public final f invoke() {
            return h.c(this.f43539l, j.d.f43447a, new f[0], new C0804a(this.f43540m));
        }
    }

    public j1(@NotNull String str, @NotNull T t10) {
        this.f43536a = t10;
        this.f43537b = r.j();
        this.f43538c = o.b(q.PUBLICATION, new a(str, this));
    }

    @NotNull
    public T deserialize(@NotNull e eVar) {
        f descriptor = getDescriptor();
        yn.c b10 = eVar.b(descriptor);
        int n10 = b10.n(getDescriptor());
        if (n10 == -1) {
            Unit unit = Unit.f39065a;
            b10.c(descriptor);
            return this.f43536a;
        }
        throw new k("Unexpected index " + n10);
    }

    @NotNull
    public f getDescriptor() {
        return (f) this.f43538c.getValue();
    }

    public void serialize(@NotNull yn.f fVar, @NotNull T t10) {
        fVar.b(getDescriptor()).c(getDescriptor());
    }

    public j1(@NotNull String str, @NotNull T t10, @NotNull Annotation[] annotationArr) {
        this(str, t10);
        this.f43537b = l.d(annotationArr);
    }
}

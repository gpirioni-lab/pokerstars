package tn;

import cl.n;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.t0;
import ln.w0;
import org.jetbrains.annotations.NotNull;

final class a {

    /* renamed from: a  reason: collision with root package name */
    private final long f46537a;

    /* renamed from: tn.a$a  reason: collision with other inner class name */
    public static final class C0864a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ j f46538a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ a f46539b;

        public C0864a(j jVar, a aVar) {
            this.f46538a = jVar;
            this.f46539b = aVar;
        }

        public final void run() {
            this.f46538a.f(this.f46539b, Unit.f39065a);
        }
    }

    /* synthetic */ class b extends p implements n<a, j<?>, Object, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public static final b f46540a = new b();

        b() {
            super(3, a.class, "register", "register(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            j((a) obj, (j) obj2, obj3);
            return Unit.f39065a;
        }

        public final void j(@NotNull a aVar, @NotNull j<?> jVar, Object obj) {
            aVar.c(jVar, obj);
        }
    }

    public a(long j10) {
        this.f46537a = j10;
    }

    /* access modifiers changed from: private */
    public final void c(j<?> jVar, Object obj) {
        if (this.f46537a <= 0) {
            jVar.b(Unit.f39065a);
            return;
        }
        C0864a aVar = new C0864a(jVar, this);
        i iVar = (i) jVar;
        CoroutineContext context = jVar.getContext();
        jVar.a(w0.b(context).W(this.f46537a, aVar, context));
    }

    @NotNull
    public final d b() {
        return new e(this, (n) t0.f(b.f46540a, 3), (n) null, 4, (DefaultConstructorMarker) null);
    }
}

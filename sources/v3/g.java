package v3;

import b4.c;
import f4.h;
import f4.i;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lln/m0;", "Lf4/i;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 4, 0})
@f(c = "coil.RealImageLoader$executeChain$2", f = "RealImageLoader.kt", l = {238}, m = "invokeSuspend")
public final class g extends l implements Function2<m0, d<? super i>, Object> {

    /* renamed from: q  reason: collision with root package name */
    private m0 f15817q;

    /* renamed from: r  reason: collision with root package name */
    Object f15818r;

    /* renamed from: s  reason: collision with root package name */
    int f15819s;

    /* renamed from: t  reason: collision with root package name */
    final /* synthetic */ kotlin.jvm.internal.m0 f15820t;

    /* renamed from: u  reason: collision with root package name */
    final /* synthetic */ h f15821u;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(kotlin.jvm.internal.m0 m0Var, h hVar, d dVar) {
        super(2, dVar);
        this.f15820t = m0Var;
        this.f15821u = hVar;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        g gVar = new g(this.f15820t, this.f15821u, dVar);
        gVar.f15817q = (m0) obj;
        return gVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((g) create(obj, (d) obj2)).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object f10 = d.f();
        int i10 = this.f15819s;
        if (i10 == 0) {
            u.b(obj);
            m0 m0Var = this.f15817q;
            h hVar = this.f15821u;
            this.f15818r = m0Var;
            this.f15819s = 1;
            obj = ((c) this.f15820t.f39149a).g(hVar, this);
            if (obj == f10) {
                return f10;
            }
        } else if (i10 == 1) {
            m0 m0Var2 = (m0) this.f15818r;
            u.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }
}

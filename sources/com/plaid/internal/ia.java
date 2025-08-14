package com.plaid.internal;

import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import sk.u;

@f(c = "com.plaid.internal.workflow.OutOfProcessWebviewPolling$getNewPollingJob$1", f = "OutOfProcessWebviewPolling.kt", l = {33}, m = "invokeSuspend")
public final class ia extends l implements Function2<m0, d<? super Unit>, Object> {

    /* renamed from: a  reason: collision with root package name */
    public int f22372a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ka f22373b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ aa f22374c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ fa f22375d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ia(ka kaVar, aa aaVar, fa faVar, d<? super ia> dVar) {
        super(2, dVar);
        this.f22373b = kaVar;
        this.f22374c = aaVar;
        this.f22375d = faVar;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new ia(this.f22373b, this.f22374c, this.f22375d, dVar);
    }

    public Object invoke(Object obj, Object obj2) {
        m0 m0Var = (m0) obj;
        return new ia(this.f22373b, this.f22374c, this.f22375d, (d) obj2).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object f10 = d.f();
        int i10 = this.f22372a;
        if (i10 == 0) {
            u.b(obj);
            ka kaVar = this.f22373b;
            aa aaVar = this.f22374c;
            fa faVar = this.f22375d;
            this.f22372a = 1;
            if (ka.a(kaVar, aaVar, faVar, this) == f10) {
                return f10;
            }
        } else if (i10 == 1) {
            u.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.f39065a;
    }
}

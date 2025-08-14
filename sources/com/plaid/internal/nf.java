package com.plaid.internal;

import java.io.File;
import java.util.UUID;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.c1;
import ln.i;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import sk.u;

@f(c = "com.plaid.internal.workflow.TakePictureWithAppInternalUri$createInternalUri$file$1", f = "TakePictureWithAppInternalUri.kt", l = {55}, m = "invokeSuspend")
public final class nf extends l implements Function2<m0, d<? super File>, Object> {

    /* renamed from: a  reason: collision with root package name */
    public int f22944a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ of f22945b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public nf(of ofVar, d<? super nf> dVar) {
        super(2, dVar);
        this.f22945b = ofVar;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new nf(this.f22945b, dVar);
    }

    public Object invoke(Object obj, Object obj2) {
        m0 m0Var = (m0) obj;
        return new nf(this.f22945b, (d) obj2).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object f10 = d.f();
        int i10 = this.f22944a;
        if (i10 == 0) {
            u.b(obj);
            ec ecVar = this.f22945b.f23005a;
            String valueOf = String.valueOf(UUID.randomUUID());
            this.f22944a = 1;
            ecVar.getClass();
            obj = i.g(c1.b(), new dc(ecVar, valueOf, (d<? super dc>) null), this);
            if (obj == f10) {
                return f10;
            }
        } else if (i10 == 1) {
            u.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }
}

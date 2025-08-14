package com.plaid.internal;

import com.plaid.internal.core.crashreporting.internal.models.Crash;
import java.util.UUID;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import sk.u;

@f(c = "com.plaid.internal.core.crashreporting.internal.CrashStorage$storeCrashes$2", f = "CrashStorage.kt", l = {32}, m = "invokeSuspend")
public final class a4 extends l implements Function2<m0, d<? super Unit>, Object> {

    /* renamed from: a  reason: collision with root package name */
    public int f21470a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ w3 f21471b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Crash[] f21472c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a4(w3 w3Var, Crash[] crashArr, d<? super a4> dVar) {
        super(2, dVar);
        this.f21471b = w3Var;
        this.f21472c = crashArr;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new a4(this.f21471b, this.f21472c, dVar);
    }

    public Object invoke(Object obj, Object obj2) {
        m0 m0Var = (m0) obj;
        return new a4(this.f21471b, this.f21472c, (d) obj2).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object f10 = d.f();
        int i10 = this.f21470a;
        if (i10 == 0) {
            u.b(obj);
            sd sdVar = this.f21471b.f23517a;
            String str = UUID.randomUUID() + ".txt";
            String json = this.f21471b.f23519c.toJson((Object) l.d(this.f21472c));
            this.f21470a = 1;
            if (sdVar.a(str, json, this) == f10) {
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

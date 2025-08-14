package com.sumsub.sns.core;

import com.sumsub.log.cacher.c;
import com.sumsub.sns.core.SNSMobileSDK;
import com.sumsub.sns.core.data.model.LogParams;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.b;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import sk.u;
import wg.a;

@Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@f(c = "com.sumsub.sns.core.SNSMobileSDK$SNSExceptionHandler$uncaughtException$1", f = "SNSMobileSDK.kt", l = {632}, m = "invokeSuspend")
final class SNSMobileSDK$SNSExceptionHandler$uncaughtException$1 extends l implements Function2<m0, d<? super Unit>, Object> {
    final /* synthetic */ Throwable $e;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SNSMobileSDK.SNSExceptionHandler this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SNSMobileSDK$SNSExceptionHandler$uncaughtException$1(SNSMobileSDK.SNSExceptionHandler sNSExceptionHandler, Throwable th2, d<? super SNSMobileSDK$SNSExceptionHandler$uncaughtException$1> dVar) {
        super(2, dVar);
        this.this$0 = sNSExceptionHandler;
        this.$e = th2;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        SNSMobileSDK$SNSExceptionHandler$uncaughtException$1 sNSMobileSDK$SNSExceptionHandler$uncaughtException$1 = new SNSMobileSDK$SNSExceptionHandler$uncaughtException$1(this.this$0, this.$e, dVar);
        sNSMobileSDK$SNSExceptionHandler$uncaughtException$1.L$0 = obj;
        return sNSMobileSDK$SNSExceptionHandler$uncaughtException$1;
    }

    public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
        return ((SNSMobileSDK$SNSExceptionHandler$uncaughtException$1) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object f10 = d.f();
        int i10 = this.label;
        if (i10 == 0) {
            u.b(obj);
            m0 m0Var = (m0) this.L$0;
            LogParams access$prepareLogParams = this.this$0.prepareLogParams(this.$e);
            if (access$prepareLogParams != null) {
                c access$getSink$p = this.this$0.sink;
                this.label = 1;
                obj = access$getSink$p.a(access$prepareLogParams, this);
                if (obj == f10) {
                    return f10;
                }
            } else {
                a.c(com.sumsub.log.a.f32454a, com.sumsub.log.c.a(m0Var), "Ignoring host appliaction's exceptions", (Throwable) null, 4, (Object) null);
                return Unit.f39065a;
            }
        } else if (i10 == 1) {
            u.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        b.a(((Boolean) obj).booleanValue());
        return Unit.f39065a;
    }
}

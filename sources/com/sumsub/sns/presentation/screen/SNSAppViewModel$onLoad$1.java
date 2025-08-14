package com.sumsub.sns.presentation.screen;

import com.sumsub.log.c;
import com.sumsub.sns.core.analytics.b;
import com.sumsub.sns.core.data.listener.SNSEvent;
import com.sumsub.sns.core.data.model.SNSTrackEvents;
import com.sumsub.sns.core.data.model.e;
import com.sumsub.sns.core.domain.model.a;
import com.sumsub.sns.domain.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import sk.u;
import wg.a;

@Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lln/m0;", "it", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@f(c = "com.sumsub.sns.presentation.screen.SNSAppViewModel$onLoad$1", f = "SNSAppViewModel.kt", l = {190, 199}, m = "invokeSuspend")
final class SNSAppViewModel$onLoad$1 extends l implements Function2<m0, d<? super Unit>, Object> {
    int label;
    final /* synthetic */ SNSAppViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SNSAppViewModel$onLoad$1(SNSAppViewModel sNSAppViewModel, d<? super SNSAppViewModel$onLoad$1> dVar) {
        super(2, dVar);
        this.this$0 = sNSAppViewModel;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new SNSAppViewModel$onLoad$1(this.this$0, dVar);
    }

    public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
        return ((SNSAppViewModel$onLoad$1) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object f10 = d.f();
        int i10 = this.label;
        if (i10 == 0) {
            u.b(obj);
            a.c(com.sumsub.log.a.f32454a, c.a(this.this$0), "onLoad", (Throwable) null, 4, (Object) null);
            b bVar = b.f33346a;
            final SNSAppViewModel sNSAppViewModel = this.this$0;
            bVar.a((Function1<? super SNSTrackEvents, Unit>) new Function1<SNSTrackEvents, Unit>() {
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((SNSTrackEvents) obj);
                    return Unit.f39065a;
                }

                public final void invoke(@NotNull SNSTrackEvents sNSTrackEvents) {
                    sNSAppViewModel.fireSNSEvent(new SNSEvent.SNSEventAnalytics(sNSTrackEvents));
                }
            });
            com.sumsub.sns.domain.f access$getPrepareSDKUseCase$p = this.this$0.prepareSDKUseCase;
            f.a aVar = new f.a();
            this.label = 1;
            obj = access$getPrepareSDKUseCase$p.b(aVar, this);
            if (obj == f10) {
                return f10;
            }
        } else if (i10 == 1) {
            u.b(obj);
        } else if (i10 == 2) {
            u.b(obj);
            this.this$0.observeData();
            return Unit.f39065a;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        com.sumsub.sns.core.domain.model.a aVar2 = (com.sumsub.sns.core.domain.model.a) obj;
        if (aVar2.a()) {
            this.this$0.onSdkPreparedFailure((Throwable) ((a.C0581a) aVar2).d());
            return Unit.f39065a;
        }
        this.this$0.fireSNSEvent(new SNSEvent.SNSEventApplicantLoaded(this.this$0.settingsRepository.d()));
        SNSAppViewModel sNSAppViewModel2 = this.this$0;
        boolean access$isSDKPrepared = sNSAppViewModel2.isSDKPrepared();
        e c10 = ((f.b) ((a.b) aVar2).d()).c();
        this.label = 2;
        if (sNSAppViewModel2.onSdkPreparedSuccess(access$isSDKPrepared, c10, this) == f10) {
            return f10;
        }
        this.this$0.observeData();
        return Unit.f39065a;
    }
}

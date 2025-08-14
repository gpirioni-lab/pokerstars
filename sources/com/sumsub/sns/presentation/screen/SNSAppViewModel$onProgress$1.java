package com.sumsub.sns.presentation.screen;

import cl.p;
import com.sumsub.log.a;
import com.sumsub.log.c;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.b;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import on.g;
import org.jetbrains.annotations.NotNull;
import sk.u;
import sk.y;

@Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\n\u001a\u00020\t*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H@"}, d2 = {"Lon/g;", "Lkotlin/Pair;", "", "", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelInternalState;", "state", "progress", "", "internalProgress", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@f(c = "com.sumsub.sns.presentation.screen.SNSAppViewModel$onProgress$1", f = "SNSAppViewModel.kt", l = {124}, m = "invokeSuspend")
final class SNSAppViewModel$onProgress$1 extends l implements p<g<? super Pair<? extends Boolean, ? extends Long>>, SNSViewModel.SNSViewModelInternalState, Boolean, Integer, d<? super Unit>, Object> {
    /* synthetic */ int I$0;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ SNSAppViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SNSAppViewModel$onProgress$1(SNSAppViewModel sNSAppViewModel, d<? super SNSAppViewModel$onProgress$1> dVar) {
        super(5, dVar);
        this.this$0 = sNSAppViewModel;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return invoke((g<? super Pair<Boolean, Long>>) (g) obj, (SNSViewModel.SNSViewModelInternalState) obj2, ((Boolean) obj3).booleanValue(), ((Number) obj4).intValue(), (d<? super Unit>) (d) obj5);
    }

    public final Object invoke(@NotNull g<? super Pair<Boolean, Long>> gVar, @NotNull SNSViewModel.SNSViewModelInternalState sNSViewModelInternalState, boolean z10, int i10, d<? super Unit> dVar) {
        SNSAppViewModel$onProgress$1 sNSAppViewModel$onProgress$1 = new SNSAppViewModel$onProgress$1(this.this$0, dVar);
        sNSAppViewModel$onProgress$1.L$0 = gVar;
        sNSAppViewModel$onProgress$1.L$1 = sNSViewModelInternalState;
        sNSAppViewModel$onProgress$1.Z$0 = z10;
        sNSAppViewModel$onProgress$1.I$0 = i10;
        return sNSAppViewModel$onProgress$1.invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        long j10;
        boolean z10;
        Object f10 = d.f();
        int i10 = this.label;
        if (i10 == 0) {
            u.b(obj);
            g gVar = (g) this.L$0;
            SNSViewModel.SNSViewModelInternalState sNSViewModelInternalState = (SNSViewModel.SNSViewModelInternalState) this.L$1;
            boolean z11 = this.Z$0;
            int i11 = this.I$0;
            a aVar = a.f32454a;
            String a10 = c.a(this.this$0);
            wg.a.d(aVar, a10, "onProgress: progress=" + z11 + ", internalProgress=" + i11 + ", internalState=" + this.this$0.getViewModelInternalState().getValue(), (Throwable) null, 4, (Object) null);
            if (z11 || i11 > 0 || !sNSViewModelInternalState.isPrepared()) {
                j10 = 0;
            } else {
                j10 = 250;
            }
            if (!sNSViewModelInternalState.isPrepared() || z11 || i11 > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            Pair a11 = y.a(b.a(z10), b.d(j10));
            this.L$0 = null;
            this.label = 1;
            if (gVar.emit(a11, this) == f10) {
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

package com.pokerstars.mpbba.impl.utils;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Task;
import com.pokerstars.mpbba.impl.utils.GooglePayApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

final class GooglePayApi$availabilityOnCompletedListener$1 extends t implements Function1<Task<Boolean>, Unit> {
    final /* synthetic */ GooglePayApi this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    GooglePayApi$availabilityOnCompletedListener$1(GooglePayApi googlePayApi) {
        super(1);
        this.this$0 = googlePayApi;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Task<Boolean>) (Task) obj);
        return Unit.f39065a;
    }

    public final void invoke(@NotNull Task<Boolean> task) {
        boolean z10 = false;
        try {
            Boolean result = task.getResult(ApiException.class);
            if (result != null) {
                z10 = result.booleanValue();
            }
        } catch (ApiException e10) {
            LogUtils.logExceptionWithMessage(false, "GooglePay.checkAvailability() failed", e10);
        }
        this.this$0.getDelegate().onAvailability(z10 ? GooglePayApi.Result.SUCCESS : GooglePayApi.Result.GOOGLE_PAY_UNAVAILABLE);
    }
}

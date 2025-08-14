package com.sumsub.sns.presentation.screen;

import android.os.Bundle;
import androidx.lifecycle.x0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/lifecycle/x0$b;", "invoke", "()Landroidx/lifecycle/x0$b;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class SNSAppActivity$viewModel$2 extends t implements Function0<x0.b> {
    final /* synthetic */ SNSAppActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SNSAppActivity$viewModel$2(SNSAppActivity sNSAppActivity) {
        super(0);
        this.this$0 = sNSAppActivity;
    }

    @NotNull
    public final x0.b invoke() {
        SNSAppActivity sNSAppActivity = this.this$0;
        return new SNSAppViewModelFactory(sNSAppActivity, sNSAppActivity.getServiceLocator(), (Bundle) null, 4, (DefaultConstructorMarker) null);
    }
}

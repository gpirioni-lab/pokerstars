package com.sumsub.sns.core.widget;

import android.view.View;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0004\"(\u0010\u0007\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00018F@FX\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006\"\u0015\u0010\u000b\u001a\u00020\b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Landroid/view/View;", "Lcom/sumsub/sns/core/widget/SNSStepState;", "value", "getSnsStepState", "(Landroid/view/View;)Lcom/sumsub/sns/core/widget/SNSStepState;", "setSnsStepState", "(Landroid/view/View;Lcom/sumsub/sns/core/widget/SNSStepState;)V", "snsStepState", "", "getSnsStepStateDrawable", "(Landroid/view/View;)[I", "snsStepStateDrawable", "idensic-mobile-sdk-ui_release"}, k = 2, mv = {1, 7, 1})
public final class SNSStepStateKt {
    @NotNull
    public static final int[] getSnsStepStateDrawable(@NotNull View view) {
        SNSStepState sNSStepState;
        SNSStepStateProvider sNSStepStateProvider = view instanceof SNSStepStateProvider ? (SNSStepStateProvider) view : null;
        if (sNSStepStateProvider == null || (sNSStepState = sNSStepStateProvider.getSNSStepState()) == null) {
            sNSStepState = SNSStepState.INIT;
        }
        return sNSStepState.getToDrawableState();
    }

    public static final void setSnsStepState(@NotNull View view, @NotNull SNSStepState sNSStepState) {
        if ((view instanceof SNSStepStateProvider ? (SNSStepStateProvider) view : null) != null) {
            ((SNSStepStateProvider) view).setSNSStepState(sNSStepState);
        }
    }
}

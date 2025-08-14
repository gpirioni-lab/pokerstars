package com.sumsub.sns.presentation.screen.preview;

import com.sumsub.sns.core.common.h0;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import com.sumsub.sns.presentation.screen.preview.b;
import com.sumsub.sns.presentation.screen.preview.b.d;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\u000e\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005B\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0015¨\u0006\f"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/a;", "Lcom/sumsub/sns/presentation/screen/preview/b$d;", "S", "Lcom/sumsub/sns/presentation/screen/preview/b;", "VM", "Lcom/sumsub/sns/presentation/screen/a;", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "event", "", "handleEvent", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public abstract class a<S extends b.d, VM extends b<S>> extends com.sumsub.sns.presentation.screen.a<S, VM> {
    /* access modifiers changed from: protected */
    public void handleEvent(@NotNull SNSViewModel.SNSViewModelEvent sNSViewModelEvent) {
        if (sNSViewModelEvent instanceof b.C0612b) {
            h0 appListener = getAppListener();
            if (appListener != null) {
                appListener.a(((b.C0612b) sNSViewModelEvent).b());
                return;
            }
            return;
        }
        super.handleEvent(sNSViewModelEvent);
    }
}

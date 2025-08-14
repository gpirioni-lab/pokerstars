package com.sumsub.sns.presentation.screen;

import com.sumsub.sns.core.common.NetworkManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/sumsub/sns/core/common/NetworkManager$NetworkType;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class SNSAppActivity$startNetworkManager$1 extends t implements Function1<NetworkManager.NetworkType, Unit> {
    final /* synthetic */ SNSAppActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SNSAppActivity$startNetworkManager$1(SNSAppActivity sNSAppActivity) {
        super(1);
        this.this$0 = sNSAppActivity;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((NetworkManager.NetworkType) obj);
        return Unit.f39065a;
    }

    public final void invoke(@NotNull NetworkManager.NetworkType networkType) {
        this.this$0.getViewModel().setNetworkState(networkType.getType());
    }
}

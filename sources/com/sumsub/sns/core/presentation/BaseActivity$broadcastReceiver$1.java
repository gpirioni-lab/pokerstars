package com.sumsub.sns.core.presentation;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.sumsub.log.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import wg.a;

@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"com/sumsub/sns/core/presentation/BaseActivity$broadcastReceiver$1", "Landroid/content/BroadcastReceiver;", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class BaseActivity$broadcastReceiver$1 extends BroadcastReceiver {
    final /* synthetic */ BaseActivity<S, VM> this$0;

    BaseActivity$broadcastReceiver$1(BaseActivity<S, VM> baseActivity) {
        this.this$0 = baseActivity;
    }

    public void onReceive(Context context, Intent intent) {
        String str;
        if (intent != null) {
            str = intent.getAction();
        } else {
            str = null;
        }
        if (Intrinsics.a(str, "com.sumsub.sns.intent.ACTION_CLOSE")) {
            a.a(com.sumsub.log.a.f32454a, c.a(this), "ACTION_CLOSE received. Finishing...", (Throwable) null, 4, (Object) null);
            this.this$0.onCancelByHost();
        }
    }
}

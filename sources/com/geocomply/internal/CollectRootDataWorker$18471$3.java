package com.geocomply.internal;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import com.geocomply.client.getCode;

public final class CollectRootDataWorker$18471$3 implements Runnable {
    private /* synthetic */ CollectOtherDataWorker getCode$50ca43da;

    public CollectRootDataWorker$18471$3(CollectOtherDataWorker collectOtherDataWorker) {
        this.getCode$50ca43da = collectOtherDataWorker;
    }

    public final void run() {
        Throwable cause;
        try {
            ((Class) getCode.CancelReason(TextUtils.indexOf("", '0', 0, 0) + 51, TextUtils.indexOf("", '0') + 10899, (char) Color.blue(0))).getDeclaredMethod("getCode", (Class[]) null).invoke(this.getCode$50ca43da, (Object[]) null);
            try {
                ((Class) getCode.CancelReason(48 - TextUtils.indexOf("", '0', 0, 0), 10849 - Color.red(0), (char) (View.getDefaultSize(0, 0) + 50970))).getDeclaredMethod("fromCode", (Class[]) null).invoke(this.getCode$50ca43da, (Object[]) null);
            } catch (Throwable th2) {
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        } finally {
            cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
        }
    }
}

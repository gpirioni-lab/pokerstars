package com.appsflyer.internal;

import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.appsflyer.internal.AFf1eSDK;
import kotlin.jvm.functions.Function0;

public final class AFb1pSDK {
    public final String AFInAppEventType;
    private final boolean AFKeystoreWrapper;
    public final long values;

    public AFb1pSDK() {
    }

    public AFb1pSDK(String str, long j10, boolean z10) {
        this.AFInAppEventType = str;
        this.values = j10;
        this.AFKeystoreWrapper = z10;
    }

    @Nullable
    public static Uri AFInAppEventType(@Nullable Intent intent) {
        if (intent == null) {
            return null;
        }
        AFf1eSDK aFf1eSDK = new AFf1eSDK(intent);
        AFf1eSDK.AnonymousClass1 r22 = new Function0(aFf1eSDK, "android.intent.extra.REFERRER") {
            private /* synthetic */ String $valueOf;
            private /* synthetic */ AFf1eSDK AFKeystoreWrapper;

            {
                this.AFKeystoreWrapper = r1;
                this.$valueOf = r2;
            }

            /* renamed from: valueOf */
            public final Parcelable invoke() {
                return this.AFKeystoreWrapper.AFInAppEventType.getParcelableExtra(this.$valueOf);
            }
        };
        StringBuilder sb2 = new StringBuilder("Error while trying to read ");
        sb2.append("android.intent.extra.REFERRER");
        sb2.append(" extra from intent");
        Uri uri = (Uri) ((Parcelable) aFf1eSDK.AFInAppEventType(r22, sb2.toString(), null, true));
        if (uri != null) {
            return uri;
        }
        String AFInAppEventParameterName = aFf1eSDK.AFInAppEventParameterName("android.intent.extra.REFERRER_NAME");
        if (AFInAppEventParameterName != null) {
            return Uri.parse(AFInAppEventParameterName);
        }
        return null;
    }

    public final boolean AFInAppEventParameterName() {
        return this.AFKeystoreWrapper;
    }
}

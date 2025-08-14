package com.sumsub.sns.core;

import android.content.Context;
import com.urbanairship.util.PlatformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class SNSMobileSDK$SDK$createSentryErrorHandler$1 extends t implements Function0<String> {
    final /* synthetic */ Context $context;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SNSMobileSDK$SDK$createSentryErrorHandler$1(Context context) {
        super(0);
        this.$context = context;
    }

    public final String invoke() {
        try {
            String string = this.$context.getSharedPreferences("idensic_mobile_sdk", 0).getString("applicant_id", PlatformUtils.UNKNOWN);
            if (string == null) {
                return PlatformUtils.UNKNOWN;
            }
            return string;
        } catch (Exception unused) {
            return PlatformUtils.UNKNOWN;
        }
    }
}

package com.sumsub.sns.core.common;

import kotlin.Metadata;

@Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0006\u0010\u0001\u001a\u00020\u0000¨\u0006\u0002"}, d2 = {"", "a", "idensic-mobile-sdk-internal-core_release"}, k = 2, mv = {1, 7, 1})
public final class q0 {
    public static final boolean a() {
        try {
            Class.forName("com.sumsub.sns.videoident.SNSVideoIdent");
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}

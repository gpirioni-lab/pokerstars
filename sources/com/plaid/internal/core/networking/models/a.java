package com.plaid.internal.core.networking.models;

import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.urbanairship.util.PlatformUtils;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import okhttp3.ResponseBody;

public final class a extends t implements Function0<String> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ResponseBody f21649a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(ResponseBody responseBody) {
        super(0);
        this.f21649a = responseBody;
    }

    public Object invoke() {
        try {
            ResponseBody responseBody = this.f21649a;
            if (responseBody == null) {
                return PlatformUtils.UNKNOWN;
            }
            String string = responseBody.string();
            if (string == null) {
                return PlatformUtils.UNKNOWN;
            }
            String L = r.L(string, "\n", StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX, false, 4, (Object) null);
            return L == null ? PlatformUtils.UNKNOWN : L;
        } catch (Throwable unused) {
            return PlatformUtils.UNKNOWN;
        }
    }
}

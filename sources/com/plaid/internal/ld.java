package com.plaid.internal;

import com.plaid.internal.core.networking.models.NetworkException;
import com.plaid.internal.core.networking.models.a;
import com.plaid.internal.xd;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;

public final class ld implements Interceptor {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ kd f22768a;

    public ld(kd kdVar) {
        this.f22768a = kdVar;
    }

    @NotNull
    public final Response intercept(@NotNull Interceptor.Chain chain) {
        Request.Builder newBuilder = chain.request().newBuilder();
        String str = this.f22768a.f22645a;
        if (str != null) {
            newBuilder.addHeader("User-Agent", str);
        }
        Request build = newBuilder.build();
        Response proceed = chain.proceed(build);
        if (!proceed.isSuccessful()) {
            a aVar = null;
            if (!s.W(build.url().encodedPath(), "sentry", false, 2, (Object) null)) {
                NetworkException.a aVar2 = NetworkException.f21646c;
                String i10 = Intrinsics.i("Request failed - ", build.url().encodedPath());
                StringBuilder a10 = da.a("\n        \n        \n        Url: ");
                a10.append(build.url());
                a10.append("\n        Response code: ");
                a10.append(proceed.code());
                a10.append("\n        Error message: ");
                ResponseBody body = proceed.body();
                if (body != null) {
                    aVar = new a(body);
                }
                a10.append(aVar);
                a10.append("\n        \n        Stacktrace:\n      ");
                NetworkException networkException = new NetworkException(i10, k.f(a10.toString()));
                xd.a.a(xd.f23627a, (Throwable) networkException, networkException.f21647a, false, 4);
            }
        }
        return proceed;
    }
}

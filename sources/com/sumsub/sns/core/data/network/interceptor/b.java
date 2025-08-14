package com.sumsub.sns.core.data.network.interceptor;

import kotlin.Metadata;
import kotlin.text.Regex;
import okhttp3.Interceptor;
import okhttp3.Response;
import okhttp3.logging.HttpLoggingInterceptor;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/sumsub/sns/core/data/network/interceptor/b;", "Lokhttp3/Interceptor;", "Lokhttp3/Interceptor$Chain;", "chain", "Lokhttp3/Response;", "intercept", "Lokhttp3/logging/HttpLoggingInterceptor;", "a", "Lokhttp3/logging/HttpLoggingInterceptor;", "wrap", "Lkotlin/text/Regex;", "b", "Lkotlin/text/Regex;", "skipRequestMask", "<init>", "(Lokhttp3/logging/HttpLoggingInterceptor;Lkotlin/text/Regex;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class b implements Interceptor {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final HttpLoggingInterceptor f34133a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Regex f34134b;

    public b(@NotNull HttpLoggingInterceptor httpLoggingInterceptor, @NotNull Regex regex) {
        this.f34133a = httpLoggingInterceptor;
        this.f34134b = regex;
    }

    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) {
        String httpUrl = chain.request().url().toString();
        HttpLoggingInterceptor.Level level = this.f34133a.getLevel();
        HttpLoggingInterceptor.Level level2 = HttpLoggingInterceptor.Level.BODY;
        if (level != level2 || !this.f34134b.a(httpUrl)) {
            return this.f34133a.intercept(chain);
        }
        this.f34133a.level(HttpLoggingInterceptor.Level.HEADERS);
        Response intercept = this.f34133a.intercept(chain);
        this.f34133a.level(level2);
        return intercept;
    }
}

package com.sumsub.sentry;

import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/sumsub/sentry/v;", "", "Lcom/sumsub/sentry/w;", "a", "Lcom/sumsub/sentry/w;", "()Lcom/sumsub/sentry/w;", "header", "", "Lcom/sumsub/sentry/x;", "b", "Ljava/util/List;", "()Ljava/util/List;", "items", "<init>", "(Lcom/sumsub/sentry/w;Ljava/util/List;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class v {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final w f33000a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<x> f33001b;

    public v(@NotNull w wVar, @NotNull List<x> list) {
        this.f33000a = wVar;
        this.f33001b = list;
    }

    @NotNull
    public final w a() {
        return this.f33000a;
    }

    @NotNull
    public final List<x> b() {
        return this.f33001b;
    }
}

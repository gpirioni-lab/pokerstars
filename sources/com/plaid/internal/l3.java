package com.plaid.internal;

import java.lang.reflect.Type;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.b;
import retrofit2.c;
import retrofit2.f;

public final class l3<S, E> implements c<S, b<m9<? extends S, ? extends E>>> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Type f22662a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final f<ResponseBody, E> f22663b;

    public l3(@NotNull Type type, @NotNull f<ResponseBody, E> fVar) {
        this.f22662a = type;
        this.f22663b = fVar;
    }

    public Object adapt(b bVar) {
        return new n3(bVar, this.f22663b);
    }

    @NotNull
    public Type responseType() {
        return this.f22662a;
    }
}

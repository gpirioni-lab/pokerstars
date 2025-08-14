package com.sumsub.sns.core.data.adapter.network;

import com.sumsub.sns.core.common.t0;
import java.lang.reflect.Type;
import kotlin.Metadata;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.b;
import retrofit2.c;
import retrofit2.f;

@Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0004B+\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00028\u00010\f\u0012\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0016R\u0014\u0010\u000b\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00028\u00010\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/sumsub/sns/core/data/adapter/network/a;", "", "S", "E", "Lretrofit2/c;", "Lretrofit2/b;", "Ljava/lang/reflect/Type;", "responseType", "call", "a", "Ljava/lang/reflect/Type;", "successType", "Lretrofit2/f;", "Lokhttp3/ResponseBody;", "b", "Lretrofit2/f;", "errorBodyConverter", "Lcom/sumsub/sns/core/common/t0;", "c", "Lcom/sumsub/sns/core/common/t0;", "errors", "<init>", "(Ljava/lang/reflect/Type;Lretrofit2/f;Lcom/sumsub/sns/core/common/t0;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class a<S, E> implements c<S, b<S>> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Type f33594a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final f<ResponseBody, E> f33595b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final t0 f33596c;

    public a(@NotNull Type type, @NotNull f<ResponseBody, E> fVar, @NotNull t0 t0Var) {
        this.f33594a = type;
        this.f33595b = fVar;
        this.f33596c = t0Var;
    }

    @NotNull
    /* renamed from: a */
    public b<S> adapt(@NotNull b<S> bVar) {
        return new c(bVar, this.f33595b, this.f33596c);
    }

    @NotNull
    public Type responseType() {
        return this.f33594a;
    }
}

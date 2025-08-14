package com.sumsub.sns.core.data.adapter.network;

import com.sumsub.sns.core.common.t0;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import retrofit2.c;
import retrofit2.f;
import retrofit2.v;

@Metadata(bv = {}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\n\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/sumsub/sns/core/data/adapter/network/b;", "Lretrofit2/c$a;", "Ljava/lang/reflect/Type;", "returnType", "", "", "annotations", "Lretrofit2/v;", "retrofit", "Lretrofit2/c;", "get", "(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Lretrofit2/v;)Lretrofit2/c;", "Lcom/sumsub/sns/core/common/t0;", "a", "Lcom/sumsub/sns/core/common/t0;", "errors", "<init>", "(Lcom/sumsub/sns/core/common/t0;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class b extends c.a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final t0 f33597a;

    public b(@NotNull t0 t0Var) {
        this.f33597a = t0Var;
    }

    public c<?, ?> get(@NotNull Type type, @NotNull Annotation[] annotationArr, @NotNull v vVar) {
        if (!Intrinsics.a(retrofit2.b.class, c.a.getRawType(type))) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            return new a(c.a.getParameterUpperBound(0, (ParameterizedType) type), vVar.f((f.a) null, com.sumsub.sns.core.data.model.remote.response.b.class, annotationArr), this.f33597a);
        }
        throw new IllegalStateException("return type must be parameterized as Call<NetworkResponse<<Foo>> or Call<NetworkResponse<out Foo>>".toString());
    }
}

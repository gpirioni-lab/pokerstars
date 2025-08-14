package com.google.firebase.ktx;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.Qualified;
import java.lang.annotation.Annotation;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ln.j0;
import ln.q1;

@Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\n \u0003*\u0004\u0018\u00010\u00050\u0005\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00002\u000e\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "T", "Lcom/google/firebase/components/ComponentContainer;", "kotlin.jvm.PlatformType", "c", "Lln/j0;", "create", "(Lcom/google/firebase/components/ComponentContainer;)Lln/j0;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class FirebaseKt$coroutineDispatcher$1<T> implements ComponentFactory {
    public static final FirebaseKt$coroutineDispatcher$1<T> INSTANCE = new FirebaseKt$coroutineDispatcher$1<>();

    public final j0 create(ComponentContainer componentContainer) {
        Intrinsics.f(4, RequestConfiguration.MAX_AD_CONTENT_RATING_T);
        return q1.a((Executor) componentContainer.get(Qualified.qualified(Annotation.class, Executor.class)));
    }
}

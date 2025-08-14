package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.d2;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import u0.f;

@RequiresApi
public final class w0<T> implements d2<T> {

    /* renamed from: b  reason: collision with root package name */
    private static final w0<Object> f2470b = new w0<>((Object) null);

    /* renamed from: a  reason: collision with root package name */
    private final ListenableFuture<T> f2471a;

    private w0(@Nullable T t10) {
        this.f2471a = f.h(t10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f(d2.a aVar) {
        try {
            aVar.a(this.f2471a.get());
        } catch (InterruptedException | ExecutionException e10) {
            aVar.onError(e10);
        }
    }

    @NonNull
    public static <U> d2<U> g(@Nullable U u10) {
        if (u10 == null) {
            return f2470b;
        }
        return new w0(u10);
    }

    @NonNull
    public ListenableFuture<T> b() {
        return this.f2471a;
    }

    public void c(@NonNull Executor executor, @NonNull d2.a<? super T> aVar) {
        this.f2471a.addListener(new v0(this, aVar), executor);
    }

    public void d(@NonNull d2.a<? super T> aVar) {
    }
}

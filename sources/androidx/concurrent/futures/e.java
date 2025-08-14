package androidx.concurrent.futures;

import androidx.annotation.Nullable;
import com.google.common.util.concurrent.ListenableFuture;

public final class e<V> extends a<V> {
    private e() {
    }

    public static <V> e<V> a() {
        return new e<>();
    }

    public boolean set(@Nullable V v10) {
        return super.set(v10);
    }

    public boolean setException(Throwable th2) {
        return super.setException(th2);
    }

    public boolean setFuture(ListenableFuture<? extends V> listenableFuture) {
        return super.setFuture(listenableFuture);
    }
}

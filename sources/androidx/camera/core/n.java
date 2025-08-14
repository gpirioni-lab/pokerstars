package androidx.camera.core;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.google.common.util.concurrent.ListenableFuture;

@RequiresApi
public interface n {

    public static final class a extends Exception {
        public a(@NonNull String str) {
            super(str);
        }
    }

    @NonNull
    ListenableFuture<Void> e(boolean z10);

    @NonNull
    ListenableFuture<Integer> h(int i10);
}

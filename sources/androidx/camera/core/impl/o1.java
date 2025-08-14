package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.v1;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;

@RequiresApi
public interface o1 {
    @NonNull
    List<Integer> a();

    @NonNull
    ListenableFuture<v1> b(int i10);
}

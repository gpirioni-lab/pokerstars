package s0;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.q0;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;

@RequiresApi
public interface o {
    @NonNull
    ListenableFuture<Void> a(@NonNull List<q0> list);

    void b();

    void c();
}

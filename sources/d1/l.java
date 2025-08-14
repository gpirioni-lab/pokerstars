package d1;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.d2;
import com.google.common.util.concurrent.ListenableFuture;

@RequiresApi
public interface l<T> extends d2<a> {

    public enum a {
        ACTIVE,
        INACTIVE
    }

    @NonNull
    ListenableFuture<T> e();
}

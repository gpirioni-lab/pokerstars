package u0;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.common.util.concurrent.ListenableFuture;

@RequiresApi
@FunctionalInterface
public interface a<I, O> {
    @NonNull
    ListenableFuture<O> apply(@Nullable I i10) throws Exception;
}

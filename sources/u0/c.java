package u0;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

@RequiresApi
public interface c<V> {
    void onFailure(@NonNull Throwable th2);

    void onSuccess(@Nullable V v10);
}

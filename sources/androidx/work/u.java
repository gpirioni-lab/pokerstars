package androidx.work;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;

public interface u {
    @NonNull
    ListenableFuture<Void> a(@NonNull Context context, @NonNull UUID uuid, @NonNull e eVar);
}

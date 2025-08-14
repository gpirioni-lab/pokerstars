package androidx.work;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;

public interface i {
    @NonNull
    ListenableFuture<Void> a(@NonNull Context context, @NonNull UUID uuid, @NonNull h hVar);
}

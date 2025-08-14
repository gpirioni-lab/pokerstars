package e3;

import android.content.Context;
import androidx.annotation.NonNull;
import java.util.List;

public interface a<T> {
    @NonNull
    T create(@NonNull Context context);

    @NonNull
    List<Class<? extends a<?>>> dependencies();
}

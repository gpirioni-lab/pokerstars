package a1;

import androidx.annotation.NonNull;
import com.google.auto.value.AutoValue;
import java.util.List;

@AutoValue
public abstract class x {
    @NonNull
    public static x a(@NonNull List<u> list) {
        return new c(list);
    }

    @NonNull
    public abstract List<u> b();
}

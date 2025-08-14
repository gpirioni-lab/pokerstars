package d1;

import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

@RequiresApi
public class j extends Exception {
    public j(@Nullable String str) {
        super(str);
    }

    public j(@Nullable String str, @Nullable Throwable th2) {
        super(str, th2);
    }
}

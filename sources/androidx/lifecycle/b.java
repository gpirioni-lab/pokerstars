package androidx.lifecycle;

import android.app.Application;
import org.jetbrains.annotations.NotNull;

public class b extends u0 {
    @NotNull
    private final Application B;

    public b(@NotNull Application application) {
        this.B = application;
    }

    @NotNull
    public <T extends Application> T B() {
        return this.B;
    }
}

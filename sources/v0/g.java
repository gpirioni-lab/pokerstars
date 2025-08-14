package v0;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.y3;
import com.google.auto.value.AutoValue;

@RequiresApi
@AutoValue
public abstract class g implements y3 {
    @NonNull
    public static y3 e(@NonNull y3 y3Var) {
        return new a(y3Var.d(), y3Var.a(), y3Var.c(), y3Var.b());
    }

    public abstract float a();

    public abstract float b();

    public abstract float c();

    public abstract float d();
}

package n0;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import androidx.annotation.NonNull;
import n0.x0;

public final /* synthetic */ class y0 {
    @NonNull
    public static x0.b a(@NonNull Context context, @NonNull Handler handler) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            return new c1(context);
        }
        if (i10 >= 28) {
            return b1.g(context);
        }
        return d1.f(context, handler);
    }
}

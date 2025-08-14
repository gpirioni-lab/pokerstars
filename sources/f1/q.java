package f1;

import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import b1.v;

@RequiresApi
public class q implements s {
    private static boolean b() {
        return "positivo".equalsIgnoreCase(Build.BRAND) && "twist 2 pro".equalsIgnoreCase(Build.MODEL);
    }

    static boolean c() {
        return b();
    }

    public boolean a(@NonNull v vVar) {
        if (!b() || vVar != v.f7957a) {
            return false;
        }
        return true;
    }
}

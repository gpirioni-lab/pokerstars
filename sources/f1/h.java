package f1;

import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import b1.v;

@RequiresApi
public class h implements s {
    private static boolean b() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && "SM-J400G".equalsIgnoreCase(Build.MODEL);
    }

    private static boolean c() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && "SM-J710MN".equalsIgnoreCase(Build.MODEL) && Build.VERSION.SDK_INT >= 27;
    }

    private static boolean d() {
        return "Samsung".equalsIgnoreCase(Build.BRAND) && "SM-G610M".equalsIgnoreCase(Build.MODEL) && Build.VERSION.SDK_INT >= 27;
    }

    static boolean e() {
        return b() || d() || c();
    }

    public boolean a(@NonNull v vVar) {
        if (b()) {
            if (vVar == v.f7959c || vVar == v.f7960d) {
                return true;
            }
            return false;
        } else if ((d() || c()) && vVar == v.f7959c) {
            return true;
        } else {
            return false;
        }
    }
}

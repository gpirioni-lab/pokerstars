package f1;

import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import b1.v;

@RequiresApi
public class p implements s {
    private static boolean b() {
        return "Huawei".equalsIgnoreCase(Build.BRAND) && "HMA-L29".equalsIgnoreCase(Build.MODEL);
    }

    private static boolean c() {
        return "Huawei".equalsIgnoreCase(Build.BRAND) && "LYA-AL00".equalsIgnoreCase(Build.MODEL);
    }

    private static boolean d() {
        return "Vivo".equalsIgnoreCase(Build.BRAND) && "vivo 1820".equalsIgnoreCase(Build.MODEL);
    }

    static boolean e() {
        return b() || c() || d();
    }

    public boolean a(@NonNull v vVar) {
        if (b() || c()) {
            if (vVar == v.f7960d) {
                return true;
            }
            return false;
        } else if (!d()) {
            return false;
        } else {
            if (vVar == v.f7958b || vVar == v.f7959c) {
                return true;
            }
            return false;
        }
    }
}

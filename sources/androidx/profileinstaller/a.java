package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.profileinstaller.ProfileInstallReceiver;
import java.io.File;

class a {

    @RequiresApi
    /* renamed from: androidx.profileinstaller.a$a  reason: collision with other inner class name */
    private static class C0090a {
        static File a(Context context) {
            return context.getCodeCacheDir();
        }
    }

    @RequiresApi
    private static class b {
        static File a(Context context) {
            return context.createDeviceProtectedStorageContext().getCodeCacheDir();
        }
    }

    static boolean a(File file) {
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                return false;
            }
            boolean z10 = true;
            for (File a10 : listFiles) {
                if (!a(a10) || !z10) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            }
            return z10;
        }
        file.delete();
        return true;
    }

    static void b(@NonNull Context context, @NonNull ProfileInstallReceiver.a aVar) {
        File file;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 24) {
            file = b.a(context);
        } else if (i10 >= 23) {
            file = C0090a.a(context);
        } else {
            file = context.getCacheDir();
        }
        if (a(file)) {
            aVar.a(14, (Object) null);
        } else {
            aVar.a(15, (Object) null);
        }
    }
}

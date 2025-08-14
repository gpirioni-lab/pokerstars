package androidx.core.content;

import android.content.Context;
import android.os.Process;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.k;
import androidx.core.util.c;

public final class l {
    public static int a(@NonNull Context context, @NonNull String str, int i10, int i11, @Nullable String str2) {
        boolean z10;
        int i12;
        if (context.checkPermission(str, i10, i11) == -1) {
            return -1;
        }
        String c10 = k.c(str);
        if (c10 == null) {
            return 0;
        }
        if (str2 == null) {
            String[] packagesForUid = context.getPackageManager().getPackagesForUid(i11);
            if (packagesForUid == null || packagesForUid.length <= 0) {
                return -1;
            }
            str2 = packagesForUid[0];
        }
        int myUid = Process.myUid();
        String packageName = context.getPackageName();
        if (myUid != i11 || !c.a(packageName, str2)) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            i12 = k.a(context, i11, c10, str2);
        } else {
            i12 = k.b(context, c10, str2);
        }
        if (i12 == 0) {
            return 0;
        }
        return -2;
    }

    public static int b(@NonNull Context context, @NonNull String str) {
        return a(context, str, Process.myPid(), Process.myUid(), context.getPackageName());
    }
}

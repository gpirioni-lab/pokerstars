package qg;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.tagmanager.DataLayer;
import ig.j;
import java.util.HashMap;
import rg.b;
import ug.c;
import ug.d;

public class i {

    /* renamed from: a  reason: collision with root package name */
    private static final String f39516a = "i";

    /* renamed from: b  reason: collision with root package name */
    private static d f39517b = new d();

    /* renamed from: c  reason: collision with root package name */
    private static int f39518c = 0;

    public static void a(@NonNull String str, @NonNull String str2, @Nullable Object... objArr) {
        if (f39518c >= 2) {
            f39517b.a(e(str), d(str2, objArr));
        }
    }

    public static void b(@NonNull String str, @NonNull String str2, @Nullable Object... objArr) {
        if (f39518c >= 1) {
            f39517b.c(e(str), d(str2, objArr));
        }
    }

    @Nullable
    public static d c() {
        return f39517b;
    }

    @NonNull
    private static String d(@NonNull String str, @Nullable Object... objArr) {
        return f() + "|" + String.format(str, objArr);
    }

    @NonNull
    private static String e(@NonNull String str) {
        return "SnowplowTracker->" + str;
    }

    @NonNull
    private static String f() {
        return Thread.currentThread().getName();
    }

    public static void g(@Nullable d dVar) {
        if (dVar != null) {
            f39517b = dVar;
        } else {
            f39517b = new d();
        }
    }

    public static void h(@NonNull String str, @NonNull String str2, @Nullable Object... objArr) {
        b(str, str2, objArr);
        Throwable th2 = null;
        try {
            int length = objArr.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    break;
                }
                Throwable th3 = objArr[i10];
                if (Throwable.class.isInstance(th3)) {
                    th2 = th3;
                    break;
                }
                i10++;
            }
            j jVar = new j(str, d(str2, objArr), th2);
            HashMap hashMap = new HashMap();
            hashMap.put(DataLayer.EVENT_KEY, jVar);
            b.b("SnowplowTrackerDiagnostic", hashMap);
        } catch (Exception e10) {
            String str3 = f39516a;
            j(str3, "Error logger can't report the error: " + e10, new Object[0]);
        }
    }

    public static void i(@NonNull c cVar) {
        f39518c = cVar.getLevel();
    }

    public static void j(@NonNull String str, @NonNull String str2, @Nullable Object... objArr) {
        if (f39518c >= 3) {
            f39517b.b(e(str), d(str2, objArr));
        }
    }
}

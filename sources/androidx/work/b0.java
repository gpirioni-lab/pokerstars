package androidx.work;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public abstract class b0 {

    /* renamed from: a  reason: collision with root package name */
    private static final String f7375a = p.i("WorkerFactory");

    class a extends b0 {
        a() {
        }

        @Nullable
        public o a(@NonNull Context context, @NonNull String str, @NonNull WorkerParameters workerParameters) {
            return null;
        }
    }

    @NonNull
    public static b0 c() {
        return new a();
    }

    @Nullable
    public abstract o a(@NonNull Context context, @NonNull String str, @NonNull WorkerParameters workerParameters);

    @Nullable
    public final o b(@NonNull Context context, @NonNull String str, @NonNull WorkerParameters workerParameters) {
        o a10 = a(context, str, workerParameters);
        if (a10 == null) {
            Class<? extends U> cls = null;
            try {
                cls = Class.forName(str).asSubclass(o.class);
            } catch (Throwable th2) {
                p e10 = p.e();
                String str2 = f7375a;
                e10.d(str2, "Invalid class: " + str, th2);
            }
            if (cls != null) {
                try {
                    a10 = (o) cls.getDeclaredConstructor(new Class[]{Context.class, WorkerParameters.class}).newInstance(new Object[]{context, workerParameters});
                } catch (Throwable th3) {
                    p e11 = p.e();
                    String str3 = f7375a;
                    e11.d(str3, "Could not instantiate " + str, th3);
                }
            }
        }
        if (a10 == null || !a10.isUsed()) {
            return a10;
        }
        String name = getClass().getName();
        throw new IllegalStateException("WorkerFactory (" + name + ") returned an instance of a ListenableWorker (" + str + ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker.");
    }
}

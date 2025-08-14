package androidx.core.os;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Method;

@Deprecated
public final class q {

    /* renamed from: a  reason: collision with root package name */
    private static long f4555a;

    /* renamed from: b  reason: collision with root package name */
    private static Method f4556b;

    /* renamed from: c  reason: collision with root package name */
    private static Method f4557c;

    /* renamed from: d  reason: collision with root package name */
    private static Method f4558d;

    /* renamed from: e  reason: collision with root package name */
    private static Method f4559e;

    @RequiresApi
    static class a {
        static void a(String str) {
            Trace.beginSection(str);
        }

        static void b() {
            Trace.endSection();
        }
    }

    static {
        Class<String> cls = String.class;
        if (Build.VERSION.SDK_INT < 29) {
            try {
                f4555a = Trace.class.getField("TRACE_TAG_APP").getLong((Object) null);
                Class cls2 = Long.TYPE;
                f4556b = Trace.class.getMethod("isTagEnabled", new Class[]{cls2});
                Class cls3 = Integer.TYPE;
                f4557c = Trace.class.getMethod("asyncTraceBegin", new Class[]{cls2, cls, cls3});
                f4558d = Trace.class.getMethod("asyncTraceEnd", new Class[]{cls2, cls, cls3});
                f4559e = Trace.class.getMethod("traceCounter", new Class[]{cls2, cls, cls3});
            } catch (Exception e10) {
                Log.i("TraceCompat", "Unable to initialize via reflection.", e10);
            }
        }
    }

    public static void a(@NonNull String str) {
        a.a(str);
    }

    public static void b() {
        a.b();
    }
}

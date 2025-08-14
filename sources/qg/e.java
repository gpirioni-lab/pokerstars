package qg;

import androidx.annotation.NonNull;
import com.google.android.gms.tagmanager.DataLayer;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import ig.i;
import java.lang.Thread;
import java.util.HashMap;
import rg.d;
import tg.b;

public class e implements Thread.UncaughtExceptionHandler {

    /* renamed from: b  reason: collision with root package name */
    private static final String f39508b = e.class.getSimpleName();

    /* renamed from: a  reason: collision with root package name */
    private final Thread.UncaughtExceptionHandler f39509a = Thread.getDefaultUncaughtExceptionHandler();

    private String a(String str, int i10) {
        if (str == null) {
            return null;
        }
        return str.substring(0, Math.min(str.length(), i10));
    }

    public void uncaughtException(@NonNull Thread thread, Throwable th2) {
        String str;
        i.a(f39508b, "Uncaught exception being tracked...", new Object[0]);
        String a10 = a(th2.getMessage(), 2048);
        if (a10 == null || a10.isEmpty()) {
            a10 = "Android Exception. Null or empty message found";
        }
        String a11 = a(d.o(th2), 8096);
        String a12 = a(thread.getName(), 1024);
        Integer num = null;
        if (th2.getStackTrace().length > 0) {
            StackTraceElement stackTraceElement = th2.getStackTrace()[0];
            Integer valueOf = Integer.valueOf(stackTraceElement.getLineNumber());
            if (valueOf.intValue() >= 0) {
                num = valueOf;
            }
            str = a(stackTraceElement.getClassName(), 1024);
        } else {
            str = null;
        }
        String a13 = a(th2.getClass().getName(), 1024);
        HashMap hashMap = new HashMap();
        d.a(WebComponentsConstants.StarsWebConstants.MESSAGE, a10, hashMap);
        d.a("stackTrace", a11, hashMap);
        d.a("threadName", a12, hashMap);
        d.a("threadId", Long.valueOf(thread.getId()), hashMap);
        d.a("programmingLanguage", "JAVA", hashMap);
        d.a("lineNumber", num, hashMap);
        d.a("className", str, hashMap);
        d.a("exceptionName", a13, hashMap);
        d.a("isFatal", Boolean.TRUE, hashMap);
        i iVar = new i(new b("iglu:com.snowplowanalytics.snowplow/application_error/jsonschema/1-0-0", (Object) hashMap));
        HashMap hashMap2 = new HashMap();
        hashMap2.put(DataLayer.EVENT_KEY, iVar);
        rg.b.b("SnowplowCrashReporting", hashMap2);
        this.f39509a.uncaughtException(thread, th2);
    }
}

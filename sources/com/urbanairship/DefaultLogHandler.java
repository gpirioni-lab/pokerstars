package com.urbanairship;

import android.util.Log;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J0\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0016¨\u0006\r"}, d2 = {"Lcom/urbanairship/DefaultLogHandler;", "Lcom/urbanairship/AirshipLogHandler;", "()V", "log", "", "tag", "", "logLevel", "", "throwable", "", "message", "Lkotlin/Function0;", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DefaultLogHandler implements AirshipLogHandler {
    public void log(@NotNull String str, int i10, Throwable th2, @NotNull Function0<String> function0) {
        if (th2 != null) {
            switch (i10) {
                case 2:
                    Log.v(str, function0.invoke(), th2);
                    return;
                case 3:
                    Log.d(str, function0.invoke(), th2);
                    return;
                case 4:
                    Log.i(str, function0.invoke(), th2);
                    return;
                case 5:
                    Log.w(str, function0.invoke(), th2);
                    return;
                case 6:
                    Log.e(str, function0.invoke(), th2);
                    return;
                case 7:
                    Log.wtf(str, function0.invoke(), th2);
                    return;
                default:
                    return;
            }
        } else if (i10 == 7) {
            Log.wtf(str, function0.invoke());
        } else {
            Log.println(i10, str, function0.invoke());
        }
    }
}

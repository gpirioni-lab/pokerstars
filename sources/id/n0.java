package id;

import com.plaid.internal.zb;
import java.lang.Thread;

public final /* synthetic */ class n0 implements Thread.UncaughtExceptionHandler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ zb f26220a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Thread.UncaughtExceptionHandler f26221b;

    public /* synthetic */ n0(zb zbVar, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f26220a = zbVar;
        this.f26221b = uncaughtExceptionHandler;
    }

    public final void uncaughtException(Thread thread, Throwable th2) {
        zb.a(this.f26220a, this.f26221b, thread, th2);
    }
}

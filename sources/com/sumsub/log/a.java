package com.sumsub.log;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.sumsub.log.logger.Logger;
import com.sumsub.log.logger.b;
import com.sumsub.log.logger.e;
import com.urbanairship.remotedata.RemoteData;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0011B\t\b\u0002¢\u0006\u0004\b.\u0010/J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\"\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\"\u0010\n\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\"\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\"\u0010\f\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\"\u0010\r\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J!\u0010\u0011\u001a\u00020\u00012\u0012\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000f0\u000e\"\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0014\u0010\u0015\u001a\u00020\u00012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013J\u000e\u0010\u0011\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0004J\u0006\u0010\u0015\u001a\u00020\u0002J \u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00012\b\b\u0002\u0010\u001b\u001a\u00020\u001aJ\u0006\u0010\t\u001a\u00020\u0002J\u0006\u0010\u001c\u001a\u00020\u0002J#\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00132\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013H\u0000¢\u0006\u0004\b\u001e\u0010\u001fR\"\u0010#\u001a\u00020\u001a8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010 \u001a\u0004\b\u000b\u0010!\"\u0004\b\u0011\u0010\"R\u0014\u0010&\u001a\u00020$8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010%R\u0014\u0010)\u001a\u00020'8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010(R \u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010*8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010+R \u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00170*8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010+¨\u00060"}, d2 = {"Lcom/sumsub/log/a;", "Lcom/sumsub/log/logger/Logger;", "", "f", "", "tag", "message", "", "throwable", "e", "w", "d", "i", "v", "", "Lcom/sumsub/log/LoggerType;", "loggers", "a", "([Lcom/sumsub/log/LoggerType;)Lcom/sumsub/log/logger/Logger;", "", "types", "c", "batchName", "Lcom/sumsub/log/logger/b;", "loggerType", "logger", "", "useByDefault", "g", "loggerList", "b", "(Ljava/util/List;)Ljava/util/List;", "Z", "()Z", "(Z)V", "isDebug", "Lcom/sumsub/log/a$a;", "Lcom/sumsub/log/a$a;", "resetHandler", "Lcom/sumsub/log/logger/e;", "Lcom/sumsub/log/logger/e;", "defaultLogger", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/ConcurrentHashMap;", "supportedLoggers", "batchingLoggers", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class a implements Logger {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f32454a = new a();

    /* renamed from: b  reason: collision with root package name */
    private static boolean f32455b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final C0498a f32456c = new C0498a();
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final e f32457d = new e();
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final ConcurrentHashMap<LoggerType, Logger> f32458e = new ConcurrentHashMap<>();
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final ConcurrentHashMap<String, b> f32459f = new ConcurrentHashMap<>();

    @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/sumsub/log/a$a;", "Landroid/os/Handler;", "Landroid/os/Message;", "msg", "", "handleMessage", "b", "a", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.log.a$a  reason: collision with other inner class name */
    private static final class C0498a extends Handler {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private static final C0499a f32460a = new C0499a((DefaultConstructorMarker) null);

        @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/sumsub/log/a$a$a;", "", "", "MSG_RESET", "I", "", "RESET_DELAY_MS", "J", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        /* renamed from: com.sumsub.log.a$a$a  reason: collision with other inner class name */
        private static final class C0499a {
            private C0499a() {
            }

            public /* synthetic */ C0499a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public C0498a() {
            super(Looper.getMainLooper());
        }

        public final void a() {
            removeMessages(0);
        }

        public final void b() {
            if (!hasMessages(0)) {
                sendMessageDelayed(obtainMessage(0), RemoteData.DEFAULT_FOREGROUND_REFRESH_INTERVAL_MS);
            }
        }

        public void handleMessage(@NotNull Message message) {
            if (message.what == 0) {
                a.f32454a.f();
            }
        }
    }

    private a() {
    }

    /* access modifiers changed from: private */
    public final void f() {
        for (Map.Entry<String, b> value : f32459f.entrySet()) {
            ((b) value.getValue()).clear();
        }
        f32459f.clear();
        f32458e.clear();
        f32457d.clear();
    }

    @NotNull
    public final List<Logger> b(@NotNull List<? extends LoggerType> list) {
        ArrayList arrayList = new ArrayList();
        for (LoggerType loggerType : list) {
            Logger logger = f32458e.get(loggerType);
            if (logger != null) {
                arrayList.add(logger);
            } else {
                e eVar = f32457d;
                wg.a.b(eVar, "L", "Failed to get logger for " + loggerType.name(), (Throwable) null, 4, (Object) null);
            }
        }
        return arrayList;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v0, resolved type: com.sumsub.log.logger.Logger} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v4, resolved type: boolean} */
    /* JADX WARNING: Multi-variable type inference failed */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.sumsub.log.logger.Logger c(@org.jetbrains.annotations.NotNull java.util.List<? extends com.sumsub.log.LoggerType> r6) {
        /*
            r5 = this;
            com.sumsub.log.logger.e r0 = f32457d
            java.util.List r0 = r0.d()
            java.util.List r0 = kotlin.collections.z.V0(r0)
            java.util.List r6 = r5.b(r6)
            java.util.Iterator r6 = r6.iterator()
        L_0x0012:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L_0x003e
            java.lang.Object r1 = r6.next()
            com.sumsub.log.logger.Logger r1 = (com.sumsub.log.logger.Logger) r1
            java.util.Iterator r2 = r0.iterator()
        L_0x0022:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0037
            java.lang.Object r3 = r2.next()
            r4 = r3
            com.sumsub.log.logger.Logger r4 = (com.sumsub.log.logger.Logger) r4
            if (r4 != r1) goto L_0x0033
            r4 = 1
            goto L_0x0034
        L_0x0033:
            r4 = 0
        L_0x0034:
            if (r4 == 0) goto L_0x0022
            goto L_0x0038
        L_0x0037:
            r3 = 0
        L_0x0038:
            if (r3 != 0) goto L_0x0012
            r0.add(r1)
            goto L_0x0012
        L_0x003e:
            com.sumsub.log.logger.c r6 = new com.sumsub.log.logger.c
            r6.<init>(r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.log.a.c(java.util.List):com.sumsub.log.logger.Logger");
    }

    public void d(@NotNull String str, @NotNull String str2, Throwable th2) {
        f32457d.d(str, str2, th2);
    }

    public void e(@NotNull String str, @NotNull String str2, Throwable th2) {
        f32457d.e(str, str2, th2);
    }

    public final void g() {
        f32456c.a();
        f();
    }

    public void i(@NotNull String str, @NotNull String str2, Throwable th2) {
        f32457d.i(str, str2, th2);
    }

    public void v(@NotNull String str, @NotNull String str2, Throwable th2) {
        f32457d.v(str, str2, th2);
    }

    public void w(@NotNull String str, @NotNull String str2, Throwable th2) {
        f32457d.w(str, str2, th2);
    }

    public final void a(boolean z10) {
        f32455b = z10;
    }

    public final void e() {
        f32456c.b();
    }

    @NotNull
    public final Logger a(@NotNull LoggerType... loggerTypeArr) {
        return c(m.r0(loggerTypeArr));
    }

    @NotNull
    public final b a(@NotNull String str) {
        ConcurrentHashMap<String, b> concurrentHashMap = f32459f;
        b bVar = concurrentHashMap.get(str);
        if (bVar != null) {
            return bVar;
        }
        com.sumsub.log.logger.a aVar = new com.sumsub.log.logger.a(str, f32457d);
        concurrentHashMap.put(str, aVar);
        return aVar;
    }

    public static /* synthetic */ void a(a aVar, LoggerType loggerType, Logger logger, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        aVar.a(loggerType, logger, z10);
    }

    public final void c() {
        for (b c10 : f32459f.values()) {
            c10.c();
        }
    }

    public final void a(@NotNull LoggerType loggerType, @NotNull Logger logger, boolean z10) {
        f32458e.put(loggerType, logger);
        if (z10) {
            f32457d.a(logger);
        }
    }
}

package com.sumsub.log.logger;

import android.util.Log;
import com.sumsub.log.LoggerType;
import com.sumsub.log.b;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \f2\u00020\u00012\u00020\u0002:\u0001\u000bB\u0019\b\u0000\u0012\u0006\u0010\u0016\u001a\u00020\u0005\u0012\u0006\u0010\u0018\u001a\u00020\u0001¢\u0006\u0004\b$\u0010%J*\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J\"\u0010\f\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\"\u0010\r\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\"\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\"\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\"\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\u0011\u001a\u00020\nH\u0016J\b\u0010\u0012\u001a\u00020\nH\u0016R\u001a\u0010\u0016\u001a\u00020\u00058\u0016X\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00018\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0017R$\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0019j\b\u0012\u0004\u0012\u00020\u0005`\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001bR6\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8V@VX\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010 \u001a\u0004\b\u000b\u0010!\"\u0004\b\u000b\u0010\"¨\u0006&"}, d2 = {"Lcom/sumsub/log/logger/a;", "Lcom/sumsub/log/logger/Logger;", "Lcom/sumsub/log/logger/b;", "", "severity", "", "tag", "message", "", "throwable", "", "a", "e", "w", "d", "i", "v", "clear", "c", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "batchName", "Lcom/sumsub/log/logger/Logger;", "defaultLogger", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "inMemoryLog", "", "Lcom/sumsub/log/LoggerType;", "<set-?>", "Ljava/util/List;", "()Ljava/util/List;", "(Ljava/util/List;)V", "flushDestination", "<init>", "(Ljava/lang/String;Lcom/sumsub/log/logger/Logger;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class a implements Logger, b {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final C0501a f32489e = new C0501a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull
    @Deprecated

    /* renamed from: f  reason: collision with root package name */
    public static final SimpleDateFormat f32490f = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.ROOT);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f32491a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Logger f32492b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final ArrayList<String> f32493c = new ArrayList<>();
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private List<? extends LoggerType> f32494d = q.e(LoggerType.KIBANA);

    @Metadata(bv = {}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ(\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/sumsub/log/logger/a$a;", "", "", "severity", "", "tag", "message", "", "throwable", "a", "Ljava/text/SimpleDateFormat;", "simpleDateFormat", "Ljava/text/SimpleDateFormat;", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.log.logger.a$a  reason: collision with other inner class name */
    private static final class C0501a {
        private C0501a() {
        }

        public /* synthetic */ C0501a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String a(int i10, @NotNull String str, @NotNull String str2, Throwable th2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(a.f32490f.format(new Date()).toString());
            sb2.append(' ');
            sb2.append(b.a().get(Integer.valueOf(i10)));
            sb2.append('/');
            sb2.append(str);
            sb2.append(':');
            sb2.append(' ');
            sb2.append(str2);
            if (th2 != null) {
                sb2.append(10);
                sb2.append(Log.getStackTraceString(th2));
            }
            return sb2.toString();
        }
    }

    public a(@NotNull String str, @NotNull Logger logger) {
        this.f32491a = str;
        this.f32492b = logger;
    }

    @NotNull
    public synchronized List<LoggerType> a() {
        return this.f32494d;
    }

    @NotNull
    public String b() {
        return this.f32491a;
    }

    public synchronized void c() {
        if (!this.f32493c.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            for (String append : this.f32493c) {
                sb2.append(append);
                sb2.append(10);
            }
            this.f32493c.clear();
            String sb3 = sb2.toString();
            for (Logger c10 : com.sumsub.log.a.f32454a.b(a())) {
                wg.a.c(c10, b(), sb3, (Throwable) null, 4, (Object) null);
            }
        }
    }

    public synchronized void clear() {
        this.f32493c.clear();
    }

    public void e(@NotNull String str, @NotNull String str2, Throwable th2) {
        this.f32492b.e(str, str2, th2);
        a(6, str, str2, th2);
    }

    public void i(@NotNull String str, @NotNull String str2, Throwable th2) {
        this.f32492b.i(str, str2, th2);
        a(4, str, str2, th2);
    }

    public void v(@NotNull String str, @NotNull String str2, Throwable th2) {
        this.f32492b.v(str, str2, th2);
        a(2, str, str2, th2);
    }

    public void w(@NotNull String str, @NotNull String str2, Throwable th2) {
        this.f32492b.w(str, str2, th2);
        a(5, str, str2, th2);
    }

    private final synchronized void a(int i10, String str, String str2, Throwable th2) {
        this.f32493c.add(f32489e.a(i10, str, str2, th2));
    }

    public void d(@NotNull String str, @NotNull String str2, Throwable th2) {
        this.f32492b.d(str, str2, th2);
        a(3, str, str2, th2);
    }
}

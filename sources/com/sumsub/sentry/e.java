package com.sumsub.sentry;

import androidx.annotation.VisibleForTesting;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0019\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0005\u0010\bJ\n\u0010\u0005\u001a\u00020\u0002*\u00020\u0004R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0017\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0005\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/sumsub/sentry/e;", "", "", "date", "Ljava/util/Date;", "a", "", "millis", "(Ljava/lang/Long;)Ljava/util/Date;", "Ljava/lang/ThreadLocal;", "Ljava/text/SimpleDateFormat;", "b", "Ljava/lang/ThreadLocal;", "sdfThreadLocal", "c", "Ljava/text/SimpleDateFormat;", "format", "d", "Ljava/lang/String;", "pattern", "e", "Ljava/util/Date;", "()Ljava/util/Date;", "currentDateTime", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class e {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final e f32803a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final ThreadLocal<SimpleDateFormat> f32804b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final SimpleDateFormat f32805c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final String f32806d = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'";
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final Date f32807e;

    static {
        e eVar = new e();
        f32803a = eVar;
        ThreadLocal<SimpleDateFormat> threadLocal = new ThreadLocal<>();
        f32804b = threadLocal;
        SimpleDateFormat simpleDateFormat = threadLocal.get();
        if (simpleDateFormat == null) {
            simpleDateFormat = new SimpleDateFormat(f32806d);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            threadLocal.set(simpleDateFormat);
        }
        f32805c = simpleDateFormat;
        f32807e = a(eVar, (Long) null, 1, (Object) null);
    }

    private e() {
    }

    @NotNull
    public final Date a() {
        return f32807e;
    }

    @NotNull
    @VisibleForTesting
    public final Date a(@NotNull String str) {
        return new SimpleDateFormat(f32806d).parse(str);
    }

    public static /* synthetic */ Date a(e eVar, Long l10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l10 = null;
        }
        return eVar.a(l10);
    }

    @NotNull
    public final Date a(Long l10) {
        Calendar instance = Calendar.getInstance(TimeZone.getTimeZone("GMT"));
        if (l10 != null) {
            l10.longValue();
            instance.getTimeInMillis();
        }
        return instance.getTime();
    }

    @NotNull
    public final String a(@NotNull Date date) {
        return f32805c.format(date);
    }
}

package com.sumsub.sns.core.common;

import android.os.SystemClock;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\u0014\u0010\u0005\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\bJ\u0006\u0010\n\u001a\u00020\u0006J\u0006\u0010\u0005\u001a\u00020\u0001J\u0006\u0010\u000b\u001a\u00020\u0004J\u0006\u0010\f\u001a\u00020\u0004J\u0006\u0010\r\u001a\u00020\u0004R$\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u000ej\b\u0012\u0004\u0012\u00020\u0004`\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/sumsub/sns/core/common/x0;", "", "", "percentile", "", "a", "", "b", "Lkotlin/Function0;", "action", "f", "c", "e", "d", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "results", "", "Z", "sorted", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class x0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<Long> f33581a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private boolean f33582b = true;

    private final void b() {
        if (!this.f33582b) {
            v.x(this.f33581a);
            this.f33582b = true;
        }
    }

    public final long a(@NotNull Function0<Unit> function0) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        function0.invoke();
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        this.f33581a.add(Long.valueOf(elapsedRealtime2));
        this.f33582b = false;
        return elapsedRealtime2;
    }

    public final long c() {
        return a(50.0d);
    }

    public final long d() {
        return a(100.0d);
    }

    public final long e() {
        return a(99.0d);
    }

    public final void f() {
        this.f33581a.clear();
        this.f33582b = true;
    }

    @NotNull
    public final Object a() {
        Double valueOf = Double.valueOf(z.W(this.f33581a));
        if (!(!Double.isNaN(valueOf.doubleValue()))) {
            valueOf = null;
        }
        if (valueOf == null) {
            return -1;
        }
        return valueOf;
    }

    private final long a(double d10) {
        b();
        int a10 = c.a((d10 / 100.0d) * ((double) (this.f33581a.size() - 1)));
        ArrayList<Long> arrayList = this.f33581a;
        return ((a10 < 0 || a10 > r.l(arrayList)) ? -1L : arrayList.get(a10)).longValue();
    }
}

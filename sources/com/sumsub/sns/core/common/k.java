package com.sumsub.sns.core.common;

import android.os.SystemClock;
import android.view.View;
import eh.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u001a\u0018\u0010\u0004\u001a\u00020\u0002*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\"\u0016\u0010\b\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Landroid/view/View;", "Lkotlin/Function0;", "", "action", "a", "", "b", "J", "lastClick", "idensic-mobile-sdk-internal-core_release"}, k = 2, mv = {1, 7, 1})
public final class k {

    /* renamed from: b  reason: collision with root package name */
    private static long f33490b;

    public static final void a(@NotNull View view, @NotNull Function0<Unit> function0) {
        view.setOnClickListener(new f(function0));
    }

    /* access modifiers changed from: private */
    public static final void a(Function0 function0, View view) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - f33490b >= 400) {
            f33490b = elapsedRealtime;
            function0.invoke();
        }
    }
}

package com.pokerstars.mf;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class c {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f31025b = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private long f31026a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static /* synthetic */ void b(c cVar, long j10, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = 500;
        }
        cVar.a(j10, function0);
    }

    public final void a(long j10, @NotNull Function0<? extends Object> function0) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f31026a >= j10) {
            this.f31026a = currentTimeMillis;
            function0.invoke();
        }
    }
}

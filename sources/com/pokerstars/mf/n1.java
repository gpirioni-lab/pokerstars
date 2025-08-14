package com.pokerstars.mf;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class n1 {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f31404d = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final o3 f31405a;

    /* renamed from: b  reason: collision with root package name */
    private final String f31406b;

    /* renamed from: c  reason: collision with root package name */
    private long f31407c = System.currentTimeMillis();

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public n1(@NotNull o3 o3Var, String str) {
        this.f31405a = o3Var;
        this.f31406b = str;
    }

    public final String a() {
        return this.f31406b;
    }

    @NotNull
    public final o3 b() {
        return this.f31405a;
    }

    public final long c() {
        return this.f31407c;
    }

    public final void d(long j10) {
        this.f31407c = j10;
    }
}

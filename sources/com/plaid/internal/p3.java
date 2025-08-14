package com.plaid.internal;

import com.plaid.internal.o3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.n0;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;

public abstract class p3<T extends o3> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final String f23020a;

    public static final class a extends p3<df> {
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final a f23021b = new a();

        public a() {
            super(n0.b(df.class), (DefaultConstructorMarker) null);
        }
    }

    public p3(d<T> dVar) {
        this.f23020a = bl.a.b(dVar).getSimpleName();
    }

    public /* synthetic */ p3(d dVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(dVar);
    }
}

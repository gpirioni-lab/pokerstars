package tn;

import cl.n;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import ln.o;
import org.jetbrains.annotations.NotNull;
import qn.h0;

public final class k {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final n<Object, Object, Object, Object> f46568a = a.f46574l;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final h0 f46569b = new h0("STATE_REG");
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final h0 f46570c = new h0("STATE_COMPLETED");
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final h0 f46571d = new h0("STATE_CANCELLED");
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final h0 f46572e = new h0("NO_RESULT");
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final h0 f46573f = new h0("PARAM_CLAUSE_0");

    static final class a extends t implements n {

        /* renamed from: l  reason: collision with root package name */
        public static final a f46574l = new a();

        a() {
            super(3);
        }

        /* renamed from: a */
        public final Void invoke(@NotNull Object obj, Object obj2, Object obj3) {
            return null;
        }
    }

    /* access modifiers changed from: private */
    public static final l a(int i10) {
        if (i10 == 0) {
            return l.SUCCESSFUL;
        }
        if (i10 == 1) {
            return l.REREGISTER;
        }
        if (i10 == 2) {
            return l.CANCELLED;
        }
        if (i10 == 3) {
            return l.ALREADY_SELECTED;
        }
        throw new IllegalStateException(("Unexpected internal result: " + i10).toString());
    }

    @NotNull
    public static final h0 i() {
        return f46573f;
    }

    /* access modifiers changed from: private */
    public static final boolean j(o<? super Unit> oVar, Function1<? super Throwable, Unit> function1) {
        Object r10 = oVar.r(Unit.f39065a, (Object) null, function1);
        if (r10 == null) {
            return false;
        }
        oVar.w(r10);
        return true;
    }
}

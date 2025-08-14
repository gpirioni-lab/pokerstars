package com.sumsub.sentry;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u0000 \t2\u00020\u00012\u00020\u0002:\u0001\fB%\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0012\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\rH\u0002J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\rH\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u0005H\u0016R\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0013R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\f\u0010\u0017R\u0011\u0010\u001b\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/sumsub/sentry/n;", "Lcom/sumsub/sentry/h;", "Ljava/io/Closeable;", "Lcom/sumsub/sentry/u;", "event", "", "b", "c", "e", "d", "f", "g", "a", "Lcom/sumsub/sentry/z;", "close", "Lcom/sumsub/sentry/l0;", "Lcom/sumsub/sentry/l0;", "sentryThreadFactory", "Lcom/sumsub/sentry/b0;", "Lcom/sumsub/sentry/b0;", "sentryExceptionFactory", "Lcom/sumsub/sentry/k;", "Lcom/sumsub/sentry/k;", "()Lcom/sumsub/sentry/k;", "hostnameCache", "", "()Z", "isClosed", "<init>", "(Lcom/sumsub/sentry/l0;Lcom/sumsub/sentry/b0;Lcom/sumsub/sentry/k;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class n implements h, Closeable {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f32916d = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final String f32917e = "production";
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final l0 f32918a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final b0 f32919b;

    /* renamed from: c  reason: collision with root package name */
    private final k f32920c;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sentry/n$a;", "", "", "DEFAULT_ENVIRONMENT", "Ljava/lang/String;", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public n(@NotNull l0 l0Var, @NotNull b0 b0Var, k kVar) {
        this.f32918a = l0Var;
        this.f32919b = b0Var;
        this.f32920c = kVar;
    }

    private final void b(u uVar) {
        d(uVar);
        g(uVar);
        f(uVar);
        a(uVar);
    }

    private final void c(u uVar) {
        e(uVar);
    }

    private final void d(u uVar) {
        if (uVar.h() == null) {
            uVar.c(f32917e);
        }
    }

    private final void e(u uVar) {
        if (uVar.m() == null) {
            uVar.e(u.f32985m);
        }
    }

    private final void f(u uVar) {
        if (uVar.q() == null) {
            uVar.a(new s("SumSub", "1.27.1", (List) null, (List) null, 12, (DefaultConstructorMarker) null));
        }
    }

    private final void g(u uVar) {
        if (this.f32920c != null && uVar.s() == null) {
            uVar.g(this.f32920c.d());
        }
    }

    public final k a() {
        return this.f32920c;
    }

    public void close() throws IOException {
        k kVar = this.f32920c;
        if (kVar != null) {
            kVar.c();
        }
    }

    private final void c(z zVar) {
        List<a0> a10;
        if (zVar.Q() == null) {
            ArrayList arrayList = null;
            m0<a0> E = zVar.E();
            if (!(E == null || (a10 = E.a()) == null)) {
                for (a0 a0Var : a10) {
                    if (!(a0Var.a() == null || a0Var.g() == null)) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(a0Var.g());
                    }
                }
            }
            List<k0> a11 = this.f32918a.a(arrayList);
            if (a11 != null) {
                zVar.b(new m0(a11));
            }
        }
    }

    @NotNull
    public z a(@NotNull z zVar) {
        c((u) zVar);
        b(zVar);
        b((u) zVar);
        c(zVar);
        t.f32981a.a(zVar);
        return zVar;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(l0 l0Var, b0 b0Var, k kVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new l0(new j0((List) null, (List) null, 3, (DefaultConstructorMarker) null)) : l0Var, (i10 & 2) != 0 ? new b0(new j0((List) null, (List) null, 3, (DefaultConstructorMarker) null)) : b0Var, kVar);
    }

    private final void b(z zVar) {
        Throwable x10 = zVar.x();
        if (x10 != null) {
            zVar.a(new m0(z.T0(z.e0(this.f32919b.b(x10)))));
        }
    }

    private final void a(u uVar) {
        if (uVar.z() == null) {
            uVar.a(new q0((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null));
        }
    }

    public final boolean b() {
        k kVar = this.f32920c;
        if (kVar != null) {
            return kVar.f();
        }
        return true;
    }
}

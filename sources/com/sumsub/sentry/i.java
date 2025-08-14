package com.sumsub.sentry;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002B)\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0006\u0010\u0011\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0011\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u000f\u001a\u0004\b\t\u0010\u0010R\u0017\u0010\u0016\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/sumsub/sentry/i;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "Lcom/sumsub/sentry/o;", "a", "Lcom/sumsub/sentry/o;", "()Lcom/sumsub/sentry/o;", "exceptionMechanism", "", "b", "Ljava/lang/Throwable;", "c", "()Ljava/lang/Throwable;", "throwable", "Ljava/lang/Thread;", "Ljava/lang/Thread;", "()Ljava/lang/Thread;", "thread", "", "d", "Z", "()Z", "isSnapshot", "<init>", "(Lcom/sumsub/sentry/o;Ljava/lang/Throwable;Ljava/lang/Thread;Z)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class i extends RuntimeException {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final o f32862a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Throwable f32863b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Thread f32864c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f32865d;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(o oVar, Throwable th2, Thread thread, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(oVar, th2, thread, (i10 & 8) != 0 ? false : z10);
    }

    @NotNull
    public final o a() {
        return this.f32862a;
    }

    @NotNull
    public final Thread b() {
        return this.f32864c;
    }

    @NotNull
    public final Throwable c() {
        return this.f32863b;
    }

    public final boolean d() {
        return this.f32865d;
    }

    public i(@NotNull o oVar, @NotNull Throwable th2, @NotNull Thread thread, boolean z10) {
        this.f32862a = oVar;
        this.f32863b = th2;
        this.f32864c = thread;
        this.f32865d = z10;
    }
}

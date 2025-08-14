package com.sumsub.sentry;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\u0003\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/sumsub/sentry/p0;", "", "", "a", "Z", "b", "()Z", "sampled", "", "Ljava/lang/Double;", "()Ljava/lang/Double;", "sampleRate", "<init>", "(ZLjava/lang/Double;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class p0 {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f32951a;

    /* renamed from: b  reason: collision with root package name */
    private final Double f32952b;

    public p0(boolean z10, Double d10) {
        this.f32951a = z10;
        this.f32952b = d10;
    }

    public final Double a() {
        return this.f32952b;
    }

    public final boolean b() {
        return this.f32951a;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p0(boolean z10, Double d10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, (i10 & 2) != 0 ? null : d10);
    }
}

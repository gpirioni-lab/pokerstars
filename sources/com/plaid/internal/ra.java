package com.plaid.internal;

import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import org.jetbrains.annotations.NotNull;

@f(c = "com.plaid.internal.workflow.webview.OutOfProcessWebviewViewModel", f = "OutOfProcessWebviewViewModel.kt", l = {124, 126}, m = "readPendingResult")
public final class ra extends d {

    /* renamed from: a  reason: collision with root package name */
    public Object f23221a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object f23222b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ma f23223c;

    /* renamed from: d  reason: collision with root package name */
    public int f23224d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ra(ma maVar, kotlin.coroutines.d<? super ra> dVar) {
        super(dVar);
        this.f23223c = maVar;
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        this.f23222b = obj;
        this.f23224d |= Integer.MIN_VALUE;
        return ma.b(this.f23223c, this);
    }
}

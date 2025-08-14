package com.plaid.internal;

import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import org.jetbrains.annotations.NotNull;

@f(c = "com.plaid.internal.workflow.panes.WorkflowViewModel", f = "WorkflowViewModel.kt", l = {151, 151}, m = "getOutputTransition")
public final class oh extends d {

    /* renamed from: a  reason: collision with root package name */
    public Object f23008a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object f23009b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ nh f23010c;

    /* renamed from: d  reason: collision with root package name */
    public int f23011d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public oh(nh nhVar, kotlin.coroutines.d<? super oh> dVar) {
        super(dVar);
        this.f23010c = nhVar;
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        this.f23009b = obj;
        this.f23011d |= Integer.MIN_VALUE;
        return nh.a(this.f23010c, (kotlin.coroutines.d) this);
    }
}

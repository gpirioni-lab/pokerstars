package com.plaid.internal;

import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import org.jetbrains.annotations.NotNull;

@f(c = "com.plaid.internal.workflow.webview.OutOfProcessWebviewViewModel", f = "OutOfProcessWebviewViewModel.kt", l = {114}, m = "readChannelAndStartPolling")
public final class qa extends d {

    /* renamed from: a  reason: collision with root package name */
    public Object f23180a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object f23181b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ma f23182c;

    /* renamed from: d  reason: collision with root package name */
    public int f23183d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public qa(ma maVar, kotlin.coroutines.d<? super qa> dVar) {
        super(dVar);
        this.f23182c = maVar;
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        this.f23181b = obj;
        this.f23183d |= Integer.MIN_VALUE;
        return ma.a(this.f23182c, this);
    }
}

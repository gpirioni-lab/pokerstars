package com.plaid.internal;

import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import org.jetbrains.annotations.NotNull;

@f(c = "com.plaid.internal.workflow.panes.headlessoauth.HeadlessOAuthViewModel", f = "HeadlessOAuthViewModel.kt", l = {97}, m = "pollOAuthResult")
public final class m5 extends d {

    /* renamed from: a  reason: collision with root package name */
    public Object f22810a;

    /* renamed from: b  reason: collision with root package name */
    public Object f22811b;

    /* renamed from: c  reason: collision with root package name */
    public /* synthetic */ Object f22812c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ j5 f22813d;

    /* renamed from: e  reason: collision with root package name */
    public int f22814e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public m5(j5 j5Var, kotlin.coroutines.d<? super m5> dVar) {
        super(dVar);
        this.f22813d = j5Var;
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        this.f22812c = obj;
        this.f22814e |= Integer.MIN_VALUE;
        return j5.b(this.f22813d, (String) null, this);
    }
}

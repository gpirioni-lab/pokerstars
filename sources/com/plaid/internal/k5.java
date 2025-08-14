package com.plaid.internal;

import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import org.jetbrains.annotations.NotNull;

@f(c = "com.plaid.internal.workflow.panes.headlessoauth.HeadlessOAuthViewModel", f = "HeadlessOAuthViewModel.kt", l = {78, 82}, m = "getOAuthState")
public final class k5 extends d {

    /* renamed from: a  reason: collision with root package name */
    public Object f22624a;

    /* renamed from: b  reason: collision with root package name */
    public Object f22625b;

    /* renamed from: c  reason: collision with root package name */
    public /* synthetic */ Object f22626c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ j5 f22627d;

    /* renamed from: e  reason: collision with root package name */
    public int f22628e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k5(j5 j5Var, kotlin.coroutines.d<? super k5> dVar) {
        super(dVar);
        this.f22627d = j5Var;
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        this.f22626c = obj;
        this.f22628e |= Integer.MIN_VALUE;
        return j5.a(this.f22627d, (Pane$PaneRendering) null, (kotlin.coroutines.d) this);
    }
}

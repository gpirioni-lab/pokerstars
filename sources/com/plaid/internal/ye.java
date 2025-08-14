package com.plaid.internal;

import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ListItem;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.SearchAndSelectPaneOuterClass$SearchAndSelectPane;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import on.h;
import on.w;
import org.jetbrains.annotations.NotNull;
import sk.u;

@f(c = "com.plaid.internal.workflow.panes.searchandselect.SearchAndSelectViewModel$initialSearchItems$1", f = "SearchAndSelectViewModel.kt", l = {63}, m = "invokeSuspend")
public final class ye extends l implements Function2<m0, d<? super List<Common$ListItem>>, Object> {

    /* renamed from: a  reason: collision with root package name */
    public int f23664a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ we f23665b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ye(we weVar, d<? super ye> dVar) {
        super(2, dVar);
        this.f23665b = weVar;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new ye(this.f23665b, dVar);
    }

    public Object invoke(Object obj, Object obj2) {
        m0 m0Var = (m0) obj;
        return new ye(this.f23665b, (d) obj2).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object f10 = d.f();
        int i10 = this.f23664a;
        if (i10 == 0) {
            u.b(obj);
            w<SearchAndSelectPaneOuterClass$SearchAndSelectPane.Rendering> wVar = this.f23665b.f23541k;
            this.f23664a = 1;
            obj = h.x(wVar, this);
            if (obj == f10) {
                return f10;
            }
        } else if (i10 == 1) {
            u.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return ((SearchAndSelectPaneOuterClass$SearchAndSelectPane.Rendering) obj).getInitialItemsList();
    }
}

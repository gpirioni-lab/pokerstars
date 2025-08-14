package com.plaid.internal;

import com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowSearchRequest;
import com.plaid.internal.core.protos.link.api.Workflow$LinkWorkflowSearchResponse;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ListItem;
import com.plaid.internal.m9;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import on.w;
import org.jetbrains.annotations.NotNull;
import sk.u;

@f(c = "com.plaid.internal.workflow.panes.searchandselect.SearchAndSelectViewModel$callWorkflowSearch$1", f = "SearchAndSelectViewModel.kt", l = {177, 183}, m = "invokeSuspend")
public final class xe extends l implements Function2<m0, d<? super Unit>, Object> {

    /* renamed from: a  reason: collision with root package name */
    public int f23629a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ we f23630b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f23631c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public xe(we weVar, String str, d<? super xe> dVar) {
        super(2, dVar);
        this.f23630b = weVar;
        this.f23631c = str;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new xe(this.f23630b, this.f23631c, dVar);
    }

    public Object invoke(Object obj, Object obj2) {
        m0 m0Var = (m0) obj;
        return new xe(this.f23630b, this.f23631c, (d) obj2).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        List<Common$ListItem> list;
        Object f10 = d.f();
        int i10 = this.f23629a;
        if (i10 == 0) {
            u.b(obj);
            ch chVar = this.f23630b.f23538h;
            Workflow$LinkWorkflowSearchRequest.a aVar = null;
            if (chVar == null) {
                chVar = null;
            }
            Workflow$LinkWorkflowSearchRequest.a aVar2 = this.f23630b.f23547q;
            if (aVar2 != null) {
                aVar = aVar2;
            }
            this.f23629a = 1;
            obj = chVar.a((Workflow$LinkWorkflowSearchRequest) aVar.d(this.f23631c).build(), (d<? super m9<Workflow$LinkWorkflowSearchResponse, ? extends Object>>) this);
            if (obj == f10) {
                return f10;
            }
        } else if (i10 == 1) {
            u.b(obj);
        } else if (i10 == 2) {
            u.b(obj);
            return Unit.f39065a;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        m9 m9Var = (m9) obj;
        if (m9Var instanceof m9.c) {
            list = ((Workflow$LinkWorkflowSearchResponse) ((m9.c) m9Var).f22821a).getListItemsList();
        } else {
            list = r.j();
        }
        w<List<Common$ListItem>> wVar = this.f23630b.f23545o;
        this.f23629a = 2;
        if (wVar.emit(list, this) == f10) {
            return f10;
        }
        return Unit.f39065a;
    }
}

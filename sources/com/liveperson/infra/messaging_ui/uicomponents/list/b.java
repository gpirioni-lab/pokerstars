package com.liveperson.infra.messaging_ui.uicomponents.list;

import com.liveperson.infra.messaging_ui.uicomponents.list.n;
import gb.o3;
import gb.x3;
import o7.e;

public final /* synthetic */ class b implements e.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n f18257a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ x3 f18258b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ChatMessageListRecyclerView f18259c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ n.g f18260d;

    public /* synthetic */ b(n nVar, x3 x3Var, ChatMessageListRecyclerView chatMessageListRecyclerView, n.g gVar) {
        this.f18257a = nVar;
        this.f18258b = x3Var;
        this.f18259c = chatMessageListRecyclerView;
        this.f18260d = gVar;
    }

    public final void onResult(Object obj) {
        this.f18257a.W1(this.f18258b, this.f18259c, this.f18260d, (o3) obj);
    }
}

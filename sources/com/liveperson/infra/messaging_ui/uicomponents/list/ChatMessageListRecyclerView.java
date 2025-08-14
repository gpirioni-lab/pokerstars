package com.liveperson.infra.messaging_ui.uicomponents.list;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.RecyclerView;
import b8.g0;
import com.liveperson.infra.ui.view.sticky.StickyHeadersLinearLayoutManager;
import d8.s;
import f8.d;
import f8.e;
import f8.f;
import o9.m;
import sa.j0;

public class ChatMessageListRecyclerView extends RecyclerView implements m {

    /* renamed from: g  reason: collision with root package name */
    private static final z7.a f18205g = new c((a) null);
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public a f18206a;

    /* renamed from: b  reason: collision with root package name */
    private m8.a f18207b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f18208c;

    /* renamed from: d  reason: collision with root package name */
    private final StickyHeadersLinearLayoutManager<a> f18209d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public ViewTreeObserver.OnWindowAttachListener f18210e;

    /* renamed from: f  reason: collision with root package name */
    private z7.a f18211f;

    class a implements ViewTreeObserver.OnWindowAttachListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f18212a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ s f18213b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ k8.a f18214c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ j0 f18215d;

        a(String str, s sVar, k8.a aVar, j0 j0Var) {
            this.f18212a = str;
            this.f18213b = sVar;
            this.f18214c = aVar;
            this.f18215d = j0Var;
        }

        @RequiresApi
        public void onWindowAttached() {
            u7.c.f17176a.a("ChatMessageListRecyclerView", "onWindowAttached ");
            ChatMessageListRecyclerView.this.n(this.f18212a, this.f18213b, this.f18214c);
            ChatMessageListRecyclerView.this.getViewTreeObserver().removeOnWindowAttachListener(this);
            ChatMessageListRecyclerView.this.f(this.f18215d.f28010a.p(this.f18212a));
            if (ChatMessageListRecyclerView.this.f18210e != null) {
                ChatMessageListRecyclerView.this.f18210e.onWindowAttached();
            }
        }

        public void onWindowDetached() {
            u7.c.f17176a.a("ChatMessageListRecyclerView", "onWindowDetached ");
        }
    }

    class b implements ViewTreeObserver.OnWindowAttachListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g0 f18217a;

        b(g0 g0Var) {
            this.f18217a = g0Var;
        }

        public void onWindowAttached() {
            if (ChatMessageListRecyclerView.this.f18206a != null) {
                ChatMessageListRecyclerView.this.f18206a.S0(this.f18217a);
            }
        }

        public void onWindowDetached() {
        }
    }

    private static class c implements z7.a {
        private c() {
        }

        /* synthetic */ c(a aVar) {
            this();
        }

        public void p(@NonNull CharSequence charSequence) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("ChatMessageListRecyclerView", "Empty announcer: " + charSequence);
        }
    }

    public ChatMessageListRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void l() {
        setLayoutManager(this.f18209d);
    }

    /* access modifiers changed from: private */
    public void n(String str, s sVar, k8.a aVar) {
        a aVar2 = new a(this, sVar, str);
        this.f18206a = aVar2;
        aVar2.e0();
        setAdapter(this.f18206a);
        setCopyBehavior(aVar);
        m8.a aVar3 = new m8.a();
        this.f18207b = aVar3;
        addItemDecoration(aVar3);
        if (this.f18208c) {
            this.f18208c = false;
            v();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o() {
        RecyclerView.h adapter = getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p() {
        post(new f8.c(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(String str) {
        a aVar = this.f18206a;
        if (aVar != null) {
            aVar.C0(str);
            invalidateItemDecorations();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r(String str) {
        a aVar = this.f18206a;
        if (aVar != null) {
            aVar.E0(str);
            invalidateItemDecorations();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(String str) {
        a aVar = this.f18206a;
        if (aVar != null) {
            aVar.F0(str);
            invalidateItemDecorations();
        }
    }

    private void setCopyBehavior(k8.a aVar) {
        this.f18206a.T0(aVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(boolean z10, String str) {
        m8.a aVar = this.f18207b;
        if (aVar != null) {
            if (z10) {
                a aVar2 = this.f18206a;
                if (aVar2 != null) {
                    this.f18207b.f(true, aVar2.c0(str));
                }
            } else {
                aVar.f(false, "");
            }
            invalidateItemDecorations();
        }
    }

    public void A(boolean z10, String str) {
        post(new f8.a(this, z10, str));
    }

    public void f(boolean z10) {
        a aVar = this.f18206a;
        if (aVar == null) {
            return;
        }
        if (z10) {
            aVar.t0();
        } else {
            aVar.u0();
        }
    }

    public z7.a getAnnouncer() {
        z7.a aVar = this.f18211f;
        if (aVar == null) {
            return f18205g;
        }
        return aVar;
    }

    public void k() {
        RecyclerView.f0 findViewHolderForAdapterPosition;
        a aVar = this.f18206a;
        if (aVar != null && (findViewHolderForAdapterPosition = findViewHolderForAdapterPosition(aVar.getItemCount() - 1)) != null) {
            findViewHolderForAdapterPosition.itemView.requestFocus();
        }
    }

    public void m(j0 j0Var, String str, s sVar, k8.a aVar) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("ChatMessageListRecyclerView", "isAttachedToWindow = " + isAttachedToWindow());
        if (!isAttachedToWindow()) {
            getViewTreeObserver().addOnWindowAttachListener(new a(str, sVar, aVar, j0Var));
        } else {
            n(str, sVar, aVar);
        }
    }

    /* access modifiers changed from: protected */
    public void onFinishInflate() {
        super.onFinishInflate();
        l();
    }

    public void setAnnouncer(z7.a aVar) {
        this.f18211f = aVar;
    }

    public void setConversationViewCallback(g0 g0Var) {
        a aVar = this.f18206a;
        if (aVar != null) {
            aVar.S0(g0Var);
        } else {
            this.f18210e = new b(g0Var);
        }
    }

    public void u() {
        A(false, "");
        a aVar = this.f18206a;
        if (aVar != null) {
            aVar.q0();
        }
    }

    public void v() {
        a aVar = this.f18206a;
        if (aVar != null) {
            aVar.w0();
        } else {
            this.f18208c = true;
        }
    }

    public void w(String str) {
        post(new f(this, str));
    }

    public void x() {
        a aVar = this.f18206a;
        if (aVar != null) {
            aVar.D0();
        }
    }

    public void y(String str) {
        post(new e(this, str));
    }

    public void z(String str) {
        post(new d(this, str));
    }

    public ChatMessageListRecyclerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        StickyHeadersLinearLayoutManager<a> m10 = StickyHeadersLinearLayoutManager.m(context, new f8.b(this));
        this.f18209d = m10;
        m10.setStackFromEnd(true);
    }
}

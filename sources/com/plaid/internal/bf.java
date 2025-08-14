package com.plaid.internal;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.plaid.internal.cf;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$RenderedAssetAppearance;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import sk.u;

@f(c = "com.plaid.internal.workflow.panes.consent.SellingPointsAdapter$SellingPointHolder$bind$1", f = "SellingPointsAdapter.kt", l = {28}, m = "invokeSuspend")
public final class bf extends l implements Function2<m0, d<? super Unit>, Object> {

    /* renamed from: a  reason: collision with root package name */
    public int f21541a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Common$RenderedAssetAppearance f21542b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ cf.a f21543c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public bf(Common$RenderedAssetAppearance common$RenderedAssetAppearance, cf.a aVar, d<? super bf> dVar) {
        super(2, dVar);
        this.f21542b = common$RenderedAssetAppearance;
        this.f21543c = aVar;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new bf(this.f21542b, this.f21543c, dVar);
    }

    public Object invoke(Object obj, Object obj2) {
        m0 m0Var = (m0) obj;
        return new bf(this.f21542b, this.f21543c, (d) obj2).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object f10 = d.f();
        int i10 = this.f21541a;
        if (i10 == 0) {
            u.b(obj);
            Common$RenderedAssetAppearance common$RenderedAssetAppearance = this.f21542b;
            Context context = this.f21543c.f21634a.getContext();
            this.f21541a = 1;
            obj = me.a(common$RenderedAssetAppearance, context, (d<? super Drawable>) this);
            if (obj == f10) {
                return f10;
            }
        } else if (i10 == 1) {
            u.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Drawable drawable = (Drawable) obj;
        if (drawable != null) {
            this.f21543c.f21634a.setIcon(drawable);
        }
        return Unit.f39065a;
    }
}

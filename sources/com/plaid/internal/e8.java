package com.plaid.internal;

import android.app.Activity;
import android.content.Intent;
import com.plaid.internal.le;
import com.plaid.internal.link.LinkActivity;
import com.plaid.internal.xd;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import sk.u;

@f(c = "com.plaid.internal.redirect.LinkRedirectActivityViewModel$redirectToLink$1", f = "LinkRedirectActivityViewModel.kt", l = {}, m = "invokeSuspend")
public final class e8 extends l implements Function2<m0, d<? super Unit>, Object> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Activity f22100a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ le f22101b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e8(Activity activity, le leVar, d<? super e8> dVar) {
        super(2, dVar);
        this.f22100a = activity;
        this.f22101b = leVar;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new e8(this.f22100a, this.f22101b, dVar);
    }

    public Object invoke(Object obj, Object obj2) {
        m0 m0Var = (m0) obj;
        return new e8(this.f22100a, this.f22101b, (d) obj2).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = d.f();
        u.b(obj);
        xd.a.a(xd.f23627a, "Launching LinkActivity", false, 2);
        Intent a10 = LinkActivity.f22781e.a(this.f22100a);
        Activity activity = this.f22100a;
        le leVar = this.f22101b;
        if (leVar != null) {
            a10.setFlags(603979776);
            if (leVar instanceof le.a) {
                a10.putExtra("link_oauth_redirect", true);
                a10.putExtra("link_oauth_received_redirect_uri", ((le.a) leVar).f22769a);
            } else if (leVar instanceof le.b) {
                a10.putExtra("link_out_of_process_complete_redirect", true);
                a10.putExtra("link_out_of_process_complete_redirect_uri", ((le.b) leVar).f22770a);
            } else if (leVar instanceof le.d) {
                a10.putExtra("redirect_error", true);
                Exception exc = ((le.d) leVar).f22771a;
                if (exc != null) {
                    a10.putExtra("redirect_error_exception", exc);
                }
            }
        }
        activity.startActivity(a10);
        return Unit.f39065a;
    }
}

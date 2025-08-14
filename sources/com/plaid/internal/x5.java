package com.plaid.internal;

import android.net.Uri;
import androidx.browser.customtabs.d;
import androidx.lifecycle.v0;
import com.plaid.internal.link.LinkActivity;
import com.plaid.internal.xd;
import com.plaid.link.result.LinkError;
import com.plaid.link.result.LinkExit;
import com.plaid.link.result.LinkExitMetadata;
import com.plaid.link.result.LinkResult;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ln.m0;
import ln.o0;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.u;

@f(c = "com.plaid.internal.link.LinkActivity$openOutOfProcessWebview$1", f = "LinkActivity.kt", l = {129}, m = "invokeSuspend")
public final class x5 extends l implements Function2<m0, d<? super Unit>, Object> {

    /* renamed from: a  reason: collision with root package name */
    public int f23604a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LinkActivity f23605b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public x5(LinkActivity linkActivity, d<? super x5> dVar) {
        super(2, dVar);
        this.f23605b = linkActivity;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new x5(this.f23605b, dVar);
    }

    public Object invoke(Object obj, Object obj2) {
        m0 m0Var = (m0) obj;
        return new x5(this.f23605b, (d) obj2).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object f10 = d.f();
        int i10 = this.f23604a;
        if (i10 == 0) {
            u.b(obj);
            ma a10 = LinkActivity.a(this.f23605b);
            this.f23604a = 1;
            obj = a10.a((d<? super String>) this);
            if (obj == f10) {
                return f10;
            }
        } else if (i10 == 1) {
            u.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String str = (String) obj;
        if (str == null) {
            xd.a.b(xd.f23627a, "No uri available in pane storage for Out Of Process WebView", false, 2);
            ma a11 = LinkActivity.a(this.f23605b);
            a11.getClass();
            a11.a((LinkResult) new LinkExit((LinkError) null, (LinkExitMetadata) null, 3, (DefaultConstructorMarker) null));
            return Unit.f39065a;
        }
        xd.a.a(xd.f23627a, Intrinsics.i("Opening Custom Tab for ", str), false, 2);
        new d.b().a().a(this.f23605b, Uri.parse(str));
        ma a12 = LinkActivity.a(this.f23605b);
        y1 y1Var = a12.f22833j;
        if (y1Var != null) {
            y1.a.a(y1Var, (CancellationException) null, 1, (Object) null);
        }
        y1 unused = k.d(v0.a(a12), (CoroutineContext) null, (o0) null, new pa(a12, (kotlin.coroutines.d<? super pa>) null), 3, (Object) null);
        this.f23605b.f21606b = true;
        return Unit.f39065a;
    }
}

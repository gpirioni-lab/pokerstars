package com.plaid.internal;

import android.app.Activity;
import android.app.Application;
import com.plaid.internal.link.LinkActivity;
import com.plaid.link.Plaid;
import com.plaid.link.exception.LinkException;
import com.plaid.link.result.LinkError;
import com.plaid.link.result.LinkExit;
import com.plaid.link.result.LinkExitMetadata;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class i8 implements t3 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final i4 f22370a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final List<String> f22371b = q.e(LinkActivity.class.getName());

    public i8(@NotNull Application application) {
        i4 i4Var = new i4();
        this.f22370a = i4Var;
        application.registerActivityLifecycleCallbacks(i4Var);
    }

    public boolean a(@NotNull Throwable th2) {
        LinkError linkError;
        Activity activity = this.f22370a.f22363a.get();
        if (activity == null || !this.f22371b.contains(activity.getClass().getName())) {
            return false;
        }
        Plaid plaid = Plaid.INSTANCE;
        if (th2 instanceof u7) {
            xd.f23628b.a(th2, true);
            linkError = LinkError.Companion.fromException$link_sdk_release(new LinkException("Link has exited unexpectedly please report this to support via https://dashboard.plaid.com/support with the session id if it persists"));
        } else {
            linkError = LinkError.Companion.fromException$link_sdk_release(th2);
        }
        plaid.setLinkResultAndFinish$link_sdk_release(activity, 6148, new LinkExit(linkError, (LinkExitMetadata) null, 2, (DefaultConstructorMarker) null));
        i4 i4Var = this.f22370a;
        WeakReference<Activity> weakReference = new WeakReference<>((Object) null);
        i4Var.getClass();
        i4Var.f22363a = weakReference;
        return true;
    }
}

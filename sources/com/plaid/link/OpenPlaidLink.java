package com.plaid.link;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import b0.a;
import com.plaid.internal.link.LinkActivity;
import com.plaid.internal.u7;
import com.plaid.internal.xd;
import com.plaid.link.configuration.LinkTokenConfiguration;
import com.plaid.link.exception.LinkException;
import com.plaid.link.result.LinkError;
import com.plaid.link.result.LinkExit;
import com.plaid.link.result.LinkExitMetadata;
import com.plaid.link.result.LinkResult;
import com.plaid.link.result.LinkSuccess;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016J\u001a\u0010\f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\u000f"}, d2 = {"Lcom/plaid/link/OpenPlaidLink;", "Lb0/a;", "Lcom/plaid/link/configuration/LinkTokenConfiguration;", "Lcom/plaid/link/result/LinkResult;", "Landroid/content/Context;", "context", "linkConfiguration", "Landroid/content/Intent;", "createIntent", "", "resultCode", "result", "parseResult", "<init>", "()V", "link-sdk_release"}, k = 1, mv = {1, 6, 0})
public final class OpenPlaidLink extends a<LinkTokenConfiguration, LinkResult> {
    @NotNull
    public Intent createIntent(@NotNull Context context, @NotNull LinkTokenConfiguration linkTokenConfiguration) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            Plaid.create((Application) applicationContext, linkTokenConfiguration);
            return LinkActivity.f22781e.a(context);
        }
        throw new NullPointerException("null cannot be cast to non-null type android.app.Application");
    }

    @NotNull
    public LinkResult parseResult(int i10, Intent intent) {
        LinkError linkError;
        LinkError linkError2;
        if (intent == null) {
            xd.a aVar = xd.f23627a;
            xd.a.b(aVar, Intrinsics.i("Null result returned ", Integer.valueOf(i10)), false, 2);
            LinkException linkException = new LinkException("No result returned.");
            if (linkException instanceof u7) {
                xd.a.a(aVar, (Throwable) linkException, false, 2);
                linkError2 = LinkError.Companion.fromException$link_sdk_release(new LinkException("Link has exited unexpectedly please report this to support via https://dashboard.plaid.com/support with the session id if it persists"));
            } else {
                linkError2 = LinkError.Companion.fromException$link_sdk_release(linkException);
            }
            return new LinkExit(linkError2, (LinkExitMetadata) null, 2, (DefaultConstructorMarker) null);
        } else if (i10 != 96171) {
            return (LinkExit) intent.getParcelableExtra("link_result");
        } else {
            try {
                return (LinkSuccess) intent.getParcelableExtra("link_result");
            } catch (Throwable th2) {
                xd.a aVar2 = xd.f23627a;
                xd.a.a(aVar2, th2, Intrinsics.i("Invalid result returned ", Integer.valueOf(i10)), false, 4);
                LinkException linkException2 = new LinkException("Invalid result returned, please ensure you aren't using 3364 as a request code to open other activities");
                if (linkException2 instanceof u7) {
                    xd.a.a(aVar2, (Throwable) linkException2, false, 2);
                    linkError = LinkError.Companion.fromException$link_sdk_release(new LinkException("Link has exited unexpectedly please report this to support via https://dashboard.plaid.com/support with the session id if it persists"));
                } else {
                    linkError = LinkError.Companion.fromException$link_sdk_release(linkException2);
                }
                return new LinkExit(linkError, (LinkExitMetadata) null, 2, (DefaultConstructorMarker) null);
            }
        }
    }
}

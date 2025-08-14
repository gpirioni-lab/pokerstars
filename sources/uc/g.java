package uc;

import android.app.Activity;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.plaid.internal.LinkRedirectActivity;
import com.plaid.internal.link.LinkActivity;
import com.plaid.link.Plaid;
import com.plaid.link.configuration.LinkTokenConfiguration;
import com.plaid.link.result.LinkExit;
import com.plaid.link.result.LinkResultHandler;
import com.plaid.link.result.LinkSuccess;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.f;
import com.pokerstars.mpbba.api.components.starsweb.PlaidModule;
import com.pokerstars.mpbba.impl.activities.BaseActivityImpl;
import com.pokerstars.mpbba.impl.utils.Notifications;
import gf.k;
import kotlin.Unit;
import ld.f0;

public class g implements k {
    /* access modifiers changed from: private */
    public static /* synthetic */ String h(LinkSuccess linkSuccess) {
        return "Closed with Success = " + linkSuccess;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Unit i(LinkSuccess linkSuccess) {
        a3.f30956a.u(f.PLAID, new f(linkSuccess));
        String metadataJson = linkSuccess.getMetadata().getMetadataJson();
        Bundle bundle = new Bundle();
        bundle.putString(PlaidModule.PLAID_BUNDLE_RESULT_KEY, metadataJson);
        Notifications.notify(Notifications.NotificationType.PLAID_CLOSED, bundle, (Fragment) null);
        return null;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String j(LinkExit linkExit) {
        return "Closed Info = " + linkExit;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Unit k(LinkExit linkExit) {
        a3.f30956a.u(f.PLAID, new e(linkExit));
        Notifications.notify(Notifications.NotificationType.PLAID_CLOSED, (Bundle) null, (Fragment) null);
        return null;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String l(String str) {
        return "Could NOT open, linkToken = " + str;
    }

    public void a(@NonNull Activity activity, @NonNull String str) {
        LinkTokenConfiguration build = new LinkTokenConfiguration.Builder().token(str).build();
        LinkResultHandler linkResultHandler = new LinkResultHandler(new a(), new b());
        if (activity instanceof BaseActivityImpl) {
            ((BaseActivityImpl) activity).setPlaidResultCallback(new c(linkResultHandler));
            Plaid.create(f0.A0().getApplicationInstance(), build).open(activity);
            return;
        }
        a3.f30956a.u(f.PLAID, new d(str));
    }

    public boolean b(@NonNull Activity activity) {
        return (activity instanceof LinkActivity) || (activity instanceof LinkRedirectActivity);
    }
}

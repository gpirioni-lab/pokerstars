package qc;

import android.app.Activity;
import android.content.Context;
import com.google.android.play.core.review.ReviewInfo;
import com.google.android.play.core.review.ReviewManager;
import com.google.android.play.core.review.ReviewManagerFactory;
import com.google.android.play.core.tasks.Task;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.d1;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.k1;
import gf.l;
import org.jetbrains.annotations.NotNull;
import org.joda.time.b;
import we.q0;
import we.w1;

public final class d implements l {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final d f27733a = new d();

    private d() {
    }

    private final boolean g() {
        long n10 = f4.f31157e.a().n("mfprefs_ratemyapp_timestamp");
        long millis = new b(n10).C(MfLobbyService.n1().K1()).getMillis();
        if (n10 == 0 || w1.f28803a.v().getMillis() > millis) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static final void h(Activity activity, ReviewManager reviewManager, Task task) {
        if (task.isSuccessful()) {
            ReviewInfo reviewInfo = (ReviewInfo) task.getResult();
            if (activity != null) {
                reviewManager.launchReviewFlow(activity, reviewInfo).addOnFailureListener(new b()).addOnCompleteListener(new c());
                return;
            }
            return;
        }
        d1.g(task.getException(), "ReviewManager - Review Flow request was not successful.");
    }

    /* access modifiers changed from: private */
    public static final void i(Exception exc) {
        d1.g(exc, "ReviewManager - Failed to launch Review Flow.");
    }

    /* access modifiers changed from: private */
    public static final void j(Task task) {
        f4.f31157e.a().B("mfprefs_ratemyapp_timestamp", w1.f28803a.v().getMillis());
    }

    public boolean a() {
        if (!k1.RATE_MY_APP.on() || !g() || !q0.d()) {
            return false;
        }
        return true;
    }

    public void b(Context context, Activity activity) {
        if (a()) {
            c(context, activity);
        }
    }

    public void c(Context context, Activity activity) {
        if (context != null) {
            ReviewManager create = ReviewManagerFactory.create(context);
            create.requestReviewFlow().addOnCompleteListener(new a(activity, create));
        }
    }
}

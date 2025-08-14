package jc;

import com.google.android.play.core.tasks.OnFailureListener;
import com.ngapp.activity.UpdaterActivity;

public final /* synthetic */ class d implements OnFailureListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ UpdaterActivity f26309a;

    public /* synthetic */ d(UpdaterActivity updaterActivity) {
        this.f26309a = updaterActivity;
    }

    public final void onFailure(Exception exc) {
        UpdaterActivity.F(this.f26309a, exc);
    }
}

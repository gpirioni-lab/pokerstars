package qc;

import android.app.Activity;
import com.google.android.play.core.review.ReviewManager;
import com.google.android.play.core.tasks.OnCompleteListener;
import com.google.android.play.core.tasks.Task;

public final /* synthetic */ class a implements OnCompleteListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Activity f27731a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ReviewManager f27732b;

    public /* synthetic */ a(Activity activity, ReviewManager reviewManager) {
        this.f27731a = activity;
        this.f27732b = reviewManager;
    }

    public final void onComplete(Task task) {
        d.h(this.f27731a, this.f27732b, task);
    }
}

package sc;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.ngapp.dependencies.liveperson.d;

public final /* synthetic */ class q implements OnCompleteListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f28140a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f28141b;

    public /* synthetic */ q(d dVar, String str) {
        this.f28140a = dVar;
        this.f28141b = str;
    }

    public final void onComplete(Task task) {
        d.H(this.f28140a, this.f28141b, task);
    }
}

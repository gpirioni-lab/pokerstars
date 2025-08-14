package ic;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.ConfigUpdate;
import ic.c;

public final /* synthetic */ class d implements OnCompleteListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c.e f26180a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ConfigUpdate f26181b;

    public /* synthetic */ d(c.e eVar, ConfigUpdate configUpdate) {
        this.f26180a = eVar;
        this.f26181b = configUpdate;
    }

    public final void onComplete(Task task) {
        c.e.b(this.f26180a, this.f26181b, task);
    }
}

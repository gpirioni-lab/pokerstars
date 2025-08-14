package ag;

import com.google.android.gms.tasks.OnSuccessListener;
import kotlin.jvm.functions.Function1;

public final /* synthetic */ class h implements OnSuccessListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function1 f29179a;

    public /* synthetic */ h(Function1 function1) {
        this.f29179a = function1;
    }

    public final void onSuccess(Object obj) {
        q.L(this.f29179a, obj);
    }
}

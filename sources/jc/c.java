package jc;

import com.google.android.play.core.tasks.OnSuccessListener;
import com.ngapp.activity.UpdaterActivity;
import kotlin.jvm.functions.Function1;

public final /* synthetic */ class c implements OnSuccessListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function1 f26308a;

    public /* synthetic */ c(Function1 function1) {
        this.f26308a = function1;
    }

    public final void onSuccess(Object obj) {
        UpdaterActivity.E(this.f26308a, obj);
    }
}

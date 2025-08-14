package jh;

import android.graphics.Bitmap;
import com.google.android.gms.tasks.OnFailureListener;
import com.sumsub.sns.core.domain.e;
import kotlin.jvm.functions.Function1;

public final /* synthetic */ class b implements OnFailureListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function1 f39015a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Bitmap f39016b;

    public /* synthetic */ b(Function1 function1, Bitmap bitmap) {
        this.f39015a = function1;
        this.f39016b = bitmap;
    }

    public final void onFailure(Exception exc) {
        e.a(this.f39015a, this.f39016b, exc);
    }
}

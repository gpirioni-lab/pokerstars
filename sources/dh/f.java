package dh;

import android.content.DialogInterface;
import com.sumsub.sns.core.android.b;
import kotlin.jvm.functions.Function0;

public final /* synthetic */ class f implements DialogInterface.OnCancelListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function0 f38170a;

    public /* synthetic */ f(Function0 function0) {
        this.f38170a = function0;
    }

    public final void onCancel(DialogInterface dialogInterface) {
        b.a(this.f38170a, dialogInterface);
    }
}

package dh;

import android.content.DialogInterface;
import com.sumsub.sns.core.android.b;
import kotlin.jvm.functions.Function0;

public final /* synthetic */ class d implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function0 f38167a;

    public /* synthetic */ d(Function0 function0) {
        this.f38167a = function0;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        b.a(this.f38167a, dialogInterface, i10);
    }
}

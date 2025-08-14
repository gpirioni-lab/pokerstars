package dh;

import android.app.Activity;
import android.content.DialogInterface;
import com.sumsub.sns.core.android.b;
import kotlin.jvm.functions.Function0;

public final /* synthetic */ class e implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function0 f38168a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Activity f38169b;

    public /* synthetic */ e(Function0 function0, Activity activity) {
        this.f38168a = function0;
        this.f38169b = activity;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        b.a(this.f38168a, this.f38169b, dialogInterface, i10);
    }
}

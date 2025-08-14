package id;

import android.view.View;
import com.plaid.internal.fb;
import kotlin.jvm.functions.Function1;

public final /* synthetic */ class n implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function1 f26219a;

    public /* synthetic */ n(Function1 function1) {
        this.f26219a = function1;
    }

    public final void onClick(View view) {
        fb.a(this.f26219a, view);
    }
}

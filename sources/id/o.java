package id;

import android.view.View;
import com.plaid.internal.fb;
import kotlin.jvm.functions.Function1;

public final /* synthetic */ class o implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function1 f26222a;

    public /* synthetic */ o(Function1 function1) {
        this.f26222a = function1;
    }

    public final void onClick(View view) {
        fb.b(this.f26222a, view);
    }
}

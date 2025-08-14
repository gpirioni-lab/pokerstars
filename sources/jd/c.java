package jd;

import android.view.View;
import com.plaid.internal.core.ui_components.PlaidNavigationBar;
import kotlin.jvm.functions.Function1;

public final /* synthetic */ class c implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function1 f26313a;

    public /* synthetic */ c(Function1 function1) {
        this.f26313a = function1;
    }

    public final void onClick(View view) {
        PlaidNavigationBar.a(this.f26313a, view);
    }
}

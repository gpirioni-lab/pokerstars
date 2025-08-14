package jd;

import android.view.View;
import com.plaid.internal.core.ui_components.PlaidNavigationBar;
import kotlin.jvm.functions.Function1;

public final /* synthetic */ class d implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function1 f26314a;

    public /* synthetic */ d(Function1 function1) {
        this.f26314a = function1;
    }

    public final void onClick(View view) {
        PlaidNavigationBar.b(this.f26314a, view);
    }
}

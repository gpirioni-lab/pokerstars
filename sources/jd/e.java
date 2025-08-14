package jd;

import android.view.View;
import com.plaid.internal.core.ui_components.PlaidSearchView;

public final /* synthetic */ class e implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PlaidSearchView f26315a;

    public /* synthetic */ e(PlaidSearchView plaidSearchView) {
        this.f26315a = plaidSearchView;
    }

    public final void onFocusChange(View view, boolean z10) {
        PlaidSearchView.a(this.f26315a, view, z10);
    }
}

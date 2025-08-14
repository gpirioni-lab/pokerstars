package ze;

import android.view.View;
import com.pokerstars.casinog.views.MfQuickLimitAmountsView;
import com.pokerstars.mf.x1;
import kotlin.jvm.functions.Function1;

public final /* synthetic */ class u implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function1 f40897a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ x1 f40898b;

    public /* synthetic */ u(Function1 function1, x1 x1Var) {
        this.f40897a = function1;
        this.f40898b = x1Var;
    }

    public final void onClick(View view) {
        MfQuickLimitAmountsView.d(this.f40897a, this.f40898b, view);
    }
}

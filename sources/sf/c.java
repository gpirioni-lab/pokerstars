package sf;

import android.view.View;
import kotlin.jvm.functions.Function0;

public final /* synthetic */ class c implements View.OnLongClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f39695a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function0 f39696b;

    public /* synthetic */ c(View view, Function0 function0) {
        this.f39695a = view;
        this.f39696b = function0;
    }

    public final boolean onLongClick(View view) {
        return e.p(this.f39695a, this.f39696b, view);
    }
}

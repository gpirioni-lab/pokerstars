package androidx.core.view;

import android.view.View;
import android.view.inputmethod.InputMethodManager;

public final /* synthetic */ class f3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f4753a;

    public /* synthetic */ f3(View view) {
        this.f4753a = view;
    }

    public final void run() {
        ((InputMethodManager) this.f4753a.getContext().getSystemService("input_method")).showSoftInput(this.f4753a, 0);
    }
}

package com.pokerstars.casinog.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.pokerstars.mf.s9;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import ld.m1;
import ld.o1;
import org.jetbrains.annotations.NotNull;

public class MfSuggestionView extends RelativeLayout {

    /* renamed from: a  reason: collision with root package name */
    private TextView f30594a;

    /* renamed from: b  reason: collision with root package name */
    private s9 f30595b;

    public static final class a implements s9 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MfSuggestionView f30596a;

        a(MfSuggestionView mfSuggestionView) {
            this.f30596a = mfSuggestionView;
        }

        public void c0() {
            this.f30596a.b();
        }
    }

    public MfSuggestionView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        c(context);
    }

    private final void c(Context context) {
        LayoutInflater.from(context).inflate(o1.suggestion_item, this, true);
        this.f30594a = (TextView) findViewById(m1.Eg);
        if (this.f30595b == null) {
            this.f30595b = new a(this);
        }
        b();
        y7.e().d(this.f30595b);
    }

    public final void a(@NotNull String str) {
        TextView textView = this.f30594a;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void b() {
        d.K(this, w1.L(y7.e().h("r2d-suggestion-item-style")));
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        y7.e().n(this.f30595b);
        this.f30595b = null;
        super.onDetachedFromWindow();
    }
}

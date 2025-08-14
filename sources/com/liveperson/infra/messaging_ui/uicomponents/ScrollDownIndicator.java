package com.liveperson.infra.messaging_ui.uicomponents;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import d8.s;
import java.util.IllegalFormatException;
import m7.b;
import u7.c;
import y7.p;
import y7.t;
import y7.v;
import y7.x;
import y7.y;

public class ScrollDownIndicator extends ConstraintLayout implements s {

    /* renamed from: s  reason: collision with root package name */
    private static String f18196s = "ScrollDownIndicator";

    /* renamed from: l  reason: collision with root package name */
    private TextView f18197l;

    /* renamed from: m  reason: collision with root package name */
    private TextView f18198m;

    /* renamed from: n  reason: collision with root package name */
    private a f18199n = a.CLOSE;

    /* renamed from: o  reason: collision with root package name */
    private boolean f18200o = true;

    /* renamed from: p  reason: collision with root package name */
    private ImageView f18201p;

    /* renamed from: q  reason: collision with root package name */
    private ViewPropertyAnimator f18202q;

    /* renamed from: r  reason: collision with root package name */
    private z7.a f18203r;

    private enum a {
        CLOSE,
        OPEN_COLLAPSED,
        OPEN_EXPAND
    }

    public ScrollDownIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        g(context);
    }

    @NonNull
    private String a(int i10) {
        return getResources().getString(y.lp_accessibility_scroll_down_indicator_description) + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + e(i10);
    }

    private String e(int i10) {
        try {
            return String.format(getResources().getQuantityString(x.f18963e, i10), new Object[]{Integer.valueOf(i10)});
        } catch (IllegalFormatException e10) {
            c.f17176a.b(f18196s, "Failed to format lp_unread_message", e10);
            return "";
        }
    }

    private void f() {
        this.f18197l.setVisibility(4);
        this.f18198m.setVisibility(4);
    }

    private void g(Context context) {
        LayoutInflater.from(context).inflate(v.lpmessaging_ui_scroll_indicator, this);
        this.f18200o = b.b(p.scroll_down_indicator_unread_summary_enabled);
        setVisibility(4);
    }

    public void b() {
        a aVar = this.f18199n;
        a aVar2 = a.OPEN_COLLAPSED;
        if (aVar != aVar2) {
            ViewPropertyAnimator viewPropertyAnimator = this.f18202q;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
            }
            if (this.f18199n == a.CLOSE) {
                setTranslationX((float) getWidth());
            }
            this.f18199n = aVar2;
            f();
            this.f18202q = animate().translationX((float) (this.f18198m.getWidth() + this.f18197l.getWidth()));
            setVisibility(0);
            this.f18201p.setContentDescription(getResources().getString(y.lp_accessibility_scroll_down_indicator_description));
        }
    }

    public void c() {
        a aVar = this.f18199n;
        a aVar2 = a.CLOSE;
        if (aVar != aVar2) {
            this.f18199n = aVar2;
            f();
            ViewPropertyAnimator viewPropertyAnimator = this.f18202q;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
            }
            this.f18202q = animate().setStartDelay(100).translationX((float) getWidth());
        }
    }

    public void d(int i10, String str) {
        if (i10 > 0) {
            this.f18197l.setVisibility(0);
            this.f18197l.setText(String.valueOf(i10));
            z7.a aVar = this.f18203r;
            if (aVar != null) {
                aVar.p(e(i10));
            }
            this.f18201p.setContentDescription(a(i10));
            ViewPropertyAnimator viewPropertyAnimator = this.f18202q;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
            }
            if (this.f18200o) {
                this.f18198m.setText(str);
                this.f18198m.setVisibility(0);
                setVisibility(0);
                float width = ((float) this.f18198m.getWidth()) - this.f18198m.getPaint().measureText(this.f18198m.getText().toString());
                if (width <= 0.0f) {
                    width = 0.0f;
                }
                this.f18202q = animate().translationX(width);
            } else {
                this.f18198m.setText((CharSequence) null);
                this.f18198m.setVisibility(8);
                setVisibility(0);
                this.f18202q = animate().translationX((float) this.f18198m.getWidth());
            }
            this.f18199n = a.OPEN_EXPAND;
            return;
        }
        c();
    }

    /* access modifiers changed from: protected */
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f18197l = (TextView) findViewById(t.scroll_down_indicator_unread_counter);
        this.f18198m = (TextView) findViewById(t.scroll_down_indicator_unread_summary);
        this.f18201p = (ImageView) findViewById(t.scroll_down_indicator_background);
    }

    public void setAnnouncer(z7.a aVar) {
        this.f18203r = aVar;
    }

    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f18201p.setOnClickListener(onClickListener);
    }
}

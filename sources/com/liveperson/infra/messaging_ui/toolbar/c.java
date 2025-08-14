package com.liveperson.infra.messaging_ui.toolbar;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.o;
import c0.h;
import com.liveperson.infra.n;
import h8.a;
import m7.b;
import y7.y;

public abstract class c extends Toolbar {

    /* renamed from: a  reason: collision with root package name */
    protected String f18144a;

    /* renamed from: b  reason: collision with root package name */
    protected n f18145b;

    /* renamed from: c  reason: collision with root package name */
    protected boolean f18146c;

    public c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b();
    }

    private void b() {
        Resources resources = getContext().getResources();
        String h10 = b.h(y.lp_accessibility_back_button);
        if (TextUtils.isEmpty(h10)) {
            h10 = resources.getString(h.f8331a);
        }
        setNavigationContentDescription((CharSequence) h10);
    }

    public void a() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt instanceof o) {
                childAt.sendAccessibilityEvent(8);
                return;
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onFinishInflate() {
        super.onFinishInflate();
    }

    public void setAgentName(String str) {
    }

    public void setBrandId(String str) {
        this.f18144a = str;
    }

    public void setConversationsHistoryStateToDisplay(n nVar) {
        this.f18145b = nVar;
    }

    public void setFullImageMode(boolean z10) {
    }

    /* access modifiers changed from: protected */
    public void setTitleAsAccessibilityHeading(View view) {
        if (view != null) {
            a.b(view, true);
        }
    }
}

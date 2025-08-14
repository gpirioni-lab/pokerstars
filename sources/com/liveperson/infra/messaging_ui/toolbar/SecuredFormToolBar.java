package com.liveperson.infra.messaging_ui.toolbar;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import y7.t;

public class SecuredFormToolBar extends c {

    /* renamed from: d  reason: collision with root package name */
    private TextView f18141d;

    public SecuredFormToolBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* access modifiers changed from: protected */
    public void onFinishInflate() {
        super.onFinishInflate();
    }

    public void setAgentName(String str) {
        TextView textView = (TextView) findViewById(t.lpui_toolbar_title);
        this.f18141d = textView;
        setTitleAsAccessibilityHeading(textView);
        this.f18141d.setText(str);
        this.f18141d.sendAccessibilityEvent(8);
    }
}

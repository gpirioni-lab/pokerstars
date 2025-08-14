package com.liveperson.infra.messaging_ui.toolbar;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.Nullable;
import y7.t;

public class CaptionPreviewToolBar extends c {

    /* renamed from: d  reason: collision with root package name */
    private TextView f18134d;

    public CaptionPreviewToolBar(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* access modifiers changed from: protected */
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f18134d = (TextView) findViewById(t.lpui_toolbar_title);
    }

    public void setTitle(CharSequence charSequence) {
        super.setTitle((CharSequence) "");
        TextView textView = (TextView) findViewById(t.lpui_toolbar_title);
        this.f18134d = textView;
        setTitleAsAccessibilityHeading(textView);
        this.f18134d.setText(charSequence);
    }
}

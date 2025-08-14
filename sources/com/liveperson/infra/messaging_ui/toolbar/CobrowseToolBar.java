package com.liveperson.infra.messaging_ui.toolbar;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import y7.t;

@Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\u0010"}, d2 = {"Lcom/liveperson/infra/messaging_ui/toolbar/CobrowseToolBar;", "Lcom/liveperson/infra/messaging_ui/toolbar/c;", "", "agentName", "", "setAgentName", "Landroid/widget/TextView;", "d", "Landroid/widget/TextView;", "toolbarTitle", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "messaging_ui_release"}, k = 1, mv = {1, 6, 0})
public final class CobrowseToolBar extends c {

    /* renamed from: d  reason: collision with root package name */
    private TextView f18135d;

    public CobrowseToolBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void setAgentName(@NotNull String str) {
        TextView textView = (TextView) findViewById(t.lpui_toolbar_title);
        this.f18135d = textView;
        setTitleAsAccessibilityHeading(textView);
        TextView textView2 = this.f18135d;
        if (textView2 != null) {
            textView2.setText(str);
        }
        TextView textView3 = this.f18135d;
        if (textView3 != null) {
            textView3.sendAccessibilityEvent(8);
        }
    }
}

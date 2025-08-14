package com.liveperson.infra.messaging_ui.toolbar;

import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.a;
import b8.o0;
import com.liveperson.infra.n;
import s9.i0;
import y7.q;
import y7.s;
import y7.t;
import y7.v;
import y7.y;

public class ConversationToolBar extends c {

    /* renamed from: d  reason: collision with root package name */
    private TextView f18136d;

    /* renamed from: e  reason: collision with root package name */
    private Button f18137e;

    /* renamed from: f  reason: collision with root package name */
    private TextView f18138f;

    /* renamed from: g  reason: collision with root package name */
    private ImageView f18139g;

    /* renamed from: h  reason: collision with root package name */
    private LinearLayout f18140h;

    public ConversationToolBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void setAgentAvatarURI(String str) {
        if (str == null) {
            this.f18139g.setColorFilter((ColorFilter) null);
            this.f18139g.setImageResource(s.lp_messaging_ui_brand_logo);
        } else if (TextUtils.isEmpty(str)) {
            this.f18139g.setImageResource(s.lp_messaging_ui_ic_agent_avatar);
            this.f18139g.setColorFilter(a.getColor(getContext(), q.agent_avatar_icon_color), PorterDuff.Mode.MULTIPLY);
        } else {
            this.f18139g.setColorFilter((ColorFilter) null);
            this.f18139g.setImageResource(s.lp_messaging_ui_brand_logo);
            i0.a(getContext()).p(str).p().x(new r9.a()).k(this.f18139g);
        }
    }

    public void g() {
        ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(v.lpmessaging_ui_toolbar_avatar_title, (RelativeLayout) findViewById(t.lpmessaging_ui_toolbar_avatar_title_container), true);
        this.f18140h = (LinearLayout) findViewById(t.lpui_avatar_layout);
        TextView textView = (TextView) findViewById(t.lpui_toolbar_title);
        this.f18136d = textView;
        setTitleAsAccessibilityHeading(textView);
        TextView textView2 = (TextView) findViewById(t.lpui_toolbar_typing);
        this.f18138f = textView2;
        textView2.setVisibility(4);
        this.f18139g = (ImageView) findViewById(t.lpui_toolbar_agent_avatar);
    }

    public void h(o0 o0Var) {
        this.f18137e.setText(y.lp_done);
        this.f18137e.setTextColor(getResources().getColor(q.feedback_toolbar_textColor));
        this.f18137e.setOnClickListener(new b(o0Var));
    }

    public void i(boolean z10, o0 o0Var) {
        this.f18138f.setVisibility(4);
        if (z10) {
            setBackgroundColor(getResources().getColor(q.feedback_toolbar_background));
            this.f18139g.setVisibility(0);
            this.f18136d.setVisibility(0);
            this.f18137e.setVisibility(0);
            this.f18137e.setText(y.lp_skip);
            this.f18137e.setTextColor(getResources().getColor(q.feedback_toolbar_textColor));
            this.f18137e.setOnClickListener(new a(o0Var));
            this.f18146c = true;
            return;
        }
        this.f18137e.setVisibility(8);
        this.f18146c = false;
    }

    public void j(String str, String str2) {
        this.f18140h.setVisibility(4);
        if (TextUtils.isEmpty(str)) {
            str = getContext().getString(y.brand_name);
        }
        setAgentName(str);
        setAgentAvatarURI(str2);
        this.f18140h.setVisibility(0);
    }

    /* access modifiers changed from: protected */
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f18137e = (Button) findViewById(t.lpui_toolbar_feedback_action);
    }

    public void setAgentName(String str) {
        this.f18136d.setText(str);
    }

    public void setBrandId(String str) {
        this.f18144a = str;
    }

    public void setFullImageMode(boolean z10) {
        this.f18138f.setVisibility(4);
        if (z10) {
            this.f18139g.setVisibility(8);
            this.f18136d.setVisibility(8);
            this.f18146c = true;
            setBackgroundColor(getResources().getColor(q.lp_transparent));
            return;
        }
        this.f18139g.setVisibility(0);
        this.f18136d.setVisibility(0);
        this.f18146c = false;
        setBackgroundColor(getResources().getColor(q.conversation_toolbar_color));
    }

    public void setIsTyping(boolean z10) {
        TextView textView = this.f18138f;
        if (textView == null) {
            return;
        }
        if (!z10 || this.f18145b == n.CLOSE || this.f18146c) {
            textView.setVisibility(4);
        } else {
            textView.setVisibility(0);
        }
    }

    public void setOnAvatarIconClickListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.f18139g;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
        }
    }
}

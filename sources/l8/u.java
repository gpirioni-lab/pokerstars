package l8;

import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.core.content.a;
import com.google.android.gms.common.internal.ImagesContract;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import gb.d3;
import m7.b;
import n8.d;
import s9.a0;
import s9.i0;
import ta.c;
import y7.p;
import y7.q;
import y7.s;
import y7.t;
import y7.y;

public class u extends p {
    protected String A;

    /* renamed from: s  reason: collision with root package name */
    private CardView f18691s;

    /* renamed from: t  reason: collision with root package name */
    private CardView f18692t;

    /* renamed from: u  reason: collision with root package name */
    private CardView f18693u;

    /* renamed from: v  reason: collision with root package name */
    private ImageView f18694v;

    /* renamed from: w  reason: collision with root package name */
    private ImageView f18695w;

    /* renamed from: x  reason: collision with root package name */
    private TextView f18696x;

    /* renamed from: y  reason: collision with root package name */
    private ImageView f18697y;

    /* renamed from: z  reason: collision with root package name */
    protected ImageView f18698z;

    public u(View view) {
        super(view);
        ImageView imageView = (ImageView) view.findViewById(t.lpui_agent_bubbleAvatar);
        this.f18698z = imageView;
        imageView.setImageResource(s.lp_messaging_ui_ic_agent_avatar);
        this.f18694v = (ImageView) view.findViewById(t.btn_join);
        this.f18695w = (ImageView) view.findViewById(t.btn_reject);
        this.f18692t = (CardView) view.findViewById(t.btn_reject_container);
        this.f18693u = (CardView) view.findViewById(t.btn_join_container);
        this.f18696x = (TextView) view.findViewById(t.message_text);
        this.f18697y = (ImageView) view.findViewById(t.image_icon);
        this.f18691s = (CardView) view.findViewById(t.cardview);
        V();
    }

    private void f0(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f18698z.setImageResource(s.lp_messaging_ui_ic_agent_avatar);
            this.f18698z.setColorFilter(a.getColor(this.itemView.getContext(), q.agent_avatar_icon_color), PorterDuff.Mode.MULTIPLY);
            return;
        }
        this.f18698z.setColorFilter((ColorFilter) null);
        this.f18698z.setImageResource(s.lp_messaging_ui_ic_agent_avatar);
        i0.a(this.f18698z.getContext()).p(str).p().x(new r9.a()).k(this.f18698z);
    }

    private int l0(float f10) {
        return Math.round(TypedValue.applyDimension(1, f10, Resources.getSystem().getDisplayMetrics()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m0(d3 d3Var) {
        Resources resources;
        int i10;
        this.f18694v.setImageDrawable(this.itemView.getResources().getDrawable(s.lp_voice_video_join_call_button_image));
        if (!b.b(p.lp_voice_video_accept_button_render_original_image)) {
            this.f18694v.setColorFilter(a.getColor(this.itemView.getContext(), q.lp_voice_video_accept_button_tint));
        }
        if (this.itemView.getResources().getInteger(y7.u.lp_voice_video_end_call_button_type) != 0) {
            this.f18695w.setImageDrawable(this.itemView.getResources().getDrawable(s.lp_voice_video_end_call_button_image));
            if (!b.b(p.lp_voice_video_decline_button_render_original_image)) {
                this.f18695w.setColorFilter(a.getColor(this.itemView.getContext(), q.lp_voice_video_decline_button_tint));
            }
        }
        if (d3Var.h()) {
            resources = getContext().getResources();
            i10 = y.video_cobrowseActiveCallTooltip;
        } else {
            resources = getContext().getResources();
            i10 = y.voice_cobrowseActiveCallTooltip;
        }
        p0(resources.getString(i10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n0(d3 d3Var, View view) {
        this.f18694v.postDelayed(new t(this, d3Var), 1000);
        Bundle bundle = new Bundle();
        bundle.putString(ImagesContract.URL, d3Var.f25524g);
        bundle.putString("dialogId", d3Var.f25521d);
        bundle.putBoolean("join", true);
        a0.b("BROADCAST_COBROWSE_WEBVIEW", bundle);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void o0(String str, d3 d3Var, View view) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("join", false);
        d3 h10 = c.f28356i.h(str, d3Var.f25521d);
        if (h10 != null) {
            bundle.putString(ImagesContract.URL, h10.f25524g);
            if (h10.f()) {
                bundle.putString("action", "endCall");
            } else {
                bundle.putString("action", "declineCall");
            }
            bundle.putString("dialogId", h10.f25521d);
            a0.b("BROADCAST_COBROWSE_WEBVIEW", bundle);
        }
    }

    private void p0(String str) {
        this.f18696x.setText(str);
    }

    public void Q() {
        String str;
        String string = this.itemView.getContext().getString(y.lp_accessibility_agent);
        String W = W();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(string);
        sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
        if (!TextUtils.isEmpty(this.A)) {
            str = this.A;
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append(": ");
        sb2.append(this.f18696x.getText());
        sb2.append(", ");
        sb2.append(W);
        sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
        sb2.append(this.f26477n);
        C(sb2.toString());
    }

    public void V() {
    }

    public void b0(String str) {
        f0(str);
    }

    public void d0(String str) {
        this.A = str;
    }

    public void m(Bundle bundle, d dVar) {
        super.m(bundle, dVar);
        String string = bundle.getString("EXTRA_AGENT_AVATAR", (String) null);
        if (string != null) {
            b0(string);
            Q();
        }
    }

    public void q0(d3 d3Var, String str) {
        Drawable drawable;
        int i10;
        Resources resources;
        int i11;
        Resources resources2;
        this.f18693u.setCardBackgroundColor(a.getColor(this.itemView.getContext(), q.lp_voice_video_accept_button_background_color));
        this.f18692t.setCardBackgroundColor(a.getColor(this.itemView.getContext(), q.lp_voice_video_decline_button_background_color));
        this.f18691s.setCardBackgroundColor(a.getColor(this.itemView.getContext(), q.lp_voice_video_invitation_bubble_background_color));
        this.f18696x.setTextColor(a.getColor(this.itemView.getContext(), q.lp_voice_video_text_color));
        if (d3Var.d()) {
            this.f18695w.setImageDrawable(this.itemView.getResources().getDrawable(s.lp_voice_video_decline_call_button_image));
            this.f18694v.setImageDrawable(this.itemView.getResources().getDrawable(s.lp_voice_video_accept_call_button_image));
            if (d3Var.h()) {
                resources2 = getContext().getResources();
                i11 = y.video_cobrowseInvitationHeading;
            } else {
                resources2 = getContext().getResources();
                i11 = y.voice_cobrowseInvitationHeading;
            }
            p0(resources2.getString(i11));
        } else if (d3Var.e()) {
            if (d3Var.h()) {
                resources = getContext().getResources();
                i10 = y.video_cobrowseActiveCallTooltip;
            } else {
                resources = getContext().getResources();
                i10 = y.voice_cobrowseActiveCallTooltip;
            }
            p0(resources.getString(i10));
            this.f18694v.setImageDrawable(this.itemView.getResources().getDrawable(s.lp_voice_video_join_call_button_image));
            if (this.itemView.getResources().getInteger(y7.u.lp_voice_video_end_call_button_type) == 0) {
                this.f18695w.setImageDrawable(this.itemView.getResources().getDrawable(s.lp_voice_video_decline_call_button_image));
            } else {
                this.f18695w.setImageDrawable(this.itemView.getResources().getDrawable(s.lp_voice_video_end_call_button_image));
            }
        }
        ImageView imageView = this.f18697y;
        if (d3Var.h()) {
            drawable = this.itemView.getResources().getDrawable(s.lp_video_call_image_icon);
        } else {
            drawable = this.itemView.getResources().getDrawable(s.lp_voice_call_image_icon);
        }
        imageView.setImageDrawable(drawable);
        if (!b.b(p.lp_voice_video_invite_icon_render_original_image)) {
            this.f18697y.setColorFilter(a.getColor(this.itemView.getContext(), q.lp_voice_video_invite_icon_tint));
        }
        if (!b.b(p.lp_voice_video_accept_button_render_original_image)) {
            this.f18694v.setColorFilter(a.getColor(this.itemView.getContext(), q.lp_voice_video_accept_button_tint));
        }
        if (!b.b(p.lp_voice_video_decline_button_render_original_image)) {
            this.f18695w.setColorFilter(a.getColor(this.itemView.getContext(), q.lp_voice_video_decline_button_tint));
        }
        this.f18694v.setOnClickListener(new r(this, d3Var));
        this.f18695w.setOnClickListener(new s(str, d3Var));
    }

    public void r0(boolean z10) {
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        if (!z10) {
            layoutParams.height = 0;
        } else {
            layoutParams.height = l0(200.0f);
        }
        this.itemView.setLayoutParams(layoutParams);
    }

    public void y() {
        super.y();
        V();
    }
}

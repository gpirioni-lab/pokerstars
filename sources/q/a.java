package q;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason;
import d.b;
import e.x;
import n.d;
import n.k;
import r.c;
import r.f;

public class a extends Fragment implements View.OnKeyListener, View.OnFocusChangeListener {
    public TextView I;
    public TextView K;
    public Button L;
    public Button O;
    public Button P;
    public Context Q;
    public p.a R;
    public C0190a S;
    public LinearLayout T;
    public LinearLayout X;
    public LinearLayout Y;
    public TextView Z;

    /* renamed from: a0  reason: collision with root package name */
    public TextView f13582a0;

    /* renamed from: f0  reason: collision with root package name */
    public View f13583f0;

    /* renamed from: g0  reason: collision with root package name */
    public ImageView f13584g0;

    /* renamed from: h0  reason: collision with root package name */
    public ImageView f13585h0;

    /* renamed from: i0  reason: collision with root package name */
    public TextView f13586i0;

    /* renamed from: j0  reason: collision with root package name */
    public TextView f13587j0;

    /* renamed from: k0  reason: collision with root package name */
    public TextView f13588k0;

    /* renamed from: l0  reason: collision with root package name */
    public Button f13589l0;

    /* renamed from: m0  reason: collision with root package name */
    public Button f13590m0;

    /* renamed from: n0  reason: collision with root package name */
    public int f13591n0;

    /* renamed from: o0  reason: collision with root package name */
    public ImageView f13592o0;

    /* renamed from: p0  reason: collision with root package name */
    public LinearLayout f13593p0;

    /* renamed from: q0  reason: collision with root package name */
    public TextView f13594q0;

    /* renamed from: r0  reason: collision with root package name */
    public OTConfiguration f13595r0;

    /* renamed from: q.a$a  reason: collision with other inner class name */
    public interface C0190a {
    }

    public final void A0(@NonNull c cVar, @NonNull TextView textView) {
        textView.setVisibility(cVar.f14004f);
        textView.setTextColor(Color.parseColor(cVar.f14001c));
        new k().l(this.Q, textView, cVar.f14003e);
    }

    @RequiresApi
    public final void B0(boolean z10, f fVar) {
        GradientDrawable b10 = d.b(z10, fVar.f14047k, fVar.f14045i, this.R.a(), this.R.f13262f.f14098e.f14001c, this.f13584g0);
        if (!z10) {
            this.f13584g0.getBackground().setTint(Color.parseColor(this.R.f13262f.f14098e.f14001c));
            this.f13584g0.getDrawable().setTint(Color.parseColor(this.R.a()));
        } else if (!b.c.o(fVar.f14045i) && !b.c.o(fVar.f14046j)) {
            this.f13584g0.getBackground().setTint(Color.parseColor(fVar.f14045i));
            this.f13584g0.getDrawable().setTint(Color.parseColor(fVar.f14046j));
        }
        if (!b.c.o(fVar.f14040d)) {
            this.f13584g0.setBackground(b10);
        }
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        this.Q = getActivity();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0288, code lost:
        if (r14.getPcLogo() != null) goto L_0x02ef;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x02ed, code lost:
        if (r14.getPcLogo() != null) goto L_0x02ef;
     */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0452  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x0499  */
    @androidx.annotation.RequiresApi
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.view.View onCreateView(@androidx.annotation.NonNull android.view.LayoutInflater r13, android.view.ViewGroup r14, android.os.Bundle r15) {
        /*
            r12 = this;
            android.content.Context r15 = r12.Q
            int r0 = fd.e.ot_banner_tvfragment
            b.c r1 = new b.c
            r1.<init>()
            boolean r1 = r1.B(r15)
            r2 = 0
            if (r1 == 0) goto L_0x001b
            androidx.appcompat.view.d r1 = new androidx.appcompat.view.d
            int r3 = fd.g.f25324b
            r1.<init>((android.content.Context) r15, (int) r3)
            android.view.LayoutInflater r13 = r13.cloneInContext(r1)
        L_0x001b:
            android.view.View r13 = r13.inflate(r0, r14, r2)
            int r14 = fd.d.btn_accept_TV
            android.view.View r14 = r13.findViewById(r14)
            android.widget.Button r14 = (android.widget.Button) r14
            r12.L = r14
            int r14 = fd.d.btn_reject_TV
            android.view.View r14 = r13.findViewById(r14)
            android.widget.Button r14 = (android.widget.Button) r14
            r12.O = r14
            int r14 = fd.d.btn_mp_TV
            android.view.View r14 = r13.findViewById(r14)
            android.widget.Button r14 = (android.widget.Button) r14
            r12.P = r14
            int r14 = fd.d.banner_title_tv
            android.view.View r14 = r13.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r12.I = r14
            int r14 = fd.d.banner_desc_tv
            android.view.View r14 = r13.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r12.K = r14
            int r14 = fd.d.banner_tv_layout
            android.view.View r14 = r13.findViewById(r14)
            android.widget.LinearLayout r14 = (android.widget.LinearLayout) r14
            r12.T = r14
            int r14 = fd.d.banner_iab_title_tv
            android.view.View r14 = r13.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r12.Z = r14
            int r14 = fd.d.banner_iab_desc_tv
            android.view.View r14 = r13.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r12.f13582a0 = r14
            int r14 = fd.d.ot_tv_button_divider
            android.view.View r14 = r13.findViewById(r14)
            r12.f13583f0 = r14
            int r14 = fd.d.tv_close_banner
            android.view.View r14 = r13.findViewById(r14)
            android.widget.ImageView r14 = (android.widget.ImageView) r14
            r12.f13584g0 = r14
            int r14 = fd.d.ot_tv_banner_logo
            android.view.View r14 = r13.findViewById(r14)
            android.widget.ImageView r14 = (android.widget.ImageView) r14
            r12.f13585h0 = r14
            int r14 = fd.d.banner_ad_after_desc_tv
            android.view.View r14 = r13.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r12.f13587j0 = r14
            int r14 = fd.d.banner_ad_after_title_tv
            android.view.View r14 = r13.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r12.f13586i0 = r14
            int r14 = fd.d.banner_ad_after_dpd_tv
            android.view.View r14 = r13.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r12.f13588k0 = r14
            int r14 = fd.d.btn_VL_link_TV
            android.view.View r14 = r13.findViewById(r14)
            android.widget.Button r14 = (android.widget.Button) r14
            r12.f13589l0 = r14
            int r14 = fd.d.tv_close_banner_text
            android.view.View r14 = r13.findViewById(r14)
            android.widget.Button r14 = (android.widget.Button) r14
            r12.f13590m0 = r14
            int r14 = fd.d.button_layout_bottom
            android.view.View r14 = r13.findViewById(r14)
            android.widget.LinearLayout r14 = (android.widget.LinearLayout) r14
            r12.X = r14
            int r14 = fd.d.button_layout
            android.view.View r14 = r13.findViewById(r14)
            android.widget.LinearLayout r14 = (android.widget.LinearLayout) r14
            r12.Y = r14
            int r14 = fd.d.tv_qr_code_banner
            android.view.View r14 = r13.findViewById(r14)
            android.widget.LinearLayout r14 = (android.widget.LinearLayout) r14
            r12.f13593p0 = r14
            int r14 = fd.d.qrcode_img_tv_banner
            android.view.View r14 = r13.findViewById(r14)
            android.widget.ImageView r14 = (android.widget.ImageView) r14
            r12.f13592o0 = r14
            int r14 = fd.d.tv_qr_code_text_banner
            android.view.View r14 = r13.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r12.f13594q0 = r14
            android.widget.Button r14 = r12.L
            r14.setOnKeyListener(r12)
            android.widget.Button r14 = r12.O
            r14.setOnKeyListener(r12)
            android.widget.Button r14 = r12.P
            r14.setOnKeyListener(r12)
            android.widget.ImageView r14 = r12.f13584g0
            r14.setOnKeyListener(r12)
            android.widget.Button r14 = r12.f13589l0
            r14.setOnKeyListener(r12)
            android.widget.Button r14 = r12.f13590m0
            r14.setOnKeyListener(r12)
            android.widget.ImageView r14 = r12.f13592o0
            r14.setOnKeyListener(r12)
            android.widget.TextView r14 = r12.f13594q0
            r14.setOnKeyListener(r12)
            android.widget.Button r14 = r12.L
            r14.setOnFocusChangeListener(r12)
            android.widget.Button r14 = r12.O
            r14.setOnFocusChangeListener(r12)
            android.widget.Button r14 = r12.P
            r14.setOnFocusChangeListener(r12)
            android.widget.Button r14 = r12.f13589l0
            r14.setOnFocusChangeListener(r12)
            android.widget.Button r14 = r12.f13590m0
            r14.setOnFocusChangeListener(r12)
            android.widget.ImageView r14 = r12.f13584g0
            r14.setOnFocusChangeListener(r12)
            android.os.Bundle r14 = r12.getArguments()
            if (r14 == 0) goto L_0x0151
            android.os.Bundle r14 = r12.getArguments()
            java.lang.String r15 = "OT_TV_FOCUSED_BTN"
            boolean r14 = r14.containsKey(r15)
            if (r14 == 0) goto L_0x0151
            android.os.Bundle r14 = r12.getArguments()
            int r14 = r14.getInt(r15)
            r12.f13591n0 = r14
        L_0x0151:
            p.a r14 = p.a.h()
            r12.R = r14
            p.b r14 = p.b.a()
            java.lang.String r14 = r14.f13281q
            java.lang.String r15 = "bottom"
            boolean r14 = r14.equalsIgnoreCase(r15)
            r15 = 8
            if (r14 == 0) goto L_0x01a9
            android.widget.LinearLayout r14 = r12.X
            r14.setVisibility(r2)
            android.view.View r14 = r12.f13583f0
            r14.setVisibility(r15)
            android.widget.LinearLayout$LayoutParams r14 = new android.widget.LinearLayout$LayoutParams
            r0 = -1
            r1 = -2
            r14.<init>(r0, r1)
            r0 = 1065353216(0x3f800000, float:1.0)
            r14.weight = r0
            r0 = 20
            r1 = 10
            r14.setMargins(r0, r2, r1, r2)
            r0 = 16
            r14.gravity = r0
            android.widget.LinearLayout r0 = r12.Y
            r0.removeAllViewsInLayout()
            android.widget.LinearLayout r0 = r12.X
            android.widget.Button r1 = r12.L
            r0.addView(r1, r14)
            android.widget.LinearLayout r0 = r12.X
            android.widget.Button r1 = r12.O
            r0.addView(r1, r14)
            android.widget.LinearLayout r0 = r12.X
            android.widget.Button r1 = r12.P
            r0.addView(r1, r14)
            android.widget.LinearLayout r0 = r12.X
            android.widget.Button r1 = r12.f13589l0
            r0.addView(r1, r14)
            goto L_0x01b8
        L_0x01a9:
            android.widget.LinearLayout r14 = r12.X
            r14.setVisibility(r15)
            android.view.View r14 = r12.f13583f0
            r14.setVisibility(r2)
            android.widget.LinearLayout r14 = r12.Y
            r14.setVisibility(r2)
        L_0x01b8:
            p.a r14 = r12.R
            r.u r14 = r14.f13262f
            r.c r14 = r14.f14096c
            android.widget.TextView r0 = r12.I
            r12.A0(r14, r0)
            p.a r14 = r12.R
            r.u r14 = r14.f13262f
            r.c r14 = r14.f14098e
            android.widget.TextView r0 = r12.K
            r12.A0(r14, r0)
            p.a r14 = r12.R
            r.u r14 = r14.f13262f
            r.c r14 = r14.f14097d
            android.widget.TextView r0 = r12.Z
            r12.A0(r14, r0)
            p.a r14 = r12.R
            r.u r14 = r14.f13262f
            r.c r14 = r14.f14099f
            android.widget.TextView r0 = r12.f13582a0
            r12.A0(r14, r0)
            p.a r14 = r12.R
            r.u r0 = r14.f13262f
            r.c r0 = r0.f14100g
            java.lang.String r1 = r0.f14003e
            java.lang.String r14 = r14.f13260d
            boolean r1 = b.c.o(r1)
            if (r1 != 0) goto L_0x0218
            boolean r1 = r0.a()
            if (r1 == 0) goto L_0x0218
            r14.hashCode()
            java.lang.String r1 = "AfterTitle"
            boolean r1 = r14.equals(r1)
            if (r1 != 0) goto L_0x0213
            java.lang.String r1 = "AfterDPD"
            boolean r14 = r14.equals(r1)
            if (r14 != 0) goto L_0x0210
            android.widget.TextView r14 = r12.f13587j0
            goto L_0x0215
        L_0x0210:
            android.widget.TextView r14 = r12.f13588k0
            goto L_0x0215
        L_0x0213:
            android.widget.TextView r14 = r12.f13586i0
        L_0x0215:
            r12.y0(r14, r0)
        L_0x0218:
            p.a r14 = r12.R
            r.u r14 = r14.f13262f
            r.p r14 = r14.f14107n
            boolean r14 = r14.b()
            r0 = 1
            if (r14 == 0) goto L_0x0328
            android.content.Context r14 = r12.Q
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "com.onetrust.otpublishers.headless.preference"
            r1.append(r3)
            java.lang.String r4 = "OTT_DEFAULT_USER"
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            android.content.SharedPreferences r1 = r14.getSharedPreferences(r1, r2)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r3)
            r5.append(r4)
            java.lang.String r5 = r5.toString()
            android.content.SharedPreferences r5 = r14.getSharedPreferences(r5, r2)
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            java.lang.String r7 = r6.toString()
            java.lang.String r8 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r5 = r5.getString(r8, r7)
            boolean r5 = e.x.v(r5, r2)
            java.lang.String r7 = ""
            java.lang.String r9 = "OT_ACTIVE_PROFILE_ID"
            r10 = 0
            if (r5 == 0) goto L_0x0273
            java.lang.String r5 = r1.getString(r9, r7)
            h.f r11 = new h.f
            r11.<init>(r14, r1, r5)
            r14 = 1
            goto L_0x0275
        L_0x0273:
            r11 = r10
            r14 = 0
        L_0x0275:
            if (r14 == 0) goto L_0x0278
            r1 = r11
        L_0x0278:
            java.lang.String r14 = "OTT_LOAD_OFFLINE_DATA"
            boolean r14 = r1.getBoolean(r14, r2)
            if (r14 == 0) goto L_0x028b
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r14 = r12.f13595r0
            if (r14 == 0) goto L_0x0328
            android.graphics.drawable.Drawable r14 = r14.getPcLogo()
            if (r14 == 0) goto L_0x0328
            goto L_0x02ef
        L_0x028b:
            android.content.Context r14 = r12.Q
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r3)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            android.content.SharedPreferences r1 = r14.getSharedPreferences(r1, r2)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r3)
            r5.append(r4)
            java.lang.String r3 = r5.toString()
            android.content.SharedPreferences r3 = r14.getSharedPreferences(r3, r2)
            java.lang.String r4 = r6.toString()
            java.lang.String r3 = r3.getString(r8, r4)
            boolean r3 = e.x.v(r3, r2)
            if (r3 == 0) goto L_0x02cc
            java.lang.String r3 = r1.getString(r9, r7)
            h.f r10 = new h.f
            r10.<init>(r14, r1, r3)
            r14 = 1
            goto L_0x02cd
        L_0x02cc:
            r14 = 0
        L_0x02cd:
            if (r14 == 0) goto L_0x02d0
            r1 = r10
        L_0x02d0:
            java.lang.String r14 = "OTT_OFFLINE_DATA_SET_FLAG"
            boolean r14 = r1.getBoolean(r14, r2)
            if (r14 == 0) goto L_0x02fb
            g.i r14 = new g.i
            r14.<init>()
            android.content.Context r1 = r12.Q
            boolean r14 = r14.a(r1)
            if (r14 != 0) goto L_0x02fb
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r14 = r12.f13595r0
            if (r14 == 0) goto L_0x0328
            android.graphics.drawable.Drawable r14 = r14.getPcLogo()
            if (r14 == 0) goto L_0x0328
        L_0x02ef:
            android.widget.ImageView r14 = r12.f13585h0
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r1 = r12.f13595r0
            android.graphics.drawable.Drawable r1 = r1.getPcLogo()
            r14.setImageDrawable(r1)
            goto L_0x0328
        L_0x02fb:
            com.bumptech.glide.j r14 = com.bumptech.glide.b.v(r12)
            p.a r1 = r12.R
            r.u r1 = r1.f13262f
            r.p r1 = r1.f14107n
            java.lang.String r1 = r1.a()
            com.bumptech.glide.i r14 = r14.o(r1)
            com.bumptech.glide.request.a r14 = r14.j()
            com.bumptech.glide.i r14 = (com.bumptech.glide.i) r14
            r1 = 10000(0x2710, float:1.4013E-41)
            com.bumptech.glide.request.a r14 = r14.c0(r1)
            com.bumptech.glide.i r14 = (com.bumptech.glide.i) r14
            int r1 = fd.c.ic_ot
            com.bumptech.glide.request.a r14 = r14.i(r1)
            com.bumptech.glide.i r14 = (com.bumptech.glide.i) r14
            android.widget.ImageView r1 = r12.f13585h0
            r14.t0(r1)
        L_0x0328:
            android.view.View r14 = r12.f13583f0
            p.a r1 = r12.R
            r.u r1 = r1.f13262f
            r.c r1 = r1.f14098e
            java.lang.String r1 = r1.f14001c
            int r1 = android.graphics.Color.parseColor(r1)
            r14.setBackgroundColor(r1)
            p.a r14 = r12.R
            java.lang.String r14 = r14.a()
            android.widget.LinearLayout r1 = r12.T
            int r3 = android.graphics.Color.parseColor(r14)
            r1.setBackgroundColor(r3)
            android.widget.LinearLayout r1 = r12.X
            int r14 = android.graphics.Color.parseColor(r14)
            r1.setBackgroundColor(r14)
            p.a r14 = r12.R
            r.u r14 = r14.f13262f
            r.f r14 = r14.f14102i
            android.widget.Button r1 = r12.L
            n.d.f(r14, r1)
            p.a r14 = r12.R
            r.u r14 = r14.f13262f
            r.f r14 = r14.f14103j
            android.widget.Button r1 = r12.O
            n.d.f(r14, r1)
            p.a r14 = r12.R
            r.u r14 = r14.f13262f
            r.f r14 = r14.f14104k
            android.widget.Button r1 = r12.P
            n.d.f(r14, r1)
            p.a r14 = r12.R
            r.f r14 = r14.f13263g
            android.widget.Button r1 = r12.f13589l0
            n.d.f(r14, r1)
            p.a r14 = r12.R
            n.a r1 = r14.f13261e
            r.u r14 = r14.f13262f
            r.f r14 = r14.f14102i
            r12.B0(r2, r14)
            android.widget.ImageView r14 = r12.f13584g0
            int r3 = r1.f12422m
            r14.setVisibility(r3)
            java.lang.String r14 = r1.a()
            boolean r14 = b.c.o(r14)
            if (r14 != 0) goto L_0x03bb
            android.widget.Button r14 = r12.f13590m0
            java.lang.String r3 = r1.a()
            r14.setText(r3)
            r.f r14 = r1.f12425p
            java.lang.String r14 = r14.f14044h
            boolean r14 = e.x.v(r14, r2)
            if (r14 == 0) goto L_0x03b2
            r.f r14 = r1.f12425p
            android.widget.Button r3 = r12.f13590m0
            n.d.f(r14, r3)
            goto L_0x03bb
        L_0x03b2:
            java.lang.String r14 = r1.c()
            android.widget.Button r3 = r12.f13590m0
            r12.z0(r14, r3)
        L_0x03bb:
            android.widget.Button r14 = r12.f13590m0
            int r3 = r1.f12426q
            r14.setVisibility(r3)
            p.a r14 = r12.R
            r.u r14 = r14.f13262f
            r.o r14 = r14.f14105l
            java.lang.String r3 = r14.f14065b
            java.lang.String r4 = r14.f14067d     // Catch:{ Exception -> 0x0436 }
            boolean r4 = e.x.v(r4, r2)     // Catch:{ Exception -> 0x0436 }
            if (r4 == 0) goto L_0x0430
            boolean r4 = b.c.o(r3)     // Catch:{ Exception -> 0x0436 }
            if (r4 != 0) goto L_0x0430
            androidx.fragment.app.s r4 = r12.getActivity()     // Catch:{ Exception -> 0x0436 }
            java.lang.String r5 = "OT_BANNER"
            boolean r4 = v.b.i(r4, r5)     // Catch:{ Exception -> 0x0436 }
            if (r4 == 0) goto L_0x0430
            android.widget.LinearLayout r15 = r12.f13593p0     // Catch:{ Exception -> 0x0436 }
            r15.setVisibility(r2)     // Catch:{ Exception -> 0x0436 }
            androidx.fragment.app.s r4 = r12.getActivity()     // Catch:{ Exception -> 0x0436 }
            p.a r15 = r12.R     // Catch:{ Exception -> 0x0436 }
            java.lang.String r5 = r15.a()     // Catch:{ Exception -> 0x0436 }
            p.a r15 = r12.R     // Catch:{ Exception -> 0x0436 }
            r.u r15 = r15.f13262f     // Catch:{ Exception -> 0x0436 }
            r.c r15 = r15.f14098e     // Catch:{ Exception -> 0x0436 }
            java.lang.String r6 = r15.f14001c     // Catch:{ Exception -> 0x0436 }
            android.widget.ImageView r7 = r12.f13592o0     // Catch:{ Exception -> 0x0436 }
            r8 = 0
            e.x.s(r3, r4, r5, r6, r7, r8)     // Catch:{ Exception -> 0x0436 }
            r.c r14 = r14.f14064a     // Catch:{ Exception -> 0x0436 }
            java.lang.String r14 = r14.f14003e     // Catch:{ Exception -> 0x0436 }
            boolean r15 = b.c.o(r14)     // Catch:{ Exception -> 0x0436 }
            if (r15 != 0) goto L_0x0410
            android.widget.TextView r15 = r12.f13594q0     // Catch:{ Exception -> 0x0436 }
            r15.setText(r14)     // Catch:{ Exception -> 0x0436 }
        L_0x0410:
            p.a r14 = r12.R     // Catch:{ Exception -> 0x0436 }
            r.u r14 = r14.f13262f     // Catch:{ Exception -> 0x0436 }
            r.c r14 = r14.f14098e     // Catch:{ Exception -> 0x0436 }
            java.lang.String r14 = r14.f14001c     // Catch:{ Exception -> 0x0436 }
            boolean r14 = b.c.o(r14)     // Catch:{ Exception -> 0x0436 }
            if (r14 != 0) goto L_0x044e
            android.widget.TextView r14 = r12.f13594q0     // Catch:{ Exception -> 0x0436 }
            p.a r15 = r12.R     // Catch:{ Exception -> 0x0436 }
            r.u r15 = r15.f13262f     // Catch:{ Exception -> 0x0436 }
            r.c r15 = r15.f14098e     // Catch:{ Exception -> 0x0436 }
            java.lang.String r15 = r15.f14001c     // Catch:{ Exception -> 0x0436 }
            int r15 = android.graphics.Color.parseColor(r15)     // Catch:{ Exception -> 0x0436 }
            r14.setTextColor(r15)     // Catch:{ Exception -> 0x0436 }
            goto L_0x044e
        L_0x0430:
            android.widget.LinearLayout r14 = r12.f13593p0     // Catch:{ Exception -> 0x0436 }
            r14.setVisibility(r15)     // Catch:{ Exception -> 0x0436 }
            goto L_0x044e
        L_0x0436:
            r14 = move-exception
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            java.lang.String r2 = "setQRCodeIfConfigured() : "
            r15.append(r2)
            r15.append(r14)
            java.lang.String r14 = r15.toString()
            r15 = 6
            java.lang.String r2 = "TV_BANNER"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r15, r2, r14)
        L_0x044e:
            int r14 = r12.f13591n0
            if (r14 != 0) goto L_0x0499
            p.a r14 = r12.R
            r.u r14 = r14.f13262f
            r.f r14 = r14.f14102i
            int r14 = r14.d()
            if (r14 != 0) goto L_0x0464
            android.widget.Button r14 = r12.L
            r14.requestFocus()
            goto L_0x04a7
        L_0x0464:
            p.a r14 = r12.R
            r.u r14 = r14.f13262f
            r.f r14 = r14.f14103j
            int r14 = r14.d()
            if (r14 != 0) goto L_0x0476
            android.widget.Button r14 = r12.O
            r14.requestFocus()
            goto L_0x04a7
        L_0x0476:
            p.a r14 = r12.R
            r.u r14 = r14.f13262f
            r.f r14 = r14.f14104k
            int r14 = r14.d()
            if (r14 != 0) goto L_0x0488
            android.widget.Button r14 = r12.P
            r14.requestFocus()
            goto L_0x04a7
        L_0x0488:
            int r14 = r1.f12422m
            int r15 = r1.f12426q
            if (r14 != 0) goto L_0x0494
            android.widget.ImageView r14 = r12.f13584g0
        L_0x0490:
            r14.requestFocus()
            goto L_0x04a7
        L_0x0494:
            if (r15 != 0) goto L_0x04a7
            android.widget.Button r14 = r12.f13590m0
            goto L_0x0490
        L_0x0499:
            if (r14 != r0) goto L_0x04a1
            android.widget.Button r14 = r12.P
        L_0x049d:
            r14.requestFocus()
            goto L_0x04a7
        L_0x04a1:
            r15 = 2
            if (r14 != r15) goto L_0x04a7
            android.widget.Button r14 = r12.f13589l0
            goto L_0x049d
        L_0x04a7:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: q.a.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }

    @RequiresApi
    public void onFocusChange(View view, boolean z10) {
        if (view.getId() == fd.d.btn_accept_TV) {
            d.l(z10, this.L, this.R.f13262f.f14102i);
        }
        if (view.getId() == fd.d.btn_reject_TV) {
            d.l(z10, this.O, this.R.f13262f.f14103j);
        }
        if (view.getId() == fd.d.btn_mp_TV) {
            d.l(z10, this.P, this.R.f13262f.f14104k);
        }
        if (view.getId() == fd.d.btn_VL_link_TV) {
            d.l(z10, this.f13589l0, this.R.f13263g);
        }
        if (view.getId() == fd.d.tv_close_banner_text) {
            f fVar = this.R.f13261e.f12425p;
            if (x.v(fVar.f14044h, false)) {
                d.l(z10, this.f13590m0, fVar);
            } else {
                Button button = this.f13590m0;
                String c10 = this.R.f13261e.c();
                if (z10) {
                    d.l(true, button, fVar);
                    button.setPaintFlags(button.getPaintFlags() & -9);
                } else {
                    z0(c10, button);
                }
            }
        }
        if (view.getId() == fd.d.tv_close_banner) {
            B0(z10, this.R.f13262f.f14102i);
        }
    }

    public boolean onKey(View view, int i10, KeyEvent keyEvent) {
        boolean z10;
        if (view.getId() == fd.d.btn_accept_TV && d.a(i10, keyEvent) == 21) {
            ((j) this.S).a(11);
        }
        if (view.getId() == fd.d.btn_reject_TV && d.a(i10, keyEvent) == 21) {
            ((j) this.S).a(12);
        }
        boolean z11 = true;
        if (view.getId() == fd.d.btn_mp_TV && d.a(i10, keyEvent) == 21) {
            j jVar = (j) this.S;
            jVar.getClass();
            OTUIDisplayReason oTUIDisplayReason = new OTUIDisplayReason(210, OTUIDisplayReason.getResponseMessage(210));
            b bVar = new b(5);
            bVar.f10794f = oTUIDisplayReason;
            jVar.S.v(bVar, jVar.Q);
            jVar.c();
            jVar.b(1);
        }
        if (view.getId() == fd.d.tv_close_banner && d.a(i10, keyEvent) == 21) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            ((j) this.S).a(13);
        }
        if (!(view.getId() == fd.d.tv_close_banner_text && d.a(i10, keyEvent) == 21)) {
            z11 = false;
        }
        if (z11) {
            ((j) this.S).a(16);
        }
        if (view.getId() == fd.d.btn_VL_link_TV && d.a(i10, keyEvent) == 21) {
            ((j) this.S).a(15);
        }
        return false;
    }

    public final void y0(@NonNull TextView textView, @NonNull c cVar) {
        k kVar = new k();
        textView.setVisibility(0);
        textView.setTextColor(Color.parseColor(cVar.f14001c));
        String str = cVar.f14003e;
        if (str != null) {
            kVar.l(this.Q, textView, str);
        }
    }

    @RequiresApi
    public final void z0(@Nullable String str, @NonNull Button button) {
        if (str != null && !b.c.o(str)) {
            button.setTextColor(Color.parseColor(str));
        }
        button.setPaintFlags(button.getPaintFlags() | 8);
        button.getBackground().setTint(Color.parseColor(this.R.a()));
        button.setElevation(0.0f);
    }
}

package q;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.core.widget.d;
import androidx.fragment.app.Fragment;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import d.b;
import org.json.JSONObject;
import p.c;
import r.f;

public class q extends Fragment implements View.OnKeyListener, View.OnFocusChangeListener {
    public TextView I;
    public TextView K;
    public TextView L;
    public TextView O;
    public TextView P;
    public RelativeLayout Q;
    public CardView R;
    public CardView S;
    public LinearLayout T;
    public LinearLayout X;
    public Context Y;
    public JSONObject Z;

    /* renamed from: a0  reason: collision with root package name */
    public CheckBox f13689a0;

    /* renamed from: f0  reason: collision with root package name */
    public CheckBox f13690f0;

    /* renamed from: g0  reason: collision with root package name */
    public CheckBox f13691g0;

    /* renamed from: h0  reason: collision with root package name */
    public a f13692h0;

    /* renamed from: i0  reason: collision with root package name */
    public c f13693i0;

    /* renamed from: j0  reason: collision with root package name */
    public ScrollView f13694j0;

    /* renamed from: k0  reason: collision with root package name */
    public String f13695k0;

    /* renamed from: l0  reason: collision with root package name */
    public String f13696l0;

    /* renamed from: m0  reason: collision with root package name */
    public d.a f13697m0;

    /* renamed from: n0  reason: collision with root package name */
    public OTPublishersHeadlessSDK f13698n0;

    public interface a {
    }

    public final void A0(String str, String str2) {
        d.d(this.f13691g0, new ColorStateList(new int[][]{new int[]{16842912}, new int[0]}, new int[]{Color.parseColor(str), Color.parseColor(str)}));
        this.L.setTextColor(Color.parseColor(str));
        this.P.setTextColor(Color.parseColor(str));
        this.X.setBackgroundColor(Color.parseColor(str2));
    }

    public void a() {
        if (this.R.getVisibility() == 0) {
            this.R.requestFocus();
            return;
        }
        this.O.setFocusableInTouchMode(true);
        if (!b.c.o(this.O.getText().toString())) {
            this.O.requestFocus();
        }
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.Y = getContext();
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x01d2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.view.View onCreateView(@androidx.annotation.NonNull android.view.LayoutInflater r17, android.view.ViewGroup r18, android.os.Bundle r19) {
        /*
            r16 = this;
            r1 = r16
            r0 = r17
            r2 = r18
            android.content.Context r3 = r1.Y
            int r4 = fd.e.ot_sdk_details_tv_fragment
            b.c r5 = new b.c
            r5.<init>()
            boolean r5 = r5.B(r3)
            r6 = 0
            if (r5 == 0) goto L_0x0021
            androidx.appcompat.view.d r5 = new androidx.appcompat.view.d
            int r7 = fd.g.f25324b
            r5.<init>((android.content.Context) r3, (int) r7)
            android.view.LayoutInflater r0 = r0.cloneInContext(r5)
        L_0x0021:
            android.view.View r0 = r0.inflate(r4, r2, r6)
            r2 = r0
            int r0 = fd.d.sdk_name_tv
            android.view.View r0 = r2.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r1.I = r0
            int r0 = fd.d.sdk_linearLyt_tv
            android.view.View r0 = r2.findViewById(r0)
            android.widget.RelativeLayout r0 = (android.widget.RelativeLayout) r0
            r1.Q = r0
            int r0 = fd.d.tv_sdk_card_consent
            android.view.View r0 = r2.findViewById(r0)
            androidx.cardview.widget.CardView r0 = (androidx.cardview.widget.CardView) r0
            r1.R = r0
            int r0 = fd.d.sdk_consent_lyt
            android.view.View r0 = r2.findViewById(r0)
            android.widget.LinearLayout r0 = (android.widget.LinearLayout) r0
            r1.T = r0
            int r0 = fd.d.sdk_consent_label_tv
            android.view.View r0 = r2.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r1.K = r0
            int r0 = fd.d.tv_sdk_always_active
            android.view.View r0 = r2.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r1.P = r0
            int r0 = fd.d.tv_sdk_consent_cb
            android.view.View r0 = r2.findViewById(r0)
            android.widget.CheckBox r0 = (android.widget.CheckBox) r0
            r1.f13689a0 = r0
            int r0 = fd.d.tv_sdk_on_cb
            android.view.View r0 = r2.findViewById(r0)
            android.widget.CheckBox r0 = (android.widget.CheckBox) r0
            r1.f13690f0 = r0
            int r0 = fd.d.sdk_off_cb
            android.view.View r0 = r2.findViewById(r0)
            android.widget.CheckBox r0 = (android.widget.CheckBox) r0
            r1.f13691g0 = r0
            int r0 = fd.d.tv_sdk_card_off
            android.view.View r0 = r2.findViewById(r0)
            androidx.cardview.widget.CardView r0 = (androidx.cardview.widget.CardView) r0
            r1.S = r0
            int r0 = fd.d.sdk_off_lyt
            android.view.View r0 = r2.findViewById(r0)
            android.widget.LinearLayout r0 = (android.widget.LinearLayout) r0
            r1.X = r0
            int r0 = fd.d.sdk_off_label_tv
            android.view.View r0 = r2.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r1.L = r0
            int r0 = fd.d.sdk_desc_tv
            android.view.View r0 = r2.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r1.O = r0
            int r0 = fd.d.bg_main
            android.view.View r0 = r2.findViewById(r0)
            android.widget.ScrollView r0 = (android.widget.ScrollView) r0
            r1.f13694j0 = r0
            android.widget.TextView r0 = r1.O
            r0.setOnKeyListener(r1)
            androidx.cardview.widget.CardView r0 = r1.R
            r0.setOnKeyListener(r1)
            androidx.cardview.widget.CardView r0 = r1.S
            r0.setOnKeyListener(r1)
            androidx.cardview.widget.CardView r0 = r1.R
            r0.setOnFocusChangeListener(r1)
            androidx.cardview.widget.CardView r0 = r1.S
            r0.setOnFocusChangeListener(r1)
            p.c r0 = p.c.o()
            r1.f13693i0 = r0
            org.json.JSONObject r0 = r1.Z
            java.lang.String r3 = "SdkId"
            java.lang.String r0 = r0.optString(r3)
            r1.f13696l0 = r0
            p.b r3 = p.b.a()
            androidx.cardview.widget.CardView r0 = r1.S
            r4 = 8
            r0.setVisibility(r4)
            androidx.cardview.widget.CardView r0 = r1.R
            r0.setVisibility(r4)
            p.c r0 = r1.f13693i0
            r.x r0 = r0.f13298k
            java.lang.String r0 = r0.f14134h
            boolean r5 = e.x.v(r0, r6)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r7 = "setToggleVisibility: "
            r0.append(r7)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            r7 = 3
            java.lang.String r8 = "TVSDKList"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r7, r8, r0)
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r0 = r1.f13698n0
            java.lang.String r9 = r1.f13696l0
            int r0 = r0.getConsentStatusForSDKId(r9)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "setToggleVisibility: status "
            r9.append(r10)
            r9.append(r0)
            java.lang.String r10 = ": sdkId "
            r9.append(r10)
            java.lang.String r10 = r1.f13696l0
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r7, r8, r9)
            r9 = 1
            if (r0 != r9) goto L_0x0137
            r10 = 1
            goto L_0x0138
        L_0x0137:
            r10 = 0
        L_0x0138:
            p.d.d()
            android.content.Context r0 = r16.requireContext()
            java.lang.String r11 = r1.f13696l0
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r14 = "com.onetrust.otpublishers.headless.preference"
            r13.append(r14)
            java.lang.String r15 = "OTT_DEFAULT_USER"
            r13.append(r15)
            java.lang.String r13 = r13.toString()
            android.content.SharedPreferences r13 = r0.getSharedPreferences(r13, r6)
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r12.append(r14)
            r12.append(r15)
            java.lang.String r12 = r12.toString()
            android.content.SharedPreferences r12 = r0.getSharedPreferences(r12, r6)
            java.lang.Boolean r14 = java.lang.Boolean.FALSE
            java.lang.String r14 = r14.toString()
            java.lang.String r15 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r12 = r12.getString(r15, r14)
            boolean r12 = e.x.v(r12, r6)
            java.lang.String r14 = ""
            if (r12 == 0) goto L_0x018d
            java.lang.String r12 = "OT_ACTIVE_PROFILE_ID"
            java.lang.String r12 = r13.getString(r12, r14)
            h.f r15 = new h.f
            r15.<init>(r0, r13, r12)
            r12 = r15
            r0 = 1
            goto L_0x018f
        L_0x018d:
            r0 = 0
            r12 = 0
        L_0x018f:
            if (r0 == 0) goto L_0x0192
            r13 = r12
        L_0x0192:
            java.lang.String r0 = "OT_INTERNAL_SDK_STATUS_MAP"
            java.lang.String r0 = r13.getString(r0, r14)
            boolean r12 = r0.isEmpty()
            if (r12 != 0) goto L_0x01cf
            boolean r12 = b.c.o(r11)
            if (r12 != 0) goto L_0x01cf
            org.json.JSONObject r12 = new org.json.JSONObject     // Catch:{ JSONException -> 0x01b8 }
            r12.<init>(r0)     // Catch:{ JSONException -> 0x01b8 }
            boolean r0 = r12.has(r11)     // Catch:{ JSONException -> 0x01b8 }
            if (r0 == 0) goto L_0x01cf
            int r0 = r12.getInt(r11)     // Catch:{ JSONException -> 0x01b8 }
            r11 = 2
            if (r0 != r11) goto L_0x01cf
            r0 = 1
            goto L_0x01d0
        L_0x01b8:
            r0 = move-exception
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = "isAlwaysActiveSDK: "
            r11.append(r12)
            r11.append(r0)
            java.lang.String r0 = r11.toString()
            java.lang.String r11 = "TVDataUtils"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r7, r11, r0)
        L_0x01cf:
            r0 = 0
        L_0x01d0:
            if (r5 == 0) goto L_0x02ae
            if (r0 == 0) goto L_0x0225
            p.c r0 = r1.f13693i0
            java.lang.String r0 = r0.b()
            p.c r3 = r1.f13693i0
            boolean r3 = r3.t()
            if (r3 == 0) goto L_0x01ff
            androidx.cardview.widget.CardView r3 = r1.R
            r3.setVisibility(r6)
            android.widget.CheckBox r3 = r1.f13689a0
            r3.setVisibility(r4)
            android.widget.TextView r3 = r1.K
            p.c r5 = r1.f13693i0
            java.lang.String r5 = r5.c(r9)
            r3.setText(r5)
            android.widget.TextView r3 = r1.P
            r3.setVisibility(r6)
            android.widget.TextView r3 = r1.P
            goto L_0x0210
        L_0x01ff:
            androidx.cardview.widget.CardView r3 = r1.R
            r3.setVisibility(r6)
            androidx.cardview.widget.CardView r3 = r1.S
            r3.setVisibility(r4)
            android.widget.CheckBox r3 = r1.f13689a0
            r3.setVisibility(r4)
            android.widget.TextView r3 = r1.K
        L_0x0210:
            r3.setText(r0)
            android.widget.CheckBox r3 = r1.f13690f0
            r3.setVisibility(r4)
            boolean r0 = b.c.o(r0)
            if (r0 == 0) goto L_0x02ae
            androidx.cardview.widget.CardView r0 = r1.R
            r0.setVisibility(r4)
            goto L_0x02ae
        L_0x0225:
            p.c r0 = r1.f13693i0
            boolean r0 = r0.t()
            if (r0 == 0) goto L_0x0243
            android.widget.CheckBox r0 = r1.f13690f0
            r0.setVisibility(r4)
            androidx.cardview.widget.CardView r0 = r1.R
            r0.setVisibility(r6)
            android.widget.TextView r0 = r1.K
            p.c r3 = r1.f13693i0
            java.lang.String r3 = r3.c(r9)
            r0.setText(r3)
            goto L_0x0260
        L_0x0243:
            androidx.cardview.widget.CardView r0 = r1.R
            r0.setVisibility(r6)
            androidx.cardview.widget.CardView r0 = r1.S
            r0.setVisibility(r6)
            android.widget.CheckBox r0 = r1.f13689a0
            r0.setVisibility(r4)
            android.widget.TextView r0 = r1.K
            java.lang.String r4 = r3.f13266b
            r0.setText(r4)
            android.widget.TextView r0 = r1.L
            java.lang.String r3 = r3.f13267c
            r0.setText(r3)
        L_0x0260:
            java.lang.String r0 = r1.f13696l0
            boolean r0 = b.c.o(r0)
            if (r0 == 0) goto L_0x026e
            java.lang.String r0 = "setSavedStatus: empty sdkId"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r7, r8, r0)
            goto L_0x02ae
        L_0x026e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r3 = "setSavedStatus: SDK- "
            r0.append(r3)
            java.lang.String r3 = r1.f13696l0
            r0.append(r3)
            java.lang.String r3 = ", status- "
            r0.append(r3)
            r0.append(r10)
            java.lang.String r0 = r0.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r7, r8, r0)
            p.c r0 = r1.f13693i0
            boolean r0 = r0.t()
            if (r0 == 0) goto L_0x029a
            android.widget.CheckBox r0 = r1.f13689a0
            r0.setChecked(r10)
            goto L_0x02ae
        L_0x029a:
            if (r10 == 0) goto L_0x02a4
            android.widget.CheckBox r0 = r1.f13690f0
            r0.setChecked(r9)
            android.widget.CheckBox r0 = r1.f13691g0
            goto L_0x02ab
        L_0x02a4:
            android.widget.CheckBox r0 = r1.f13691g0
            r0.setChecked(r9)
            android.widget.CheckBox r0 = r1.f13690f0
        L_0x02ab:
            r0.setChecked(r6)
        L_0x02ae:
            android.widget.ScrollView r0 = r1.f13694j0
            r0.setSmoothScrollingEnabled(r9)
            n.k r0 = new n.k
            r0.<init>()
            android.content.Context r3 = r16.requireContext()
            android.widget.TextView r4 = r1.I
            org.json.JSONObject r5 = r1.Z
            java.lang.String r6 = "Name"
            java.lang.String r5 = r5.optString(r6)
            r0.l(r3, r4, r5)
            org.json.JSONObject r3 = r1.Z
            java.lang.String r4 = "Description"
            java.lang.String r3 = r3.optString(r4)
            boolean r4 = b.c.o(r3)
            if (r4 != 0) goto L_0x02e8
            java.lang.String r4 = "null"
            boolean r4 = r4.equalsIgnoreCase(r3)
            if (r4 != 0) goto L_0x02e8
            android.content.Context r4 = r16.requireContext()
            android.widget.TextView r5 = r1.O
            r0.l(r4, r5, r3)
        L_0x02e8:
            p.c r0 = r1.f13693i0
            java.lang.String r0 = r0.k()
            n.d r3 = new n.d
            r3.<init>()
            java.lang.String r3 = r3.c(r0)
            r1.f13695k0 = r3
            p.c r3 = r1.f13693i0
            java.lang.String r3 = r3.r()
            android.widget.TextView r4 = r1.I
            int r5 = android.graphics.Color.parseColor(r3)
            r4.setTextColor(r5)
            android.widget.TextView r4 = r1.O
            int r5 = android.graphics.Color.parseColor(r3)
            r4.setTextColor(r5)
            android.widget.TextView r4 = r1.P
            int r5 = android.graphics.Color.parseColor(r3)
            r4.setTextColor(r5)
            android.widget.RelativeLayout r4 = r1.Q
            int r0 = android.graphics.Color.parseColor(r0)
            r4.setBackgroundColor(r0)
            java.lang.String r0 = r1.f13695k0
            r1.y0(r3, r0)
            java.lang.String r0 = r1.f13695k0
            r1.A0(r3, r0)
            androidx.cardview.widget.CardView r0 = r1.R
            r3 = 1065353216(0x3f800000, float:1.0)
            r0.setCardElevation(r3)
            androidx.cardview.widget.CardView r0 = r1.S
            r0.setCardElevation(r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: q.q.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }

    public void onFocusChange(View view, boolean z10) {
        if (view.getId() == fd.d.tv_sdk_card_consent) {
            if (z10) {
                f fVar = this.f13693i0.f13298k.f14151y;
                y0(fVar.f14046j, fVar.f14045i);
                this.R.setCardElevation(6.0f);
            } else {
                y0(this.f13693i0.r(), this.f13695k0);
                this.R.setCardElevation(1.0f);
            }
        }
        if (view.getId() != fd.d.tv_sdk_card_off) {
            return;
        }
        if (z10) {
            f fVar2 = this.f13693i0.f13298k.f14151y;
            A0(fVar2.f14046j, fVar2.f14045i);
            this.S.setCardElevation(6.0f);
            return;
        }
        A0(this.f13693i0.r(), this.f13695k0);
        this.S.setCardElevation(1.0f);
    }

    public boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (i10 == 4 && keyEvent.getAction() == 1) {
            ((t) this.f13692h0).a(23);
        }
        if (n.d.a(i10, keyEvent) == 24) {
            ((t) this.f13692h0).a(24);
        }
        if (!this.f13693i0.t()) {
            if (view.getId() == fd.d.tv_sdk_card_consent && n.d.a(i10, keyEvent) == 21) {
                if (!this.f13690f0.isChecked()) {
                    z0(true);
                    this.f13690f0.setChecked(true);
                    this.f13691g0.setChecked(false);
                }
            } else if (view.getId() == fd.d.tv_sdk_card_off && n.d.a(i10, keyEvent) == 21 && !this.f13691g0.isChecked()) {
                z0(false);
                this.f13690f0.setChecked(false);
                this.f13691g0.setChecked(true);
            }
        } else if (view.getId() == fd.d.tv_sdk_card_consent && n.d.a(i10, keyEvent) == 21) {
            boolean z10 = !this.f13689a0.isChecked();
            this.f13689a0.setChecked(z10);
            z0(z10);
        }
        return false;
    }

    public final void y0(String str, String str2) {
        int[][] iArr = {new int[]{16842912}, new int[0]};
        int[] iArr2 = {Color.parseColor(str), Color.parseColor(str)};
        d.d(this.f13689a0, new ColorStateList(iArr, iArr2));
        d.d(this.f13690f0, new ColorStateList(iArr, iArr2));
        this.K.setTextColor(Color.parseColor(str));
        this.P.setTextColor(Color.parseColor(str));
        this.T.setBackgroundColor(Color.parseColor(str2));
    }

    public final void z0(boolean z10) {
        this.f13698n0.updateSDKConsentStatus(this.f13696l0, z10);
        String str = this.f13696l0;
        b bVar = new b(24);
        bVar.f10790b = str;
        bVar.f10791c = z10 ? 1 : 0;
        d.a aVar = this.f13697m0;
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }
}

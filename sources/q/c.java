package q;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.core.widget.d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import d.b;
import fd.g;
import org.json.JSONObject;
import p.e;
import r.f;

public class c extends Fragment implements View.OnKeyListener, View.OnFocusChangeListener {
    public TextView I;
    public TextView K;
    public TextView L;
    public RelativeLayout O;
    public CardView P;
    public LinearLayout Q;
    public LinearLayout R;
    public Context S;
    public OTPublishersHeadlessSDK T;
    public JSONObject X;
    public a Y;
    public p.c Z;

    /* renamed from: a0  reason: collision with root package name */
    public CheckBox f13598a0;

    /* renamed from: f0  reason: collision with root package name */
    public d.a f13599f0;

    /* renamed from: g0  reason: collision with root package name */
    public boolean f13600g0 = true;

    /* renamed from: h0  reason: collision with root package name */
    public ScrollView f13601h0;

    /* renamed from: i0  reason: collision with root package name */
    public String f13602i0;

    /* renamed from: j0  reason: collision with root package name */
    public e f13603j0;

    public interface a {
    }

    /* access modifiers changed from: private */
    public void A0(CompoundButton compoundButton, boolean z10) {
        String trim = this.X.optString(TtmlNode.ATTR_ID).trim();
        this.T.updateVendorConsent(OTVendorListMode.GOOGLE, trim, z10);
        if (this.f13600g0) {
            b bVar = new b(15);
            bVar.f10790b = trim;
            bVar.f10791c = z10 ? 1 : 0;
            d.a aVar = this.f13599f0;
            if (aVar != null) {
                aVar.a(bVar);
            } else {
                OTLogger.a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
            }
        }
        ((e0) this.Y).getClass();
    }

    public final void B0(String str, String str2) {
        d.d(this.f13598a0, new ColorStateList(new int[][]{new int[]{16842912}, new int[0]}, new int[]{Color.parseColor(str), Color.parseColor(str)}));
        this.L.setTextColor(Color.parseColor(str));
        this.Q.setBackgroundColor(Color.parseColor(str2));
    }

    public void a() {
        TextView textView = this.K;
        if (textView == null || b.c.o(textView.getText().toString())) {
            CardView cardView = this.P;
            if (cardView != null) {
                cardView.requestFocus();
                return;
            }
            return;
        }
        this.K.requestFocus();
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.S = getContext();
    }

    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = this.S;
        int i10 = fd.e.ot_vendor_details_tv_fragment;
        boolean z10 = false;
        if (new b.c().B(context)) {
            layoutInflater = layoutInflater.cloneInContext(new androidx.appcompat.view.d(context, g.f25324b));
        }
        View inflate = layoutInflater.inflate(i10, viewGroup, false);
        this.f13603j0 = e.b();
        z0(inflate);
        this.R.setVisibility(8);
        this.f13603j0.c(this.X, OTVendorListMode.GOOGLE);
        this.Z = p.c.o();
        this.f13601h0.setSmoothScrollingEnabled(true);
        this.I.setText(this.f13603j0.f13316c);
        this.K.setText(this.f13603j0.f13319f);
        this.L.setText(this.Z.c(false));
        this.P.setVisibility(0);
        this.f13600g0 = false;
        int optInt = this.X.optInt(OTVendorUtils.CONSENT_TYPE);
        CheckBox checkBox = this.f13598a0;
        if (optInt == 1) {
            z10 = true;
        }
        checkBox.setChecked(z10);
        this.f13602i0 = new n.d().c(this.Z.k());
        String r10 = this.Z.r();
        this.I.setTextColor(Color.parseColor(r10));
        this.K.setTextColor(Color.parseColor(r10));
        this.O.setBackgroundColor(Color.parseColor(this.Z.k()));
        this.P.setCardElevation(1.0f);
        B0(r10, this.f13602i0);
        return inflate;
    }

    public void onFocusChange(View view, boolean z10) {
        String str;
        TextView textView;
        float f10;
        CardView cardView;
        if (view.getId() == fd.d.tv_vd_card_consent) {
            if (z10) {
                f fVar = this.Z.f13298k.f14151y;
                B0(fVar.f14046j, fVar.f14045i);
                cardView = this.P;
                f10 = 6.0f;
            } else {
                B0(this.Z.r(), this.f13602i0);
                cardView = this.P;
                f10 = 1.0f;
            }
            cardView.setCardElevation(f10);
        }
        if (view.getId() == fd.d.vendors_privacy_notice_tv) {
            if (z10) {
                this.K.setBackgroundColor(Color.parseColor(this.Z.f13298k.f14151y.f14045i));
                textView = this.K;
                str = this.Z.f13298k.f14151y.f14046j;
            } else {
                this.K.setBackgroundColor(Color.parseColor(this.f13602i0));
                textView = this.K;
                str = this.Z.r();
            }
            textView.setTextColor(Color.parseColor(str));
        }
    }

    public boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (view.getId() == fd.d.tv_vd_card_consent && n.d.a(i10, keyEvent) == 21) {
            this.f13600g0 = true;
            CheckBox checkBox = this.f13598a0;
            checkBox.setChecked(!checkBox.isChecked());
        }
        if (view.getId() == fd.d.vendors_privacy_notice_tv && n.d.a(i10, keyEvent) == 21) {
            n.d dVar = new n.d();
            s activity = getActivity();
            e eVar = this.f13603j0;
            dVar.d(activity, eVar.f13317d, eVar.f13319f, this.Z.f13298k.f14151y);
        }
        if (i10 == 4 && keyEvent.getAction() == 1) {
            ((e0) this.Y).a(23);
        }
        if (n.d.a(i10, keyEvent) != 24) {
            return false;
        }
        ((e0) this.Y).a(24);
        return true;
    }

    public final void z0(@NonNull View view) {
        this.I = (TextView) view.findViewById(fd.d.vendor_name_tv);
        this.K = (TextView) view.findViewById(fd.d.vendors_privacy_notice_tv);
        this.O = (RelativeLayout) view.findViewById(fd.d.vd_linearLyt_tv);
        this.P = (CardView) view.findViewById(fd.d.tv_vd_card_consent);
        this.Q = (LinearLayout) view.findViewById(fd.d.vd_consent_lyt);
        this.R = (LinearLayout) view.findViewById(fd.d.vd_li_lyt);
        this.L = (TextView) view.findViewById(fd.d.vd_consent_label_tv);
        this.f13598a0 = (CheckBox) view.findViewById(fd.d.tv_vd_consent_cb);
        this.f13601h0 = (ScrollView) view.findViewById(fd.d.bg_main);
        this.f13598a0.setOnCheckedChangeListener(new b(this));
        this.P.setOnKeyListener(this);
        this.P.setOnFocusChangeListener(this);
        this.K.setOnKeyListener(this);
        this.K.setOnFocusChangeListener(this);
    }
}

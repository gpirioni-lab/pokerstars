package u;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.s;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import b.c;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import e.c0;
import fd.d;
import fd.e;
import fd.f;
import fd.g;
import l.a;
import n.k;
import org.json.JSONException;
import org.json.JSONObject;
import r.a0;
import r.b0;
import r.m;
import r.x;
import v.b;

public class j1 extends BottomSheetDialogFragment implements View.OnClickListener, a {
    public RelativeLayout I;
    public TextView K;
    public TextView L;
    public TextView O;
    public View P;
    public View Q;
    public Button R;
    public RecyclerView S;
    public BottomSheetDialog T;
    public ImageView X;
    public TextView Y;
    public Context Z;

    /* renamed from: a0  reason: collision with root package name */
    public OTPublishersHeadlessSDK f15196a0;

    /* renamed from: f0  reason: collision with root package name */
    public JSONObject f15197f0;

    /* renamed from: g0  reason: collision with root package name */
    public a0 f15198g0;

    /* renamed from: h0  reason: collision with root package name */
    public x f15199h0;

    /* renamed from: i0  reason: collision with root package name */
    public k f15200i0;

    /* renamed from: j0  reason: collision with root package name */
    public c0 f15201j0;

    /* access modifiers changed from: private */
    public /* synthetic */ void C0(DialogInterface dialogInterface) {
        this.T = (BottomSheetDialog) dialogInterface;
        this.f15200i0.n(getActivity(), this.T);
        this.T.setCancelable(false);
        this.T.setCanceledOnTouchOutside(false);
        this.T.setOnKeyListener(new i1(this));
    }

    /* access modifiers changed from: private */
    public boolean F0(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        if (i10 == 4 && keyEvent.getAction() == 1) {
            dismiss();
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G0(View view) {
        dismiss();
    }

    @NonNull
    public final String B0(@Nullable String str, String str2) {
        return (str == null || c.o(str)) ? this.f15197f0.optString(str2) : str;
    }

    public final void D0(@NonNull View view) {
        RecyclerView recyclerView = (RecyclerView) view.findViewById(d.consent_preferences_list);
        this.S = recyclerView;
        recyclerView.setHasFixedSize(true);
        this.S.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.O = (TextView) view.findViewById(d.f25322d5);
        this.R = (Button) view.findViewById(d.btn_save_consent_preferences);
        this.L = (TextView) view.findViewById(d.consent_preferences_title);
        this.K = (TextView) view.findViewById(d.consent_preferences_description);
        this.X = (ImageView) view.findViewById(d.close_cp);
        this.P = view.findViewById(d.header_rv_divider);
        this.Q = view.findViewById(d.pc_title_divider);
        this.X.setOnClickListener(new h1(this));
        this.Y = (TextView) view.findViewById(d.view_powered_by_logo);
        this.I = (RelativeLayout) view.findViewById(d.uc_purpose_layout);
    }

    public final void E0(@NonNull r.c cVar, @NonNull TextView textView) {
        textView.setTextColor(Color.parseColor(B0(cVar.f14001c, "PcTextColor")));
        if (!c.o(cVar.f13999a.f14060b)) {
            textView.setTextSize(Float.parseFloat(cVar.f13999a.f14060b));
        }
    }

    public void a(int i10) {
        if (i10 == 1) {
            dismiss();
        }
    }

    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == d.btn_save_consent_preferences) {
            this.f15196a0.saveConsent(OTConsentInteractionType.UC_PC_CONFIRM);
            dismiss();
        } else if (id2 == d.close_cp) {
            dismiss();
        }
    }

    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f15200i0.n(getActivity(), this.T);
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        Context applicationContext = getContext().getApplicationContext();
        if (applicationContext != null && this.f15196a0 == null) {
            this.f15196a0 = new OTPublishersHeadlessSDK(applicationContext);
        }
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f15196a0;
        if (oTPublishersHeadlessSDK != null) {
            this.f15201j0 = oTPublishersHeadlessSDK.getUcpHandler();
        }
        this.f15200i0 = new k();
        s activity = getActivity();
        if (b.i(activity, OTFragmentTags.OT_UC_PURPOSES_FRAGMENT_TAG)) {
            SharedPreferences sharedPreferences = activity.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OT_SDK_APP_CONFIGURATION", 0);
            String str = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            String string = sharedPreferences.getString("OT_UX_SDK_THEME", str);
            if (c.o(string)) {
                string = str;
            }
            if (!string.equals(OTThemeConstants.OT_SDK_UI_THEME)) {
                String string2 = activity.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OT_SDK_APP_CONFIGURATION", 0).getString("OT_UX_SDK_THEME", str);
                if (!c.o(string2)) {
                    str = string2;
                }
                if (!str.equals(OTThemeConstants.OT_THEME_APP_COMPACT_LIGHT_NO_ACTION_BAR_LANDSCAPE_FULL_SCREEN)) {
                    return;
                }
            }
            OTLogger.a(3, "OneTrust", "set theme to OT defined theme ");
            setStyle(0, g.OTSDKTheme);
        }
    }

    @RequiresApi
    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        onCreateDialog.setOnShowListener(new g1(this));
        return onCreateDialog;
    }

    @RequiresApi
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10;
        int i11;
        String str;
        String str2;
        Context context = getContext();
        this.Z = context;
        int i12 = e.fragment_ot_uc_purposes;
        int i13 = 0;
        if (new c().B(context)) {
            layoutInflater = layoutInflater.cloneInContext(new androidx.appcompat.view.d(context, g.f25324b));
        }
        View inflate = layoutInflater.inflate(i12, viewGroup, false);
        int b10 = k.b(this.Z, (OTConfiguration) null);
        D0(inflate);
        this.R.setOnClickListener(this);
        this.X.setOnClickListener(this);
        Context context2 = this.Z;
        try {
            this.f15197f0 = this.f15196a0.getPreferenceCenterData();
        } catch (JSONException e10) {
            OTLogger.a(6, "OTUCPurposesFragment", "Error in PC data initialization. Error msg = " + e10.getMessage());
        }
        try {
            b0 b0Var = new b0(context2);
            this.f15198g0 = b0Var.c(this.f15201j0, b10);
            this.f15199h0 = b0Var.b(b10);
        } catch (JSONException e11) {
            OTLogger.a(6, "OTUCPurposesFragment", "Error in ui property object, error message = " + e11.getMessage());
        }
        a0 a0Var = this.f15198g0;
        if (!(a0Var == null || this.f15199h0 == null)) {
            this.O.setText(a0Var.f13986c);
            this.I.setBackgroundColor(Color.parseColor(B0(this.f15199h0.f14127a, "PcBackgroundColor")));
            r.c cVar = this.f15198g0.f13988e;
            r.c cVar2 = this.f15199h0.f14137k;
            this.O.setTextColor(Color.parseColor(B0(cVar2.f14001c, "PcTextColor")));
            E0(cVar2, this.L);
            TextView textView = this.L;
            if (cVar.a()) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            textView.setVisibility(i10);
            this.f15200i0.l(this.Z, this.L, cVar.f14003e);
            r.c cVar3 = this.f15198g0.f13989f;
            r.c cVar4 = this.f15199h0.f14138l;
            E0(cVar4, this.K);
            TextView textView2 = this.K;
            if (cVar3.a()) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            textView2.setVisibility(i11);
            this.f15200i0.l(this.Z, this.K, cVar3.f14003e);
            TextView textView3 = this.Y;
            if (!this.f15198g0.f13987d) {
                i13 = 8;
            }
            textView3.setVisibility(i13);
            E0(cVar4, this.Y);
            this.Y.setText(requireContext().getString(f.ot_powered_by_one_trust));
            if (this.f15198g0.f13991h.size() == 0) {
                this.P.setVisibility(8);
            }
            String str3 = this.f15199h0.f14128b;
            if (!c.o(str3)) {
                this.P.setBackgroundColor(Color.parseColor(str3));
                this.Q.setBackgroundColor(Color.parseColor(str3));
            }
            this.S.setAdapter(new s.x(this.Z, this.f15198g0, this.f15199h0, this.f15197f0.optString("PcTextColor"), this, this.f15201j0, (OTConfiguration) null));
            r.f fVar = this.f15198g0.f13990g;
            r.f fVar2 = this.f15199h0.f14151y;
            Button button = this.R;
            button.setText(fVar2.a());
            m mVar = fVar2.f14037a;
            if (!c.o(mVar.f14060b)) {
                button.setTextSize(Float.parseFloat(mVar.f14060b));
            }
            if (!c.o(fVar2.c())) {
                str = fVar2.c();
            } else {
                str = this.f15197f0.optString("PcButtonTextColor");
            }
            button.setTextColor(Color.parseColor(str));
            if (!c.o(fVar2.f14038b)) {
                str2 = fVar2.f14038b;
            } else {
                str2 = this.f15197f0.optString("PcButtonColor");
            }
            k.k(this.Z, button, fVar2, str2, fVar2.f14040d);
            this.R.setText(fVar.a());
            String str4 = this.f15199h0.f14152z.f14054e;
            if (c.o(str4)) {
                str4 = B0(this.f15199h0.f14138l.f14001c, "PcTextColor");
            }
            this.X.setColorFilter(Color.parseColor(str4));
        }
        return inflate;
    }

    public void onDestroyView() {
        super.onDestroyView();
    }
}

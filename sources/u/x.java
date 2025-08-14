package u;

import android.annotation.SuppressLint;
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
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.view.n0;
import androidx.fragment.app.s;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import fd.d;
import fd.e;
import fd.g;
import n.a;
import n.k;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r.b0;
import r.c0;
import v.b;
import v.c;

public class x extends BottomSheetDialogFragment implements View.OnClickListener {
    public TextView I;
    public TextView K;
    public RecyclerView L;
    public BottomSheetDialog O;
    public ImageView P;
    public Context Q;
    public OTPublishersHeadlessSDK R;
    public RelativeLayout S;
    public RelativeLayout T;
    public LinearLayout X;
    public c0 Y;
    public OTConfiguration Z;

    /* renamed from: a0  reason: collision with root package name */
    public k f15310a0;

    /* renamed from: f0  reason: collision with root package name */
    public String f15311f0;

    /* renamed from: g0  reason: collision with root package name */
    public c f15312g0;

    /* renamed from: h0  reason: collision with root package name */
    public JSONObject f15313h0;

    /* access modifiers changed from: private */
    public void A0(DialogInterface dialogInterface) {
        this.O = (BottomSheetDialog) dialogInterface;
        this.f15310a0.n(getActivity(), this.O);
        this.O.setCancelable(false);
        BottomSheetDialog bottomSheetDialog = this.O;
        if (bottomSheetDialog != null) {
            bottomSheetDialog.setTitle((CharSequence) this.f15312g0.N);
            this.O.setOnKeyListener(new w(this));
        }
    }

    /* access modifiers changed from: private */
    public boolean D0(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        if (!b.g(i10, keyEvent)) {
            return false;
        }
        dismiss();
        return false;
    }

    @RequiresApi
    @SuppressLint({"WrongConstant"})
    public final void B0(a aVar, TextView textView) {
        textView.setTextColor(Color.parseColor(aVar.c()));
        k.t(textView, aVar.f12423n);
        if (!b.c.o(aVar.f12424o)) {
            textView.setTextSize(Float.parseFloat(aVar.f12424o));
        }
        this.f15310a0.u(textView, aVar.f14037a, this.Z);
    }

    @RequiresApi
    public final void C0(@NonNull JSONObject jSONObject) {
        JSONArray jSONArray;
        String g10 = this.f15310a0.g(jSONObject);
        this.I.setText(this.f15312g0.N);
        n0.w0(this.I, true);
        this.K.setText(g10);
        n0.w0(this.K, true);
        if (jSONObject.has("IabIllustrations")) {
            jSONArray = jSONObject.getJSONArray("IabIllustrations");
        } else {
            jSONArray = null;
        }
        if (!b.a.c(jSONArray) || !b.c.o("") || this.f15312g0.f15646u.f14135i) {
            if (jSONArray == null) {
                jSONArray = new JSONArray();
            }
            JSONArray jSONArray2 = jSONArray;
            this.L.setLayoutManager(new LinearLayoutManager(this.Q));
            RecyclerView recyclerView = this.L;
            Context context = this.Q;
            String str = this.f15311f0;
            c0 c0Var = this.Y;
            recyclerView.setAdapter(new s.b(context, jSONArray2, str, c0Var, this.Z, "", 0, c0Var, "", this.f15312g0));
        }
    }

    public final void E0(@NonNull JSONObject jSONObject) {
        try {
            int b10 = k.b(this.Q, this.Z);
            c0 f10 = new b0(this.Q, b10).f();
            this.Y = f10;
            String str = f10.f14011g.f14001c;
            String optString = jSONObject.optString("PcTextColor");
            String str2 = "#696969";
            if (b.c.o(str)) {
                if (!b.c.o(optString)) {
                    str = optString;
                } else if (b10 == 11) {
                    str = "#FFFFFF";
                } else {
                    str = str2;
                }
            }
            this.f15311f0 = str;
            String str3 = this.Y.f14005a;
            String optString2 = jSONObject.optString("PcBackgroundColor");
            if (b.c.o(str3)) {
                if (!b.c.o(optString2)) {
                    str3 = optString2;
                } else if (b10 == 11) {
                    str3 = "#2F2F2F";
                } else {
                    str3 = "#FFFFFF";
                }
            }
            String str4 = this.Y.f14015k;
            String optString3 = jSONObject.optString("PcTextColor");
            if (!b.c.o(str4)) {
                str2 = str4;
            } else if (!b.c.o(optString3)) {
                str2 = optString3;
            } else if (b10 == 11) {
                str2 = "#FFFFFF";
            }
            this.T.setBackgroundColor(Color.parseColor(str3));
            this.S.setBackgroundColor(Color.parseColor(str3));
            this.X.setBackgroundColor(Color.parseColor(str3));
            this.P.setColorFilter(Color.parseColor(str2));
            c cVar = this.f15312g0;
            a aVar = cVar.f15626a;
            a aVar2 = cVar.f15649x;
            B0(aVar, this.I);
            B0(aVar2, this.K);
        } catch (JSONException e10) {
            OTLogger.a(6, "OneTrust", "Error while applying styles to Vendor details, err : " + e10.getMessage());
        }
    }

    public void onClick(View view) {
        if (view.getId() == d.iab_illustration_detail_back) {
            dismiss();
        }
    }

    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f15310a0.n(getActivity(), this.O);
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        if (this.R == null) {
            dismiss();
        }
        s activity = getActivity();
        if (b.i(activity, OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG)) {
            SharedPreferences sharedPreferences = activity.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OT_SDK_APP_CONFIGURATION", 0);
            String str = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            String string = sharedPreferences.getString("OT_UX_SDK_THEME", str);
            if (b.c.o(string)) {
                string = str;
            }
            if (!string.equals(OTThemeConstants.OT_SDK_UI_THEME)) {
                String string2 = activity.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OT_SDK_APP_CONFIGURATION", 0).getString("OT_UX_SDK_THEME", str);
                if (!b.c.o(string2)) {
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

    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        onCreateDialog.setOnShowListener(new v(this));
        return onCreateDialog;
    }

    @RequiresApi
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.Q = getContext();
        this.f15312g0 = new c();
        if (!this.f15312g0.m(this.R, this.Q, k.b(this.Q, this.Z)) || this.f15313h0 == null) {
            dismiss();
            return null;
        }
        Context context = this.Q;
        int i10 = e.ot_iab_illustrations_details_fragment;
        if (new b.c().B(context)) {
            layoutInflater = layoutInflater.cloneInContext(new androidx.appcompat.view.d(context, g.f25324b));
        }
        View inflate = layoutInflater.inflate(i10, viewGroup, false);
        this.I = (TextView) inflate.findViewById(d.iab_illustration_title);
        this.K = (TextView) inflate.findViewById(d.iab_group_name);
        this.S = (RelativeLayout) inflate.findViewById(d.iab_illustration_detail_header);
        this.T = (RelativeLayout) inflate.findViewById(d.iab_illustration_detail_RL);
        this.P = (ImageView) inflate.findViewById(d.iab_illustration_detail_back);
        this.X = (LinearLayout) inflate.findViewById(d.iab_illustration_linearLyt);
        this.L = (RecyclerView) inflate.findViewById(d.iab_illustration_details_list);
        this.f15310a0 = new k();
        try {
            JSONObject preferenceCenterData = this.R.getPreferenceCenterData();
            if (preferenceCenterData != null) {
                E0(preferenceCenterData);
                C0(this.f15313h0);
                if (preferenceCenterData.has("PCenterBackText")) {
                    this.P.setContentDescription(preferenceCenterData.optString("PCenterBackText"));
                }
            }
        } catch (Exception e10) {
            OTLogger.a(6, "IabIllustrations", "error while populating Vendor Detail fields" + e10.getMessage());
        }
        this.P.setOnClickListener(this);
        return inflate;
    }

    @RequiresApi
    public void onResume() {
        super.onResume();
    }
}

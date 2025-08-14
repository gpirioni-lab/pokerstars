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
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.view.d;
import androidx.fragment.app.s;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import b.c;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import e.c0;
import fd.g;
import java.util.ArrayList;
import java.util.List;
import l.a;
import m.b;
import m.e;
import n.k;
import org.json.JSONException;
import org.json.JSONObject;
import r.b0;
import r.x;
import s.d0;

public class n1 extends BottomSheetDialogFragment {
    public TextView I;
    public TextView K;
    public TextView L;
    public TextView O;
    public RecyclerView P;
    public BottomSheetDialog Q;
    public ImageView R;
    public TextView S;
    public d0 T;
    public OTPublishersHeadlessSDK X;
    public a Y;
    public String Z;

    /* renamed from: a0  reason: collision with root package name */
    public String f15230a0;

    /* renamed from: f0  reason: collision with root package name */
    public String f15231f0;

    /* renamed from: g0  reason: collision with root package name */
    public d.a f15232g0 = new d.a();

    /* renamed from: h0  reason: collision with root package name */
    public k f15233h0;

    /* renamed from: i0  reason: collision with root package name */
    public int f15234i0;

    /* renamed from: j0  reason: collision with root package name */
    public c0 f15235j0;

    /* renamed from: k0  reason: collision with root package name */
    public boolean f15236k0;

    /* renamed from: l0  reason: collision with root package name */
    public List<e> f15237l0 = new ArrayList();

    /* renamed from: m0  reason: collision with root package name */
    public List<b> f15238m0 = new ArrayList();

    /* renamed from: n0  reason: collision with root package name */
    public JSONObject f15239n0;

    /* renamed from: o0  reason: collision with root package name */
    public OTConfiguration f15240o0;

    /* renamed from: p0  reason: collision with root package name */
    public x f15241p0;

    /* renamed from: q0  reason: collision with root package name */
    public RelativeLayout f15242q0;

    /* renamed from: r0  reason: collision with root package name */
    public View f15243r0;

    @NonNull
    public static String B0(String str, String str2) {
        return c.o(str) ? str2 : str;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C0(DialogInterface dialogInterface) {
        this.Q = (BottomSheetDialog) dialogInterface;
        this.f15233h0.n(getActivity(), this.Q);
        this.Q.setCancelable(false);
        this.Q.setCanceledOnTouchOutside(false);
        this.Q.setOnKeyListener(new m1(this));
    }

    /* access modifiers changed from: private */
    public void D0(View view) {
        dismiss();
        a aVar = this.Y;
        if (aVar != null) {
            aVar.a(6);
        }
    }

    public static void E0(@NonNull r.c cVar, @Nullable String str, @NonNull TextView textView) {
        if (!c.o(str)) {
            textView.setTextColor(Color.parseColor(str));
        }
        String str2 = cVar.f13999a.f14060b;
        if (!c.o(str2)) {
            textView.setTextSize(Float.parseFloat(str2));
        }
    }

    /* access modifiers changed from: private */
    public boolean F0(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        if (i10 == 4 && keyEvent.getAction() == 1) {
            this.f15232g0.a(new d.b(6));
            dismiss();
            a aVar = this.Y;
            if (aVar != null) {
                aVar.a(6);
            }
        }
        return true;
    }

    public final void a() {
        this.R.setOnClickListener(new l1(this));
    }

    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f15233h0.n(getActivity(), this.Q);
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        Context applicationContext = getContext().getApplicationContext();
        if (applicationContext != null && this.X == null) {
            this.X = new OTPublishersHeadlessSDK(applicationContext);
        }
        this.f15233h0 = new k();
        try {
            this.f15239n0 = this.X.getPreferenceCenterData();
        } catch (JSONException e10) {
            OTLogger.a(6, "UCPPurposeDetails", "error while fetching PC Data " + e10);
        }
        if (getArguments() != null) {
            if (getArguments().getParcelableArrayList("CUSTOM_PREF_ARRAY") != null) {
                this.f15238m0 = getArguments().getParcelableArrayList("CUSTOM_PREF_ARRAY");
            } else if (getArguments().getParcelableArrayList("TOPIC_PREF_ARRAY") != null) {
                this.f15237l0 = getArguments().getParcelableArrayList("TOPIC_PREF_ARRAY");
            }
            this.Z = getArguments().getString("ITEM_LABEL");
            this.f15230a0 = getArguments().getString("ITEM_DESC");
            this.f15234i0 = getArguments().getInt("ITEM_POSITION");
            this.f15231f0 = getArguments().getString("TITLE_TEXT_COLOR");
            this.f15236k0 = getArguments().getBoolean("PURPOSE_TOGGLE_STATE");
        }
        s activity = getActivity();
        if (v.b.i(activity, OTFragmentTags.OT_UC_PURPOSES_FRAGMENT_TAG)) {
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
        onCreateDialog.setOnShowListener(new k1(this));
        return onCreateDialog;
    }

    @RequiresApi
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = getContext();
        int i10 = fd.e.fragment_ot_uc_purposes_options;
        int i11 = 0;
        if (new c().B(context)) {
            layoutInflater = layoutInflater.cloneInContext(new d(context, g.f25324b));
        }
        View inflate = layoutInflater.inflate(i10, viewGroup, false);
        try {
            this.f15241p0 = new b0(context).b(k.b(context, this.f15240o0));
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        this.I = (TextView) inflate.findViewById(fd.d.f25322d5);
        this.K = (TextView) inflate.findViewById(fd.d.selected_item_title);
        this.L = (TextView) inflate.findViewById(fd.d.selected_item_description);
        this.O = (TextView) inflate.findViewById(fd.d.list_title);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(fd.d.consent_preferences_selection_list);
        this.P = recyclerView;
        recyclerView.setHasFixedSize(true);
        this.P.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.R = (ImageView) inflate.findViewById(fd.d.back_cp);
        this.S = (TextView) inflate.findViewById(fd.d.view_powered_by_logo);
        this.f15242q0 = (RelativeLayout) inflate.findViewById(fd.d.option_main_layout);
        this.f15243r0 = inflate.findViewById(fd.d.pc_title_divider);
        a();
        this.K.setText(this.Z);
        this.L.setText(this.f15230a0);
        String B0 = B0(this.f15241p0.f14127a, this.f15239n0.optString("PcBackgroundColor"));
        x xVar = this.f15241p0;
        r.c cVar = xVar.f14146t;
        r.c cVar2 = xVar.f14138l;
        String B02 = B0(cVar.f14001c, this.f15231f0);
        String B03 = B0(this.f15241p0.f14137k.f14001c, this.f15231f0);
        String B04 = B0(cVar2.f14001c, this.f15231f0);
        E0(cVar, B02, this.K);
        E0(cVar2, B02, this.L);
        E0(cVar2, B02, this.O);
        this.I.setTextColor(Color.parseColor(B03));
        this.R.setColorFilter(Color.parseColor(B03));
        this.f15242q0.setBackgroundColor(Color.parseColor(B0));
        TextView textView = this.S;
        if (!this.f15241p0.f14135i) {
            i11 = 8;
        }
        textView.setVisibility(i11);
        E0(cVar2, B04, this.S);
        String str = this.f15241p0.f14128b;
        if (!c.o(str)) {
            this.f15243r0.setBackgroundColor(Color.parseColor(str));
        }
        if (this.f15238m0.size() > 0) {
            this.O.setText(this.f15238m0.get(this.f15234i0).f12139b);
            this.I.setText(this.f15238m0.get(this.f15234i0).f12139b);
            this.T = new d0(this.f15238m0.get(this.f15234i0).f12143f, "customPrefOptionType", this.f15238m0.get(this.f15234i0).f12141d, this.f15235j0, this.f15236k0, B02, this.f15241p0);
        } else if (this.f15237l0.size() > 0) {
            this.O.setText(this.f15237l0.get(this.f15234i0).f12167a);
            this.I.setText(this.f15237l0.get(this.f15234i0).f12167a);
            this.T = new d0(this.f15237l0.get(this.f15234i0).f12168b, "topicOptionType", "null", this.f15235j0, this.f15236k0, B02, this.f15241p0);
        }
        this.P.setAdapter(this.T);
        return inflate;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.Y = null;
    }
}

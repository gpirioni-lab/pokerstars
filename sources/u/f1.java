package u;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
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
import e.x;
import fd.d;
import fd.g;
import java.util.ArrayList;
import java.util.List;
import n.k;
import r.f;
import r.m;
import r.z;
import s.v;
import v.b;
import v.e;

public class f1 extends BottomSheetDialogFragment implements View.OnClickListener, v.a {
    public TextView I;
    public RecyclerView K;
    public Button L;
    public BottomSheetDialog O;
    public v P;
    public RelativeLayout Q;
    public Context R;
    public RelativeLayout S;
    public OTPublishersHeadlessSDK T;
    public a X;
    public List<String> Y = new ArrayList();
    public List<String> Z = new ArrayList();

    /* renamed from: a0  reason: collision with root package name */
    public z f15126a0;

    /* renamed from: f0  reason: collision with root package name */
    public View f15127f0;

    /* renamed from: g0  reason: collision with root package name */
    public OTConfiguration f15128g0;

    /* renamed from: h0  reason: collision with root package name */
    public b f15129h0;

    public interface a {
        void a(@NonNull List<String> list, boolean z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A0(DialogInterface dialogInterface) {
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogInterface;
        this.O = bottomSheetDialog;
        this.f15129h0.a(this.R, bottomSheetDialog);
        this.O.setCancelable(false);
        this.O.setCanceledOnTouchOutside(false);
        this.O.setOnKeyListener(new e1(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean B0(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        if (!b.g(i10, keyEvent)) {
            return false;
        }
        this.Z = this.Y;
        dismiss();
        return false;
    }

    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == d.btn_apply_filter) {
            this.X.a(this.P.f14542h, this.P.f14542h.isEmpty());
            dismiss();
        } else if (id2 == d.ot_cancel_filter) {
            this.Z = this.Y;
            dismiss();
        }
    }

    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f15129h0.a(this.R, this.O);
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        if (this.T == null) {
            dismiss();
        }
        s activity = getActivity();
        if (b.i(activity, OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG)) {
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

    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        onCreateDialog.setOnShowListener(new d1(this));
        return onCreateDialog;
    }

    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Typeface typeface;
        Typeface typeface2;
        Typeface otTypeFaceMap;
        Typeface typeface3;
        Typeface typeface4;
        Typeface otTypeFaceMap2;
        Context context = getContext();
        this.R = context;
        this.f15129h0 = new b();
        int b10 = k.b(context, this.f15128g0);
        e eVar = new e();
        eVar.c(this.R, b10, this.T);
        this.f15126a0 = eVar.f15668a;
        Context context2 = this.R;
        int i10 = fd.e.fragment_ot_sdk_list_filter;
        if (new c().B(context2)) {
            layoutInflater = layoutInflater.cloneInContext(new androidx.appcompat.view.d(context2, g.f25324b));
        }
        View inflate = layoutInflater.inflate(i10, viewGroup, false);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(d.filter_list);
        this.K = recyclerView;
        recyclerView.setHasFixedSize(true);
        this.K.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.I = (TextView) inflate.findViewById(d.ot_cancel_filter);
        this.S = (RelativeLayout) inflate.findViewById(d.footer_layout);
        this.L = (Button) inflate.findViewById(d.btn_apply_filter);
        this.Q = (RelativeLayout) inflate.findViewById(d.filter_layout);
        this.f15127f0 = inflate.findViewById(d.view1);
        this.L.setOnClickListener(this);
        this.I.setOnClickListener(this);
        v vVar = new v(eVar.e(x.j(eVar.f15669b)), this.Z, this.f15128g0, eVar, this);
        this.P = vVar;
        this.K.setAdapter(vVar);
        z zVar = this.f15126a0;
        if (zVar != null) {
            String str = zVar.f14154a;
            this.Q.setBackgroundColor(Color.parseColor(str));
            this.S.setBackgroundColor(Color.parseColor(str));
            r.c cVar = this.f15126a0.f14164k;
            TextView textView = this.I;
            textView.setText(cVar.f14003e);
            m mVar = cVar.f13999a;
            OTConfiguration oTConfiguration = this.f15128g0;
            String str2 = mVar.f14062d;
            if (c.o(str2) || oTConfiguration == null || (otTypeFaceMap2 = oTConfiguration.getOtTypeFaceMap(str2)) == null) {
                int i11 = mVar.f14061c;
                if (i11 == -1 && (typeface4 = textView.getTypeface()) != null) {
                    i11 = typeface4.getStyle();
                }
                if (!c.o(mVar.f14059a)) {
                    typeface3 = Typeface.create(mVar.f14059a, i11);
                } else {
                    typeface3 = Typeface.create(textView.getTypeface(), i11);
                }
                textView.setTypeface(typeface3);
            } else {
                textView.setTypeface(otTypeFaceMap2);
            }
            if (!c.o(mVar.f14060b)) {
                textView.setTextSize(Float.parseFloat(mVar.f14060b));
            }
            if (!c.o(cVar.f14001c)) {
                textView.setTextColor(Color.parseColor(cVar.f14001c));
            }
            if (!c.o(cVar.f14000b)) {
                k.t(textView, Integer.parseInt(cVar.f14000b));
            }
            f fVar = this.f15126a0.f14166m;
            Button button = this.L;
            button.setText(fVar.a());
            m mVar2 = fVar.f14037a;
            OTConfiguration oTConfiguration2 = this.f15128g0;
            String str3 = mVar2.f14062d;
            if (c.o(str3) || oTConfiguration2 == null || (otTypeFaceMap = oTConfiguration2.getOtTypeFaceMap(str3)) == null) {
                int i12 = mVar2.f14061c;
                if (i12 == -1 && (typeface2 = button.getTypeface()) != null) {
                    i12 = typeface2.getStyle();
                }
                if (!c.o(mVar2.f14059a)) {
                    typeface = Typeface.create(mVar2.f14059a, i12);
                } else {
                    typeface = Typeface.create(button.getTypeface(), i12);
                }
                button.setTypeface(typeface);
            } else {
                button.setTypeface(otTypeFaceMap);
            }
            if (!c.o(mVar2.f14060b)) {
                button.setTextSize(Float.parseFloat(mVar2.f14060b));
            }
            if (!c.o(fVar.c())) {
                button.setTextColor(Color.parseColor(fVar.c()));
            }
            k.k(this.R, button, fVar, fVar.f14038b, fVar.f14040d);
            String str4 = this.f15126a0.f14155b;
            if (!c.o(str4)) {
                this.f15127f0.setBackgroundColor(Color.parseColor(str4));
            }
        }
        return inflate;
    }
}

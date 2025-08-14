package u;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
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
import com.bumptech.glide.b;
import com.bumptech.glide.i;
import com.bumptech.glide.request.e;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTConsentUICallback;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import fd.d;
import fd.g;
import k6.h;
import n.k;
import org.json.JSONException;
import r.b0;
import r.f;
import r.m;
import r.s;
import u5.q;

public class c extends BottomSheetDialogFragment implements View.OnClickListener, l.a {
    public Context I;
    public TextView K;
    public TextView L;
    public Button O;
    public Button P;
    public ImageView Q;
    public BottomSheetDialog R;
    public RelativeLayout S;
    public TextView T;
    public k X;
    public OTConfiguration Y;
    public OTPublishersHeadlessSDK Z;

    /* renamed from: a0  reason: collision with root package name */
    public s f15106a0;

    /* renamed from: f0  reason: collision with root package name */
    public OTConsentUICallback f15107f0;

    public class a implements e<Drawable> {
        public a() {
        }

        public boolean a(Object obj, Object obj2, h hVar, r5.a aVar, boolean z10) {
            Drawable drawable = (Drawable) obj;
            OTLogger.a(3, "OTAgeGateFragment", "Logo shown for Age Gate Prompt for url " + c.this.f15106a0.f14083c);
            return false;
        }

        public boolean b(@Nullable q qVar, Object obj, h<Drawable> hVar, boolean z10) {
            OTLogger.a(3, "OTAgeGateFragment", "Logo shown for Age Gate Prompt failed for url " + c.this.f15106a0.f14083c);
            return false;
        }
    }

    public static /* synthetic */ boolean D0(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z0(DialogInterface dialogInterface) {
        this.R = (BottomSheetDialog) dialogInterface;
        this.X.n(getActivity(), this.R);
        this.R.setCancelable(false);
        this.R.setOnKeyListener(new b());
    }

    public final void A0(@NonNull Button button, @NonNull f fVar, int i10, int i11) {
        m mVar = fVar.f14037a;
        this.X.r(button, mVar, this.Y);
        if (!b.c.o(mVar.f14060b)) {
            button.setTextSize(Float.parseFloat(mVar.f14060b));
        }
        button.setText(fVar.a());
        if (!b.c.o(fVar.c())) {
            i11 = Color.parseColor(fVar.c());
        } else if (button.equals(this.P)) {
            i11 = androidx.core.content.a.getColor(this.I, fd.a.blackOT);
        }
        button.setTextColor(i11);
        if (!b.c.o(fVar.f14038b)) {
            k.k(this.I, button, fVar, fVar.f14038b, fVar.f14040d);
        } else if (button.equals(this.P)) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setStroke(Integer.parseInt("3"), androidx.core.content.a.getColor(this.I, fd.a.blackOT));
            gradientDrawable.setColor(androidx.core.content.a.getColor(this.I, fd.a.whiteOT));
            button.setBackground(gradientDrawable);
        } else {
            button.setBackgroundColor(i10);
        }
    }

    public final void B0(@NonNull TextView textView, @NonNull r.c cVar, @Nullable String str) {
        int i10;
        m mVar = cVar.f13999a;
        textView.setText(cVar.f14003e);
        this.X.u(textView, cVar.f13999a, this.Y);
        if (!b.c.o(mVar.f14060b)) {
            textView.setTextSize(Float.parseFloat(mVar.f14060b));
        }
        if (!b.c.o(cVar.f14000b)) {
            k.t(textView, Integer.parseInt(cVar.f14000b));
        }
        if (!b.c.o(str)) {
            i10 = Color.parseColor(str);
        } else {
            i10 = androidx.core.content.a.getColor(this.I, fd.a.blackOT);
        }
        textView.setTextColor(i10);
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0087  */
    /* JADX WARNING: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void C0(@androidx.annotation.NonNull e.b r4, @androidx.annotation.NonNull java.lang.String r5) {
        /*
            r3 = this;
            java.lang.String r0 = "OPT_IN"
            boolean r0 = r5.equals(r0)
            r1 = -1
            java.lang.String r2 = "OT_AGE_GATE_USER_CONSENT_STATUS"
            if (r0 == 0) goto L_0x001e
            h.d r5 = r4.f10982a
            android.content.SharedPreferences r5 = r5.a()
            android.content.SharedPreferences$Editor r5 = r5.edit()
            r0 = 1
        L_0x0016:
            android.content.SharedPreferences$Editor r5 = r5.putInt(r2, r0)
            r5.apply()
            goto L_0x0043
        L_0x001e:
            java.lang.String r0 = "OPT_OUT"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L_0x0032
            h.d r5 = r4.f10982a
            android.content.SharedPreferences r5 = r5.a()
            android.content.SharedPreferences$Editor r5 = r5.edit()
            r0 = 0
            goto L_0x0016
        L_0x0032:
            h.d r5 = r4.f10982a
            android.content.SharedPreferences r5 = r5.a()
            android.content.SharedPreferences$Editor r5 = r5.edit()
            android.content.SharedPreferences$Editor r5 = r5.putInt(r2, r1)
            r5.apply()
        L_0x0043:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r0 = "Saving Age Gate Consent :"
            r5.append(r0)
            h.d r4 = r4.f10982a
            android.content.SharedPreferences r4 = r4.a()
            int r4 = r4.getInt(r2, r1)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r5 = 3
            java.lang.String r0 = "AgeGateConsentHandler"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r5, r0, r4)
            r3.dismiss()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r0 = "Age-Gate Consent Status: "
            r4.append(r0)
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r0 = r3.Z
            int r0 = r0.getAgeGatePromptValue()
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            java.lang.String r0 = "OTAgeGateFragment"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r5, r0, r4)
            com.onetrust.otpublishers.headless.Public.OTConsentUICallback r4 = r3.f15107f0
            if (r4 == 0) goto L_0x008a
            r4.onCompletion()
        L_0x008a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: u.c.C0(e.b, java.lang.String):void");
    }

    public final void a() {
        int i10;
        RelativeLayout relativeLayout;
        s sVar = this.f15106a0;
        if (sVar != null) {
            if (!b.c.o(sVar.f14084d)) {
                relativeLayout = this.S;
                i10 = Color.parseColor(this.f15106a0.f14084d);
            } else {
                relativeLayout = this.S;
                i10 = androidx.core.content.a.getColor(this.I, fd.a.whiteOT);
            }
            relativeLayout.setBackgroundColor(i10);
            int color = androidx.core.content.a.getColor(this.I, fd.a.groupItemSelectedBGOT);
            int color2 = androidx.core.content.a.getColor(this.I, fd.a.whiteOT);
            r.c cVar = this.f15106a0.f14085e;
            String str = "";
            B0(this.K, cVar, !b.c.o(cVar.f14001c) ? cVar.f14001c : str);
            r.c cVar2 = this.f15106a0.f14086f;
            if (!b.c.o(cVar2.f14001c)) {
                str = cVar2.f14001c;
            }
            B0(this.L, cVar2, str);
            A0(this.O, this.f15106a0.f14087g, color, color2);
            A0(this.P, this.f15106a0.f14088h, color, color2);
            a aVar = new a();
            s sVar2 = this.f15106a0;
            if (!sVar2.f14082b) {
                this.Q.getLayoutParams().height = 20;
            } else if (!b.c.o(sVar2.f14083c)) {
                ((i) ((i) ((i) b.v(this).o(this.f15106a0.f14083c).j()).v0(aVar).i(fd.c.ic_ag)).c0(10000)).t0(this.Q);
            } else {
                this.Q.setImageResource(fd.c.ic_ag);
            }
        }
    }

    public void a(int i10) {
        dismiss();
    }

    public void onClick(View view) {
        String str;
        int id2 = view.getId();
        e.b bVar = new e.b(this.I);
        if (id2 == d.btn_accept) {
            str = "OPT_IN";
        } else if (id2 == d.btn_not_now) {
            str = "OPT_OUT";
        } else {
            return;
        }
        C0(bVar, str);
    }

    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.X.n(getActivity(), this.R);
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        this.Z = new OTPublishersHeadlessSDK(getContext().getApplicationContext());
        androidx.fragment.app.s activity = getActivity();
        if (v.b.i(activity, OTFragmentTags.OT_AGE_GATE_FRAGMENT_TAG)) {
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
        onCreateDialog.setOnShowListener(new a(this));
        return onCreateDialog;
    }

    @RequiresApi
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.I = getContext();
        v.c cVar = new v.c();
        if (!cVar.m(this.Z, this.I, k.b(this.I, this.Y))) {
            dismiss();
            return null;
        }
        k kVar = new k();
        this.X = kVar;
        View c10 = kVar.c(this.I, layoutInflater, viewGroup, fd.e.fragment_ot_age_gate);
        this.O = (Button) c10.findViewById(d.btn_accept);
        this.P = (Button) c10.findViewById(d.btn_not_now);
        this.S = (RelativeLayout) c10.findViewById(d.age_gate_parent_layout);
        this.K = (TextView) c10.findViewById(d.age_gate_title);
        this.L = (TextView) c10.findViewById(d.age_gate_description);
        this.Q = (ImageView) c10.findViewById(d.age_gate_logo);
        this.T = (TextView) c10.findViewById(d.view_powered_by_logo);
        this.O.setOnClickListener(this);
        this.P.setOnClickListener(this);
        try {
            this.f15106a0 = new b0(this.I).a();
        } catch (JSONException e10) {
            OTLogger.a(6, "OTAgeGateFragment", "Error in ui property object, error message = " + e10.getMessage());
        }
        try {
            a();
            cVar.d(this.T, this.Y);
        } catch (JSONException e11) {
            OTLogger.a(6, "OTAgeGateFragment", "error while populating Age-Gate UI " + e11.getMessage());
        }
        return c10;
    }
}

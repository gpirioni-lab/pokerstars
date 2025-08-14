package u;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.view.n0;
import androidx.fragment.app.s;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.request.e;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import com.pokerstars.mpsrv.mpsrvConstants;
import e.x;
import fd.g;
import g.i;
import h.d;
import h.f;
import java.util.ArrayList;
import k6.h;
import n.k;
import r.v;
import s.n;
import s.t;
import sk.y;
import u5.q;
import v.b;
import v.c;

public class j0 extends BottomSheetDialogFragment implements View.OnClickListener, l.a, t {
    public View A0;
    public View B0;
    public View C0;
    public TextView D0;
    public c E0;
    public TextView F0;
    public TextView G0;
    public View H0;
    public TextView I;
    public View I0;
    public int J0;
    public TextView K;
    public boolean K0;
    public TextView L;
    public boolean L0 = true;
    public TextView O;
    public TextView P;
    public TextView Q;
    public TextView R;
    public TextView S;
    public TextView T;
    public TextView X;
    public RecyclerView Y;
    public Button Z;

    /* renamed from: a0  reason: collision with root package name */
    public Button f15173a0;

    /* renamed from: f0  reason: collision with root package name */
    public Button f15174f0;

    /* renamed from: g0  reason: collision with root package name */
    public BottomSheetDialog f15175g0;

    /* renamed from: h0  reason: collision with root package name */
    public ImageView f15176h0;

    /* renamed from: i0  reason: collision with root package name */
    public ImageView f15177i0;

    /* renamed from: j0  reason: collision with root package name */
    public ImageView f15178j0;

    /* renamed from: k0  reason: collision with root package name */
    public TextView f15179k0;

    /* renamed from: l0  reason: collision with root package name */
    public Button f15180l0;

    /* renamed from: m0  reason: collision with root package name */
    public RelativeLayout f15181m0;

    /* renamed from: n0  reason: collision with root package name */
    public Context f15182n0;

    /* renamed from: o0  reason: collision with root package name */
    public RelativeLayout f15183o0;

    /* renamed from: p0  reason: collision with root package name */
    public OTPublishersHeadlessSDK f15184p0;

    /* renamed from: q0  reason: collision with root package name */
    public k2 f15185q0;

    /* renamed from: r0  reason: collision with root package name */
    public a1 f15186r0;

    /* renamed from: s0  reason: collision with root package name */
    public l.a f15187s0;

    /* renamed from: t0  reason: collision with root package name */
    public d.a f15188t0 = new d.a();

    /* renamed from: u0  reason: collision with root package name */
    public OTConfiguration f15189u0;

    /* renamed from: v0  reason: collision with root package name */
    public k f15190v0;

    /* renamed from: w0  reason: collision with root package name */
    public v f15191w0;

    /* renamed from: x0  reason: collision with root package name */
    public View f15192x0;

    /* renamed from: y0  reason: collision with root package name */
    public View f15193y0;

    /* renamed from: z0  reason: collision with root package name */
    public View f15194z0;

    public class a implements e<Drawable> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ n.a f15195a;

        public a(j0 j0Var, n.a aVar) {
            this.f15195a = aVar;
        }

        public boolean a(Object obj, Object obj2, h hVar, r5.a aVar, boolean z10) {
            Drawable drawable = (Drawable) obj;
            OTLogger.a(3, "PreferenceCenter", "Logo shown for Preference Center for url " + this.f15195a.a());
            return false;
        }

        public boolean b(@Nullable q qVar, Object obj, h<Drawable> hVar, boolean z10) {
            OTLogger.a(3, "PreferenceCenter", "Logo shown for Preference Center failed for url " + this.f15195a.a());
            return false;
        }
    }

    @NonNull
    public static j0 A0(@NonNull String str, @Nullable d.a aVar, @Nullable OTConfiguration oTConfiguration) {
        j0 j0Var = new j0();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, str);
        j0Var.setArguments(bundle);
        j0Var.f15188t0 = aVar;
        j0Var.f15189u0 = oTConfiguration;
        return j0Var;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C0(DialogInterface dialogInterface) {
        this.f15175g0 = (BottomSheetDialog) dialogInterface;
        if (b.i(getActivity(), "OT_PConCreateDialog")) {
            this.f15190v0.n(requireActivity(), this.f15175g0);
        }
        this.f15175g0.setCancelable(false);
        this.f15175g0.setCanceledOnTouchOutside(false);
        this.f15175g0.setOnKeyListener(new i0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean J0(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        if (i10 != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        this.f15190v0.v(new d.b(6), this.f15188t0);
        B0(2, true);
        return true;
    }

    public void B0(int i10, boolean z10) {
        dismiss();
        l.a aVar = this.f15187s0;
        if (aVar != null) {
            aVar.a(i10);
        } else if (z10) {
            D0(OTConsentInteractionType.PC_CLOSE);
        }
    }

    public final void D0(@NonNull String str) {
        d.b bVar = new d.b(17);
        bVar.f10792d = str;
        this.f15190v0.v(bVar, this.f15188t0);
    }

    @SuppressLint({"WrongConstant"})
    public final void E0(n.a aVar) {
        this.A0.setVisibility(aVar.f12422m);
    }

    @SuppressLint({"WrongConstant"})
    public final void F0(@NonNull n.a aVar, @NonNull Button button) {
        button.setText(aVar.a());
        button.setVisibility(aVar.f12422m);
        button.setTextColor(Color.parseColor(aVar.c()));
        if (!b.c.o(aVar.f14037a.f14060b)) {
            button.setTextSize(Float.parseFloat(aVar.f12424o));
        }
        this.f15190v0.r(button, aVar.f14037a, this.f15189u0);
        k.k(this.f15182n0, button, aVar.f12425p, aVar.f14038b, aVar.f14040d);
    }

    @SuppressLint({"WrongConstant"})
    public final void G0(@NonNull n.a aVar, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull Button button) {
        imageView.setVisibility(aVar.f12422m);
        imageView.setContentDescription(aVar.a());
        textView.setVisibility(aVar.f12426q);
        imageView.getDrawable().setTint(Color.parseColor(aVar.c()));
        int i10 = 0;
        if (aVar.f12427r == 0) {
            button.setVisibility(0);
            button.setText(aVar.a());
            button.setTextColor(Color.parseColor(aVar.c()));
            if (!b.c.o(aVar.f14037a.f14060b)) {
                button.setTextSize(Float.parseFloat(aVar.f12424o));
            }
            this.f15190v0.r(button, aVar.f14037a, this.f15189u0);
            k.k(this.f15182n0, button, aVar.f12425p, aVar.f14038b, aVar.f14040d);
        } else if (aVar.f12426q == 0) {
            textView.setText(aVar.a());
            textView.setTextColor(Color.parseColor(aVar.c()));
            v vVar = this.f15191w0;
            if (vVar == null || vVar.f14109a) {
                textView.setPaintFlags(textView.getPaintFlags() | 8);
            }
        }
        View view = this.B0;
        if (aVar.f12426q == 8 && aVar.f12422m == 8 && aVar.f12427r == 8) {
            i10 = 8;
        }
        view.setVisibility(i10);
    }

    @RequiresApi
    @SuppressLint({"WrongConstant"})
    public final void H0(n.a aVar, TextView textView) {
        this.f15190v0.l(this.f15182n0, textView, aVar.a());
        textView.setVisibility(aVar.f12422m);
        textView.setTextColor(Color.parseColor(aVar.c()));
        k.t(textView, aVar.f12423n);
        if (!b.c.o(aVar.f12424o)) {
            textView.setTextSize(Float.parseFloat(aVar.f12424o));
        }
        this.f15190v0.u(textView, aVar.f14037a, this.f15189u0);
    }

    @RequiresApi
    public final void I0(@NonNull c cVar, @NonNull TextView textView) {
        n.a aVar;
        r.c cVar2;
        if (textView.equals(this.Q)) {
            cVar.e(textView, cVar.f15651z, cVar.f15646u.f14139m.f14003e);
            textView.setText(cVar.B.f14003e);
            cVar.f(textView, cVar.B, cVar.f15635j, this.f15189u0);
            this.f15178j0.setContentDescription(cVar.f15646u.G.a());
            return;
        }
        if (textView.equals(this.X)) {
            cVar.e(textView, cVar.A, cVar.f15646u.f14144r.f14003e);
            this.f15190v0.l(this.f15182n0, textView, cVar.C.f14003e);
            cVar2 = cVar.C;
            aVar = cVar.f15627b;
        } else {
            if (textView.equals(this.R)) {
                textView.setText(cVar.D.f14003e);
                cVar2 = cVar.D;
            } else if (textView.equals(this.T)) {
                textView.setText(cVar.F.f14003e);
                cVar2 = cVar.F;
                aVar = cVar.f15635j;
            } else if (textView.equals(this.S)) {
                textView.setText(cVar.E.f14003e);
                cVar2 = cVar.E;
            } else {
                return;
            }
            aVar = cVar.f15649x;
        }
        cVar.f(textView, cVar2, aVar, this.f15189u0);
    }

    public void a() {
        if (this.Y.getAdapter() != null) {
            n nVar = (n) this.Y.getAdapter();
            c cVar = nVar.f14466q;
            nVar.f14458i = cVar.f15641p;
            nVar.f14462m = cVar.f15646u;
            nVar.notifyDataSetChanged();
        }
    }

    public void a(int i10) {
        if (i10 == 1) {
            B0(i10, false);
        }
        if (i10 == 3) {
            k2 a10 = k2.f15206f0.a(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG, this.f15188t0, this.f15189u0);
            this.f15185q0 = a10;
            a10.z0(this.f15184p0);
        }
    }

    @SuppressLint({"WrongConstant"})
    public final void b() {
        String str;
        n.a aVar = this.E0.f15634i;
        a aVar2 = new a(this, aVar);
        this.f15177i0.setVisibility(aVar.f12422m);
        ImageView imageView = this.f15177i0;
        String str2 = this.E0.f15646u.A.f14071c;
        if (str2 == null) {
            str2 = "";
        }
        imageView.setContentDescription(str2);
        if (aVar.f12422m == 0) {
            if (new d(this.f15182n0, "OTT_DEFAULT_USER").a().getBoolean("OTT_LOAD_OFFLINE_DATA", false)) {
                OTConfiguration oTConfiguration = this.f15189u0;
                if (oTConfiguration != null && oTConfiguration.getPcLogo() != null) {
                    str = "Loading offline logo for PC.";
                } else {
                    return;
                }
            } else if (!new d(this.f15182n0, "OTT_DEFAULT_USER").a().getBoolean("OTT_OFFLINE_DATA_SET_FLAG", false) || new i().a(this.f15182n0)) {
                ((com.bumptech.glide.i) ((com.bumptech.glide.i) ((com.bumptech.glide.i) com.bumptech.glide.b.v(this).o(aVar.a()).j()).i(fd.c.ic_ot)).v0(aVar2).c0(10000)).t0(this.f15177i0);
                return;
            } else {
                OTConfiguration oTConfiguration2 = this.f15189u0;
                if (oTConfiguration2 != null && oTConfiguration2.getPcLogo() != null) {
                    str = "Loading offline set logo for PC.";
                } else {
                    return;
                }
            }
            OTLogger.a(3, "PreferenceCenter", str);
            this.f15177i0.setImageDrawable(this.f15189u0.getPcLogo());
        }
    }

    @RequiresApi
    public final void c() {
        c cVar = this.E0;
        if (cVar.f15651z != null) {
            I0(cVar, this.Q);
            c cVar2 = this.E0;
            if (cVar2.A != null) {
                I0(cVar2, this.X);
            } else {
                this.X.setVisibility(8);
            }
            I0(this.E0, this.R);
        } else {
            this.Q.setVisibility(8);
            this.R.setVisibility(8);
            this.X.setVisibility(8);
            this.f15178j0.setVisibility(8);
            this.C0.setVisibility(8);
        }
        if (mpsrvConstants.PYRC2LTrue.equals(this.E0.G)) {
            I0(this.E0, this.T);
            I0(this.E0, this.S);
            return;
        }
        this.T.setVisibility(8);
        this.S.setVisibility(8);
    }

    public final void d() {
        String str = this.E0.f15645t;
        OTLogger.a(3, "OT_Automation", "setSectionDividerColor PC: " + str);
        b.c(this.f15192x0, str);
        b.c(this.f15193y0, str);
        b.c(this.H0, str);
        b.c(this.I0, str);
        b.c(this.f15194z0, str);
        b.c(this.A0, str);
        b.c(this.C0, str);
    }

    public final void e() {
        boolean z10;
        if (!this.K0) {
            this.I0.setVisibility(8);
        }
        if (this.F0.getVisibility() == 8) {
            this.H0.setVisibility(8);
        }
        if (!this.E0.K || !this.L0) {
            this.I0.setVisibility(8);
            if (!this.K0) {
                this.F0.setVisibility(8);
                this.H0.setVisibility(8);
                this.f15194z0.setVisibility(8);
            }
        }
        if (this.E0.f15641p.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            this.G0.setVisibility(8);
        }
    }

    public void onClick(View view) {
        String str;
        k kVar;
        d.b bVar;
        int id2 = view.getId();
        if (id2 == fd.d.btn_allow_all) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f15184p0;
            str = OTConsentInteractionType.PC_ALLOW_ALL;
            oTPublishersHeadlessSDK.saveConsent(str);
            kVar = this.f15190v0;
            bVar = new d.b(8);
        } else if (id2 == fd.d.btn_confirm_choices) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.f15184p0;
            str = OTConsentInteractionType.PC_CONFIRM;
            oTPublishersHeadlessSDK2.saveConsent(str);
            kVar = this.f15190v0;
            bVar = new d.b(10);
        } else if (id2 == fd.d.close_pc || id2 == fd.d.close_pc_text || id2 == fd.d.close_pc_button) {
            this.f15190v0.v(new d.b(6), this.f15188t0);
            B0(2, true);
            return;
        } else if (id2 == fd.d.btn_reject_PC) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK3 = this.f15184p0;
            str = OTConsentInteractionType.PC_REJECT_ALL;
            oTPublishersHeadlessSDK3.saveConsent(str);
            kVar = this.f15190v0;
            bVar = new d.b(9);
        } else if (id2 == fd.d.view_all_vendors) {
            if (this.f15185q0.isAdded() || getActivity() == null) {
                OTLogger.a(6, "PreferenceCenter", "Show Vendors: Fragment already added or getActivity() returned null");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("IS_FILTERED_VENDOR_LIST", false);
            this.f15185q0.setArguments(bundle);
            k2 k2Var = this.f15185q0;
            k2Var.Q = this;
            k2Var.show(requireActivity().getSupportFragmentManager(), OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
            this.f15190v0.v(new d.b(12), this.f15188t0);
            return;
        } else if (id2 == fd.d.cookie_policy_link) {
            b.c.n(this.f15182n0, this.E0.f15642q);
            return;
        } else if (id2 == fd.d.text_copy) {
            Context context = this.f15182n0;
            ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("copiedText", this.R.getText().toString()));
            Toast.makeText(context, "Data Copied to Clipboard", 0).show();
            return;
        } else if (id2 != fd.d.view_all_sdks) {
            return;
        } else {
            if (this.f15186r0.isAdded() || getActivity() == null) {
                OTLogger.a(6, "PreferenceCenter", "renderSDKListFragment: Fragment already added or getActivity() returned null");
                return;
            }
            Bundle bundle2 = new Bundle();
            v.e eVar = new v.e();
            eVar.c(this.f15182n0, this.J0, this.f15184p0);
            if (((ArrayList) eVar.a(x.j(eVar.f15669b))).isEmpty()) {
                this.L0 = false;
            }
            bundle2.putString("OT_GROUP_ID_LIST", eVar.a(x.j(eVar.f15669b)).toString());
            bundle2.putString("sdkLevelOptOutShow", this.E0.H);
            n.a aVar = this.E0.f15648w;
            bundle2.putString("ALWAYS_ACTIVE_TEXT", aVar.a());
            bundle2.putString("ALWAYS_ACTIVE_TEXT_COLOR", aVar.c());
            this.f15186r0.setArguments(bundle2);
            this.f15186r0.show(requireActivity().getSupportFragmentManager(), OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
            return;
        }
        kVar.v(bVar, this.f15188t0);
        D0(str);
        B0(1, false);
    }

    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f15190v0.n(getActivity(), this.f15175g0);
    }

    public void onCreate(@Nullable Bundle bundle) {
        Context applicationContext;
        super.onCreate(bundle);
        setRetainInstance(true);
        if (b.i(getContext(), OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG) && (applicationContext = requireContext().getApplicationContext()) != null && this.f15184p0 == null) {
            this.f15184p0 = new OTPublishersHeadlessSDK(applicationContext);
        }
        s activity = getActivity();
        if (b.i(activity, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG)) {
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

    @RequiresApi
    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        onCreateDialog.setOnShowListener(new h0(this));
        return onCreateDialog;
    }

    @RequiresApi
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        boolean z10;
        this.f15182n0 = getContext();
        k2 a10 = k2.f15206f0.a(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG, this.f15188t0, this.f15189u0);
        this.f15185q0 = a10;
        a10.z0(this.f15184p0);
        OTConfiguration oTConfiguration = this.f15189u0;
        boolean z11 = false;
        Bundle a11 = androidx.core.os.d.a(y.a(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG));
        a1 a1Var = new a1();
        a1Var.setArguments(a11);
        a1Var.O = oTConfiguration;
        this.f15186r0 = a1Var;
        a1Var.Q = this;
        a1 a1Var2 = this.f15186r0;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f15184p0;
        a1Var2.getClass();
        a1Var2.L = oTPublishersHeadlessSDK;
        k kVar = new k();
        this.f15190v0 = kVar;
        View c10 = kVar.c(this.f15182n0, layoutInflater, viewGroup, fd.e.fragment_ot_pc);
        RecyclerView recyclerView = (RecyclerView) c10.findViewById(fd.d.preferences_list);
        this.Y = recyclerView;
        recyclerView.setHasFixedSize(true);
        this.Y.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.Y.setNestedScrollingEnabled(false);
        this.f15181m0 = (RelativeLayout) c10.findViewById(fd.d.pc_layout);
        this.f15183o0 = (RelativeLayout) c10.findViewById(fd.d.footer_layout);
        this.K = (TextView) c10.findViewById(fd.d.main_text);
        this.L = (TextView) c10.findViewById(fd.d.preferences_header);
        this.f15173a0 = (Button) c10.findViewById(fd.d.btn_confirm_choices);
        this.I = (TextView) c10.findViewById(fd.d.main_info_text);
        this.f15176h0 = (ImageView) c10.findViewById(fd.d.close_pc);
        this.f15179k0 = (TextView) c10.findViewById(fd.d.close_pc_text);
        this.f15180l0 = (Button) c10.findViewById(fd.d.close_pc_button);
        this.F0 = (TextView) c10.findViewById(fd.d.ot_pc_vendor_sdk_list_section_header);
        this.G0 = (TextView) c10.findViewById(fd.d.view_all_sdks);
        this.H0 = c10.findViewById(fd.d.ot_pc_vendor_sdk_list_header_line_break);
        this.I0 = c10.findViewById(fd.d.ot_pc_vendor_list_line_break);
        this.O = (TextView) c10.findViewById(fd.d.view_all_vendors);
        this.f15174f0 = (Button) c10.findViewById(fd.d.btn_reject_PC);
        this.Z = (Button) c10.findViewById(fd.d.btn_allow_all);
        this.P = (TextView) c10.findViewById(fd.d.cookie_policy_link);
        this.f15177i0 = (ImageView) c10.findViewById(fd.d.pc_logo);
        this.f15178j0 = (ImageView) c10.findViewById(fd.d.text_copy);
        this.f15192x0 = c10.findViewById(fd.d.ot_pc_vendor_sdk_list_section_divider);
        this.C0 = c10.findViewById(fd.d.dsId_divider);
        this.f15193y0 = c10.findViewById(fd.d.ot_pc_allow_all_layout_top_divider);
        this.f15194z0 = c10.findViewById(fd.d.ot_pc_preferences_header_top_divider);
        this.A0 = c10.findViewById(fd.d.ot_pc_preferences_list_top_divider);
        this.B0 = c10.findViewById(fd.d.pc_title_divider);
        this.Q = (TextView) c10.findViewById(fd.d.dsid_title);
        this.R = (TextView) c10.findViewById(fd.d.dsid);
        this.S = (TextView) c10.findViewById(fd.d.time_stamp);
        this.T = (TextView) c10.findViewById(fd.d.time_stamp_title);
        this.X = (TextView) c10.findViewById(fd.d.dsid_description);
        this.D0 = (TextView) c10.findViewById(fd.d.view_powered_by_logo);
        this.f15190v0.p(this.f15183o0, this.f15182n0);
        this.Z.setOnClickListener(this);
        this.f15176h0.setOnClickListener(this);
        this.f15179k0.setOnClickListener(this);
        this.f15180l0.setOnClickListener(this);
        this.f15173a0.setOnClickListener(this);
        this.f15174f0.setOnClickListener(this);
        this.P.setOnClickListener(this);
        this.O.setOnClickListener(this);
        this.G0.setOnClickListener(this);
        this.f15178j0.setOnClickListener(this);
        this.E0 = new c();
        if (b.i(this.f15182n0, OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG)) {
            int b10 = k.b(this.f15182n0, this.f15189u0);
            this.J0 = b10;
            if (!this.E0.m(this.f15184p0, this.f15182n0, b10)) {
                dismiss();
            }
            this.f15191w0 = this.E0.f15647v;
            try {
                v.e eVar = new v.e();
                eVar.c(this.f15182n0, this.J0, this.f15184p0);
                this.L0 = !((ArrayList) eVar.a(x.j(eVar.f15669b))).isEmpty();
                f fVar = null;
                Context context = this.f15182n0;
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
                String str = "";
                if (x.v(context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                    fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", str));
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    sharedPreferences = fVar;
                }
                String string = sharedPreferences.getString("OT_TEMPLATE_TYPE", str);
                if (!b.c.o(string)) {
                    str = string;
                }
                if ("IAB2".equalsIgnoreCase(str) || "IAB2V2".equalsIgnoreCase(str)) {
                    z11 = true;
                }
                this.K0 = z11;
                H0(this.E0.f15626a, this.K);
                n0.w0(this.K, true);
                H0(this.E0.f15627b, this.I);
                H0(this.E0.f15630e, this.P);
                b.e(this.P, this.E0.f15646u.D.a());
                TextView textView = this.P;
                v vVar = this.f15191w0;
                if (vVar == null || vVar.f14109a) {
                    textView.setPaintFlags(textView.getPaintFlags() | 8);
                }
                H0(this.E0.f15631f, this.F0);
                n0.w0(this.F0, true);
                H0(this.E0.f15632g, this.O);
                H0(this.E0.f15633h, this.G0);
                String str2 = this.E0.f15644s;
                if (!b.c.o(str2)) {
                    n.d.e(this.O, str2);
                    n.d.e(this.G0, str2);
                    k.s(this.f15178j0, str2);
                }
                b();
                n.a aVar = this.E0.f15635j;
                H0(aVar, this.L);
                n0.w0(this.L, true);
                F0(this.E0.f15636k, this.Z);
                F0(this.E0.f15637l, this.f15174f0);
                F0(this.E0.f15638m, this.f15173a0);
                this.Y.setAdapter(new n(this.f15182n0, this.E0, this.f15184p0, this.f15188t0, this, this.f15189u0));
                String str3 = this.E0.f15643r;
                this.f15181m0.setBackgroundColor(Color.parseColor(str3));
                this.Y.setBackgroundColor(Color.parseColor(str3));
                this.f15183o0.setBackgroundColor(Color.parseColor(str3));
                OTLogger.a(3, "OT_Automation", "BG color PC: " + str3);
                G0(this.E0.f15639n, this.f15176h0, this.f15179k0, this.f15180l0);
                d();
                if (this.E0.J) {
                    k.o(this.C0, 10);
                    k.o(this.f15192x0, 10);
                    k.o(this.f15193y0, 10);
                    k.o(this.f15194z0, 10);
                }
                E0(aVar);
                c();
                this.E0.d(this.D0, this.f15189u0);
                e();
            } catch (RuntimeException e10) {
                OTLogger.a(6, "PreferenceCenter", "error while populating  PC fields" + e10.getMessage());
            }
        }
        return c10;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.f15188t0 = null;
    }
}

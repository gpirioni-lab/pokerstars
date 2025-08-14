package q;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import b.c;
import com.google.android.material.R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import d.b;
import fd.d;
import fd.e;
import fd.g;
import java.util.Map;
import n.k;
import q.a;
import q.e0;
import q.p;
import q.t;

public class j extends BottomSheetDialogFragment implements p.a, a.C0190a, e0.a, t.a {
    public BottomSheetBehavior<View> I;
    public FrameLayout K;
    public BottomSheetDialog L;
    public Context O;
    public OTPublishersHeadlessSDK P;
    public d.a Q;
    public int R;
    public k S;
    public int T;
    public Fragment X;
    public OTConfiguration Y;

    @NonNull
    public static j B0(@NonNull String str, @NonNull d.a aVar, int i10, @Nullable OTConfiguration oTConfiguration) {
        j jVar = new j();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, str);
        jVar.setArguments(bundle);
        jVar.Q = aVar;
        jVar.R = i10;
        jVar.Y = oTConfiguration;
        return jVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C0(DialogInterface dialogInterface) {
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogInterface;
        this.L = bottomSheetDialog;
        D0(bottomSheetDialog);
        FrameLayout frameLayout = (FrameLayout) this.L.findViewById(R.id.design_bottom_sheet);
        this.K = frameLayout;
        if (frameLayout != null) {
            this.I = BottomSheetBehavior.from(frameLayout);
        }
        this.L.setCancelable(false);
        this.L.setCanceledOnTouchOutside(false);
        this.I.setSkipCollapsed(true);
        this.I.setHideable(false);
        this.I.setPeekHeight(a());
        this.L.setOnKeyListener(new i(this));
    }

    /* access modifiers changed from: private */
    public void E0(String str, int i10) {
        OTLogger.a(4, "OneTrust", "Saving Consent on BG thread");
        this.P.saveConsent(str);
        this.S.v(new b(i10), this.Q);
        b bVar = new b(17);
        bVar.f10792d = str;
        this.S.v(bVar, this.Q);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean G0(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        if (i10 != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        b();
        return false;
    }

    public final void D0(BottomSheetDialog bottomSheetDialog) {
        if (getActivity() != null && bottomSheetDialog == null) {
            OTLogger.a(3, "OTTV", "setupFullHeight: null instance found, recreating bottomSheetDialog");
            bottomSheetDialog = new BottomSheetDialog(getActivity());
        }
        FrameLayout frameLayout = (FrameLayout) bottomSheetDialog.findViewById(d.f25321d1);
        this.K = frameLayout;
        if (frameLayout != null) {
            this.I = BottomSheetBehavior.from(frameLayout);
            ViewGroup.LayoutParams layoutParams = this.K.getLayoutParams();
            int a10 = a();
            if (layoutParams != null) {
                layoutParams.height = a10;
            }
            this.K.setLayoutParams(layoutParams);
            this.I.setState(3);
        }
    }

    public final void F0(@Nullable Map<String, String> map, boolean z10, boolean z11) {
        this.S.v(new b(12), this.Q);
        d.a aVar = this.Q;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.P;
        OTConfiguration oTConfiguration = this.Y;
        e0 e0Var = new e0();
        Bundle bundle = new Bundle();
        bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
        e0Var.setArguments(bundle);
        e0Var.O = aVar;
        e0Var.L = this;
        e0Var.K = oTPublishersHeadlessSDK;
        e0Var.f13609g0 = oTPublishersHeadlessSDK.getOtVendorUtils();
        e0Var.f13608f0 = z10;
        e0Var.f13607a0 = map;
        e0Var.f13628z0 = OTVendorListMode.IAB;
        e0Var.B0 = oTConfiguration;
        if (z11) {
            e0Var.f13628z0 = OTVendorListMode.GOOGLE;
        }
        getChildFragmentManager().q().q(d.tv_main_lyt, e0Var).h(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG).i();
    }

    public final void H0(@NonNull String str, int i10) {
        new Thread(new h(this, str, i10)).start();
        dismiss();
    }

    public final int a() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (getActivity() != null) {
            getActivity().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        } else {
            OTLogger.a(6, "OneTrust", "TV: getActivity() returned null");
        }
        return displayMetrics.heightPixels;
    }

    public final void b() {
        String str;
        int i10 = this.T;
        String str2 = OTConsentInteractionType.PC_CLOSE;
        if (i10 == 0) {
            this.S.v(new b(2), this.Q);
            str = OTConsentInteractionType.BANNER_CLOSE;
        } else {
            str = str2;
        }
        if (this.T == 1) {
            this.S.v(new b(6), this.Q);
            this.T = 0;
        } else {
            str2 = str;
        }
        if (this.T == 3) {
            this.S.v(new b(13), this.Q);
            this.T = 0;
        }
        int i11 = this.T;
        if (i11 == 4 || 5 == i11) {
            this.S.v(new b(13), this.Q);
            this.T = 1;
        }
        if (this.T == 6) {
            this.S.v(new b(26), this.Q);
            this.T = 1;
        }
        if (!str2.equals(OTConsentInteractionType.BANNER_CLOSE)) {
            getChildFragmentManager().i1();
        }
        if (getChildFragmentManager().u0() <= 1 && !str2.equals(OTConsentInteractionType.BANNER_CLOSE)) {
            b bVar = new b(17);
            bVar.f10792d = str2;
            this.S.v(bVar, this.Q);
            dismiss();
        }
    }

    public final void b(int i10) {
        Fragment fragment = this.X;
        if (fragment != null && fragment.getArguments() != null) {
            this.X.getArguments().putInt("OT_TV_FOCUSED_BTN", i10);
        }
    }

    public final void c() {
        this.T = 1;
        d.a aVar = this.Q;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.P;
        OTConfiguration oTConfiguration = this.Y;
        p pVar = new p();
        Bundle bundle = new Bundle();
        bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG);
        pVar.setArguments(bundle);
        pVar.O = aVar;
        pVar.L = this;
        pVar.K = oTPublishersHeadlessSDK;
        pVar.f13688k0 = oTConfiguration;
        getChildFragmentManager().q().q(d.tv_main_lyt, pVar).h(OTFragmentTags.OT_PREFERENCE_CENTER_FRAGMENT_TAG).i();
    }

    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        D0(this.L);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x00da, code lost:
        if (r6.equals(com.onetrust.otpublishers.headless.Public.OTThemeConstants.OT_THEME_APP_COMPACT_LIGHT_NO_ACTION_BAR_LANDSCAPE_FULL_SCREEN) != false) goto L_0x00dc;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onCreate(@androidx.annotation.Nullable android.os.Bundle r9) {
        /*
            r8 = this;
            java.lang.String r0 = "OneTrust"
            super.onCreate(r9)
            androidx.fragment.app.s r9 = r8.getActivity()
            r8.O = r9
            if (r9 == 0) goto L_0x0018
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r1 = r8.P
            if (r1 != 0) goto L_0x0018
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r1 = new com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK
            r1.<init>(r9)
            r8.P = r1
        L_0x0018:
            android.content.Context r9 = r8.O     // Catch:{ Exception -> 0x0060 }
            if (r9 == 0) goto L_0x007a
            p.b r9 = p.b.a()     // Catch:{ Exception -> 0x0060 }
            android.content.Context r1 = r8.O     // Catch:{ Exception -> 0x0060 }
            r9.c(r1)     // Catch:{ Exception -> 0x0060 }
            p.c r9 = p.c.o()     // Catch:{ Exception -> 0x0060 }
            android.content.Context r1 = r8.O     // Catch:{ Exception -> 0x0060 }
            r9.p(r1)     // Catch:{ Exception -> 0x0060 }
            p.a r1 = p.a.h()     // Catch:{ Exception -> 0x0060 }
            android.content.Context r2 = r8.O     // Catch:{ Exception -> 0x0060 }
            r1.b(r2)     // Catch:{ Exception -> 0x0060 }
            n.k r1 = new n.k     // Catch:{ Exception -> 0x0060 }
            r1.<init>()     // Catch:{ Exception -> 0x0060 }
            r8.S = r1     // Catch:{ Exception -> 0x0060 }
            p.d r1 = p.d.d()     // Catch:{ Exception -> 0x0060 }
            android.content.Context r2 = r8.O     // Catch:{ Exception -> 0x0060 }
            org.json.JSONObject r2 = r9.m(r2)     // Catch:{ Exception -> 0x0060 }
            r1.f13307a = r2     // Catch:{ Exception -> 0x0060 }
            p.d r1 = p.d.d()     // Catch:{ Exception -> 0x0060 }
            android.content.Context r2 = r8.O     // Catch:{ Exception -> 0x0060 }
            r1.e(r2)     // Catch:{ Exception -> 0x0060 }
            p.e r1 = p.e.b()     // Catch:{ Exception -> 0x0060 }
            android.content.Context r2 = r8.O     // Catch:{ Exception -> 0x0060 }
            org.json.JSONObject r9 = r9.m(r2)     // Catch:{ Exception -> 0x0060 }
            r1.f13314a = r9     // Catch:{ Exception -> 0x0060 }
            goto L_0x007a
        L_0x0060:
            r9 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "error while initializing data on TV, err = "
            r1.append(r2)
            java.lang.String r9 = r9.getMessage()
            r1.append(r9)
            java.lang.String r9 = r1.toString()
            r1 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r0, r9)
        L_0x007a:
            androidx.fragment.app.s r9 = r8.getActivity()
            java.lang.String r1 = "OT_TV_CONTAINER"
            boolean r1 = v.b.i(r9, r1)
            r2 = 0
            if (r1 == 0) goto L_0x00e7
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "com.onetrust.otpublishers.headless.preference"
            r1.append(r3)
            java.lang.String r4 = "OT_SDK_APP_CONFIGURATION"
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            android.content.SharedPreferences r1 = r9.getSharedPreferences(r1, r2)
            java.lang.String r5 = "OT_UX_SDK_THEME"
            java.lang.String r6 = "NO_SDK_THEME_OVERRIDE"
            java.lang.String r1 = r1.getString(r5, r6)
            boolean r7 = b.c.o(r1)
            if (r7 == 0) goto L_0x00ad
            r1 = r6
        L_0x00ad:
            java.lang.String r7 = "OT_SDK_UI_THEME"
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto L_0x00dc
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r3)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            android.content.SharedPreferences r9 = r9.getSharedPreferences(r1, r2)
            java.lang.String r9 = r9.getString(r5, r6)
            boolean r1 = b.c.o(r9)
            if (r1 == 0) goto L_0x00d3
            goto L_0x00d4
        L_0x00d3:
            r6 = r9
        L_0x00d4:
            java.lang.String r9 = "OT_THEME_APP_COMPACT_LIGHT_NO_ACTION_BAR_LANDSCAPE_FULL_SCREEN"
            boolean r9 = r6.equals(r9)
            if (r9 == 0) goto L_0x00e7
        L_0x00dc:
            r9 = 3
            java.lang.String r1 = "set theme to OT defined theme "
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r9, r0, r1)
            int r9 = fd.g.OTSDKTheme
            r8.setStyle(r2, r9)
        L_0x00e7:
            int r9 = r8.R
            if (r9 != 0) goto L_0x0124
            r8.T = r2
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r9 = r8.Y
            q.a r0 = new q.a
            r0.<init>()
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.lang.String r3 = "FRAGMENT_TAG"
            java.lang.String r4 = "OT_BANNER"
            r1.putString(r3, r4)
            r0.setArguments(r1)
            r0.S = r8
            r0.f13595r0 = r9
            r8.X = r0
            androidx.fragment.app.FragmentManager r9 = r8.getChildFragmentManager()
            androidx.fragment.app.s0 r9 = r9.q()
            r8.b(r2)
            int r0 = fd.d.tv_main_lyt
            androidx.fragment.app.Fragment r1 = r8.X
            androidx.fragment.app.s0 r9 = r9.q(r0, r1)
            androidx.fragment.app.s0 r9 = r9.h(r4)
            r9.i()
            goto L_0x0127
        L_0x0124:
            r8.c()
        L_0x0127:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: q.j.onCreate(android.os.Bundle):void");
    }

    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        onCreateDialog.setOnShowListener(new g(this));
        return onCreateDialog;
    }

    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = this.O;
        int i10 = e.ot_pc_main_tvfragment;
        if (new c().B(context)) {
            layoutInflater = layoutInflater.cloneInContext(new androidx.appcompat.view.d(context, g.f25324b));
        }
        return layoutInflater.inflate(i10, viewGroup, false);
    }

    public void a(int i10) {
        if (i10 == 14) {
            H0(OTConsentInteractionType.PC_CONFIRM, 10);
        }
        if (i10 == 11) {
            H0(OTConsentInteractionType.BANNER_ALLOW_ALL, 3);
        }
        if (i10 == 12) {
            H0(OTConsentInteractionType.BANNER_REJECT_ALL, 4);
        }
        if (i10 == 21) {
            H0(OTConsentInteractionType.PC_ALLOW_ALL, 8);
        }
        if (i10 == 22) {
            H0(OTConsentInteractionType.PC_REJECT_ALL, 9);
        }
        if (i10 == 13) {
            H0(OTConsentInteractionType.BANNER_CLOSE, 2);
        }
        if (i10 == 16) {
            H0(OTConsentInteractionType.BANNER_CONTINUE_WITHOUT_ACCEPTING, 2);
        }
        if (i10 == 15) {
            this.T = 3;
            b(2);
            F0((Map<String, String>) null, false, false);
        }
        if (i10 == 17) {
            this.T = 5;
            F0((Map<String, String>) null, false, false);
        }
        if (i10 == 18) {
            this.T = 4;
            F0((Map<String, String>) null, false, true);
        }
        if (i10 == 32) {
            H0(OTConsentInteractionType.VENDOR_LIST_REJECT_ALL, 20);
        }
        if (i10 == 31) {
            H0(OTConsentInteractionType.VENDOR_LIST_ALLOW_ALL, 19);
        }
        if (i10 == 33) {
            H0(OTConsentInteractionType.VENDOR_LIST_CONFIRM, 14);
        }
        if (i10 == 23) {
            b();
        }
        if (i10 == 42) {
            H0(OTConsentInteractionType.SDK_LIST_REJECT_ALL, 22);
        }
        if (i10 == 41) {
            H0(OTConsentInteractionType.SDK_LIST_ALLOW_ALL, 21);
        }
        if (i10 == 43) {
            H0(OTConsentInteractionType.SDK_LIST_CONFIRM, 23);
        }
    }
}

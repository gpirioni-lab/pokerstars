package com.pokerstars.casinog.fragments;

import ae.d2;
import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.LabeledIntent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.core.content.FileProvider;
import androidx.fragment.app.s;
import com.pokerstars.mf.MfLoggerServiceDelegate;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.d1;
import com.pokerstars.mf.e;
import com.pokerstars.mf.f;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.g;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.Logger;
import com.pokerstars.mpsrv.PYREnvironment;
import com.pokerstars.mpsrv.SendLogsInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import we.h;
import we.i2;
import we.p1;

public final class r8 extends q {
    @NotNull
    public static final a T = new a((DefaultConstructorMarker) null);
    @NotNull
    private f4 O = f4.f31157e.a();
    private int P;
    private long Q;
    private d2 R;
    private MfLoggerServiceDelegate S = new d(this);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final r8 a() {
            return new r8();
        }
    }

    public static final class b extends t6 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ r8 f24455a;

        b(r8 r8Var) {
            this.f24455a = r8Var;
        }

        public void J() {
            if (k1.RESET_TO_LOBBY_ON_LOGOUT.off()) {
                g3.f(this.f24455a, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
            }
        }
    }

    public static final class c implements Navigator.OnCompletedListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f24456a;

        c(String str) {
            this.f24456a = str;
        }

        public void onCompleted(@NotNull Navigator.ActionResult actionResult) {
            String str = this.f24456a;
            if (str != null) {
                i2.x(str, "alert-snackbar-green-style", (View.OnClickListener) null, 4, (Object) null);
            }
        }
    }

    public static final class d extends MfLoggerServiceDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ r8 f24457a;

        static final class a extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ m0<String> f24458l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(m0<String> m0Var) {
                super(0);
                this.f24458l = m0Var;
            }

            @NotNull
            public final String invoke() {
                return String.valueOf(this.f24458l.f39149a);
            }
        }

        d(r8 r8Var) {
            this.f24457a = r8Var;
        }

        public void c(long j10) {
            this.f24457a.O0();
            this.f24457a.I0(z2.r("TXTCLI_Log_Files_Have_Been_SentX", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
        }

        public void d(@NotNull Error error, @NotNull SendLogsInfo sendLogsInfo) {
            m0 m0Var = new m0();
            String message = error.getMessage();
            m0Var.f39149a = "Logs not sent error: " + message;
            String r10 = z2.r("TXTMOB_ErrorX_log_files_have_NOT_been_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
            try {
                s activity = this.f24457a.getActivity();
                if (activity != null) {
                    r8 r8Var = this.f24457a;
                    Context applicationContext = activity.getApplicationContext();
                    PackageManager packageManager = applicationContext.getPackageManager();
                    File file = new File(sendLogsInfo.getArchivePath());
                    if (file.exists() && file.canRead()) {
                        String packageName = applicationContext.getPackageName();
                        Uri uriForFile = FileProvider.getUriForFile(applicationContext, packageName + ".srv_provider", file);
                        Intent intent = new Intent("android.intent.action.SENDTO");
                        intent.setData(UrlUtils.safeParseUri("MfSendLogsFragment", "mailto:"));
                        List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, 0);
                        ArrayList arrayList = new ArrayList();
                        for (ResolveInfo next : queryIntentActivities) {
                            Intent intent2 = new Intent("android.intent.action.SEND");
                            ActivityInfo activityInfo = next.activityInfo;
                            intent2.setComponent(new ComponentName(activityInfo.packageName, activityInfo.name));
                            intent2.putExtra("android.intent.extra.EMAIL", new String[]{sendLogsInfo.getMailTo()});
                            intent2.putExtra("android.intent.extra.SUBJECT", sendLogsInfo.getSubject());
                            intent2.putExtra("android.intent.extra.TEXT", sendLogsInfo.getMessage());
                            intent2.putExtra("android.intent.extra.STREAM", uriForFile);
                            intent2.addFlags(1);
                            arrayList.add(new LabeledIntent(intent2, next.activityInfo.packageName, next.loadLabel(packageManager), next.icon));
                        }
                        if (arrayList.size() > 0) {
                            Intent createChooser = Intent.createChooser((Intent) arrayList.remove(arrayList.size() - 1), z2.r("TXTCLI_Send_Log_Files_to_Support", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
                            createChooser.putExtra("android.intent.extra.INITIAL_INTENTS", (Parcelable[]) arrayList.toArray(new LabeledIntent[0]));
                            r8Var.startActivity(createChooser);
                            r10 = null;
                        } else {
                            r10 = z2.r("TXTMOB_Your_device_is_not_configured__ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
                        }
                    }
                }
            } catch (Exception e10) {
                String localizedMessage = e10.getLocalizedMessage();
                m0Var.f39149a = e10.getMessage();
                r10 = localizedMessage;
            }
            if (((String) m0Var.f39149a) != null) {
                d1.f(new Exception((String) m0Var.f39149a));
                a3.k(a3.f30956a, this, (f) null, (e) null, (f[]) null, new a(m0Var), 7, (Object) null);
            }
            this.f24457a.I0(r10);
        }
    }

    /* access modifiers changed from: private */
    public final void I0(String str) {
        MfLoggerServiceDelegate mfLoggerServiceDelegate = this.S;
        if (mfLoggerServiceDelegate != null) {
            mfLoggerServiceDelegate.b();
        }
        this.S = null;
        g3.f(this, Navigator.AnimationType.SYMMETRIC, new c(str));
    }

    static /* synthetic */ void J0(r8 r8Var, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        r8Var.I0(str);
    }

    @NotNull
    public static final r8 K0() {
        return T.a();
    }

    /* access modifiers changed from: private */
    public static final void L0(r8 r8Var, View view) {
        J0(r8Var, (String) null, 1, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void M0(r8 r8Var, View view) {
        r8Var.N0();
    }

    private final void N0() {
        boolean z10;
        int i10;
        if (PYREnvironment.PYRE_PR == g.x(w.f31748c.e())) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.P = this.O.m("PREFERENCE_SEND_LOG_COUNT");
        long n10 = this.O.n("PREFERENCE_SEND_LOG_DATE");
        this.Q = n10;
        if (n10 + 86400000 < new Date().getTime()) {
            this.P = 0;
        }
        if (this.P < 2 || !z10) {
            d2 d2Var = this.R;
            if (d2Var != null) {
                EditText editText = d2Var.f19368i;
                String obj = editText.getText().toString();
                if (p1.u(obj)) {
                    i10 = obj.length();
                } else {
                    i10 = 0;
                }
                if (i10 < 10) {
                    i2.x(z2.r("TXTCLI_Please_include_a_detailed_expl_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), "alert-snackbar-green-style", (View.OnClickListener) null, 4, (Object) null);
                    return;
                }
                if (i10 > 1024) {
                    obj = obj.substring(0, 1024);
                }
                i2.l(editText);
                d2Var.f19363d.setVisibility(0);
                d2Var.f19365f.setActivated(false);
                d2Var.f19365f.setClickable(false);
                d2Var.f19365f.setAlpha(0.4f);
                Logger.sendLogs(obj);
                return;
            }
            return;
        }
        h.j(z2.r("TXTCLI_You_have_already_sent_us_log_f_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null), this, true, (Runnable) null, (List) null, 0, (String) null, 120, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void O0() {
        this.O.B("PREFERENCE_SEND_LOG_DATE", new Date().getTime());
        this.O.A("PREFERENCE_SEND_LOG_COUNT", this.P + 1);
    }

    @NotNull
    public FragmentDelegate.ScreenOrientation getScreenOrientation() {
        return FragmentDelegate.ScreenOrientation.DEFAULT;
    }

    @NotNull
    public String getStyleName() {
        return "@platform-screen-full-screen";
    }

    @NotNull
    public String i0() {
        return "sn.sendlogs";
    }

    public void onAttach(@NotNull Context context) {
        super.onAttach(context);
        s activity = getActivity();
        if (activity != null) {
            activity.getWindow().setBackgroundDrawableResource(17301673);
            activity.getWindow().setSoftInputMode(32);
        }
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        d2 c10 = d2.c(layoutInflater, viewGroup, false);
        this.R = c10;
        return c10.b();
    }

    public void onDestroyView() {
        this.R = null;
        super.onDestroyView();
    }

    @SuppressLint({"SetTextI18n"})
    public void onViewCreated(@NotNull View view, Bundle bundle) {
        int i10;
        View view2;
        KeyEvent.Callback callback;
        super.onViewCreated(view, bundle);
        d2 d2Var = this.R;
        if (d2Var != null) {
            d2Var.f19362c.setOnClickListener(new p8(this));
            ImageView imageView = d2Var.f19366g;
            if (k1.TRUST_ICON.on()) {
                i10 = 0;
            } else {
                i10 = 4;
            }
            imageView.setVisibility(i10);
            d2Var.f19367h.setText(z2.r("TXTMOB_This_is_a_noreplyX_inbox_which_ELL", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            d2Var.f19369j.setText(z2.r("TXTCLI_Send_Log_Files_to_Support", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            d2Var.f19365f.setText(z2.r("TXTCLI_SEND_LOG_FILES", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            d2Var.f19365f.setOnClickListener(new q8(this));
            Window window = requireActivity().getWindow();
            ViewGroup viewGroup = null;
            if (window != null) {
                view2 = window.getDecorView();
            } else {
                view2 = null;
            }
            if (view2 != null) {
                callback = view2.findViewById(16908290);
            } else {
                callback = null;
            }
            if (callback instanceof ViewGroup) {
                viewGroup = (ViewGroup) callback;
            }
            i2.f28687a.k(viewGroup, requireActivity());
        }
    }

    public boolean shouldClose() {
        return true;
    }

    public void y0(@NotNull View view) {
        super.y0(view);
        com.pokerstars.casinog.views.d.K(view, w1.L(y7.e().h("sendlogs-pop-up-style")));
    }

    /* access modifiers changed from: protected */
    @NotNull
    public t6 z0() {
        return new b(this);
    }
}

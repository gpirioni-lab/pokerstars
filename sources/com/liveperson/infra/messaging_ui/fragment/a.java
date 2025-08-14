package com.liveperson.infra.messaging_ui.fragment;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.MimeTypeMap;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.f;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.g;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s0;
import b0.e;
import b8.a0;
import b8.b0;
import b8.d0;
import b8.e0;
import b8.f0;
import b8.g0;
import b8.l0;
import b8.o0;
import b8.p0;
import b8.q;
import b8.r;
import b8.s;
import b8.v;
import b8.w;
import b8.w0;
import b8.x;
import com.google.android.gms.common.internal.ImagesContract;
import com.liveperson.infra.h;
import com.liveperson.infra.i;
import com.liveperson.infra.messaging_ui.fragment.ConnectionStatusController;
import com.liveperson.infra.messaging_ui.fragment.b;
import com.liveperson.infra.messaging_ui.uicomponents.AmsEnterMessage;
import com.liveperson.infra.messaging_ui.uicomponents.AttachmentMenu;
import com.liveperson.infra.messaging_ui.uicomponents.ScrollDownIndicator;
import com.liveperson.infra.messaging_ui.uicomponents.list.ChatMessageListRecyclerView;
import com.liveperson.infra.messaging_ui.utils.ConversationInBackgroundService;
import com.liveperson.infra.o;
import com.liveperson.infra.ui.view.ui.progress.LPProgressBar;
import com.liveperson.lpdatepicker.DatePickerActivity;
import f7.a;
import ga.a;
import gb.a4;
import gb.n3;
import gb.o3;
import gb.r2;
import gb.z0;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import k8.b;
import na.l;
import o9.m;
import o9.n;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s9.c0;
import s9.u0;
import sa.j0;
import sa.n0;
import y7.p;
import y7.t;
import y7.u;
import y7.y;
import y7.z;

public class a extends Fragment implements p0, k8.b, g0, c, z7.a, sb.b, ConnectionStatusController.a {
    private boolean A0;
    private boolean B0;
    private boolean C0;
    private boolean D0;
    private String E0;
    private boolean F0;
    private boolean G0;
    private View H0;
    protected ChatMessageListRecyclerView I;
    /* access modifiers changed from: private */
    public androidx.activity.result.c<f> I0;
    private androidx.activity.result.c<String> J0;
    protected View K;
    private androidx.activity.result.c<String> K0;
    protected TextView L;
    protected AmsEnterMessage O;
    protected RelativeLayout P;
    protected LPProgressBar Q;
    protected o R;
    protected o S;
    protected o T;
    protected o X;
    protected o Y;
    protected o Z;

    /* renamed from: a0  reason: collision with root package name */
    protected o f18105a0;

    /* renamed from: f0  reason: collision with root package name */
    protected o f18106f0;

    /* renamed from: g0  reason: collision with root package name */
    protected o f18107g0;

    /* renamed from: h0  reason: collision with root package name */
    protected o f18108h0;

    /* renamed from: i0  reason: collision with root package name */
    protected BroadcastReceiver f18109i0;

    /* renamed from: j0  reason: collision with root package name */
    protected b f18110j0;

    /* renamed from: k0  reason: collision with root package name */
    protected e8.d f18111k0;

    /* renamed from: l0  reason: collision with root package name */
    protected String f18112l0;

    /* renamed from: m0  reason: collision with root package name */
    protected k7.a f18113m0;

    /* renamed from: n0  reason: collision with root package name */
    protected com.liveperson.infra.d f18114n0;

    /* renamed from: o0  reason: collision with root package name */
    protected n f18115o0;

    /* renamed from: p0  reason: collision with root package name */
    protected String f18116p0;

    /* renamed from: q0  reason: collision with root package name */
    protected k8.a f18117q0;
    /* access modifiers changed from: private */

    /* renamed from: r0  reason: collision with root package name */
    public AttachmentMenu f18118r0;

    /* renamed from: s0  reason: collision with root package name */
    private ConnectionStatusController f18119s0;

    /* renamed from: t0  reason: collision with root package name */
    private boolean f18120t0 = false;

    /* renamed from: u0  reason: collision with root package name */
    private boolean f18121u0;

    /* renamed from: v0  reason: collision with root package name */
    private boolean f18122v0;

    /* renamed from: w0  reason: collision with root package name */
    private boolean f18123w0;

    /* renamed from: x0  reason: collision with root package name */
    private boolean f18124x0;

    /* renamed from: y0  reason: collision with root package name */
    private Parcelable f18125y0;

    /* renamed from: z0  reason: collision with root package name */
    private ArrayList<Integer> f18126z0;

    /* renamed from: com.liveperson.infra.messaging_ui.fragment.a$a  reason: collision with other inner class name */
    class C0252a implements o9.o {
        C0252a() {
        }

        public void a(h hVar) {
            if (Build.VERSION.SDK_INT >= 23) {
                a aVar = a.this;
                if (!aVar.K2(aVar.getActivity())) {
                    hVar.b();
                } else if (hVar != null) {
                    hVar.a();
                }
            } else if (hVar != null) {
                hVar.a();
            }
        }

        public void b() {
        }
    }

    class b implements AttachmentMenu.c {
        b() {
        }

        public void a() {
            a.this.f18118r0.hide();
            u0.a(a.this.requireActivity());
            if (Build.VERSION.SDK_INT >= 23) {
                a aVar = a.this;
                if (aVar.J2(aVar.getActivity())) {
                    a.this.w2();
                    return;
                }
                return;
            }
            a.this.w2();
        }

        public void b() {
            a.this.f18118r0.hide();
            u0.a(a.this.requireActivity());
            a.this.U1();
        }

        public void c() {
            a.this.f18118r0.hide();
            u0.a(a.this.requireActivity());
            h8.b.a(a.this.I0);
        }
    }

    class c implements n {
        c() {
        }

        public String a() {
            return a.this.f18112l0;
        }

        public String b() {
            return a.this.f18112l0;
        }
    }

    static /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f18130a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f18131b;

        /* renamed from: c  reason: collision with root package name */
        static final /* synthetic */ int[] f18132c;

        /* renamed from: d  reason: collision with root package name */
        static final /* synthetic */ int[] f18133d;

        /* JADX WARNING: Can't wrap try/catch for region: R(25:0|(2:1|2)|3|(2:5|6)|7|9|10|11|13|14|(2:15|16)|17|19|20|21|22|23|24|(2:25|26)|27|29|30|31|32|34) */
        /* JADX WARNING: Can't wrap try/catch for region: R(28:0|1|2|3|(2:5|6)|7|9|10|11|13|14|15|16|17|19|20|21|22|23|24|25|26|27|29|30|31|32|34) */
        /* JADX WARNING: Code restructure failed: missing block: B:35:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0039 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x005e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0068 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x0084 */
        static {
            /*
                ua.g$a[] r0 = ua.g.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f18133d = r0
                r1 = 1
                ua.g$a r2 = ua.g.a.IMAGE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f18133d     // Catch:{ NoSuchFieldError -> 0x001d }
                ua.g$a r3 = ua.g.a.DOCUMENT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f18133d     // Catch:{ NoSuchFieldError -> 0x0028 }
                ua.g$a r4 = ua.g.a.AUDIO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                k8.b$a[] r3 = k8.b.a.values()
                int r3 = r3.length
                int[] r3 = new int[r3]
                f18132c = r3
                k8.b$a r4 = k8.b.a.SHARE     // Catch:{ NoSuchFieldError -> 0x0039 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0039 }
                r3[r4] = r1     // Catch:{ NoSuchFieldError -> 0x0039 }
            L_0x0039:
                int[] r3 = f18132c     // Catch:{ NoSuchFieldError -> 0x0043 }
                k8.b$a r4 = k8.b.a.OPEN     // Catch:{ NoSuchFieldError -> 0x0043 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0043 }
                r3[r4] = r0     // Catch:{ NoSuchFieldError -> 0x0043 }
            L_0x0043:
                l9.b$b[] r3 = l9.b.C0386b.values()
                int r3 = r3.length
                int[] r3 = new int[r3]
                f18131b = r3
                l9.b$b r4 = l9.b.C0386b.PHONE     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r3[r4] = r1     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r3 = f18131b     // Catch:{ NoSuchFieldError -> 0x005e }
                l9.b$b r4 = l9.b.C0386b.EMAIL     // Catch:{ NoSuchFieldError -> 0x005e }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x005e }
                r3[r4] = r0     // Catch:{ NoSuchFieldError -> 0x005e }
            L_0x005e:
                int[] r3 = f18131b     // Catch:{ NoSuchFieldError -> 0x0068 }
                l9.b$b r4 = l9.b.C0386b.URL     // Catch:{ NoSuchFieldError -> 0x0068 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0068 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0068 }
            L_0x0068:
                int[] r2 = f18131b     // Catch:{ NoSuchFieldError -> 0x0073 }
                l9.b$b r3 = l9.b.C0386b.NAVIGATION     // Catch:{ NoSuchFieldError -> 0x0073 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0073 }
                r4 = 4
                r2[r3] = r4     // Catch:{ NoSuchFieldError -> 0x0073 }
            L_0x0073:
                f7.c[] r2 = f7.c.values()
                int r2 = r2.length
                int[] r2 = new int[r2]
                f18130a = r2
                f7.c r3 = f7.c.CLOSE     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2[r3] = r1     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r1 = f18130a     // Catch:{ NoSuchFieldError -> 0x008e }
                f7.c r2 = f7.c.OPEN     // Catch:{ NoSuchFieldError -> 0x008e }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x008e }
                r1[r2] = r0     // Catch:{ NoSuchFieldError -> 0x008e }
            L_0x008e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.liveperson.infra.messaging_ui.fragment.a.d.<clinit>():void");
        }
    }

    static {
        g.G(true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A1(Context context, Intent intent) {
        com.liveperson.infra.d dVar;
        boolean booleanExtra = intent.getBooleanExtra("is_typing", false);
        String stringExtra = intent.getStringExtra("originator_id");
        if (!booleanExtra || !((dVar = this.f18114n0) == null || dVar.d() == com.liveperson.infra.n.CLOSE)) {
            p2(booleanExtra, stringExtra);
        }
    }

    private void A2(j0 j0Var) {
        z0 z0Var = j0Var.f28014e;
        String D02 = z0Var.D0();
        if (D02 != null) {
            u7.c.f17176a.a("ConversationFragment", "handleConversationClosed: hiding CoBrows fragment and removing from view");
            m1();
            this.I.w(D02);
            z0Var.E1((String) null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B1(Context context, Intent intent) {
        String stringExtra = intent.getStringExtra("automaticMessageKey");
        String stringExtra2 = intent.getStringExtra("dialogId");
        if (intent.getBooleanExtra("newMessages", false)) {
            ChatMessageListRecyclerView chatMessageListRecyclerView = this.I;
            if (!(chatMessageListRecyclerView == null || chatMessageListRecyclerView.getAdapter() == null)) {
                this.I.getAdapter().notifyDataSetChanged();
            }
            u7.c cVar = u7.c.f17176a;
            cVar.a("ConversationFragment", "CoBrowseLogic cobrowsefragment registerCobrowseReceivedReceiver received system message " + cVar.m(stringExtra));
        }
        String D02 = n0.b().a().f28014e.D0();
        u7.c cVar2 = u7.c.f17176a;
        cVar2.a("ConversationFragment", "automaticMessageKey: " + cVar2.m(stringExtra) + " for dialogId: " + stringExtra2);
        if (D02 != null && D02.equals(stringExtra2)) {
            if (stringExtra.equals("COLLABORATION_CALL_ENDED_BY_CONSUMER") || stringExtra.equals("COLLABORATION_CALL_ENDED_BY_AGENT") || stringExtra.equals("COLLABORATION_CALL_DECLINED") || stringExtra.equals("COLLABORATION_CALL_CANCEL_INVITATION") || stringExtra.equals("COLLABORATION_CALL_NOT_JOINED") || stringExtra.equals("COLLABORATION_CALL_TIMEOUT") || stringExtra.equals("COLLABORATION_CALL_ENDED")) {
                cVar2.i("ConversationFragment", "registerCobrowseReceivedReceiver: Remove CoBrows message from view");
                this.I.w(stringExtra2);
                n0.b().a().f28014e.E1((String) null);
            }
        }
    }

    private void B2(o oVar) {
        if (oVar != null) {
            oVar.f();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C1(Context context, Intent intent) {
        if (intent != null) {
            u0.a(requireActivity());
            String stringExtra = intent.getStringExtra("dialogId");
            String stringExtra2 = intent.getStringExtra(ImagesContract.URL);
            String stringExtra3 = intent.getStringExtra("action");
            if (!intent.getBooleanExtra("join", false)) {
                ta.c.f28356i.c(this.f18112l0, stringExtra2, stringExtra3);
            } else if (stringExtra2 == null || stringExtra2.isEmpty()) {
                u7.c.f17176a.a("ConversationFragment", "CoBrowseLogic url is NULL");
            } else {
                r2(stringExtra, stringExtra2);
            }
        }
    }

    private void C2(o... oVarArr) {
        for (o B2 : oVarArr) {
            B2(B2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D1(Context context, Intent intent) {
        String i10;
        String stringExtra = intent.getStringExtra("BROADCAST_KEY_BRAND_ID");
        if ("BROADCAST_KEY_SOCKET_READY_ACTION".equals(intent.getAction())) {
            if (this.f18112l0.equals(stringExtra)) {
                boolean booleanExtra = intent.getBooleanExtra("BROADCAST_KEY_SOCKET_READY_EXTRA", false);
                u7.c cVar = u7.c.f17176a;
                cVar.i("ConversationFragment", "Connection changed! new status: " + booleanExtra + " last status: " + this.f18121u0);
                if (this.f18121u0 != booleanExtra) {
                    this.f18121u0 = booleanExtra;
                    f(booleanExtra);
                }
            }
        } else if ("BROADCAST_AMS_CONNECTION_UPDATE_ACTION".equals(intent.getAction())) {
            if (this.f18112l0.equals(stringExtra)) {
                boolean booleanExtra2 = intent.getBooleanExtra("BROADCAST_AMS_CONNECTION_UPDATE_EXTRA", false);
                this.O.S(booleanExtra2);
                if (booleanExtra2 && (i10 = w7.b.e().i("otelDomainConsumerSdk", this.f18112l0, (String) null)) != null) {
                    z8.b.f18967a.f(i10);
                }
                q2(!booleanExtra2);
            }
        } else if ("BROADCAST_KEY_AUTH_COMPLETED_ACTION".equals(intent.getAction())) {
            ChatMessageListRecyclerView chatMessageListRecyclerView = this.I;
            if (chatMessageListRecyclerView != null) {
                chatMessageListRecyclerView.v();
            }
            this.G0 = true;
            if (this.F0 && m7.b.b(p.lp_hide_ui_until_auth)) {
                this.H0.setVisibility(8);
            }
        } else if ("BROADCAST_SOCKET_OPEN_ACTION".equals(intent.getAction())) {
            this.F0 = true;
            if (this.G0 && m7.b.b(p.lp_hide_ui_until_auth)) {
                this.H0.setVisibility(8);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E1(Context context, Intent intent) {
        String stringExtra = intent.getStringExtra("CONVERSATION_TARGET_ID");
        u7.c cVar = u7.c.f17176a;
        cVar.a("ConversationFragment", "Got update on brand - conversation state: " + stringExtra);
        if (this.f18115o0.a().equals(stringExtra) && intent.getAction() != null) {
            if (intent.getAction().equals("BROADCAST_UPDATE_CONVERSATION_CLOSED")) {
                i1(intent.getStringExtra("CONVERSATION_ID"));
            } else if (intent.getAction().equals("BROADCAST_UPDATE_CSAT_CONVERSATION")) {
                j1(intent.getStringExtra("CONVERSATION_ID"), f7.c.values()[intent.getIntExtra("CONVERSATION_STATE", -1)], a.C0257a.parse(intent.getIntExtra("CONVERSATION_SHOWED_CSAT", a.C0257a.NO_VALUE.getValue())), intent.getStringExtra("CONVERSATION_ASSIGNED_AGENT"));
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F1(Context context, Intent intent) {
        String stringExtra = intent.getStringExtra("KEY_DIALOG_TARGET_ID");
        u7.c cVar = u7.c.f17176a;
        cVar.a("ConversationFragment", "Got update on brand - dialog state: " + stringExtra);
        if (this.f18115o0.a().equals(stringExtra) && intent.getAction() != null && intent.getAction().equals("BROADCAST_UPDATE_DIALOG_CLOSED")) {
            h1(intent.getStringExtra("DIALOG_ID"));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G1(Context context, Intent intent) {
        s2(intent.getStringExtra("KEY_FILE_UPLOAD_ERROR"));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H1(Context context, Intent intent) {
        u7.c.f17176a.a("ConversationFragment", "Got PCI update onBroadcastReceived");
        if (intent != null) {
            String stringExtra = intent.getStringExtra(ImagesContract.URL);
            String stringExtra2 = intent.getStringExtra("invitation_id");
            String stringExtra3 = intent.getStringExtra("form_title");
            if (!stringExtra.isEmpty()) {
                v2(stringExtra, stringExtra2, stringExtra3);
            }
        }
    }

    private void H2(String str, String str2) {
        this.E0 = str;
        this.f18110j0.l(str, str2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I1(Context context, Intent intent) {
        if (getFragmentManager() != null) {
            a8.g.z0().show(getFragmentManager(), "NewUserDialog");
        }
    }

    private void I2() {
        boolean z10;
        j0 a10 = n0.b().a();
        o3 u10 = a10.f28014e.u();
        gb.c c10 = a10.f28011b.c(this.f18112l0);
        if (c10 == null || !c10.h()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (u10 == null || !z10) {
            H2((String) null, (String) null);
            this.f18110j0.k((String) null);
            return;
        }
        String a11 = u10.a();
        a10.f28015f.Y(a11).h(new x(this, a11)).c();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J1() {
        this.I.requestFocus();
        this.I.k();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K1() {
        this.O.requestFocus();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L1(String str, a4 a4Var) {
        if (a4Var != null) {
            u7.c.f17176a.i("ConversationFragment", "Agent available, showing csat screen.");
            M1(str);
            u2(a4Var.h(), a4Var.a(), str);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N1(String str, j0 j0Var, String str2, ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            if (((o3) it.next()).h() == f7.g.POST_SURVEY) {
                z10 = true;
            }
        }
        if (z10 || TextUtils.isEmpty(str)) {
            i.instance.postOnMainThread(new w(this, str2));
        } else {
            j0Var.f28015f.Y(str).h(new v(this, str2)).c();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O1(String str, a4 a4Var) {
        if (a4Var == null) {
            H2((String) null, (String) null);
            this.f18110j0.k((String) null);
        } else if (!TextUtils.isEmpty(a4Var.h())) {
            H2(a4Var.h(), a4Var.a());
            this.f18110j0.k(str);
        }
    }

    private void P1() {
        try {
            if (this.D0) {
                return;
            }
            if (n0.b().a().f28011b.p(this.f18112l0)) {
                if (!this.B0 && !this.C0) {
                    Y0();
                }
                n0.b().a().s0(this.f18112l0, 0);
                return;
            }
            n0.b().a().s0(this.f18112l0, (long) m7.b.g(u.background_timeout_short_ms));
        } catch (Exception unused) {
            u7.c.f17176a.d("ConversationFragment", r7.a.ERR_000000ED, "Failed to clear database or to close socket.");
        }
    }

    private void Q1() {
        j0 a10 = n0.b().a();
        k7.a i10 = a10.f28011b.i(this.f18112l0);
        if (i10 != null && !i10.equals(this.f18113m0)) {
            this.f18113m0 = i10;
        }
        a10.t0(this.f18112l0, this.f18113m0, this.f18114n0);
    }

    public static a R1(String str, k7.a aVar, com.liveperson.infra.d dVar, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putString(i.KEY_BRAND_ID, str);
        bundle.putParcelable(i.KEY_AUTH_KEY, aVar);
        bundle.putBoolean(i.KEY_READ_ONLY, dVar.g());
        bundle.putParcelable(i.KEY_VIEW_PARAMS, dVar);
        bundle.putBoolean("SDKMode", z10);
        a aVar2 = new a();
        aVar2.setArguments(bundle);
        return aVar2;
    }

    private void T0() {
        String str;
        if (TextUtils.isEmpty(this.E0)) {
            str = getString(y.lp_accessibility_agent_is_typing);
        } else {
            str = getString(y.lp_accessibility_is_typing, this.E0);
        }
        p(str);
    }

    private void U0(CharSequence charSequence) {
        View view = this.K;
        if (view != null) {
            view.announceForAccessibility(charSequence);
        }
    }

    private void V0(CharSequence charSequence) {
        View view = this.K;
        if (view != null) {
            if (TextUtils.equals(charSequence, view.getContentDescription())) {
                this.K.setContentDescription("");
            }
            this.K.setContentDescription(charSequence);
        }
    }

    private void V1(String str) {
        b8.n0 n0Var = (b8.n0) getChildFragmentManager().n0(b8.n0.class.getSimpleName());
        if (n0Var == null) {
            n0Var = b8.n0.A0(str);
        }
        n2(false);
        s0 q10 = getChildFragmentManager().q();
        String str2 = b8.n0.Q;
        q10.h(str2);
        q10.c(t.lpui_fragment_child_container, n0Var, str2);
        q10.i();
    }

    private void W1() {
        this.I0 = registerForActivityResult(new e(), new e0(this));
        u7.c.f17176a.a("ConversationFragment", "preparePhotoPickerActivity");
    }

    private void X0() {
        this.f18117q0.k((k8.c) null);
    }

    private void X1() {
        boolean z10;
        j0 a10 = n0.b().a();
        if (a10 == null) {
            u7.c.f17176a.p("ConversationFragment", "refreshLoadingViewOption: Messaging is not initialized");
            return;
        }
        int i10 = 0;
        if (a10.c0()) {
            z10 = a10.f28010a.p(this.f18112l0);
        } else {
            z10 = false;
        }
        if (!m7.b.b(p.lp_hide_ui_until_auth) || z10) {
            View view = this.H0;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        this.F0 = false;
        this.G0 = false;
        if (this.H0 != null) {
            if (a10.P().e()) {
                i10 = 8;
            }
            this.H0.setVisibility(i10);
        }
    }

    private void Y0() {
        u7.c.f17176a.a("ConversationFragment", "clearDBToReFetchHistoryFromTheServer");
        w7.b.e().j("hide_closed_conversations", this.f18112l0);
        n0.b().a().f28010a.d(this.f18112l0);
        n0.b().a().q(this.f18112l0);
        s9.p.b(getActivity().getApplicationContext().getFilesDir());
    }

    private void Z0() {
        this.f18117q0 = new k8.i(this.f18126z0, this.A0);
        if (m7.b.b(p.contextual_menu_on_toolbar)) {
            this.f18117q0 = new k8.i(this.f18126z0, this.A0);
        } else {
            this.f18117q0 = new k8.o(this.f18126z0, this.A0);
        }
        this.f18117q0.l(this);
    }

    private void Z1() {
        o oVar = this.f18106f0;
        if (oVar == null) {
            this.f18106f0 = new o.b().b("agent_typing").c(new b8.t(this));
        } else {
            oVar.e();
        }
    }

    private void a1(Fragment fragment) {
        if (fragment != null && !fragment.isAdded()) {
            s0 q10 = getChildFragmentManager().q();
            q10.p(fragment);
            q10.i();
            getChildFragmentManager().i0();
        }
    }

    private ga.a b1() {
        return (ga.a) getChildFragmentManager().n0(ga.a.S.a());
    }

    private b8.c c1() {
        return (b8.c) getChildFragmentManager().n0("CaptionPreviewFragment");
    }

    private b8.f d1() {
        return (b8.f) getChildFragmentManager().n0("CobrowseFragment");
    }

    private l0 e1() {
        return (l0) getChildFragmentManager().n0("FeedbackFragment");
    }

    private void f(boolean z10) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("ConversationFragment", "onConnectionChanged isConnected = " + z10);
        this.O.f(z10);
        ChatMessageListRecyclerView chatMessageListRecyclerView = this.I;
        if (chatMessageListRecyclerView != null) {
            chatMessageListRecyclerView.f(z10);
        }
        if (z10) {
            j0 a10 = n0.b().a();
            String str = this.f18112l0;
            a10.a(str, str, p8.b.ACTIVE);
            n0.b().a().f28013d.p1(this.f18112l0);
        }
        if (getActivity() instanceof m) {
            ((m) getActivity()).f(z10);
        }
        l0 e12 = e1();
        if (e12 != null) {
            e12.f(z10);
        }
    }

    private b8.n0 f1() {
        return (b8.n0) getChildFragmentManager().n0(b8.n0.Q);
    }

    private w0 g1() {
        return (w0) getChildFragmentManager().n0("SecuredFormFragment");
    }

    private void i2() {
        o oVar = this.f18107g0;
        if (oVar == null) {
            this.f18107g0 = new o.b().b("LP_ON_UNAUTHENTICATED_USER_EXPIRED_INTENT_ACTION").c(new b8.y(this));
        } else {
            oVar.e();
        }
    }

    private static boolean k1(@NonNull Context context, @NonNull String str) {
        try {
            String[] strArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions;
            if (strArr != null) {
                for (String equals : strArr) {
                    if (equals.equals(str)) {
                        return true;
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    private void k2() {
        if (getActivity() == null || !s9.a.a(getActivity())) {
            this.O.post(new r(this));
            return;
        }
        n2(true);
        this.I.post(new q(this));
    }

    private void l1() {
        if (b1() != null) {
            getChildFragmentManager().i1();
            n2(true);
        }
        this.f18110j0.e(false);
    }

    private void l2(String str) {
        try {
            String name = new File(str).getName();
            String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(str).toLowerCase());
            Intent intent = new Intent("android.intent.action.CREATE_DOCUMENT");
            intent.addCategory("android.intent.category.OPENABLE");
            intent.setType(mimeTypeFromExtension);
            intent.putExtra("android.intent.extra.TITLE", name);
            this.B0 = true;
            startActivityForResult(intent, 4);
        } catch (Exception e10) {
            u7.c.f17176a.e("ConversationFragment", r7.a.ERR_000000EE, "createNewFile: Failed to send request to create new file ", e10);
        }
    }

    private void m1() {
        b8.f d12 = d1();
        u7.c cVar = u7.c.f17176a;
        cVar.a("ConversationFragment", "hideCobrowseFragment, fragment = " + d12);
        if (d12 != null && d12.isAdded()) {
            d12.N0();
        }
    }

    private void m2(Intent intent) {
        String str;
        l lVar;
        String str2;
        long longExtra = intent.getLongExtra("RESULT_START_DATE_IN_SECONDS", 0);
        long longExtra2 = intent.getLongExtra("RESULT_END_DATE_IN_SECONDS", 0);
        if (intent.hasExtra("CALENDAR_INIT_INFO")) {
            na.a aVar = (na.a) intent.getParcelableExtra("CALENDAR_INIT_INFO");
            lVar = aVar.e();
            str = aVar.a();
        } else {
            lVar = null;
            str = "";
        }
        String str3 = str;
        u7.c cVar = u7.c.f17176a;
        cVar.i("ConversationFragment", "REQUEST_DATE_PICKER - RESULT_OK: StartDate = " + longExtra + " - EndDate = " + longExtra2 + " - pickerType = " + lVar + " - dateFormat = " + str3);
        Locale e10 = c0.b().e();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("locale = ");
        sb2.append(e10);
        cVar.i("ConversationFragment", sb2.toString());
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(SessionDescription.ATTR_TYPE, "datePickerResponse");
            jSONObject.put(TtmlNode.START, longExtra);
            if (lVar == l.RANGE) {
                jSONObject.put(TtmlNode.END, longExtra2);
            }
        } catch (JSONException e11) {
            Toast.makeText(requireContext(), y.lpmessaging_general_error_message, 0).show();
            u7.c.f17176a.e("ConversationFragment", r7.a.ERR_0000015E, e11.getMessage(), e11);
        }
        u7.c cVar2 = u7.c.f17176a;
        cVar2.i("ConversationFragment", "REQUEST_DATE_PICKER - RESULT_OK: metadata = " + jSONObject.toString());
        if (lVar == l.SINGLE) {
            str2 = h8.g.f18521a.c(longExtra, str3, e10);
        } else {
            str2 = h8.g.f18521a.b(longExtra, longExtra2, str3, e10);
        }
        cVar2.i("ConversationFragment", "REQUEST_DATE_PICKER - RESULT_OK: formatted message = " + str2);
        j0 a10 = n0.b().a();
        String str4 = this.f18112l0;
        a10.O0(str4, str4, str2, new com.liveperson.api.response.model.h(new JSONArray().put(jSONObject)));
    }

    private void n1() {
        this.O.S0(true);
        l0 e12 = e1();
        u7.c cVar = u7.c.f17176a;
        cVar.a("ConversationFragment", "CSAT_FLOW: hideFeedBackFragment, fragment = " + e12);
        if (e12 != null) {
            e12.Z0();
        }
    }

    private void n2(boolean z10) {
        if (!s9.a.a(getActivity())) {
            return;
        }
        if (z10) {
            this.P.setImportantForAccessibility(1);
        } else {
            this.P.setImportantForAccessibility(4);
        }
    }

    private void o1() {
        w0 g12 = g1();
        u7.c cVar = u7.c.f17176a;
        cVar.a("ConversationFragment", "hideSecuredFormFragment, fragment = " + g12);
        if (g12 != null && g12.isAdded()) {
            g12.a0();
        }
    }

    private void o2() {
        this.f18117q0.k(new b8.n(this));
    }

    private void p1() {
        this.K0 = registerForActivityResult(new b0.g(), new d0(this));
    }

    private void p2(boolean z10, String str) {
        if (this.f18122v0) {
            this.I.A(z10, str);
        } else {
            this.f18110j0.b(z10);
        }
        if (this.f18123w0 && z10) {
            T0();
        }
    }

    private void q2(boolean z10) {
        int i10;
        if (!z10 || !m7.b.b(p.f18957s)) {
            i10 = 8;
        } else {
            i10 = 0;
        }
        LPProgressBar lPProgressBar = this.Q;
        if (lPProgressBar != null) {
            lPProgressBar.setVisibility(i10);
        }
    }

    private void r1() {
        s1();
        p1();
    }

    private void r2(String str, String str2) {
        b8.f d12 = d1();
        if (d12 == null || !d12.isAdded()) {
            a1(d12);
            b8.f K02 = b8.f.K0(str2, str, this.f18112l0);
            s0 q10 = getChildFragmentManager().q();
            int i10 = y7.m.lpmessaging_ui_slide_in;
            int i11 = y7.m.lpmessaging_ui_slide_out;
            q10.t(i10, i11, i10, i11);
            q10.c(t.lpui_fragment_child_container, K02, "CobrowseFragment");
            q10.h("CobrowseFragment");
            n2(false);
            q10.i();
        }
    }

    private void s1() {
        this.J0 = registerForActivityResult(new b0.g(), new s(this));
    }

    private void s2(String str) {
        try {
            if (str.equals("Unsupported file size")) {
                String string = getResources().getString(y.lp_not_supported_file_size);
                new AlertDialog.Builder(requireContext(), z.LpAlertDialogCustom).setTitle(string).setMessage(getResources().getString(y.lp_file_size_exceeds)).setCancelable(false).setPositiveButton("OK", (DialogInterface.OnClickListener) null).show();
            }
        } catch (Exception e10) {
            u7.c.f17176a.e("ConversationFragment", r7.a.ERR_000000F1, "Failed to display error dialog.", e10);
        }
    }

    private void t2(String str, String str2) {
        u7.c cVar = u7.c.f17176a;
        cVar.i("ConversationFragment", "Dialog is closed.");
        if (!m7.b.b(p.show_feedback)) {
            cVar.i("ConversationFragment", "show_feedback configuration is set to false");
            return;
        }
        j0 a10 = n0.b().a();
        a10.f28013d.N1(this.f18112l0, str);
        a10.f28014e.o1(str).g(new b8.u(this, str2, a10, str)).c();
    }

    private void u2(String str, String str2, String str3) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("ConversationFragment", "Showing FeedbackFragment - agentNickname = " + cVar.m(str));
        this.O.S0(false);
        l0 e12 = e1();
        if (e12 == null || !e12.isAdded()) {
            a1(e12);
            n0.b().a().f28021l.l();
            l0 P0 = l0.P0(str, str2, str3);
            this.f18110j0.i(true, P0);
            s0 q10 = getChildFragmentManager().q();
            int i10 = y7.m.lpmessaging_ui_slide_in;
            int i11 = y7.m.lpmessaging_ui_slide_out;
            q10.t(i10, i11, i10, i11);
            q10.c(t.lpui_fragment_child_container, P0, "FeedbackFragment");
            q10.h("FeedbackFragment");
            n2(false);
            q10.i();
        }
    }

    private boolean v1(Class<?> cls) {
        for (ActivityManager.RunningServiceInfo runningServiceInfo : ((ActivityManager) getActivity().getSystemService("activity")).getRunningServices(Integer.MAX_VALUE)) {
            if (cls.getName().equals(runningServiceInfo.service.getClassName())) {
                return true;
            }
        }
        return false;
    }

    private void v2(String str, String str2, String str3) {
        w0 g12 = g1();
        if (g12 == null || !g12.isAdded()) {
            a1(g12);
            Bundle bundle = new Bundle();
            bundle.putString(ImagesContract.URL, str);
            bundle.putString("invitation_id", str2);
            bundle.putString("form_title", str3);
            w0 w0Var = new w0();
            w0Var.setArguments(bundle);
            s0 q10 = getChildFragmentManager().q();
            int i10 = y7.m.lpmessaging_ui_slide_in;
            int i11 = y7.m.lpmessaging_ui_slide_out;
            q10.t(i10, i11, i10, i11);
            q10.c(t.lpui_fragment_child_container, w0Var, "SecuredFormFragment");
            q10.h("SecuredFormFragment");
            n2(false);
            u0.a(getActivity());
            q10.i();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w1(Boolean bool) {
        this.D0 = false;
        if (bool.booleanValue()) {
            w2();
            return;
        }
        this.B0 = false;
        boolean d10 = w7.b.e().d("pref_camera_permission_dialog_status", this.f18112l0, false);
        if (getActivity() != null) {
            h8.f.b(this.f18112l0, 2, "android.permission.CAMERA", g7.b.PHOTO_SHARING, d10, getActivity());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x1(Boolean bool) {
        this.D0 = false;
        if (!bool.booleanValue()) {
            boolean d10 = w7.b.e().d("pref_record_permission_dialog_status", this.f18112l0, false);
            if (getActivity() != null) {
                h8.f.b(this.f18112l0, 3, "android.permission.RECORD_AUDIO", g7.b.VOICE_RECORDING, d10, getActivity());
            }
        }
    }

    private void x2() {
        try {
            Intent intent = new Intent(getActivity().getBaseContext(), ConversationInBackgroundService.class);
            intent.putExtra("bundle_brand_id", this.f18112l0);
            getActivity().startService(intent);
        } catch (Exception e10) {
            u7.c.f17176a.e("ConversationFragment", r7.a.ERR_000000E7, "Failed to start ConversationInBackgroundService: ", e10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y1(Uri uri) {
        if (uri != null) {
            y2(uri, s9.r.m(s9.r.l(getActivity(), uri), false), false);
        }
    }

    private void y2(Uri uri, int i10, boolean z10) {
        if (rb.d.a(uri.toString(), getContext()) != ua.g.UNKNOWN) {
            b8.c c12 = c1();
            if (c12 == null || !c12.isAdded()) {
                a1(c12);
                b8.c E02 = b8.c.E0(this.f18112l0, uri.toString(), i10, z10);
                s0 q10 = getChildFragmentManager().q();
                q10.c(t.lpui_fragment_child_container, E02, "CaptionPreviewFragment");
                q10.h("CaptionPreviewFragment");
                n2(false);
                q10.i();
                return;
            }
            return;
        }
        Toast.makeText(getContext(), y.f18965q0, 1).show();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z1(Context context, Intent intent) {
        I2();
    }

    private void z2() {
        try {
            if (v1(ConversationInBackgroundService.class)) {
                getActivity().stopService(new Intent(getActivity().getBaseContext(), ConversationInBackgroundService.class));
            }
        } catch (Exception e10) {
            u7.c.f17176a.e("ConversationFragment", r7.a.ERR_000000E8, "Failed to stop ConversationInBackground service: ", e10);
        }
    }

    public void A(ua.g gVar, String str, String str2, long j10, long j11, String str3) {
        String str4 = str;
        if (TextUtils.isEmpty(str)) {
            j0 a10 = n0.b().a();
            String str5 = this.f18112l0;
            a10.x(gVar, str5, str5, str2, j10, j11, str3);
        } else if (!this.f18117q0.h()) {
            int i10 = d.f18133d[gVar.getCommonFileType().ordinal()];
            if (i10 == 1) {
                V1(str);
            } else if (i10 == 2) {
                n(str, b.a.OPEN);
            }
        }
    }

    public void B() {
        this.f18110j0.g(false);
        if (getActivity() != null) {
            getChildFragmentManager().i1();
        }
        k2();
    }

    /* access modifiers changed from: protected */
    public void D2() {
        e8.d dVar = this.f18111k0;
        if (dVar != null) {
            dVar.m();
        }
        ConnectionStatusController connectionStatusController = this.f18119s0;
        if (connectionStatusController != null) {
            connectionStatusController.A();
        }
    }

    /* access modifiers changed from: protected */
    public void E2() {
        com.liveperson.infra.e.b().i(this.f18115o0.b());
        com.liveperson.infra.e.b().j(this.f18115o0.a());
    }

    /* access modifiers changed from: protected */
    public void F2() {
        E2();
        G2();
        D2();
    }

    /* access modifiers changed from: protected */
    public void G2() {
        C2(this.R, this.S);
        C2(this.Y, this.Z);
        C2(this.T, this.X);
        C2(this.f18106f0, this.f18105a0, this.f18107g0, this.f18108h0);
        if (this.f18109i0 != null) {
            try {
                requireActivity().unregisterReceiver(this.f18109i0);
            } catch (Exception unused) {
            }
        }
    }

    public void H(@NonNull na.a aVar) {
        this.C0 = true;
        Intent intent = new Intent(requireContext(), DatePickerActivity.class);
        intent.putExtra("CALENDAR_INIT_INFO", aVar);
        startActivityForResult(intent, 7);
    }

    public boolean J2(Activity activity) {
        int i10;
        if (!k1(activity, "android.permission.CAMERA")) {
            i10 = 0;
        } else {
            i10 = androidx.core.content.a.checkSelfPermission(activity, "android.permission.CAMERA");
        }
        if (i10 == 0) {
            return true;
        }
        n0.b().a().f28021l.i(g7.b.PHOTO_SHARING);
        this.D0 = true;
        this.K0.a("android.permission.CAMERA");
        return false;
    }

    public boolean K2(Activity activity) {
        if (androidx.core.content.a.checkSelfPermission(activity, "android.permission.RECORD_AUDIO") == 0) {
            return true;
        }
        n0.b().a().f28021l.i(g7.b.VOICE_RECORDING);
        this.D0 = true;
        this.J0.a("android.permission.RECORD_AUDIO");
        return false;
    }

    public void N() {
        if (getActivity() != null) {
            getChildFragmentManager().i1();
        }
        k2();
    }

    public void S1() {
        n0.b().a().f28013d.q1();
    }

    /* access modifiers changed from: protected */
    /* renamed from: T1 */
    public void M1(String str) {
        this.f18116p0 = str;
        e8.d dVar = this.f18111k0;
        if (dVar != null) {
            dVar.g();
        }
        u0.a(getActivity());
    }

    public void U() {
        u7.c cVar = u7.c.f17176a;
        cVar.a("ConversationFragment", "CSAT_FLOW: slideOutFragment, popping back stack");
        this.f18110j0.i(false, (o0) null);
        if (getActivity() != null) {
            getChildFragmentManager().i1();
        }
        cVar.a("ConversationFragment", "CSAT_FLOW: slideOutFragment, popping back stack completed. getFeedbackFragment() = " + e1());
        n0.b().a().f28021l.q();
        k2();
    }

    public void U1() {
        String[] strArr = {"pdf", "docx", "pptx", "xlsx", "jpg", "jpeg", "png", "gif"};
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < 8; i10++) {
            arrayList.add(MimeTypeMap.getSingleton().getMimeTypeFromExtension(strArr[i10]));
        }
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("*/*");
        intent.putExtra("android.intent.extra.MIME_TYPES", (String[]) arrayList.toArray(new String[0]));
        intent.putExtra("android.content.extra.SHOW_ADVANCED", true);
        this.B0 = true;
        startActivityForResult(intent, 1547);
    }

    /* access modifiers changed from: protected */
    public void W0(androidx.fragment.app.s sVar) {
        if (sVar instanceof b) {
            this.f18110j0 = (b) sVar;
        } else {
            this.f18110j0 = new b.a();
        }
    }

    public void Y() {
        if (this.H0.getVisibility() != 8) {
            this.H0.setVisibility(8);
        }
        if (this.I.getVisibility() != 4) {
            this.I.setVisibility(4);
        }
        if (this.L.getVisibility() != 0) {
            this.L.setVisibility(0);
        }
    }

    /* access modifiers changed from: protected */
    public void Y1() {
        o oVar = this.f18105a0;
        if (oVar == null) {
            this.f18105a0 = new o.b().b("BROADCAST_AGENT_CHANGED").b("BROADCAST_KEY_AUTH_COMPLETED_ACTION").c(new b0(this));
        } else {
            oVar.e();
        }
    }

    public void a0() {
        this.f18110j0.j(false, (String) null);
        if (getActivity() != null) {
            getChildFragmentManager().i1();
        }
        k2();
    }

    /* access modifiers changed from: protected */
    public void a2() {
        j2();
        d2();
        e2();
        f2();
        h2();
        c2();
        b2();
        this.f18119s0.u(this);
        Z1();
        i2();
        g2();
        Y1();
    }

    public void b0(int i10, int i11) {
        n0.b().a().J0(this.f18112l0, this.f18116p0, i10, i11);
    }

    /* access modifiers changed from: protected */
    public void b2() {
        o oVar = this.Z;
        if (oVar == null) {
            this.Z = new o.b().b("BROADCAST_COBROWSE_RECEIVED").c(new b8.z(this));
        } else {
            oVar.e();
        }
    }

    /* access modifiers changed from: protected */
    public void c2() {
        o oVar = this.Y;
        if (oVar == null) {
            this.Y = new o.b().b("BROADCAST_COBROWSE_WEBVIEW").c(new b8.c0(this));
        } else {
            oVar.e();
        }
    }

    public void connect() {
        n0.b().a().v(this.f18112l0, this.f18113m0, this.f18114n0);
    }

    public void d(boolean z10, String str) {
        if (!z10) {
            n2(true);
        }
        this.f18110j0.d(z10, str);
    }

    /* access modifiers changed from: protected */
    public void d2() {
        if (this.R == null) {
            o.b b10 = new o.b().b("BROADCAST_KEY_SOCKET_READY_ACTION").b("BROADCAST_AMS_CONNECTION_UPDATE_ACTION").b("BROADCAST_KEY_AUTH_COMPLETED_ACTION");
            u7.c cVar = u7.c.f17176a;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("registerConnectionReceiver - lp_hide_ui_until_auth:");
            int i10 = p.lp_hide_ui_until_auth;
            sb2.append(m7.b.b(i10));
            cVar.a("ConversationFragment", sb2.toString());
            if (m7.b.b(i10)) {
                b10.b("BROADCAST_SOCKET_OPEN_ACTION");
            }
            this.R = b10.c(new b8.o(this));
        }
        this.R.e();
    }

    /* access modifiers changed from: protected */
    public void e2() {
        o oVar = this.S;
        if (oVar == null) {
            this.S = new o.b().b("BROADCAST_UPDATE_CSAT_CONVERSATION").b("BROADCAST_UPDATE_CONVERSATION_CLOSED").c(new a0(this));
        } else {
            oVar.e();
        }
    }

    /* access modifiers changed from: protected */
    public void f2() {
        o oVar = this.T;
        if (oVar == null) {
            this.T = new o.b().b("BROADCAST_UPDATE_CSAT_DIALOG").b("BROADCAST_UPDATE_DIALOG_CLOSED").c(new b8.m(this));
        } else {
            oVar.e();
        }
    }

    public void g(boolean z10) {
        this.f18110j0.g(z10);
    }

    public void g0() {
        if (this.f18125y0 != null) {
            u7.c.f17176a.a("ConversationFragment", "onHistoryLoaded: restoring previous recyclerview state");
            if (this.I.getLayoutManager() != null) {
                this.I.getLayoutManager().onRestoreInstanceState(this.f18125y0);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void g2() {
        o oVar = this.f18108h0;
        if (oVar == null) {
            this.f18108h0 = new o.b().b("BROADCAST_FILE_UPLOAD_FAILED").c(new f0(this));
        } else {
            oVar.e();
        }
    }

    public void h(boolean z10) {
        this.f18110j0.h(z10);
    }

    /* access modifiers changed from: protected */
    public void h1(String str) {
        j0 a10 = n0.b().a();
        m1();
        a10.I0();
        this.I.z(str);
        o3 u10 = a10.f28014e.u();
        if (u10 == null) {
            a10.A0();
        }
        if (u10 != null && u10.h() == f7.g.POST_SURVEY) {
            A2(a10);
        }
        a10.I0();
    }

    /* access modifiers changed from: protected */
    public void h2() {
        o oVar = this.X;
        if (oVar == null) {
            this.X = new o.b().b("BROADCAST_UPDATE_FORM_URL").c(new b8.p(this));
        } else {
            oVar.e();
        }
    }

    /* access modifiers changed from: protected */
    public void i1(String str) {
        j0 a10 = n0.b().a();
        this.I.y(str);
        if (!a10.f28013d.O0(this.f18112l0)) {
            A2(a10);
        }
    }

    public void j(boolean z10, String str) {
        this.f18110j0.j(z10, str);
    }

    /* access modifiers changed from: protected */
    public void j1(String str, f7.c cVar, a.C0257a aVar, String str2) {
        int i10 = d.f18130a[cVar.ordinal()];
        if (i10 == 1) {
            u7.c cVar2 = u7.c.f17176a;
            cVar2.a("ConversationFragment", "handle Dialog Update - conversation is closed. csatShowStatus = " + aVar);
            o1();
            l1();
            p2(false, (String) null);
            if (aVar == a.C0257a.NOT_SHOWN) {
                t2(str, str2);
            } else {
                n1();
            }
        } else if (i10 == 2) {
            n1();
        }
    }

    /* access modifiers changed from: protected */
    public void j2() {
        if (this.f18109i0 == null) {
            this.f18109i0 = sb.a.a(this);
        }
        sb.a.b(this.f18109i0, requireActivity(), this.f18112l0);
    }

    public void l0() {
        if (!m7.b.b(p.lp_hide_ui_until_auth)) {
            this.H0.setVisibility(8);
        } else if (this.F0 && this.G0) {
            this.H0.setVisibility(8);
        } else if (m7.b.b(p.f18957s)) {
            this.H0.setVisibility(8);
        } else {
            this.H0.setVisibility(0);
        }
        if (this.I.getVisibility() != 0) {
            this.I.setVisibility(0);
        }
        if (this.L.getVisibility() != 4) {
            this.L.setVisibility(4);
        }
    }

    public void m(String str) {
        ((ClipboardManager) i.instance.getApplicationContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("", str));
    }

    public void n(String str, b.a aVar) {
        if (TextUtils.isEmpty(str)) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("ConversationFragment", "invalid filepath = " + str + " cannot perform action " + aVar.name());
            return;
        }
        File file = new File(str);
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(str).toLowerCase());
        String str2 = null;
        androidx.fragment.app.s activity = getActivity();
        Uri uriForFile = FileProvider.getUriForFile(activity, i.getFileProviderAuthorityPrefix() + getActivity().getApplicationInfo().packageName, file);
        Intent intent = new Intent();
        int i10 = d.f18132c[aVar.ordinal()];
        if (i10 == 1) {
            intent.setAction("android.intent.action.SEND");
            intent.putExtra("android.intent.extra.STREAM", uriForFile);
            intent.setDataAndType(uriForFile, mimeTypeFromExtension);
            intent.setFlags(1);
            str2 = getResources().getString(y.lp_file_share);
        } else if (i10 == 2) {
            intent.setAction("android.intent.action.VIEW");
            intent.setDataAndType(uriForFile, mimeTypeFromExtension);
            intent.setFlags(1);
            str2 = getResources().getString(y.lp_file_open);
        }
        List<ResolveInfo> queryIntentActivities = getActivity().getPackageManager().queryIntentActivities(intent, 65536);
        if (queryIntentActivities != null && !queryIntentActivities.isEmpty()) {
            for (ResolveInfo resolveInfo : queryIntentActivities) {
                getActivity().grantUriPermission(resolveInfo.activityInfo.packageName, uriForFile, 1);
            }
        }
        this.B0 = true;
        getActivity().startActivity(Intent.createChooser(intent, str2));
    }

    public void o(String str) {
        if (TextUtils.isEmpty(str)) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("ConversationFragment", "invalid filepath = " + str + " cannot save file ");
            return;
        }
        l2(str);
        w7.b.e().n("pref_save_file_path", this.f18112l0, str);
    }

    public void onActivityCreated(Bundle bundle) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("ConversationFragment", "onActivityCreated");
        super.onActivityCreated(bundle);
        W0(getActivity());
        boolean f10 = y7.i.b().f();
        cVar.a("ConversationFragment", "onActivityCreated isInitialized = " + f10);
        String str = "";
        if (!f10) {
            cVar.a("ConversationFragment", "onActivityCreated removing fragment! ");
            try {
                getActivity().getSupportFragmentManager().q().p(this).i();
            } catch (Exception e10) {
                if (getActivity() != null) {
                    str = getActivity().getClass().getName();
                }
                u7.c cVar2 = u7.c.f17176a;
                r7.a aVar = r7.a.ERR_00000150;
                cVar2.e("ConversationFragment", aVar, "onActivityCreated: Failed to remove attached fragment from activity: " + str, e10);
            }
        } else {
            n0.b().a().C0(this.f18112l0);
            n0.b().a().U0(this.f18114n0);
            if (!TextUtils.isEmpty(w7.b.e().i("CONSUMER_UNREGISTER_PUSHER_PREFERENCE_KEY", this.f18112l0, str))) {
                n0.b().a().Z0(this.f18112l0, w7.b.e().i("CONSUMER_UNREGISTER_PUSHER_PREFERENCE_KEY", this.f18112l0, str));
            }
            if (bundle != null) {
                this.f18125y0 = bundle.getParcelable("chat_messaging_list_recycler_view_state");
                u1();
            }
            t1();
            this.E0 = getString(y.brand_name);
            this.f18123w0 = m7.b.b(p.announce_agent_typing);
            this.f18122v0 = m7.b.b(p.show_agent_typing_in_message_bubble);
            this.f18111k0 = new e8.d(getActivity(), getResources(), getView(), this.f18115o0);
            I2();
        }
    }

    public void onActivityResult(int i10, int i11, Intent intent) {
        int i12;
        super.onActivityResult(i10, i11, intent);
        u7.c cVar = u7.c.f17176a;
        cVar.a("ConversationFragment", "onActivityResult: resultCode = " + i11);
        if (i10 == 1546 && i11 == -1) {
            String i13 = w7.b.e().i("pref_lp_photo", this.f18112l0, (String) null);
            if (i13 == null) {
                cVar.d("ConversationFragment", r7.a.ERR_000000EC, "onActivityResult: image URI from preferences is null");
                return;
            }
            y2(Uri.parse(i13), s9.r.m(s9.r.l(getActivity(), Uri.parse(i13)), true), true);
            this.B0 = false;
        } else if (i10 == 1547 && i11 == -1) {
            if (!(intent == null || intent.getData() == null)) {
                if (!rb.d.b(rb.d.a(intent.getData().toString(), getActivity()))) {
                    i12 = s9.r.m(s9.r.l(getActivity(), intent.getData()), false);
                } else {
                    i12 = 0;
                }
                y2(intent.getData(), i12, false);
            }
            this.B0 = false;
        } else if (i10 == 4 && i11 == -1 && intent != null) {
            Uri data = intent.getData();
            String i14 = w7.b.e().i("pref_save_file_path", this.f18112l0, (String) null);
            if (!TextUtils.isEmpty(i14)) {
                File file = new File(i14);
                boolean g10 = s9.p.g(requireActivity().getApplicationContext(), file, data);
                if (g10) {
                    Toast.makeText(getActivity(), getResources().getString(y.lp_file_saved_to_toast), 1).show();
                }
                cVar.a("ConversationFragment", "Saving file from: srcPath = [" + file.getPath() + "] to dstPath [" + data.getPath() + "] isFileSaved = " + g10);
            }
        } else if (i10 == 7) {
            this.C0 = false;
            if (i11 == -1 && intent != null) {
                m2(intent);
            } else if (i11 == 0) {
                cVar.i("ConversationFragment", "REQUEST_DATE_PICKER - RESULT_CANCELED: no date selected");
            }
        }
    }

    public void onAttach(Context context) {
        super.onAttach(context);
        r1();
        c0.b().g(context);
        if (n0.b().a() != null) {
            n0.b().a().W(context);
        }
    }

    public boolean onBackPressed() {
        if (!isVisible()) {
            return false;
        }
        l0 e12 = e1();
        if (e12 == null) {
            w0 g12 = g1();
            if (g12 == null) {
                b8.f d12 = d1();
                if (d12 != null && d12.isAdded()) {
                    n2(true);
                    return d12.N0();
                } else if (f1() != null) {
                    getChildFragmentManager().i1();
                    n2(true);
                    return true;
                } else if (c1() != null) {
                    getChildFragmentManager().i1();
                    n2(true);
                    return true;
                } else if (b1() != null) {
                    l1();
                    return true;
                } else {
                    if (getFragmentManager().u0() > 0) {
                        getFragmentManager().i1();
                    }
                    S1();
                    return false;
                }
            } else if (!g12.isAdded() || !g12.P0()) {
                return false;
            } else {
                return true;
            }
        } else if (!e12.isAdded()) {
            return false;
        } else {
            n0.b().a().f28021l.b();
            return e12.Z0();
        }
    }

    public void onCreate(@Nullable Bundle bundle) {
        k7.a aVar;
        boolean z10;
        mb.i P2;
        super.onCreate(bundle);
        j0 a10 = n0.b().a();
        if (bundle != null) {
            this.f18126z0 = bundle.getIntegerArrayList("bundle_contextual_behavior_state");
            this.A0 = bundle.getBoolean("bundle_contextual_behavior_state_file", false);
            z10 = bundle.getBoolean("keep_welcome_message", false);
            if (Build.VERSION.SDK_INT >= 33) {
                aVar = (k7.a) bundle.getParcelable("bundle_cached_auth_params", k7.a.class);
            } else {
                aVar = (k7.a) bundle.getParcelable("bundle_cached_auth_params");
            }
        } else {
            if (!(a10 == null || (P2 = a10.P()) == null)) {
                P2.r().c();
            }
            aVar = null;
            z10 = false;
        }
        this.f18112l0 = getArguments().getString(i.KEY_BRAND_ID);
        this.f18120t0 = getArguments().getBoolean(i.KEY_READ_ONLY);
        this.f18114n0 = (com.liveperson.infra.d) getArguments().getParcelable(i.KEY_VIEW_PARAMS);
        if (a10 != null && !z10) {
            r2 r2Var = a10.f28012c;
            if (r2Var != null) {
                r2Var.N2().c();
            }
            a10.W0((String) null, this.f18112l0);
            sb.c R2 = a10.R();
            if (R2 != null) {
                R2.b();
            }
        }
        if (aVar != null) {
            this.f18113m0 = aVar;
        } else {
            this.f18113m0 = (k7.a) getArguments().getParcelable(i.KEY_AUTH_KEY);
        }
        com.liveperson.infra.d dVar = this.f18114n0;
        if (dVar != null) {
            this.f18120t0 = dVar.g();
        }
        this.f18124x0 = getArguments().getBoolean("SDKMode");
        if (w7.b.e().d("SDK_VERSION_CHANGED_CLEAR_DATABASE_KEY", "appLevelPreferences", false)) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("ConversationFragment", "Doing tasks when upgrading sdk version");
            if (w7.b.e().d("RESET_DB_ENCRYPTION_SERVICE_KEY", "appLevelPreferences", false)) {
                cVar.a("ConversationFragment", "Need to reset DBEncryptionService");
                n0.b().a().H0();
                w7.b.e().j("RESET_DB_ENCRYPTION_SERVICE_KEY", "appLevelPreferences");
            }
            Y0();
            w7.b.e().k("SDK_VERSION_CHANGED_CLEAR_DATABASE_KEY", "appLevelPreferences", false);
        }
        q1();
        Z0();
        W1();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("ConversationFragment", "onCreateView = " + this.f18112l0);
        View inflate = layoutInflater.inflate(y7.v.lpmessaging_ui_fragment_conversation, viewGroup, false);
        if (bundle != null) {
            this.f18116p0 = bundle.getString("bundle_conversation_id");
            this.f18120t0 = bundle.getBoolean(i.KEY_READ_ONLY);
        }
        if (!this.f18124x0) {
            Resources resources = getResources();
            int i10 = y7.s.conversation_background;
            if (BitmapFactory.decodeResource(resources, i10) != null) {
                inflate.setBackground(getResources().getDrawable(i10));
            } else {
                inflate.setBackgroundColor(androidx.core.content.a.getColor(requireContext(), y7.q.conversation_background));
            }
        }
        return inflate;
    }

    public void onDestroy() {
        s9.r.d(getContext());
        k8.a aVar = this.f18117q0;
        if (aVar != null) {
            aVar.l((k8.b) null);
        }
        e8.d dVar = this.f18111k0;
        if (dVar != null) {
            dVar.c();
        }
        if (this.f18109i0 != null) {
            try {
                requireActivity().unregisterReceiver(this.f18109i0);
                this.f18109i0 = null;
            } catch (Exception unused) {
            }
        }
        u7.c cVar = u7.c.f17176a;
        cVar.a("ConversationFragment", "onDestroy");
        super.onDestroy();
        h8.c.c(false);
        j0 a10 = n0.b().a();
        if (a10 != null) {
            r2 r2Var = a10.f28012c;
            if (r2Var != null) {
                r2Var.h1();
            }
            a10.v0(this.f18112l0);
            return;
        }
        cVar.p("ConversationFragment", "onDestroy: Messaging is not initialized");
    }

    public void onDestroyView() {
        ScrollDownIndicator scrollDownIndicator;
        ChatMessageListRecyclerView chatMessageListRecyclerView = this.I;
        if (chatMessageListRecyclerView != null) {
            chatMessageListRecyclerView.setAnnouncer((z7.a) null);
            this.I.setConversationViewCallback((g0) null);
            this.f18111k0 = null;
        }
        AmsEnterMessage amsEnterMessage = this.O;
        if (amsEnterMessage != null) {
            amsEnterMessage.setAnnouncer((z7.a) null);
        }
        ConnectionStatusController connectionStatusController = this.f18119s0;
        if (connectionStatusController != null) {
            connectionStatusController.setAnnouncer((z7.a) null);
            this.f18119s0.setOnVisibilityChangedListener((ConnectionStatusController.a) null);
        }
        View view = getView();
        if (!(view == null || (scrollDownIndicator = (ScrollDownIndicator) view.findViewById(t.lpui_scroll_down_indicator)) == null)) {
            scrollDownIndicator.setAnnouncer((z7.a) null);
        }
        super.onDestroyView();
    }

    public void onDetach() {
        androidx.activity.result.c<f> cVar = this.I0;
        if (cVar != null) {
            cVar.c();
        }
        androidx.activity.result.c<String> cVar2 = this.J0;
        if (cVar2 != null) {
            cVar2.c();
        }
        androidx.activity.result.c<String> cVar3 = this.K0;
        if (cVar3 != null) {
            cVar3.c();
        }
        super.onDetach();
    }

    public void onPause() {
        super.onPause();
        u7.c.f17176a.a("ConversationFragment", "onPause: ");
        F2();
        P1();
        h8.c.b(true);
        AmsEnterMessage amsEnterMessage = this.O;
        if (amsEnterMessage != null && !this.D0) {
            amsEnterMessage.P();
        }
        ChatMessageListRecyclerView chatMessageListRecyclerView = this.I;
        if (chatMessageListRecyclerView != null && !this.D0) {
            chatMessageListRecyclerView.u();
        }
        p2(false, (String) null);
    }

    public void onResume() {
        boolean z10;
        boolean z11;
        boolean z12;
        String str;
        super.onResume();
        u7.c cVar = u7.c.f17176a;
        cVar.a("ConversationFragment", "onResume: ");
        j0 a10 = n0.b().a();
        if (a10 == null) {
            cVar.p("ConversationFragment", "onResume: Messaging is not initialized");
            return;
        }
        boolean z13 = false;
        h8.c.b(false);
        z2();
        if (!this.D0) {
            this.B0 = false;
        }
        this.C0 = false;
        if (h8.c.a()) {
            cVar.i("ConversationFragment", "Hiding the conversation screen");
            h8.c.d(false);
            try {
                getActivity().getSupportFragmentManager().q().p(this).i();
            } catch (Exception e10) {
                if (getActivity() != null) {
                    str = getActivity().getClass().getName();
                } else {
                    str = "";
                }
                u7.c cVar2 = u7.c.f17176a;
                r7.a aVar = r7.a.ERR_00000150;
                cVar2.e("ConversationFragment", aVar, "onResume: Failed to remove attached fragment from activity: " + str, e10);
            }
        } else {
            X1();
            a2();
            com.liveperson.infra.e.b().f(this.f18112l0, this.f18115o0.a());
            Q1();
            c8.a.instance.clearMessagesForBrand(getActivity(), this.f18112l0);
            boolean c02 = a10.c0();
            cVar.i("ConversationFragment", "onResume: Is messaging initialized? " + c02);
            if (!c02 || !a10.f28010a.p(this.f18112l0)) {
                z10 = false;
            } else {
                z10 = true;
            }
            this.f18121u0 = z10;
            f(z10);
            if (!c02 || !a10.f28010a.q(this.f18112l0)) {
                z11 = false;
            } else {
                z11 = true;
            }
            this.O.S(z11);
            q2(!z11);
            if (!c02 || !a10.f28010a.l(this.f18112l0)) {
                z12 = false;
            } else {
                z12 = true;
            }
            if (c02 && a10.f28011b.p(this.f18112l0)) {
                z13 = true;
            }
            this.f18119s0.k(z10, z12 | z13);
            e8.d dVar = this.f18111k0;
            if (dVar != null) {
                dVar.h(this.f18112l0);
            }
            this.O.U();
            if (this.I == null) {
                return;
            }
            if (!com.liveperson.infra.l.a()) {
                cVar.a("ConversationFragment", "No internet connection. Adding message listener");
                this.I.v();
            } else if (m7.b.b(p.f18957s)) {
                this.I.v();
            }
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        bundle.putString("bundle_conversation_id", this.f18116p0);
        bundle.putBoolean(i.KEY_READ_ONLY, this.f18120t0);
        bundle.putBoolean("keep_welcome_message", true);
        ChatMessageListRecyclerView chatMessageListRecyclerView = this.I;
        if (chatMessageListRecyclerView == null || chatMessageListRecyclerView.getLayoutManager() == null || this.f18117q0 == null) {
            u7.c.f17176a.d("ConversationFragment", r7.a.ERR_0000014D, "onSaveInstanceState is called when ConversationFragment is not initialized");
        } else {
            bundle.putParcelable("chat_messaging_list_recycler_view_state", this.I.getLayoutManager().onSaveInstanceState());
            bundle.putIntegerArrayList("bundle_contextual_behavior_state", this.f18117q0.d());
            bundle.putBoolean("bundle_contextual_behavior_state_file", this.f18117q0.c());
        }
        k7.a aVar = this.f18113m0;
        if (aVar != null) {
            bundle.putParcelable("bundle_cached_auth_params", aVar);
        }
        super.onSaveInstanceState(bundle);
    }

    public void onStart() {
        z8.c h10;
        super.onStart();
        h8.c.c(true);
        o2();
        if (m7.b.b(p.f18957s) && (h10 = z8.b.f18967a.h(z8.f.ENABLE_OFFLINE_MESSAGING)) != null) {
            h10.c();
        }
    }

    public void onStop() {
        super.onStop();
        u7.c.f17176a.a("ConversationFragment", "onStop:");
        ChatMessageListRecyclerView chatMessageListRecyclerView = this.I;
        if (chatMessageListRecyclerView != null) {
            chatMessageListRecyclerView.x();
        }
        boolean p10 = n0.b().a().f28011b.p(this.f18112l0);
        if ((this.B0 || this.C0) && p10) {
            x2();
        }
        X0();
        n0.b().a().f28014e.s0();
    }

    public void onViewCreated(@NonNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.P = (RelativeLayout) view.findViewById(t.lpui_list_enter_msg_container);
        this.f18118r0 = (AttachmentMenu) view.findViewById(t.attachment_menu);
        this.K = view.findViewById(t.lpui_live_region_view);
        ChatMessageListRecyclerView chatMessageListRecyclerView = (ChatMessageListRecyclerView) view.findViewById(t.lpui_recycler_view);
        this.I = chatMessageListRecyclerView;
        chatMessageListRecyclerView.setAnnouncer(this);
        this.L = (TextView) view.findViewById(t.lpui_recycler_view_empty_view);
        this.H0 = view.findViewById(t.lpui_loading_view);
        int i10 = 0;
        if (!m7.b.b(p.lp_hide_ui_until_auth) || m7.b.b(p.f18957s)) {
            this.H0.setVisibility(8);
        } else {
            this.H0.setVisibility(0);
        }
        int g10 = m7.b.g(u.recycler_view_cache_size);
        this.I.setItemViewCacheSize(g10);
        u7.c cVar = u7.c.f17176a;
        cVar.a("ConversationFragment", "onViewCreated: Set RecyclerView cache size to " + g10);
        this.O = (AmsEnterMessage) view.findViewById(t.lpui_enter);
        this.Q = (LPProgressBar) view.findViewById(t.lpmessaging_ui_offline_progressbar);
        this.O.setBrandIdProvider(this.f18115o0);
        this.O.setAnnouncer(this);
        this.O.setIsOfflineMessagingEnabled(m7.b.b(p.f18957s));
        this.O.setEnterMessageListener(new C0252a());
        AmsEnterMessage amsEnterMessage = this.O;
        if (this.f18120t0) {
            i10 = 8;
        }
        amsEnterMessage.setVisibility(i10);
        this.O.setOverflowMenu(this.f18118r0);
        this.f18118r0.setListener(new b());
        ConnectionStatusController connectionStatusController = (ConnectionStatusController) view.findViewById(t.lpmessaging_ui_connection_status_view);
        this.f18119s0 = connectionStatusController;
        connectionStatusController.setAnnouncer(this);
        this.f18119s0.setOnVisibilityChangedListener(this);
    }

    public void onVisibilityChanged(int i10) {
        int i11;
        boolean b10 = m7.b.b(p.f18957s);
        LPProgressBar lPProgressBar = this.Q;
        if (lPProgressBar != null && b10) {
            if (i10 == 0) {
                i11 = 8;
            } else {
                i11 = 0;
            }
            lPProgressBar.setVisibility(i11);
        }
    }

    public void p(@NonNull CharSequence charSequence) {
        if (m7.b.b(p.lp_announce_events_sequentially)) {
            V0(charSequence);
        } else {
            U0(charSequence);
        }
    }

    public void q0(@NotNull ka.e eVar) {
        ga.a b12 = b1();
        if (b12 == null || !b12.isAdded()) {
            a1(b12);
            Bundle bundle = new Bundle();
            bundle.putParcelable("LPAppointmentInitInfo", eVar);
            ga.a aVar = new ga.a();
            aVar.setArguments(bundle);
            s0 q10 = getChildFragmentManager().q();
            int i10 = y7.m.lpmessaging_ui_slide_in;
            int i11 = y7.m.lpmessaging_ui_slide_out;
            q10.t(i10, i11, i10, i11);
            int i12 = t.lpui_fragment_child_container;
            a.C0367a aVar2 = ga.a.S;
            q10.c(i12, aVar, aVar2.a());
            q10.h(aVar2.a());
            n2(false);
            q10.i();
            this.f18110j0.e(true);
        }
    }

    /* access modifiers changed from: protected */
    public void q1() {
        u7.c.f17176a.a("ConversationFragment", "initConversationProvider");
        this.f18112l0 = getArguments().getString(i.KEY_BRAND_ID);
        this.f18115o0 = new c();
    }

    public void r(@NonNull String str) {
        j0 a10 = n0.b().a();
        if (a10.c0()) {
            if (!a10.b(this.f18112l0)) {
                mb.i P2 = a10.P();
                if (P2 == null || !P2.e()) {
                    u7.c.f17176a.a("ConversationFragment", "Welcome message changed. Attempting to show message.");
                } else {
                    u7.c.f17176a.a("ConversationFragment", "Welcome message changed in offline mode. Skipping.");
                    return;
                }
            }
            n3 n3Var = new n3(a10);
            if (!"action.welcome.message.changed".equals(str)) {
                n3Var.k();
            }
            n8.b p10 = n3Var.p(this.f18112l0);
            if (a10.f28014e.u() == null && p10 != null) {
                n3Var.C(this.f18112l0, p10);
            }
        }
    }

    /* JADX WARNING: type inference failed for: r1v10, types: [java.lang.String] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void s(java.lang.String r5, boolean r6, l9.b.C0386b r7) {
        /*
            r4 = this;
            int[] r0 = com.liveperson.infra.messaging_ui.fragment.a.d.f18131b     // Catch:{ Exception -> 0x00a9 }
            int r7 = r7.ordinal()     // Catch:{ Exception -> 0x00a9 }
            r7 = r0[r7]     // Catch:{ Exception -> 0x00a9 }
            r0 = 1
            r1 = 0
            if (r7 == r0) goto L_0x0074
            r0 = 2
            if (r7 == r0) goto L_0x0057
            r0 = 3
            java.lang.String r2 = "android.intent.action.VIEW"
            if (r7 == r0) goto L_0x0027
            r6 = 4
            if (r7 == r6) goto L_0x001a
            r5 = r1
            goto L_0x0090
        L_0x001a:
            android.net.Uri r1 = android.net.Uri.parse(r5)     // Catch:{ Exception -> 0x00a9 }
            android.content.Intent r5 = new android.content.Intent     // Catch:{ Exception -> 0x00a9 }
            r5.<init>(r2)     // Catch:{ Exception -> 0x00a9 }
            r3 = r1
            r1 = r5
            r5 = r3
            goto L_0x0090
        L_0x0027:
            android.content.Intent r7 = new android.content.Intent     // Catch:{ Exception -> 0x00a9 }
            r7.<init>(r2)     // Catch:{ Exception -> 0x00a9 }
            android.net.Uri r0 = android.net.Uri.parse(r5)     // Catch:{ Exception -> 0x0035 }
            java.lang.String r1 = r0.getScheme()     // Catch:{ Exception -> 0x0035 }
            goto L_0x0036
        L_0x0035:
        L_0x0036:
            if (r6 != 0) goto L_0x0050
            if (r1 != 0) goto L_0x0050
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00a9 }
            r6.<init>()     // Catch:{ Exception -> 0x00a9 }
            java.lang.String r0 = "http://"
            r6.append(r0)     // Catch:{ Exception -> 0x00a9 }
            r6.append(r5)     // Catch:{ Exception -> 0x00a9 }
            java.lang.String r5 = r6.toString()     // Catch:{ Exception -> 0x00a9 }
            android.net.Uri r1 = android.net.Uri.parse(r5)     // Catch:{ Exception -> 0x00a9 }
            goto L_0x0054
        L_0x0050:
            android.net.Uri r1 = android.net.Uri.parse(r5)     // Catch:{ Exception -> 0x00a9 }
        L_0x0054:
            r5 = r1
            r1 = r7
            goto L_0x0090
        L_0x0057:
            android.content.Intent r1 = new android.content.Intent     // Catch:{ Exception -> 0x00a9 }
            java.lang.String r6 = "android.intent.action.SENDTO"
            r1.<init>(r6)     // Catch:{ Exception -> 0x00a9 }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00a9 }
            r6.<init>()     // Catch:{ Exception -> 0x00a9 }
            java.lang.String r7 = "mailto:"
            r6.append(r7)     // Catch:{ Exception -> 0x00a9 }
            r6.append(r5)     // Catch:{ Exception -> 0x00a9 }
            java.lang.String r5 = r6.toString()     // Catch:{ Exception -> 0x00a9 }
            android.net.Uri r5 = android.net.Uri.parse(r5)     // Catch:{ Exception -> 0x00a9 }
            goto L_0x0090
        L_0x0074:
            android.content.Intent r1 = new android.content.Intent     // Catch:{ Exception -> 0x00a9 }
            java.lang.String r6 = "android.intent.action.DIAL"
            r1.<init>(r6)     // Catch:{ Exception -> 0x00a9 }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00a9 }
            r6.<init>()     // Catch:{ Exception -> 0x00a9 }
            java.lang.String r7 = "tel:"
            r6.append(r7)     // Catch:{ Exception -> 0x00a9 }
            r6.append(r5)     // Catch:{ Exception -> 0x00a9 }
            java.lang.String r5 = r6.toString()     // Catch:{ Exception -> 0x00a9 }
            android.net.Uri r5 = android.net.Uri.parse(r5)     // Catch:{ Exception -> 0x00a9 }
        L_0x0090:
            if (r1 == 0) goto L_0x00b5
            if (r5 == 0) goto L_0x00b5
            r1.setData(r5)     // Catch:{ Exception -> 0x00a9 }
            androidx.fragment.app.s r5 = r4.getActivity()     // Catch:{ Exception -> 0x00a9 }
            android.content.pm.PackageManager r5 = r5.getPackageManager()     // Catch:{ Exception -> 0x00a9 }
            android.content.ComponentName r5 = r1.resolveActivity(r5)     // Catch:{ Exception -> 0x00a9 }
            if (r5 == 0) goto L_0x00b5
            r4.startActivity(r1)     // Catch:{ Exception -> 0x00a9 }
            goto L_0x00b5
        L_0x00a9:
            r5 = move-exception
            u7.c r6 = u7.c.f17176a
            r7.a r7 = r7.a.ERR_000000EF
            java.lang.String r0 = "ConversationFragment"
            java.lang.String r1 = "Failed to open a link."
            r6.e(r0, r7, r1, r5)
        L_0x00b5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liveperson.infra.messaging_ui.fragment.a.s(java.lang.String, boolean, l9.b$b):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: d8.s$a} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v7, resolved type: com.liveperson.infra.messaging_ui.uicomponents.ScrollDownIndicator} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v8, resolved type: d8.s$a} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v9, resolved type: d8.s$a} */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void t1() {
        /*
            r5 = this;
            int r0 = y7.p.scroll_down_indicator_enabled
            boolean r0 = m7.b.b(r0)
            if (r0 == 0) goto L_0x0018
            android.view.View r0 = r5.getView()
            int r1 = y7.t.lpui_scroll_down_indicator
            android.view.View r0 = r0.findViewById(r1)
            com.liveperson.infra.messaging_ui.uicomponents.ScrollDownIndicator r0 = (com.liveperson.infra.messaging_ui.uicomponents.ScrollDownIndicator) r0
            r0.setAnnouncer(r5)
            goto L_0x001d
        L_0x0018:
            d8.s$a r0 = new d8.s$a
            r0.<init>()
        L_0x001d:
            com.liveperson.infra.messaging_ui.uicomponents.list.ChatMessageListRecyclerView r1 = r5.I
            sa.n0 r2 = sa.n0.b()
            sa.j0 r2 = r2.a()
            o9.n r3 = r5.f18115o0
            java.lang.String r3 = r3.b()
            k8.a r4 = r5.f18117q0
            r1.m(r2, r3, r0, r4)
            com.liveperson.infra.messaging_ui.uicomponents.list.ChatMessageListRecyclerView r0 = r5.I
            r0.setConversationViewCallback(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liveperson.infra.messaging_ui.fragment.a.t1():void");
    }

    public void u0(String str, int i10) {
        l0 e12 = e1();
        if (e12 != null) {
            this.f18110j0.c(e12);
        }
        n0.b().a().f28021l.k(str, i10);
    }

    public void u1() {
        l0 e12 = e1();
        if (e12 != null) {
            this.f18110j0.i(true, e12);
        }
    }

    public void w() {
        if (isAdded()) {
            l1();
        } else {
            u7.c.f17176a.p("ConversationFragment", "onAppointmentSchedulerClosed: Fragment is not added to its activity");
        }
    }

    public void w2() {
        try {
            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
            if (intent.resolveActivity(requireActivity().getPackageManager()) != null) {
                Context applicationContext = requireContext().getApplicationContext();
                Uri g10 = s9.r.g(applicationContext, this.f18112l0);
                intent.putExtra("output", g10);
                w7.b.e().n("pref_lp_photo", this.f18112l0, g10.toString());
                u7.c.f17176a.a("ConversationFragment", "startCamera: starting camera");
                for (ResolveInfo resolveInfo : applicationContext.getPackageManager().queryIntentActivities(intent, 65536)) {
                    applicationContext.grantUriPermission(resolveInfo.activityInfo.packageName, g10, 3);
                }
                u7.c cVar = u7.c.f17176a;
                cVar.a("ConversationFragment", "startCamera: imageUri = " + g10);
                this.B0 = true;
                startActivityForResult(intent, 1546);
                return;
            }
            u7.c.f17176a.d("ConversationFragment", r7.a.ERR_00000157, "Failed to resolve Activity when starting camera");
        } catch (Exception e10) {
            u7.c.f17176a.e("ConversationFragment", r7.a.ERR_000000EA, "IOException launching camera Intent", e10);
        }
    }
}

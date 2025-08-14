package com.pokerstars.casinog.fragments;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.views.MfWebView;
import com.pokerstars.mf.g9;
import com.pokerstars.mf.h1;
import com.pokerstars.mf.q;
import com.pokerstars.mf.v6;
import com.pokerstars.mf.y6;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpsrv.Error;
import hf.i;
import java.util.ArrayList;
import ld.f0;
import we.g0;
import we.j;
import we.p1;

public class pb extends fe {
    private final q A0 = new a();

    /* renamed from: z0  reason: collision with root package name */
    private float f24348z0;

    class a extends q {
        a() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void u(String[] strArr, Navigator.ActionResult actionResult) {
            pb.this.O1(strArr[0], false);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void v(String str, Object obj, Object obj2, Error error) {
            if (g9.o(error, obj2)) {
                ArrayList arrayList = new ArrayList();
                arrayList.add("resolve_url");
                arrayList.add(str);
                if (obj2 != null) {
                    arrayList.add(obj2.toString());
                }
                i(arrayList);
            }
        }

        /* JADX WARNING: Can't fix incorrect switch cases order */
        /* JADX WARNING: Code restructure failed: missing block: B:33:0x0087, code lost:
            r0 = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:43:0x00af, code lost:
            if (r0.equals("sn.migrate-to-poker") == false) goto L_0x00a7;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:56:0x00ea, code lost:
            r0 = false;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:61:0x0101, code lost:
            if (r0 != false) goto L_?;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:63:0x0107, code lost:
            if (super.n(r8, r9) == false) goto L_0x010a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:64:0x010a, code lost:
            return false;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:65:?, code lost:
            return true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:66:?, code lost:
            return true;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean n(@androidx.annotation.NonNull java.lang.String r8, @androidx.annotation.Nullable java.lang.String[] r9) {
            /*
                r7 = this;
                r8.hashCode()
                int r0 = r8.hashCode()
                r1 = 3
                r2 = 2
                r3 = -1
                r4 = 1
                r5 = 0
                switch(r0) {
                    case -934437708: goto L_0x003d;
                    case 102846135: goto L_0x0032;
                    case 524286958: goto L_0x0027;
                    case 723909388: goto L_0x001c;
                    case 1953144988: goto L_0x0011;
                    default: goto L_0x000f;
                }
            L_0x000f:
                r0 = -1
                goto L_0x0047
            L_0x0011:
                java.lang.String r0 = "resolve_url"
                boolean r0 = r8.equals(r0)
                if (r0 != 0) goto L_0x001a
                goto L_0x000f
            L_0x001a:
                r0 = 4
                goto L_0x0047
            L_0x001c:
                java.lang.String r0 = "category_game_ids"
                boolean r0 = r8.equals(r0)
                if (r0 != 0) goto L_0x0025
                goto L_0x000f
            L_0x0025:
                r0 = 3
                goto L_0x0047
            L_0x0027:
                java.lang.String r0 = "show_screen"
                boolean r0 = r8.equals(r0)
                if (r0 != 0) goto L_0x0030
                goto L_0x000f
            L_0x0030:
                r0 = 2
                goto L_0x0047
            L_0x0032:
                java.lang.String r0 = "leave"
                boolean r0 = r8.equals(r0)
                if (r0 != 0) goto L_0x003b
                goto L_0x000f
            L_0x003b:
                r0 = 1
                goto L_0x0047
            L_0x003d:
                java.lang.String r0 = "resize"
                boolean r0 = r8.equals(r0)
                if (r0 != 0) goto L_0x0046
                goto L_0x000f
            L_0x0046:
                r0 = 0
            L_0x0047:
                switch(r0) {
                    case 0: goto L_0x00fb;
                    case 1: goto L_0x00ec;
                    case 2: goto L_0x008a;
                    case 3: goto L_0x0071;
                    case 4: goto L_0x004c;
                    default: goto L_0x004a;
                }
            L_0x004a:
                goto L_0x00ea
            L_0x004c:
                if (r9 == 0) goto L_0x0053
                int r0 = r9.length
                if (r0 <= 0) goto L_0x0053
                r0 = 1
                goto L_0x0054
            L_0x0053:
                r0 = 0
            L_0x0054:
                if (r0 == 0) goto L_0x00ea
                r0 = r9[r5]
                boolean r1 = com.pokerstars.mpsrv.Authentication.isLoggedIn()
                if (r1 == 0) goto L_0x0061
                com.pokerstars.mpsrv.PYRWebTokenType r1 = com.pokerstars.mpsrv.PYRWebTokenType.PYRT_RationalWebServices
                goto L_0x0063
            L_0x0061:
                com.pokerstars.mpsrv.PYRWebTokenType r1 = com.pokerstars.mpsrv.PYRWebTokenType.PYRT_None
            L_0x0063:
                com.pokerstars.mf.g9 r2 = com.pokerstars.mf.g9.n()
                com.pokerstars.casinog.fragments.ob r3 = new com.pokerstars.casinog.fragments.ob
                r3.<init>(r7, r0)
                r2.x(r0, r1, r3)
                goto L_0x00ea
            L_0x0071:
                java.lang.String r0 = "featured_new_games"
                java.util.ArrayList r0 = com.pokerstars.mf.s1.k(r0)
                java.lang.Object[] r1 = new java.lang.Object[r4]
                r1[r5] = r0
                boolean r1 = we.j.e(r1)
                if (r1 == 0) goto L_0x0087
                r0.add(r5, r8)
                r7.i(r0)
            L_0x0087:
                r0 = 1
                goto L_0x0101
            L_0x008a:
                if (r9 == 0) goto L_0x00ea
                int r0 = r9.length
                if (r0 <= 0) goto L_0x00ea
                r0 = r9[r5]
                boolean r0 = we.p1.u(r0)
                if (r0 == 0) goto L_0x00ea
                com.pokerstars.casinog.fragments.pb r0 = com.pokerstars.casinog.fragments.pb.this
                java.lang.String r0 = r0.getScreenName()
                r0.hashCode()
                int r6 = r0.hashCode()
                switch(r6) {
                    case 1000687652: goto L_0x00c8;
                    case 1808868359: goto L_0x00bd;
                    case 1959533496: goto L_0x00b2;
                    case 2103724860: goto L_0x00a9;
                    default: goto L_0x00a7;
                }
            L_0x00a7:
                r1 = -1
                goto L_0x00d2
            L_0x00a9:
                java.lang.String r2 = "sn.migrate-to-poker"
                boolean r0 = r0.equals(r2)
                if (r0 != 0) goto L_0x00d2
                goto L_0x00a7
            L_0x00b2:
                java.lang.String r1 = "sn.migrate-playstore"
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L_0x00bb
                goto L_0x00a7
            L_0x00bb:
                r1 = 2
                goto L_0x00d2
            L_0x00bd:
                java.lang.String r1 = "sn.prompt-migrate-source-app"
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L_0x00c6
                goto L_0x00a7
            L_0x00c6:
                r1 = 1
                goto L_0x00d2
            L_0x00c8:
                java.lang.String r1 = "unsupported-play-store-state"
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L_0x00d1
                goto L_0x00a7
            L_0x00d1:
                r1 = 0
            L_0x00d2:
                switch(r1) {
                    case 0: goto L_0x00e2;
                    case 1: goto L_0x00e2;
                    case 2: goto L_0x00e2;
                    case 3: goto L_0x00e2;
                    default: goto L_0x00d5;
                }
            L_0x00d5:
                com.pokerstars.casinog.fragments.pb r0 = com.pokerstars.casinog.fragments.pb.this
                com.pokerstars.mpbba.api.Navigator$AnimationType r1 = com.pokerstars.mpbba.api.Navigator.AnimationType.SYMMETRIC
                com.pokerstars.casinog.fragments.nb r2 = new com.pokerstars.casinog.fragments.nb
                r2.<init>(r7, r9)
                com.pokerstars.mf.g3.f(r0, r1, r2)
                goto L_0x0087
            L_0x00e2:
                com.pokerstars.casinog.fragments.pb r0 = com.pokerstars.casinog.fragments.pb.this
                r1 = r9[r5]
                r0.O1(r1, r4)
                goto L_0x0087
            L_0x00ea:
                r0 = 0
                goto L_0x0101
            L_0x00ec:
                com.pokerstars.casinog.fragments.pb r0 = com.pokerstars.casinog.fragments.pb.this
                r0.M1(r9)
                com.pokerstars.casinog.fragments.pb r0 = com.pokerstars.casinog.fragments.pb.this
                boolean r1 = r0.f24038k0
                if (r1 == 0) goto L_0x0087
                r0.dismiss()
                goto L_0x0087
            L_0x00fb:
                com.pokerstars.casinog.fragments.pb r0 = com.pokerstars.casinog.fragments.pb.this
                r0.N1(r9)
                goto L_0x0087
            L_0x0101:
                if (r0 != 0) goto L_0x010b
                boolean r8 = super.n(r8, r9)
                if (r8 == 0) goto L_0x010a
                goto L_0x010b
            L_0x010a:
                r4 = 0
            L_0x010b:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.casinog.fragments.pb.a.n(java.lang.String, java.lang.String[]):boolean");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L1() {
        MfWebView mfWebView = this.Z;
        if (mfWebView != null) {
            mfWebView.setBackgroundColor(0);
        }
    }

    /* access modifiers changed from: private */
    public void M1(@Nullable String[] strArr) {
        if (this.f24037j0 == -1) {
            return;
        }
        if (strArr == null || strArr.length <= 0 || !p1.u(strArr[0])) {
            h1.d(this.f24037j0, "EVENT_LEAVE_CANCELED");
        } else if (strArr[0].equals(WebComponentsConstants.BBA_RESULT_ACCEPTED)) {
            h1.d(this.f24037j0, "EVENT_LEAVE_ACCEPTED");
        }
    }

    /* access modifiers changed from: private */
    public void N1(@Nullable String[] strArr) {
        boolean z10;
        if (strArr != null) {
            if (strArr.length >= 2) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (j.f(z10)) {
                f0.M.post(new mb(this, Integer.parseInt(strArr[0]), Integer.parseInt(strArr[1])));
            }
        }
    }

    /* access modifiers changed from: private */
    public void O1(@NonNull String str, boolean z10) {
        pb pbVar;
        v6 e10 = y6.d().e(y6.n(str));
        if (e10 != null) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("d", e10.d());
            jsonObject.addProperty("uuid", "action-sn-show");
            jsonObject.addProperty(ProductAction.ACTION_DETAIL, getScreenName());
            i j10 = i.j();
            if (z10) {
                pbVar = this;
            } else {
                pbVar = null;
            }
            j10.g(pbVar, jsonObject);
        }
    }

    /* access modifiers changed from: protected */
    public int G1() {
        return (int) (I1(g0.D()) * ((float) g0.o().y));
    }

    /* access modifiers changed from: protected */
    public int H1() {
        return (int) (J1(g0.D()) * ((float) g0.o().x));
    }

    /* access modifiers changed from: protected */
    public float I1(boolean z10) {
        return z10 ? 0.77f : 0.7f;
    }

    /* access modifiers changed from: protected */
    public float J1(boolean z10) {
        return z10 ? 0.8f : 0.7f;
    }

    /* access modifiers changed from: protected */
    /* renamed from: P1 */
    public void K1(int i10, int i11) {
        FrameLayout frameLayout = this.f24032a0;
        if (frameLayout != null) {
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            layoutParams.width = (int) Math.floor((double) (((float) i10) * this.f24348z0));
            layoutParams.height = (int) Math.floor((double) (((float) i11) * this.f24348z0));
            this.f24032a0.requestLayout();
            f0.M.post(new lb(this));
        }
    }

    /* access modifiers changed from: protected */
    @NonNull
    public Uri.Builder f1(@NonNull String str) {
        Uri.Builder buildUpon = UrlUtils.safeParseUri("ResizedWebScreenFragment", str).buildUpon();
        fe.a1(buildUpon, H1(), G1());
        return buildUpon;
    }

    @Nullable
    public final NavigationBarDelegate getNavigationBarDelegate() {
        return null;
    }

    @Nullable
    public String getStyleName() {
        return g0.F() ? "@wide-screen-dialog-no-navigation-bar" : super.getStyleName();
    }

    @Nullable
    public final String getTitleText() {
        return null;
    }

    public void onCreate(@Nullable Bundle bundle) {
        boolean z10;
        super.onCreate(bundle);
        float f10 = getResources().getDisplayMetrics().density;
        this.f24348z0 = f10;
        if (0.0f < f10) {
            z10 = true;
        } else {
            z10 = false;
        }
        j.f(z10);
    }

    public void onDestroyView() {
        this.A0.e((MfWebView) null);
        this.Z.stopLoading();
        this.Z.loadUrl(WebComponentsConstants.ABOUT_BLANK);
        super.onDestroyView();
    }

    public void onResume() {
        super.onResume();
        int i10 = this.f24037j0;
        if (i10 != -1) {
            h1.d(i10, "EVENT_DIALOG_RESUMED");
        }
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        K1(H1(), G1());
        this.A0.e(this.Z);
    }

    public boolean shouldClose() {
        M1((String[]) null);
        return super.shouldClose();
    }

    /* access modifiers changed from: protected */
    public boolean x1() {
        return true;
    }
}

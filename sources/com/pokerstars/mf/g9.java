package com.pokerstars.mf;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYREnvironment;
import com.pokerstars.mpsrv.PYRWebTokenType;
import com.pokerstars.mpsrv.UrlResolver;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import we.j;
import we.p1;

public class g9 extends i3<MfUrlResolverServiceDelegate> {
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    private static final g9 f31193f = new g9();
    /* access modifiers changed from: private */
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Map<Long, ArrayDeque<a1>> f31194c = new HashMap();
    /* access modifiers changed from: private */
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Map<Long, String> f31195d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    private UrlResolver.Listener f31196e;

    class a extends UrlResolver.Listener {

        /* renamed from: com.pokerstars.mf.g9$a$a  reason: collision with other inner class name */
        class C0485a extends i3<MfUrlResolverServiceDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ String f31198b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0485a(String str) {
                super();
                this.f31198b = str;
            }

            /* renamed from: b */
            public void a(@NonNull MfUrlResolverServiceDelegate mfUrlResolverServiceDelegate) {
                mfUrlResolverServiceDelegate.b(this.f31198b);
            }
        }

        class b extends i3<MfUrlResolverServiceDelegate>.a {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Error f31200b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(Error error) {
                super();
                this.f31200b = error;
            }

            /* renamed from: b */
            public void a(@NonNull MfUrlResolverServiceDelegate mfUrlResolverServiceDelegate) {
                mfUrlResolverServiceDelegate.c(this.f31200b);
            }
        }

        a() {
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ String c() {
            return "Mf - appReady @ onUrlResolved...";
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ String d() {
            return "Mf - appReady @ onUrlResolvedError...";
        }

        public void onUrlResolved(long j10, @NonNull String str) {
            a3.f30956a.e(this, new f9());
            String replace = str.replace("https://http://", "https://");
            ArrayDeque arrayDeque = (ArrayDeque) g9.this.f31194c.get(Long.valueOf(j10));
            if (arrayDeque != null) {
                replace = g9.this.B(j10, replace);
                g9.this.f31194c.remove(Long.valueOf(j10));
                g9.this.f31195d.remove(Long.valueOf(j10));
                Iterator it = arrayDeque.iterator();
                while (it.hasNext()) {
                    ((a1) it.next()).a((Object) null, replace, (Error) null);
                }
                arrayDeque.clear();
            }
            g9.this.b(new C0485a(replace));
        }

        public void onUrlResolvedError(@NonNull Error error) {
            a3.f30956a.E(this, new e9());
            ArrayDeque arrayDeque = (ArrayDeque) g9.this.f31194c.get(Long.valueOf(error.getRequestId()));
            if (arrayDeque != null) {
                String l10 = g9.this.B(error.getRequestId(), "");
                g9.this.f31194c.remove(Long.valueOf(error.getRequestId()));
                Iterator it = arrayDeque.iterator();
                while (it.hasNext()) {
                    ((a1) it.next()).a((Object) null, l10, (Error) null);
                }
                arrayDeque.clear();
            }
            g9.this.b(new b(error));
        }
    }

    private g9() {
    }

    private void A(@NonNull String str, @NonNull PYRWebTokenType pYRWebTokenType, boolean z10, @NonNull a1 a1Var, @Nullable String str2, @Nullable String str3) {
        Uri uri;
        String str4;
        long j10;
        if (this.f31196e == null) {
            a3.f30956a.u(this, new y8());
            this.f31196e = m();
        }
        a3 a3Var = a3.f30956a;
        a3Var.u(this, new z8(str, pYRWebTokenType));
        if (!z10 || !str.equals("mc_casino_container")) {
            uri = null;
        } else {
            uri = MfRAMService.R1().I1();
        }
        if (uri != null) {
            str4 = uri.toString();
        } else {
            str4 = null;
        }
        if (p1.u(str4)) {
            a3Var.u(this, new a9(str4));
            a1Var.a((Object) null, str4, (Error) null);
            return;
        }
        if (str2 != null && str3 != null) {
            j10 = UrlResolver.resolveUrl(str, str2, str3);
        } else if (PYRWebTokenType.PYRT_None == pYRWebTokenType) {
            j10 = UrlResolver.resolveUrl(str);
        } else {
            j10 = UrlResolver.resolveUrlWithToken(str, pYRWebTokenType);
        }
        if (j.e(a1Var)) {
            a3Var.u(this, new b9(str, j10));
            ArrayDeque arrayDeque = this.f31194c.get(Long.valueOf(j10));
            if (arrayDeque == null) {
                arrayDeque = new ArrayDeque(1);
            }
            arrayDeque.addLast(a1Var);
            this.f31194c.put(Long.valueOf(j10), arrayDeque);
            this.f31195d.put(Long.valueOf(j10), str);
        }
    }

    /* access modifiers changed from: private */
    public String B(long j10, @NonNull String str) {
        String C = p1.C(this.f31195d.get(Long.valueOf(j10)));
        String str2 = "91CFFE0C-054C-4541-BAFD-5213AA3993C9_" + C;
        if (!o((Error) null, str)) {
            String r10 = f4.l().r(str2);
            if (!p1.u(r10)) {
                return w(C);
            }
            return r10;
        }
        f4.l().C(str2, str);
        return str;
    }

    private UrlResolver.Listener m() {
        return new a();
    }

    @NonNull
    public static g9 n() {
        return f31193f;
    }

    public static boolean o(@Nullable Error error, @Nullable Object obj) {
        String str;
        if (p1.u(obj)) {
            str = (String) obj;
        } else {
            str = null;
        }
        if (error != null || str == null || str.contains("404.html") || str.contains("404error.html") || !p(str)) {
            obj = null;
        }
        if (obj != null) {
            return true;
        }
        return false;
    }

    private static boolean p(String str) {
        return str.startsWith("http") || str.startsWith("wss");
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String q(String str) {
        return "ACMS - Fallback triggered for ACMS endpoint @ " + str;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String r(String str) {
        return "Mf - resolver tag poor man converter not available for '" + str + "'";
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String s() {
        return "Mf - appReady @ resolveUrl -> createListener...";
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String t(String str, PYRWebTokenType pYRWebTokenType) {
        return "Mf - appReady @ resolveTag:" + str + ", webTokenType:" + pYRWebTokenType;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String u(String str) {
        return "Mf - Using cached UGC endpoint @ " + str;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String v(String str, long j10) {
        return "Mf - appReady @ resolveTag:" + str + ", requestId:" + j10;
    }

    /* access modifiers changed from: package-private */
    public String w(@NonNull String str) {
        PYREnvironment environment = MfRAMService.R1().w2().getEnvironment();
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -2094294976:
                if (str.equals("mc_casino_container")) {
                    c10 = 0;
                    break;
                }
                break;
            case 44122290:
                if (str.equals("ngc_starscrm")) {
                    c10 = 1;
                    break;
                }
                break;
            case 1884317013:
                if (str.equals("ngc_cmt")) {
                    c10 = 2;
                    break;
                }
                break;
            case 2079555306:
                if (str.equals("ngc_dacms_2")) {
                    c10 = 3;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return "";
            case 1:
                if (environment == PYREnvironment.PYRE_PR) {
                    return "https://crm.stars.com/crmservice/content/";
                }
                return "https" + String.format("://crm.stars.%s.pyr/crmservice/content/", new Object[]{g.v()});
            case 2:
                return MfLobbyService.n1().X();
            case 3:
                String W = MfLobbyService.n1().W();
                a3.f30956a.Q(this, new c9(W));
                return W;
            default:
                a3.f30956a.Q(this, new d9(str));
                return "";
        }
    }

    public void x(@NonNull String str, @NonNull PYRWebTokenType pYRWebTokenType, @NonNull a1 a1Var) {
        z(str, pYRWebTokenType, false, a1Var);
    }

    public void y(@NonNull String str, @NonNull PYRWebTokenType pYRWebTokenType, @NonNull a1 a1Var, @NonNull String str2, @NonNull String str3) {
        A(str, pYRWebTokenType, false, a1Var, str2, str3);
    }

    public void z(@NonNull String str, @NonNull PYRWebTokenType pYRWebTokenType, boolean z10, @NonNull a1 a1Var) {
        A(str, pYRWebTokenType, z10, a1Var, (String) null, (String) null);
    }
}

package wf;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfCashierServiceDelegate;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.e1;
import com.pokerstars.mf.j4;
import com.pokerstars.mf.w1;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.LimitInfo;
import com.pokerstars.mpsrv.PYRLicenseConfigFeature;
import com.pokerstars.mpsrv.PYRLimitType;
import com.pokerstars.mpsrv.VectorLimitInfo;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import qe.c;
import qe.d;
import sk.y;

public final class z {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final z f40782a = new z();

    /* renamed from: b  reason: collision with root package name */
    private static d f40783b;

    /* renamed from: c  reason: collision with root package name */
    private static MfCashierServiceDelegate f40784c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final Map<String, PYRLimitType> f40785d = n0.l(y.a("daily", PYRLimitType.PYRLT_DailyDepositLimit), y.a("weekly", PYRLimitType.PYRLT_WeeklyDepositLimit), y.a("monthly", PYRLimitType.PYRLT_MonthlyDepositLimit));
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final Map<String, PYRLicenseConfigFeature> f40786e = n0.l(y.a("daily", PYRLicenseConfigFeature.PYRLCF_DailyDepositLimit), y.a("weekly", PYRLicenseConfigFeature.PYRLCF_WeeklyDepositLimit), y.a("monthly", PYRLicenseConfigFeature.PYRLCF_MonthlyDepositLimit));

    public static final class a extends MfCashierServiceDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a1 f40787a;

        a(a1 a1Var) {
            this.f40787a = a1Var;
        }

        public void t(long j10, VectorLimitInfo vectorLimitInfo) {
            super.t(j10, vectorLimitInfo);
            z zVar = z.f40782a;
            zVar.m(zVar.g(vectorLimitInfo));
            this.f40787a.a((Object) null, zVar.f(), (Error) null);
            zVar.e();
        }

        public void u(@NotNull Error error) {
            super.u(error);
            z zVar = z.f40782a;
            zVar.m((d) null);
            this.f40787a.a((Object) null, (Object) null, (Error) null);
            zVar.e();
        }
    }

    private z() {
    }

    private final void c(a1 a1Var) {
        f40784c = new a(a1Var);
    }

    private final LimitInfo d(String str) {
        LimitInfo limitInfo = new LimitInfo();
        limitInfo.setType(f40785d.get(str));
        limitInfo.setCurrency(com.pokerstars.mf.z.f31853c.q().getCode());
        limitInfo.setAmount(-1);
        return limitInfo;
    }

    /* access modifiers changed from: private */
    public final void e() {
        MfCashierServiceDelegate mfCashierServiceDelegate = f40784c;
        if (mfCashierServiceDelegate != null) {
            mfCashierServiceDelegate.b();
        }
        f40784c = null;
    }

    /* access modifiers changed from: private */
    public final d g(VectorLimitInfo vectorLimitInfo) {
        JsonObject o10 = j4.f31247a.o();
        c k10 = k(vectorLimitInfo, o10, "daily");
        c k11 = k(vectorLimitInfo, o10, "weekly");
        c k12 = k(vectorLimitInfo, o10, "monthly");
        boolean p10 = w1.p(o10, "required.noLimit", true);
        String z10 = w1.z(o10, "required.what");
        if (z10 == null) {
            z10 = "all";
        }
        return new d(k10, k11, k12, p10, z10);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v0, resolved type: com.pokerstars.mpsrv.LimitInfo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: com.pokerstars.mpsrv.LimitInfo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: com.pokerstars.mpsrv.LimitInfo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: com.pokerstars.mpsrv.LimitInfo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: com.pokerstars.mpsrv.LimitInfo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: com.pokerstars.mpsrv.LimitInfo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v6, resolved type: com.pokerstars.mpsrv.LimitInfo} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final qe.c k(com.pokerstars.mpsrv.VectorLimitInfo r5, com.google.gson.JsonElement r6, java.lang.String r7) {
        /*
            r4 = this;
            r0 = 0
            if (r5 == 0) goto L_0x0028
            java.util.Iterator r5 = r5.iterator()
        L_0x0007:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L_0x0026
            java.lang.Object r1 = r5.next()
            r2 = r1
            com.pokerstars.mpsrv.LimitInfo r2 = (com.pokerstars.mpsrv.LimitInfo) r2
            com.pokerstars.mpsrv.PYRLimitType r2 = r2.getType()
            java.util.Map<java.lang.String, com.pokerstars.mpsrv.PYRLimitType> r3 = f40785d
            java.lang.Object r3 = r3.get(r7)
            if (r2 != r3) goto L_0x0022
            r2 = 1
            goto L_0x0023
        L_0x0022:
            r2 = 0
        L_0x0023:
            if (r2 == 0) goto L_0x0007
            r0 = r1
        L_0x0026:
            com.pokerstars.mpsrv.LimitInfo r0 = (com.pokerstars.mpsrv.LimitInfo) r0
        L_0x0028:
            if (r0 != 0) goto L_0x0030
            wf.z r5 = f40782a
            com.pokerstars.mpsrv.LimitInfo r0 = r5.d(r7)
        L_0x0030:
            wf.z r5 = f40782a
            qe.c r5 = r5.l(r6, r7, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: wf.z.k(com.pokerstars.mpsrv.VectorLimitInfo, com.google.gson.JsonElement, java.lang.String):qe.c");
    }

    private final c l(JsonElement jsonElement, String str, LimitInfo limitInfo) {
        JsonObject u10 = w1.u(jsonElement, str);
        long w10 = w1.w(u10, "min", 0);
        if (w10 == 0) {
            w10 = limitInfo.getMinLimit();
        }
        long j10 = w10;
        long w11 = w1.w(u10, "max", 0);
        if (w11 == 0) {
            w11 = limitInfo.getMaxLimit();
        }
        return new c(j10, w11, limitInfo.getAmount(), limitInfo.getCurrency(), Configuration.hasLicenseConfigFeature(f40786e.get(str)));
    }

    public final d f() {
        return f40783b;
    }

    public final boolean h() {
        d dVar = f40783b;
        if (dVar == null) {
            return false;
        }
        if (dVar.a().a() == -1 && dVar.e().a() == -1 && dVar.b().a() == -1) {
            return false;
        }
        return true;
    }

    @NotNull
    public final e1 i() {
        String str;
        c a10;
        d dVar = f40783b;
        if (dVar == null || (a10 = dVar.a()) == null) {
            str = null;
        } else {
            str = a10.b();
        }
        e1 a11 = e1.Companion.a(str);
        if (a11 != e1.PLAY) {
            return a11;
        }
        return e1.USD;
    }

    public final void j(@NotNull a1 a1Var) {
        if (j4.f31247a.O()) {
            c(a1Var);
            com.pokerstars.mf.z.E();
            return;
        }
        a1Var.a((Object) null, (Object) null, (Error) null);
    }

    public final void m(d dVar) {
        f40783b = dVar;
    }
}

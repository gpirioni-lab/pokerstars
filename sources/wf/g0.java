package wf;

import androidx.fragment.app.Fragment;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.e1;
import com.pokerstars.mf.j4;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.LimitInfo;
import com.pokerstars.mpsrv.PYRLimitType;
import com.pokerstars.mpsrv.RequestGameLimitsReply;
import com.pokerstars.mpsrv.VectorLimitInfo;
import com.pokerstars.mpsrv.VectorLimitType;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import we.h;

public final class g0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final g0 f40636a = new g0();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final List<PYRLimitType> f40637b = r.m(PYRLimitType.PYRLT_PokerTimeLimit, PYRLimitType.PYRLT_AutoWithdrawalLimit, PYRLimitType.PYRLT_PokerAccumulatedBuyIn, PYRLimitType.PYRLT_SportAccumulatedLimit);

    /* renamed from: c  reason: collision with root package name */
    private static Map<PYRLimitType, ? extends LimitInfo> f40638c;

    /* renamed from: d  reason: collision with root package name */
    private static Authentication.Listener f40639d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final BigDecimal f40640e = new BigDecimal(100);
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final BigDecimal f40641f = new BigDecimal(60);

    public static final class a extends Authentication.Listener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a1 f40642a;

        a(a1 a1Var) {
            this.f40642a = a1Var;
        }

        public void onRequestGameLimits(long j10, RequestGameLimitsReply requestGameLimitsReply) {
            Error error;
            VectorLimitInfo vectorLimitInfo;
            super.onRequestGameLimits(j10, requestGameLimitsReply);
            if (requestGameLimitsReply != null) {
                error = requestGameLimitsReply.getError();
            } else {
                error = null;
            }
            if (!(error == null || error.getCode() == 0)) {
                h.j(error.getErrStr() + " Error: " + error.getErrCode(), (Fragment) null, true, (Runnable) null, (List) null, 0, (String) null, 120, (Object) null);
            }
            g0 g0Var = g0.f40636a;
            if (requestGameLimitsReply != null) {
                vectorLimitInfo = requestGameLimitsReply.getLimits();
            } else {
                vectorLimitInfo = null;
            }
            g0Var.j(g0Var.i(vectorLimitInfo));
            this.f40642a.a((Object) null, g0Var.g(), (Error) null);
            g0Var.d();
        }
    }

    private g0() {
    }

    private final void c(a1 a1Var) {
        f40639d = new a(a1Var);
    }

    /* access modifiers changed from: private */
    public final void d() {
        Authentication.Listener listener = f40639d;
        if (listener != null) {
            listener.delete();
        }
        f40639d = null;
    }

    /* access modifiers changed from: private */
    public final Map<PYRLimitType, LimitInfo> i(VectorLimitInfo vectorLimitInfo) {
        LimitInfo limitInfo;
        long j10;
        Object obj;
        boolean z10;
        List<PYRLimitType> list = f40637b;
        LinkedHashMap linkedHashMap = new LinkedHashMap(m.d(m0.e(s.u(list, 10)), 16));
        for (T next : list) {
            PYRLimitType pYRLimitType = (PYRLimitType) next;
            String str = null;
            if (vectorLimitInfo != null) {
                Iterator it = vectorLimitInfo.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (((LimitInfo) obj).getType() == pYRLimitType) {
                        z10 = true;
                        continue;
                    } else {
                        z10 = false;
                        continue;
                    }
                    if (z10) {
                        break;
                    }
                }
                limitInfo = (LimitInfo) obj;
            } else {
                limitInfo = null;
            }
            LimitInfo limitInfo2 = new LimitInfo();
            limitInfo2.setType(pYRLimitType);
            if (limitInfo != null) {
                str = limitInfo.getCurrency();
            }
            if (str == null) {
                str = e1.EUR.getCode();
            }
            limitInfo2.setCurrency(str);
            if (limitInfo != null) {
                j10 = limitInfo.getAmount();
            } else {
                j10 = -1;
            }
            limitInfo2.setAmount(j10);
            linkedHashMap.put(next, limitInfo2);
        }
        return linkedHashMap;
    }

    @NotNull
    public final BigDecimal e(long j10) {
        return BigDecimal.valueOf(j10).divide(f40640e, 2, RoundingMode.HALF_EVEN);
    }

    @NotNull
    public final BigDecimal f(long j10) {
        return BigDecimal.valueOf(j10).divide(f40641f, 2, RoundingMode.HALF_EVEN);
    }

    public final Map<PYRLimitType, LimitInfo> g() {
        return f40638c;
    }

    public final void h(@NotNull a1 a1Var) {
        if (j4.f31247a.S()) {
            c(a1Var);
            Authentication.requestGameLimits(new VectorLimitType((Iterable<PYRLimitType>) f40637b));
            return;
        }
        a1Var.a((Object) null, (Object) null, (Error) null);
    }

    public final void j(Map<PYRLimitType, ? extends LimitInfo> map) {
        f40638c = map;
    }

    public final long k(@NotNull BigDecimal bigDecimal) {
        return bigDecimal.multiply(f40640e).longValue();
    }

    public final long l(@NotNull BigDecimal bigDecimal) {
        return bigDecimal.multiply(f40641f).longValue();
    }
}

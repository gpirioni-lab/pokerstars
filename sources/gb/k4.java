package gb;

import android.os.Bundle;
import android.os.Handler;
import com.liveperson.infra.i;
import f7.g;
import s9.a0;
import sa.n0;
import u7.c;
import w7.b;
import x7.e;

public class k4 {

    /* renamed from: a  reason: collision with root package name */
    private boolean f25711a = false;

    /* renamed from: b  reason: collision with root package name */
    private int f25712b;

    /* renamed from: c  reason: collision with root package name */
    private long f25713c;

    /* renamed from: d  reason: collision with root package name */
    private a f25714d;

    /* renamed from: e  reason: collision with root package name */
    private long f25715e;

    /* renamed from: f  reason: collision with root package name */
    private int f25716f;

    /* renamed from: g  reason: collision with root package name */
    private long f25717g;

    /* renamed from: h  reason: collision with root package name */
    private long f25718h;

    /* renamed from: i  reason: collision with root package name */
    private long f25719i;

    /* renamed from: j  reason: collision with root package name */
    private long f25720j;

    /* renamed from: k  reason: collision with root package name */
    private String f25721k;

    /* renamed from: l  reason: collision with root package name */
    private long f25722l;

    private class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final long f25723a;

        /* renamed from: b  reason: collision with root package name */
        private final long f25724b;

        /* renamed from: c  reason: collision with root package name */
        private final String f25725c;

        public a(long j10, long j11, String str) {
            this.f25723a = j10;
            this.f25724b = j11;
            this.f25725c = str;
        }

        public void run() {
            l4 a10 = k4.this.h(this.f25723a, this.f25724b);
            if (a10 != null) {
                c cVar = c.f17176a;
                cVar.a("TTRManager", "TTR Days " + a10.f25736a);
                cVar.a("TTRManager", "TTR Hours " + a10.f25737b);
                cVar.a("TTRManager", "TTR Minutes " + a10.f25738c);
                Bundle bundle = new Bundle();
                bundle.putParcelable("CONVERSATION_TTR_TIME", a10);
                bundle.putString("CONVERSATION_TARGET_ID", this.f25725c);
                a0.b("BROADCAST_UPDATE_CONVERSATION_TTR", bundle);
                return;
            }
            c.f17176a.a("TTRManager", "Don't show TTR time is less than a minute");
        }
    }

    public k4(String str) {
        this.f25721k = str;
        this.f25715e = b.e().g("TILL_WHEN_OFF_HOURS", str, -1);
        this.f25717g = b.e().g("TTR_VALUE", str, -1);
        this.f25719i = b.e().g("DELAY_TILL_WHEN", str, -1);
        this.f25722l = b.e().g("EFFECTIVE_TTR", str, -1);
        this.f25718h = b.e().g("MANUAL_TTR", str, -1);
        c cVar = c.f17176a;
        cVar.a("TTRManager", "TTRManager: loaded data from preferences. ttrValue=" + this.f25717g + ", tillWhenOffHours=" + this.f25715e + ", delayTillWhen=" + this.f25719i + ", effectiveTTR=" + this.f25722l + ", manualTTR=" + this.f25718h);
        this.f25712b = m7.b.g(e.ttrFirstTimeDelaySeconds) * 1000;
        this.f25716f = m7.b.g(e.ttrShowFrequencyInSeconds) * 1000;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("TTRManager: TTR frequency is: ");
        sb2.append(this.f25716f);
        cVar.a("TTRManager", sb2.toString());
    }

    private long b() {
        c cVar = c.f17176a;
        cVar.a("TTRManager", "calculateEffectiveTTR: TTR updated, set to show TTR");
        long currentTimeMillis = System.currentTimeMillis();
        cVar.a("TTRManager", "calculateEffectiveTTR: currentTime: " + currentTimeMillis + ", clockDiff: " + this.f25720j);
        long j10 = this.f25718h;
        if (j10 != -1) {
            long j11 = j10 + this.f25720j;
            cVar.a("TTRManager", "calculateEffectiveTTR: manualETTR is on (" + this.f25718h + "), return it + clockDiff: " + j11);
            return j11;
        } else if (this.f25717g == -1) {
            cVar.a("TTRManager", "calculateEffectiveTTR: ttrValue is -1");
            return -1;
        } else {
            long j12 = this.f25719i;
            if (j12 > 0 && j12 > currentTimeMillis) {
                currentTimeMillis = this.f25720j + j12;
            }
            cVar.a("TTRManager", "calculateEffectiveTTR: ttrValue: " + this.f25717g + ", delay: " + currentTimeMillis + ". Total effectiveTTR: " + this.f25717g + currentTimeMillis);
            return this.f25717g + currentTimeMillis;
        }
    }

    private void e(String str) {
        o(str, -1, false);
        n0.b().a().f28021l.e(false);
    }

    private long g() {
        long j10 = 0;
        if (!this.f25711a) {
            c.f17176a.a("TTRManager", "TTR First message in the session");
            this.f25711a = true;
            long currentTimeMillis = System.currentTimeMillis();
            int i10 = this.f25712b;
            this.f25713c = currentTimeMillis + ((long) i10);
            j10 = (long) i10;
        } else {
            long currentTimeMillis2 = System.currentTimeMillis();
            long j11 = currentTimeMillis2 - this.f25713c;
            if (j11 <= 0) {
                j10 = -1;
            } else if (j11 < ((long) this.f25716f)) {
                return -1;
            } else {
                this.f25713c = currentTimeMillis2;
            }
        }
        c.f17176a.a("TTRManager", "TTR delay " + j10);
        return j10;
    }

    /* access modifiers changed from: private */
    public l4 h(long j10, long j11) {
        long currentTimeMillis = j10 + (j11 - System.currentTimeMillis());
        if (currentTimeMillis < 60000) {
            return null;
        }
        return new l4(currentTimeMillis);
    }

    private boolean i(String str, long j10) {
        long currentTimeMillis = System.currentTimeMillis();
        boolean z10 = false;
        if (j10 > 0 && j10 >= currentTimeMillis) {
            c cVar = c.f17176a;
            cVar.a("TTRManager", "handleOffHours: in off hours, delayTillWhen = " + j10 + ", mTillWhenOffHours = " + this.f25715e);
            if (this.f25715e != j10) {
                z10 = true;
            }
            this.f25715e = j10;
            b.e().m("TILL_WHEN_OFF_HOURS", str, j10);
            o(str, j10, z10);
            if (!j()) {
                n0.b().a().f28021l.e(true);
            }
            return true;
        } else if (!j()) {
            return false;
        } else {
            c cVar2 = c.f17176a;
            cVar2.a("TTRManager", "handleOffHours: not in off hours, delayTillWhen = " + j10);
            this.f25715e = -1;
            b.e().m("TILL_WHEN_OFF_HOURS", str, -1);
            e(str);
            return false;
        }
    }

    private boolean j() {
        return this.f25715e > 0;
    }

    private boolean k(String str) {
        if (!n0.b().a().f28011b.n(str)) {
            return false;
        }
        c cVar = c.f17176a;
        cVar.a("TTRManager", "updateTTR: AutoMessages is enabled on this account (" + str + "). Disabling TTR and OfflineHours banner");
        return true;
    }

    private boolean l() {
        if (n0.b().a().f28014e.u() == null || n0.b().a().f28014e.u().h() != g.POST_SURVEY) {
            return false;
        }
        c.f17176a.a("TTRManager", "This is a post survey dialog. Disabling TTR and OfflineHours banner");
        return true;
    }

    private void m() {
        Handler applicationHandler = i.instance.getApplicationHandler();
        if (applicationHandler != null) {
            applicationHandler.removeCallbacks(this.f25714d);
        }
    }

    private void o(String str, long j10, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putString("CONVERSATION_TARGET_ID", str);
        bundle.putLong("DELAY_TILL_WHEN", j10);
        bundle.putBoolean("DELAY_TILL_WHEN_CHANGED", z10);
        a0.b("BROADCAST_UPDATE_CONVERSATION_OFF_HOURS", bundle);
    }

    public long c(String str, long j10, long j11, long j12, long j13) {
        c cVar = c.f17176a;
        cVar.a("TTRManager", "calculateEffectiveTTR: targetId=" + str + ", ttrValue=" + j10 + ", manualTTR=" + j11 + " ,delayTillWhen=" + j12 + ", clockDiff=" + j13);
        long j14 = this.f25722l;
        if (j14 > 0 && this.f25718h == j11 && this.f25717g == j10 && this.f25719i == j12) {
            return j14;
        }
        this.f25717g = j10;
        this.f25718h = j11;
        this.f25719i = j12;
        this.f25720j = j13;
        b.e().m("TTR_VALUE", str, j10);
        b.e().m("MANUAL_TTR", str, j11);
        b.e().m("DELAY_TILL_WHEN", str, j12);
        return b();
    }

    public void d() {
        m();
        n();
    }

    public void f() {
        b.e().m("TILL_WHEN_OFF_HOURS", this.f25721k, -1);
        b.e().m("TTR_VALUE", this.f25721k, -1);
        b.e().m("DELAY_TILL_WHEN", this.f25721k, -1);
        b.e().m("EFFECTIVE_TTR", this.f25721k, -1);
        b.e().m("MANUAL_TTR", this.f25721k, -1);
    }

    public void n() {
        c.f17176a.a("TTRManager", "resetEffectiveTTR: reset the effective TTR");
        this.f25722l = -1;
        b.e().m("EFFECTIVE_TTR", this.f25721k, -1);
    }

    public void p(String str) {
        c cVar = c.f17176a;
        cVar.a("TTRManager", "showTTR: start");
        if (k(str) || l()) {
            return;
        }
        if (i(str, this.f25719i)) {
            cVar.a("TTRManager", "showTTR: we're in off hours");
            return;
        }
        cVar.a("TTRManager", "showTTR: showing TTR");
        if (this.f25722l <= 0) {
            cVar.a("TTRManager", "showTTR: effectiveTTR is < 0. Recalculate");
            this.f25722l = b();
        }
        cVar.a("TTRManager", "showTTR: effectiveTTR = " + this.f25722l);
        if (this.f25722l > 0) {
            long g10 = g();
            cVar.a("TTRManager", "ttrDisplayDelay " + g10);
            if (g10 >= 0) {
                m();
                this.f25714d = new a(this.f25722l, this.f25720j, str);
                i.instance.getApplicationHandler().postDelayed(this.f25714d, g10);
            }
        }
    }

    public void q() {
        d();
    }

    public void r(String str) {
        i(str, b.e().g("TILL_WHEN_OFF_HOURS", str, -1));
    }

    public void s(String str, long j10) {
        if (k(str) || l()) {
            return;
        }
        if (i(str, this.f25719i)) {
            c.f17176a.a("TTRManager", "showTTR: we're in off hours");
        } else if (j10 > 0 && this.f25722l != j10) {
            this.f25722l = j10;
            b.e().m("EFFECTIVE_TTR", str, j10);
            long g10 = g();
            c cVar = c.f17176a;
            cVar.a("TTRManager", "ttrDisplayDelay " + g10);
            if (g10 >= 0) {
                m();
                this.f25714d = new a(j10, this.f25720j, str);
                i.instance.getApplicationHandler().postDelayed(this.f25714d, g10);
            }
        }
    }
}

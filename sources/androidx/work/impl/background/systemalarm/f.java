package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.os.PowerManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.work.impl.background.systemalarm.g;
import androidx.work.impl.model.a;
import androidx.work.impl.v;
import androidx.work.p;
import com.urbanairship.audience.AudienceOverridesProvider;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import o3.c;
import o3.e;
import q3.n;
import r3.l;
import r3.u;
import s3.c0;
import s3.w;

public class f implements c, c0.a {

    /* renamed from: m  reason: collision with root package name */
    private static final String f7440m = p.i("DelayMetCommandHandler");

    /* renamed from: a  reason: collision with root package name */
    private final Context f7441a;

    /* renamed from: b  reason: collision with root package name */
    private final int f7442b;

    /* renamed from: c  reason: collision with root package name */
    private final l f7443c;

    /* renamed from: d  reason: collision with root package name */
    private final g f7444d;

    /* renamed from: e  reason: collision with root package name */
    private final e f7445e;

    /* renamed from: f  reason: collision with root package name */
    private final Object f7446f = new Object();

    /* renamed from: g  reason: collision with root package name */
    private int f7447g = 0;

    /* renamed from: h  reason: collision with root package name */
    private final Executor f7448h;

    /* renamed from: i  reason: collision with root package name */
    private final Executor f7449i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private PowerManager.WakeLock f7450j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f7451k = false;

    /* renamed from: l  reason: collision with root package name */
    private final v f7452l;

    f(@NonNull Context context, int i10, @NonNull g gVar, @NonNull v vVar) {
        this.f7441a = context;
        this.f7442b = i10;
        this.f7444d = gVar;
        this.f7443c = vVar.a();
        this.f7452l = vVar;
        n q10 = gVar.g().q();
        this.f7448h = gVar.f().b();
        this.f7449i = gVar.f().a();
        this.f7445e = new e(q10, (c) this);
    }

    private void e() {
        synchronized (this.f7446f) {
            this.f7445e.reset();
            this.f7444d.h().b(this.f7443c);
            PowerManager.WakeLock wakeLock = this.f7450j;
            if (wakeLock != null && wakeLock.isHeld()) {
                p e10 = p.e();
                String str = f7440m;
                e10.a(str, "Releasing wakelock " + this.f7450j + "for WorkSpec " + this.f7443c);
                this.f7450j.release();
            }
        }
    }

    /* access modifiers changed from: private */
    public void i() {
        if (this.f7447g == 0) {
            this.f7447g = 1;
            p e10 = p.e();
            String str = f7440m;
            e10.a(str, "onAllConstraintsMet for " + this.f7443c);
            if (this.f7444d.e().p(this.f7452l)) {
                this.f7444d.h().a(this.f7443c, AudienceOverridesProvider.EXPIRY_MS, this);
            } else {
                e();
            }
        } else {
            p e11 = p.e();
            String str2 = f7440m;
            e11.a(str2, "Already started work for " + this.f7443c);
        }
    }

    /* access modifiers changed from: private */
    public void j() {
        String b10 = this.f7443c.b();
        if (this.f7447g < 2) {
            this.f7447g = 2;
            p e10 = p.e();
            String str = f7440m;
            e10.a(str, "Stopping work for WorkSpec " + b10);
            this.f7449i.execute(new g.b(this.f7444d, b.h(this.f7441a, this.f7443c), this.f7442b));
            if (this.f7444d.e().k(this.f7443c.b())) {
                p e11 = p.e();
                e11.a(str, "WorkSpec " + b10 + " needs to be rescheduled");
                this.f7449i.execute(new g.b(this.f7444d, b.f(this.f7441a, this.f7443c), this.f7442b));
                return;
            }
            p e12 = p.e();
            e12.a(str, "Processor does not have WorkSpec " + b10 + ". No need to reschedule");
            return;
        }
        p e13 = p.e();
        String str2 = f7440m;
        e13.a(str2, "Already stopped work for " + b10);
    }

    public void a(@NonNull l lVar) {
        p e10 = p.e();
        String str = f7440m;
        e10.a(str, "Exceeded time limits on execution for " + lVar);
        this.f7448h.execute(new d(this));
    }

    public void b(@NonNull List<a> list) {
        this.f7448h.execute(new d(this));
    }

    public void f(@NonNull List<a> list) {
        for (a a10 : list) {
            if (u.a(a10).equals(this.f7443c)) {
                this.f7448h.execute(new e(this));
                return;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void g() {
        String b10 = this.f7443c.b();
        Context context = this.f7441a;
        this.f7450j = w.b(context, b10 + " (" + this.f7442b + ")");
        p e10 = p.e();
        String str = f7440m;
        e10.a(str, "Acquiring wakelock " + this.f7450j + "for WorkSpec " + b10);
        this.f7450j.acquire();
        a h10 = this.f7444d.g().r().i().h(b10);
        if (h10 == null) {
            this.f7448h.execute(new d(this));
            return;
        }
        boolean h11 = h10.h();
        this.f7451k = h11;
        if (!h11) {
            p e11 = p.e();
            e11.a(str, "No constraints for " + b10);
            f(Collections.singletonList(h10));
            return;
        }
        this.f7445e.a(Collections.singletonList(h10));
    }

    /* access modifiers changed from: package-private */
    public void h(boolean z10) {
        p e10 = p.e();
        String str = f7440m;
        e10.a(str, "onExecuted " + this.f7443c + ", " + z10);
        e();
        if (z10) {
            this.f7449i.execute(new g.b(this.f7444d, b.f(this.f7441a, this.f7443c), this.f7442b));
        }
        if (this.f7451k) {
            this.f7449i.execute(new g.b(this.f7444d, b.a(this.f7441a), this.f7442b));
        }
    }
}

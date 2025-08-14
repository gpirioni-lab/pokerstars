package gb;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.liveperson.api.response.model.k;
import com.liveperson.api.response.model.q;
import com.liveperson.infra.g;
import f7.b;
import gb.z3;
import r7.a;
import s9.e;
import s9.m;
import sa.j0;
import u7.c;

public class t3 {

    /* renamed from: a  reason: collision with root package name */
    protected final j0 f25895a;

    public t3(j0 j0Var) {
        this.f25895a = j0Var;
    }

    private void f(String str, long j10, String str2, String str3, boolean z10, z3.c cVar, int i10, g<Void, Exception> gVar) {
        c cVar2 = c.f17176a;
        cVar2.a("DialogUtils", "creating message resolve at time: " + j10 + " timestamp: " + j10);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("-rm");
        z3 z3Var = new z3(str3, str2, j10, str, sb2.toString(), cVar, z3.b.RECEIVED, m.NONE);
        z3Var.p(i10);
        this.f25895a.f28012c.a1(z3Var, z10).g(new s3(gVar)).c();
    }

    private void g(o3 o3Var, String str, b bVar, boolean z10, @Nullable g<Void, Exception> gVar) {
        long a10 = e.a(o3Var.i());
        c cVar = c.f17176a;
        cVar.a("DialogUtils", "Dialog + " + o3Var.g() + " + was closed. Reason: " + bVar.name());
        if (o3Var.h() != f7.g.MAIN) {
            f(o3Var.g(), a10, "dialog closed", str, z10, z3.c.SYSTEM_DIALOG_RESOLVED, -2, gVar);
        } else if (o3.t(bVar)) {
            cVar.a("DialogUtils", "Dialog + " + o3Var.g() + " was auto closed.");
            f(o3Var.g(), a10, "", str, z10, z3.c.SYSTEM_RESOLVED, -8, gVar);
        } else {
            f(o3Var.g(), a10, "", str, z10, z3.c.SYSTEM_RESOLVED, -2, gVar);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h(o3 o3Var, b bVar, g gVar, String str, String str2, boolean z10, Boolean bool) {
        c cVar = c.f17176a;
        cVar.a("DialogUtils", "DIALOG " + o3Var.g() + " resolved? " + bool + " reason " + bVar);
        String str3 = null;
        if (bool.booleanValue()) {
            cVar.a("DialogUtils", "resolved divider for dialog: " + o3Var.g() + " already exists!");
            if (gVar != null) {
                gVar.onSuccess(null);
            }
        } else if (o3Var.c() != k.a.COBROWSE) {
            if (bVar == b.CONSUMER) {
                str3 = this.f25895a.Q(str);
            } else if (!o3.t(bVar)) {
                str3 = str2;
            }
            cVar.a("DialogUtils", "adding resolved divider for dialog: " + o3Var.g());
            g(o3Var, str3, bVar, z10, gVar);
        } else if (gVar != null) {
            RuntimeException runtimeException = new RuntimeException("Probably empty cursor. Look at AmsMessages.isResolveMessageForDialogAdded(...) method");
            cVar.q("DialogUtils", "Probably empty cursor for dialog " + o3Var.g() + " channel " + o3Var.c(), runtimeException);
            gVar.onError(runtimeException);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void i(g gVar, Long l10) {
        if (gVar != null) {
            gVar.onSuccess(null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(o3 o3Var) {
        c.f17176a.a("DialogUtils", "onResult: Calling agent details callback with null agent");
        this.f25895a.u0((a4) null, o3Var.v());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(q.b bVar, String str, String str2, String str3, boolean z10, g gVar, boolean z11, a4 a4Var) {
        if (a4Var == null) {
            a4 a4Var2 = new a4("", "", bVar);
            a4Var2.w(str);
            this.f25895a.f28012c.J2(a4Var2);
            this.f25895a.f28015f.l0(a4Var2);
            c cVar = c.f17176a;
            cVar.i("DialogUtils", "First time bringing information for another participant that joined dialog " + str2);
            l(str3, str, str2, z10, gVar);
        } else if (a4Var.D() || z11) {
            l(str3, str, str2, z10, gVar);
        } else if (gVar != null) {
            gVar.onSuccess(a4Var);
        }
    }

    private void l(String str, String str2, String str3, boolean z10, g<a4, Exception> gVar) {
        if (!TextUtils.isEmpty(str2)) {
            new ib.b(this.f25895a, str, str2, str3, z10).j(gVar).execute();
        } else if (TextUtils.isEmpty(str3)) {
            c.f17176a.a("DialogUtils", "sendUpdateUserRequest: no dialog id");
        } else {
            this.f25895a.f28014e.n1(str3).g(new q3(this)).c();
        }
    }

    public void e(String str, o3 o3Var, String str2, b bVar, boolean z10, @Nullable g<Void, Exception> gVar) {
        this.f25895a.f28012c.T1(o3Var.g()).g(new r3(this, o3Var, bVar, gVar, str, str2, z10)).c();
    }

    public void m(String str, String[] strArr, q.b bVar, String str2, boolean z10, boolean z11) {
        n(str, strArr, bVar, str2, z10, z11, (g<a4, Exception>) null);
    }

    public void n(String str, String[] strArr, q.b bVar, String str2, boolean z10, boolean z11, g<a4, Exception> gVar) {
        for (String str3 : strArr) {
            if (!TextUtils.isEmpty(str3)) {
                this.f25895a.f28015f.Y(str3).g(new p3(this, bVar, str3, str2, str, z10, gVar, z11)).c();
            } else {
                c.f17176a.d("DialogUtils", a.ERR_00000075, "Missing agent ID!");
            }
        }
    }
}

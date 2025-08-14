package ta;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.liveperson.api.response.model.i;
import com.liveperson.api.response.model.o;
import com.liveperson.infra.e;
import com.liveperson.infra.g;
import com.liveperson.infra.n;
import gb.a4;
import gb.d3;
import gb.r2;
import gb.x3;
import gb.z3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import s9.a0;
import s9.m;
import s9.v0;
import sa.j0;
import sa.n0;
import w7.b;
import z8.f;

public class c {

    /* renamed from: a  reason: collision with root package name */
    public static String f28348a = "VIDEO_CALL";

    /* renamed from: b  reason: collision with root package name */
    public static String f28349b = "INVITED";

    /* renamed from: c  reason: collision with root package name */
    public static String f28350c = "CLOSED";

    /* renamed from: d  reason: collision with root package name */
    public static String f28351d = "ACCEPTED";

    /* renamed from: e  reason: collision with root package name */
    public static String f28352e = "joined";

    /* renamed from: f  reason: collision with root package name */
    public static String f28353f = "accepted";

    /* renamed from: g  reason: collision with root package name */
    public static String f28354g = "consumer_left";

    /* renamed from: h  reason: collision with root package name */
    public static String f28355h = "cobrowse_metadata";

    /* renamed from: i  reason: collision with root package name */
    public static final c f28356i = new c();

    class a implements g<String, Exception> {
        a() {
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            if (exc != null) {
                u7.c.f17176a.e("CoBrowseManager", r7.a.ERR_00000158, "Failed to send cancel CoBrowse request.", exc);
            }
        }

        /* renamed from: b */
        public void onSuccess(String str) {
            if (TextUtils.isEmpty(str)) {
                u7.c.f17176a.d("CoBrowseManager", r7.a.ERR_00000158, "Received empty response from server for cancel cobrowse");
            }
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void i(String str, i iVar, i iVar2, String str2, String str3, AtomicBoolean atomicBoolean, a4 a4Var) {
        if (a4Var != null) {
            String str4 = str;
            f28356i.f(n0.b().a(), iVar.f18020d, iVar2.f18028l, str2, String.format(str, new Object[]{a4Var.h()}), str3);
            AtomicBoolean atomicBoolean2 = atomicBoolean;
            atomicBoolean.set(true);
            return;
        }
        u7.c.f17176a.a("CoBrowseManager", "CoBrowseLogic Agent NOT available, showing system message");
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void j(String str, String str2, long j10, String str3, String str4, j0 j0Var, Boolean bool) {
        boolean z10;
        if (!bool.booleanValue()) {
            z3 z3Var = new z3(str, str2, j10, str3, v0.a(), z3.c.CONTROLLER_SYSTEM, z3.b.RECEIVED, -7, com.liveperson.api.response.model.c.text_plain.getText(), m.NONE);
            long c10 = e.b().c(str4);
            n d10 = j0Var.E().d();
            if (c10 >= j10 || d10 == n.CLOSE) {
                z10 = false;
            } else {
                z10 = true;
            }
            j0Var.f28012c.a1(z3Var, z10).c();
        }
    }

    public void c(String str, String str2, String str3) {
        try {
            String k10 = n0.b().a().f28011b.k(str);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("action", str3);
            v8.c cVar = new v8.c(str2, f.HTTP_REQUEST);
            cVar.m(new t8.e(jSONObject));
            cVar.a("authorization", "bearer " + k10);
            cVar.n(new a());
            s8.c.d(cVar);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    public void d(String str, j0 j0Var, i iVar, o oVar, String str2) {
        boolean z10;
        AtomicBoolean atomicBoolean;
        AtomicBoolean atomicBoolean2;
        d3 d3Var;
        d3 d3Var2;
        String str3 = str;
        i iVar2 = iVar;
        o oVar2 = oVar;
        i iVar3 = null;
        for (i iVar4 : oVar2.f18055c.f18008h) {
            if (iVar4.f18024h == f7.g.MAIN) {
                iVar3 = iVar4;
            }
        }
        if (iVar3 == null || !iVar3.f18030n) {
            u7.c.f17176a.d("CoBrowseManager", r7.a.ERR_00000159, "main dialog missing or closed");
            return;
        }
        c cVar = f28356i;
        d3 h10 = cVar.h(oVar2.f18055c.f18014n, iVar2.f18020d);
        if (!(h10 == null || (d3Var2 = iVar2.f18026j) == null || d3Var2.f25524g != null)) {
            d3Var2.f25524g = h10.f25524g;
        }
        d3 d3Var3 = iVar2.f18026j;
        if (d3Var3 == null) {
            u7.c.f17176a.d("CoBrowseManager", r7.a.ERR_00000159, "metadata is missing");
            return;
        }
        k(oVar2.f18055c.f18014n, iVar2.f18020d, d3Var3);
        AtomicBoolean atomicBoolean3 = new AtomicBoolean(false);
        if (iVar2.f18026j.d()) {
            z10 = true;
            ArrayList<x3> g10 = cVar.g(j0Var, iVar3.f18020d, d3Var3.f25521d, (Long) null, (String) null);
            u7.c cVar2 = u7.c.f17176a;
            cVar2.a("CoBrowseManager", "CoBrowse INVITATION intercepted!! callLink: " + d3Var3.f25524g);
            cVar2.a("CoBrowseManager", "CoBrowse found " + g10.size() + " messages on mainDialogId " + iVar3.f18020d + " with coBrowseDialog " + d3Var3.f25521d);
            if (g10.size() == 0) {
                cVar2.a("CoBrowseManager", "CoBrowse INVITATION intercepted!! creating a message for dialogId: " + iVar2.f18020d);
                atomicBoolean = atomicBoolean3;
                cVar.e(j0Var, iVar2.f18020d, iVar2.f18028l, iVar3.f18020d, str2);
                atomicBoolean.set(true);
                j0Var.f28014e.E1(iVar2.f18020d);
            } else {
                atomicBoolean = atomicBoolean3;
                cVar2.a("CoBrowseManager", "CoBrowse has already a message. Updated only the CoBrowse metadata");
            }
        } else {
            atomicBoolean = atomicBoolean3;
            z10 = true;
        }
        boolean d10 = b.e().d("enable_transcendent_messages_preference_key", "appLevelPreferences", z10);
        if (d3Var3.f25523f == null || (!n0.b().a().f28011b.n(str3) && !d10)) {
            d3Var = d3Var3;
            atomicBoolean2 = atomicBoolean;
        } else {
            com.liveperson.infra.i iVar5 = com.liveperson.infra.i.instance;
            String string = iVar5.getApplicationContext().getString(iVar5.getApplicationContext().getResources().getIdentifier("cobrowse_" + d3Var3.a(), "string", iVar5.getApplicationContext().getPackageName()));
            String str4 = oVar2.f18055c.f18001a.f18044b[0];
            d3Var = d3Var3;
            atomicBoolean2 = atomicBoolean;
            n0.b().a().f28015f.Y(str4).h(new a(string, iVar3, iVar, str4, str, atomicBoolean)).c();
        }
        u7.c.f17176a.a("CoBrowseManager", "CoBrowse intercepted!! " + iVar2.f18026j.f25520c + "  dialog.metaDataLastUpdateTs: " + iVar2.f18028l + "   dialogId: " + d3Var.f25521d + "  getAutomaticMessageKey: " + d3Var.a());
        Bundle bundle = new Bundle();
        bundle.putString("dialogId", d3Var.f25521d);
        bundle.putString("brandId", str3);
        bundle.putString("agentId", oVar2.f18055c.f18001a.f18044b[0]);
        bundle.putString("sessionState", d3Var.f25520c);
        bundle.putString("automaticMessageKey", d3Var.a());
        bundle.putBoolean("newMessages", atomicBoolean2.get());
        bundle.putString("mainDialogId", iVar3.f18020d);
        a0.b("BROADCAST_COBROWSE_RECEIVED", bundle);
    }

    public void e(j0 j0Var, String str, long j10, String str2, String str3) {
        boolean z10;
        z3 z3Var = new z3(str3, str, j10, str2, v0.a(), z3.c.COBROWSE, z3.b.RECEIVED, m.NONE);
        n d10 = j0Var.E().d();
        r2 r2Var = j0Var.f28012c;
        if (d10 != n.CLOSE) {
            z10 = true;
        } else {
            z10 = false;
        }
        r2Var.a1(z3Var, z10).c();
    }

    public void f(j0 j0Var, String str, long j10, String str2, String str3, String str4) {
        j0 j0Var2 = j0Var;
        String str5 = str2;
        String str6 = str3;
        j0Var2.f28012c.Z2(str, j10).g(new b(str5, str6, j10, str, str4, j0Var2)).c();
    }

    public ArrayList<x3> g(j0 j0Var, String str, String str2, Long l10, String str3) {
        ArrayList<x3> C2 = j0Var.f28012c.e2(r2.g.DialogId, str, -1, -1, -1);
        ArrayList<x3> arrayList = new ArrayList<>();
        if (C2 != null) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("CoBrowseManager", "CoBrowse messages retrieved: " + C2.size() + "   for mainDialogId: " + str);
            if (str2 != null) {
                Iterator<x3> it = C2.iterator();
                while (it.hasNext()) {
                    x3 next = it.next();
                    if (next.j().e().equals(str2)) {
                        arrayList.add(next);
                    }
                }
            } else if (l10 == null || str3 == null) {
                arrayList.addAll(C2);
            } else {
                Iterator<x3> it2 = C2.iterator();
                while (it2.hasNext()) {
                    x3 next2 = it2.next();
                    if (next2.j().i() == l10.longValue() && next2.j().e().equals(str3)) {
                        arrayList.add(next2);
                    }
                }
            }
        }
        return arrayList;
    }

    @Nullable
    public d3 h(String str, String str2) {
        try {
            b e10 = b.e();
            String i10 = e10.i(f28355h + str2, str, (String) null);
            if (i10 == null) {
                return null;
            }
            u7.c cVar = u7.c.f17176a;
            cVar.a("CoBrowseManager", "CoBrowse manager metadataJson " + i10);
            return new d3(new JSONObject(i10));
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public d3 k(String str, String str2, d3 d3Var) {
        b e10 = b.e();
        e10.n(f28355h + str2, str, d3Var.b().toString());
        return d3Var;
    }
}

package gb;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.Bundle;
import android.text.TextUtils;
import com.liveperson.api.response.model.q;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.HashMap;
import n7.e;
import o7.a;
import o7.g;
import s9.a0;
import s9.m;
import u7.c;

public class c3 extends a {

    /* renamed from: b  reason: collision with root package name */
    private HashMap<String, String> f25510b = new HashMap<>();

    /* renamed from: c  reason: collision with root package name */
    private String f25511c;

    public c3() {
        super("users");
    }

    private String U(String str) {
        Cursor i10 = K().i(new String[]{"originatorId"}, "userType =? AND brandId =? ", new String[]{String.valueOf(q.b.CONSUMER.ordinal()), str}, (String) null, (String) null, (String) null);
        if (i10 == null) {
            return null;
        }
        String str2 = "";
        try {
            if (i10.moveToFirst()) {
                str2 = i10.getString(i10.getColumnIndex("originatorId"));
            }
            return str2;
        } finally {
            i10.close();
        }
    }

    private ContentValues V(a4 a4Var) {
        ContentValues contentValues = new ContentValues();
        m C = a4Var.C();
        contentValues.put("encryptVer", Integer.valueOf(C.ordinal()));
        String b10 = e.b(C, a4Var.d());
        String b11 = e.b(C, a4Var.f());
        String b12 = e.b(C, a4Var.h());
        String b13 = e.b(C, a4Var.a());
        String b14 = e.b(C, a4Var.c());
        contentValues.put("firstName", b10);
        contentValues.put("lastName", b11);
        contentValues.put("nickname", b12);
        contentValues.put("profileImage", b13);
        contentValues.put(OTUXParamsKeys.OT_UX_DESCRIPTION, b14);
        if (a4Var.j() != null) {
            String b15 = e.b(C, a4Var.j().f18071b);
            String b16 = e.b(C, a4Var.j().f18070a);
            contentValues.put("email", b15);
            contentValues.put("phoneNumber", b16);
        }
        contentValues.put("requestId", Long.valueOf(a4Var.k()));
        contentValues.put("originatorId", a4Var.i());
        contentValues.put("brandId", a4Var.B());
        if (a4Var.m() != null) {
            contentValues.put("userType", Integer.valueOf(a4Var.m().ordinal()));
        }
        return contentValues;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z(String str) {
        if (K().m("originatorId=?", new String[]{String.valueOf(str)}) == -1) {
            c.f17176a.a("AmsUsers", "Could not find old consumer user");
        } else {
            c.f17176a.a("AmsUsers", "Deleted old consumer user");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ a4 a0(String str) {
        Cursor i10 = K().i((String[]) null, "originatorId=?", new String[]{String.valueOf(str)}, (String) null, (String) null, (String) null);
        if (i10 == null) {
            return null;
        }
        try {
            if (i10.moveToFirst()) {
                return W(i10);
            }
            i10.close();
            return null;
        } finally {
            i10.close();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b0(String str) {
        i0(str, U(str));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void c0(a4 a4Var) {
        if (a4Var == null) {
            return;
        }
        if (a4Var.m() == q.b.AGENT) {
            Bundle bundle = new Bundle();
            bundle.putString("EXTRA_KEY_AGENT_SERVER_ID", a4Var.i());
            a0.b("BROADCAST_AGENT_CHANGED", bundle);
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("EXTRA_KEY_ID", a4Var.i());
        bundle2.putString("EXTRA_KEY_FULL_NAME", a4Var.e());
        a0.b("BROADCAST_CONSUMER_CHANGED", bundle2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d0(String str, String str2) {
        a4 a4Var = new a4("", "", q.b.CONSUMER);
        a4Var.w(str);
        a4Var.E(str2);
        a4Var.F(m.VERSION_1);
        K().n(V(a4Var));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e0(a4 a4Var) {
        c cVar = c.f17176a;
        cVar.a("AmsUsers", "updateUserProfile type:" + a4Var.m() + ", id = " + a4Var.i());
        a4Var.F(m.VERSION_1);
        K().n(V(a4Var));
        if (a4Var.m() == q.b.CONSUMER) {
            f0(a4Var.B());
            Bundle bundle = new Bundle();
            bundle.putString("EXTRA_KEY_ID", a4Var.i());
            bundle.putString("EXTRA_KEY_FULL_NAME", a4Var.e());
            a0.b("BROADCAST_CONSUMER_CHANGED", bundle);
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("EXTRA_KEY_AGENT_SERVER_ID", a4Var.i());
        bundle2.putString("EXTRA_KEY_AGENT_FULL_NAME", a4Var.e());
        bundle2.putString("EXTRA_KEY_AGENT_NICKNAME", a4Var.h());
        a0.b("BROADCAST_AGENT_CHANGED", bundle2);
    }

    private void f0(String str) {
        g.b(new a3(this, str));
    }

    private void i0(String str, String str2) {
        c cVar = c.f17176a;
        cVar.a("AmsUsers", "Adding consumer Id " + cVar.m(str2) + " for brand " + str);
        if (!TextUtils.equals(this.f25510b.get(str), str2)) {
            this.f25510b.put(str, str2);
            Bundle bundle = new Bundle();
            bundle.putString("BRAND_ID_EXTRA", str);
            a0.b("BROADCAST_CONSUMER_ID_ACTION", bundle);
        }
    }

    public void R() {
        this.f25510b.clear();
    }

    public void S(String str) {
        String U = U(str);
        R();
        g.b(new y2(this, U));
    }

    public String T(String str) {
        c cVar = c.f17176a;
        cVar.a("AmsUsers", "getConsumerId for brand " + str);
        String str2 = this.f25510b.get(str);
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        return str2;
    }

    public a4 W(Cursor cursor) {
        String string = cursor.getString(cursor.getColumnIndex("firstName"));
        String string2 = cursor.getString(cursor.getColumnIndex("lastName"));
        String string3 = cursor.getString(cursor.getColumnIndex("nickname"));
        String string4 = cursor.getString(cursor.getColumnIndex("profileImage"));
        String string5 = cursor.getString(cursor.getColumnIndex(OTUXParamsKeys.OT_UX_DESCRIPTION));
        String string6 = cursor.getString(cursor.getColumnIndex("email"));
        String string7 = cursor.getString(cursor.getColumnIndex("phoneNumber"));
        m fromInt = m.fromInt(cursor.getInt(cursor.getColumnIndex("encryptVer")));
        String a10 = e.a(fromInt, string);
        String a11 = e.a(fromInt, string2);
        String a12 = e.a(fromInt, string3);
        String a13 = e.a(fromInt, string4);
        String a14 = e.a(fromInt, string5);
        String a15 = e.a(fromInt, string6);
        String a16 = e.a(fromInt, string7);
        a4 a4Var = new a4(a10, a11, q.b.values()[cursor.getInt(cursor.getColumnIndex("userType"))]);
        a4Var.v(a12);
        a4Var.t(cursor.getLong(cursor.getColumnIndex("_id")));
        a4Var.w(cursor.getString(cursor.getColumnIndex("originatorId")));
        a4Var.n(a13);
        a4Var.p(a14);
        a4Var.y((long) cursor.getInt(cursor.getColumnIndex("requestId")));
        a4Var.q(a15);
        a4Var.u(a16);
        return a4Var;
    }

    public String X() {
        return this.f25511c;
    }

    public o7.e<a4> Y(String str) {
        return new o7.e<>(new x2(this, str));
    }

    public void g0(String str) {
        f0(str);
    }

    public void h0(String str) {
        if (!TextUtils.isEmpty(str)) {
            Y(str).g(new z2()).c();
        }
    }

    public void j0(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f25511c = str;
        }
    }

    public void k0(String str, String str2) {
        if (!TextUtils.equals(this.f25510b.get(str), str2)) {
            c cVar = c.f17176a;
            cVar.a("AmsUsers", "Empty or new Consumer ID - Adding consumer Id " + cVar.m(str2) + " for brand " + str);
            this.f25510b.put(str, str2);
            g.b(new w2(this, str2, str));
        }
    }

    public void l0(a4 a4Var) {
        g.b(new b3(this, a4Var));
    }
}

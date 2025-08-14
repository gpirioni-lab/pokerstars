package gb;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.text.TextUtils;
import gb.z3;
import n7.e;
import s9.m;
import s9.v0;
import u7.c;
import x7.f;
import x7.g;

public class x3 {

    /* renamed from: a  reason: collision with root package name */
    private z3 f25962a;

    /* renamed from: b  reason: collision with root package name */
    private String f25963b;

    /* renamed from: c  reason: collision with root package name */
    private String f25964c;

    /* renamed from: d  reason: collision with root package name */
    private u3 f25965d;

    public x3(x3 x3Var) {
        this(new z3(x3Var.j()), x3Var.d(), x3Var.f());
    }

    public static x3 a(long j10, String str) {
        z3 z3Var = new z3((String) null, str, j10, "", "", z3.c.DATE_HEADER, z3.b.RECEIVED, m.NONE);
        z3Var.p(-9);
        z3Var.n(-11);
        return new x3(z3Var, (String) null, (u3) null);
    }

    public static x3 b(String str, long j10, String str2) {
        String str3 = str;
        String str4 = str2;
        z3 z3Var = new z3((String) null, str3, j10 + 1, str4, v0.a(), z3.c.AGENT_QUICK_REPLIES, z3.b.READ, m.NONE);
        z3Var.p(-6);
        z3Var.n(-1);
        x3 x3Var = new x3(z3Var, (String) null, (u3) null);
        c.f17176a.a("FullMessageRow", "generateAgentQuickReplyMessage: add the quick replies json to the message");
        return x3Var;
    }

    public static x3 c(Context context, int i10, long j10) {
        long j11 = j10;
        z3 z3Var = new z3((String) null, String.format(context.getResources().getQuantityString(f.f18886a, i10), new Object[]{Integer.valueOf(i10)}), j11, "", "", z3.c.UNREAD_INDICATOR, z3.b.RECEIVED, m.NONE);
        z3Var.p(-1);
        z3Var.n(-1);
        return new x3(z3Var, (String) null, (u3) null);
    }

    public static x3 g(long j10, String str) {
        z3 z3Var = new z3((String) null, str, j10, "", "", z3.c.LOADING, z3.b.RECEIVED, m.NONE);
        z3Var.p(-1);
        z3Var.n(-1);
        return new x3(z3Var, (String) null, (u3) null);
    }

    public static x3 h(Context context, long j10, boolean z10) {
        String str;
        if (z10) {
            str = context.getString(g.f18891n);
        } else {
            str = "";
        }
        z3 z3Var = new z3((String) null, str, j10, "", "", z3.c.LOADING, z3.b.RECEIVED, m.NONE);
        z3Var.p(-1);
        z3Var.n(-1);
        return new x3(z3Var, (String) null, (u3) null);
    }

    public static Bundle i(Context context) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_MESSAGE_TEXT", context.getString(g.f18891n));
        return bundle;
    }

    public static Bundle k(x3 x3Var) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_MESSAGE_TEXT", x3Var.j().e());
        return bundle;
    }

    public String d() {
        return this.f25963b;
    }

    public String e() {
        return this.f25964c;
    }

    public u3 f() {
        return this.f25965d;
    }

    public z3 j() {
        return this.f25962a;
    }

    public int l(x3 x3Var) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        if (this.f25962a.d() == x3Var.f25962a.d()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f25962a.h() == x3Var.j().h()) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (this.f25962a.h() != -1) {
            z12 = true;
        } else {
            z12 = false;
        }
        boolean z14 = z11 & z12;
        boolean equals = TextUtils.equals(this.f25962a.b(), x3Var.j().b());
        boolean equals2 = TextUtils.equals(this.f25962a.c(), x3Var.j().c());
        if (this.f25962a.i() > x3Var.j().i()) {
            z13 = true;
        } else {
            z13 = false;
        }
        if ((z10 && Math.max(this.f25962a.d(), x3Var.f25962a.d()) > 0 && this.f25962a.t() == x3Var.f25962a.t()) || equals2) {
            return 0;
        }
        if (z14 && equals && this.f25962a.h() != -7) {
            return 0;
        }
        if (z13) {
            return 1;
        }
        return -1;
    }

    public void m(String str) {
        this.f25963b = str;
    }

    public void n(String str) {
        this.f25964c = str;
    }

    public void o(u3 u3Var) {
        this.f25965d = u3Var;
    }

    public Bundle p(x3 x3Var) {
        Bundle bundle = new Bundle();
        bundle.putAll(this.f25962a.z(x3Var.j()));
        u3 u3Var = this.f25965d;
        if (u3Var != null) {
            bundle.putAll(u3Var.j(x3Var.f()));
        } else if (x3Var.f() != null) {
            bundle.putAll(x3Var.f().b());
            this.f25965d = x3Var.f();
        }
        if (!TextUtils.equals(this.f25963b, x3Var.d())) {
            String d10 = x3Var.d();
            this.f25963b = d10;
            bundle.putString("EXTRA_AGENT_AVATAR", d10);
        }
        if (bundle.isEmpty()) {
            return null;
        }
        return bundle;
    }

    public String toString() {
        return "FullMessageRow{messagingChatMessage=" + this.f25962a + ", agentAvatar='" + this.f25963b + '\'' + ", agentNickName='" + this.f25964c + '\'' + ", fileMessage=" + this.f25965d + '}';
    }

    public x3(z3 z3Var, String str, u3 u3Var) {
        this.f25962a = z3Var;
        this.f25963b = str;
        this.f25965d = u3Var;
    }

    public x3(Cursor cursor) {
        long j10 = cursor.getLong(cursor.getColumnIndex("_id"));
        String string = cursor.getString(cursor.getColumnIndex("originatorId"));
        String string2 = cursor.getString(cursor.getColumnIndex("text"));
        long j11 = cursor.getLong(cursor.getColumnIndex("timeStamp"));
        z3.c cVar = z3.c.values()[cursor.getInt(cursor.getColumnIndex(SessionDescription.ATTR_TYPE))];
        z3.b bVar = z3.b.values()[cursor.getInt(cursor.getColumnIndex("status"))];
        String string3 = cursor.getString(cursor.getColumnIndex("dialogId"));
        String string4 = cursor.getString(cursor.getColumnIndex("eventId"));
        int i10 = cursor.getInt(cursor.getColumnIndex("serverSequence"));
        m fromInt = m.fromInt(cursor.getInt(cursor.getColumnIndex("message_encryptVer")));
        m fromInt2 = m.fromInt(cursor.getInt(cursor.getColumnIndex("user_encryptVer")));
        String string5 = cursor.getString(cursor.getColumnIndex("profileImage"));
        this.f25963b = string5;
        this.f25963b = e.a(fromInt2, string5);
        String string6 = cursor.getString(cursor.getColumnIndex("nickname"));
        this.f25964c = string6;
        this.f25964c = e.a(fromInt2, string6);
        z3 z3Var = new z3(string, string2, j11, string3, string4, cVar, bVar, fromInt);
        this.f25962a = z3Var;
        z3Var.p(i10);
        this.f25962a.n(j10);
        if (this.f25962a.u()) {
            this.f25965d = u3.a(cursor);
        }
    }
}

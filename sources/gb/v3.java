package gb;

import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import m7.b;
import s9.c0;
import u7.c;
import x7.g;

public class v3 {

    /* renamed from: a  reason: collision with root package name */
    private String f25925a;

    /* renamed from: b  reason: collision with root package name */
    private String f25926b;

    /* renamed from: c  reason: collision with root package name */
    private String f25927c;

    /* renamed from: d  reason: collision with root package name */
    private String f25928d;

    /* renamed from: e  reason: collision with root package name */
    private String f25929e;

    /* renamed from: f  reason: collision with root package name */
    private String f25930f;

    /* renamed from: g  reason: collision with root package name */
    private String f25931g;

    /* renamed from: h  reason: collision with root package name */
    private String f25932h;

    /* renamed from: i  reason: collision with root package name */
    private String f25933i;

    /* renamed from: j  reason: collision with root package name */
    private int f25934j;

    /* renamed from: k  reason: collision with root package name */
    private String f25935k;

    /* renamed from: l  reason: collision with root package name */
    private String f25936l;

    /* renamed from: m  reason: collision with root package name */
    private a f25937m = a.READY;

    /* renamed from: n  reason: collision with root package name */
    private String f25938n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f25939o;

    /* renamed from: p  reason: collision with root package name */
    private String f25940p;

    public enum a {
        READY,
        VIEWED,
        SUBMITTED,
        ERROR,
        ABORTED,
        EXPIRED,
        COMPLETED
    }

    public v3(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, String str8) {
        this.f25925a = str;
        this.f25926b = str2;
        this.f25927c = str3;
        this.f25932h = str4;
        this.f25936l = str5;
        this.f25938n = str6;
        this.f25935k = str7;
        this.f25934j = i10;
        this.f25933i = str8;
        this.f25930f = c0.b().f();
        this.f25939o = b.b(x7.a.pci_form_hide_logo);
        this.f25940p = b.h(g.pci_form_font_name);
        c cVar = c.f17176a;
        cVar.a("Form", "New form was created: " + this);
    }

    public String a() {
        return this.f25926b;
    }

    public String b() {
        return this.f25925a;
    }

    public String c() {
        return this.f25933i;
    }

    public a d() {
        return this.f25937m;
    }

    public String e() {
        return this.f25936l;
    }

    public String f() {
        return this.f25927c;
    }

    public String g() {
        return this.f25930f;
    }

    public String h() {
        String str;
        try {
            str = URLEncoder.encode(String.format("{\"1\":{\"f\":\"%1$s\"}}", new Object[]{this.f25940p}), WebComponentsConstants.UTF_8);
        } catch (UnsupportedEncodingException e10) {
            c.f17176a.e("Form", r7.a.ERR_000000A3, "Unsupported URL encoding format.", e10);
            str = "";
        }
        return "https://" + this.f25938n + "/pcigw/pci_dynamic_le.jsp?siteid=" + this.f25935k + "&redirect=https://" + this.f25938n + "/pcigw/pci_dynamic_submitted_le.html&otk=" + this.f25931g + "&lang=" + g() + "&formOtk=" + this.f25929e + "&otkJson=" + this.f25935k + ":" + this.f25927c + "&hideLogo=" + this.f25939o + "&css=" + str;
    }

    public int i() {
        return this.f25934j;
    }

    public String j() {
        return this.f25935k;
    }

    public String k() {
        return this.f25928d;
    }

    public void l(a aVar) {
        c cVar = c.f17176a;
        cVar.a("Form", "maayan setFormStatus: " + aVar + " invId: " + this.f25927c);
        this.f25937m = aVar;
    }

    public void m(String str) {
        this.f25929e = str;
    }

    public void n(String str) {
        this.f25928d = str;
    }

    public void o(String str) {
        this.f25931g = str;
    }

    public String toString() {
        return "Form {mDialogId='" + this.f25925a + '\'' + ", mInvitationId='" + this.f25927c + '\'' + ", mSubmissionId='" + this.f25928d + '\'' + ", mReadOTK='" + this.f25929e + '\'' + ", mWriteOTK='" + this.f25931g + '\'' + ", mFormId='" + this.f25932h + '\'' + ", mEventId='" + this.f25933i + '\'' + ", mSeqId=" + this.f25934j + ", mSiteId='" + this.f25935k + '\'' + ", mFormTitle='" + this.f25936l + '\'' + ", mFormStatus=" + this.f25937m + ", mTokenizer='" + this.f25938n + '\'' + ", mLang='" + this.f25930f + '\'' + '}';
    }
}

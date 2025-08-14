package lb;

import b7.l;
import c7.d;
import c7.f;
import com.liveperson.api.response.model.c;
import com.liveperson.api.response.model.h;
import sa.j0;

public class n extends p {

    /* renamed from: m  reason: collision with root package name */
    private final String f26545m;

    /* renamed from: n  reason: collision with root package name */
    private String f26546n;

    /* renamed from: o  reason: collision with root package name */
    private String f26547o;

    /* renamed from: p  reason: collision with root package name */
    private String f26548p;

    /* renamed from: q  reason: collision with root package name */
    private String f26549q;

    /* renamed from: r  reason: collision with root package name */
    protected f f26550r;

    /* renamed from: s  reason: collision with root package name */
    private l.c f26551s = l.c.ContentEvent;

    /* renamed from: t  reason: collision with root package name */
    private c f26552t = c.forms_secure_submission;

    public n(j0 j0Var, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        super(j0Var, str, str2, str3, str4, str5);
        this.f26548p = str4;
        this.f26549q = str5;
        this.f26545m = str;
        this.f26546n = str6;
        this.f26547o = str7;
        this.f26550r = new d(str6, str7);
    }

    /* access modifiers changed from: protected */
    public String e() {
        return new l(this.f26548p, this.f26549q, this.f26550r, this.f26551s, this.f26552t, this.f26545m, (h) null).c(f());
    }

    /* access modifiers changed from: protected */
    public String g() {
        return "SendFormSubmissionMessageRequest";
    }

    public void u(String str) {
        this.f26550r = new d(this.f26546n, this.f26547o);
    }
}

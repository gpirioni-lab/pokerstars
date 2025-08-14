package n8;

import n7.e;
import s9.m;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private int f18729a = -1;

    /* renamed from: b  reason: collision with root package name */
    private String f18730b;

    /* renamed from: c  reason: collision with root package name */
    private String f18731c;

    /* renamed from: d  reason: collision with root package name */
    private String f18732d = "text/plain";

    /* renamed from: e  reason: collision with root package name */
    protected long f18733e;

    /* renamed from: f  reason: collision with root package name */
    private String f18734f;

    /* renamed from: g  reason: collision with root package name */
    private long f18735g;

    /* renamed from: h  reason: collision with root package name */
    private String f18736h;

    /* renamed from: i  reason: collision with root package name */
    private String f18737i;

    public d(String str, String str2, long j10, String str3, String str4, m mVar) {
        this.f18736h = str;
        this.f18730b = e.a(mVar, str2);
        this.f18735g = j10;
        this.f18734f = str3;
        this.f18737i = str4;
    }

    public String a() {
        return this.f18732d;
    }

    public String b() {
        return this.f18734f;
    }

    public String c() {
        return this.f18737i;
    }

    public long d() {
        return this.f18733e;
    }

    public String e() {
        return this.f18730b;
    }

    public String f() {
        return this.f18731c;
    }

    public String g() {
        return this.f18736h;
    }

    public int h() {
        return this.f18729a;
    }

    public long i() {
        return this.f18735g;
    }

    public void j(String str) {
        this.f18732d = str;
    }

    public void k(String str) {
        this.f18734f = str;
    }

    public void l(String str) {
        this.f18737i = str;
    }

    public void m(String str) {
        this.f18730b = str;
    }

    public void n(long j10) {
        this.f18733e = j10;
    }

    public void o(String str) {
        this.f18731c = str;
    }

    public void p(int i10) {
        this.f18729a = i10;
    }

    public void q(long j10) {
        this.f18735g = j10;
    }

    public String toString() {
        return String.format("Message %s\nDialog id %s\nTimeStamp %s\nEventId %s\nServerSequence %s\nOriginatorId %s", new Object[]{this.f18730b, this.f18734f, Long.valueOf(this.f18735g), this.f18737i, Integer.valueOf(this.f18729a), this.f18736h});
    }
}

package ua;

import android.content.Context;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import ib.k;
import s9.f0;

public class i extends a {

    /* renamed from: e  reason: collision with root package name */
    protected Uri f28504e;

    /* renamed from: f  reason: collision with root package name */
    protected String f28505f;

    /* renamed from: g  reason: collision with root package name */
    private int f28506g;

    /* renamed from: h  reason: collision with root package name */
    protected String f28507h;

    /* renamed from: i  reason: collision with root package name */
    protected String f28508i;

    /* renamed from: j  reason: collision with root package name */
    private f0 f28509j;

    public i g(String str) {
        super.a(str);
        return this;
    }

    public i h(Uri uri) {
        this.f28504e = uri;
        return this;
    }

    public i i(f0 f0Var) {
        this.f28509j = f0Var;
        return this;
    }

    public i j(k kVar) {
        super.b(kVar);
        return this;
    }

    public i k(String str) {
        super.c(str);
        return this;
    }

    public i l(String str) {
        super.d(str);
        return this;
    }

    public i m(int i10, Context context) {
        v(i10);
        this.f28505f = this.f28504e.getPath();
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(this.f28504e.toString());
        if (fileExtensionFromUrl != null) {
            this.f28508i = fileExtensionFromUrl.toUpperCase();
        }
        if (this.f28508i != null) {
            this.f28507h = MimeTypeMap.getSingleton().getMimeTypeFromExtension(this.f28508i.toLowerCase());
        }
        return this;
    }

    public String n() {
        return this.f28507h;
    }

    public String o() {
        return this.f28505f;
    }

    public String p() {
        return this.f28508i;
    }

    public Uri q() {
        return this.f28504e;
    }

    public f0 r() {
        return this.f28509j;
    }

    public k s() {
        return this.f28479d;
    }

    public String t() {
        return this.f28478c;
    }

    public int u() {
        return this.f28506g;
    }

    /* access modifiers changed from: protected */
    public void v(int i10) {
        this.f28506g = i10;
    }
}

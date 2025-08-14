package wa;

import android.content.Context;
import android.webkit.MimeTypeMap;
import u7.c;

public class b extends c {

    /* renamed from: m  reason: collision with root package name */
    private String f28560m;

    /* renamed from: n  reason: collision with root package name */
    private String f28561n;

    /* renamed from: o  reason: collision with root package name */
    private long f28562o;

    /* renamed from: p  reason: collision with root package name */
    private long f28563p;

    public b H(String str) {
        this.f28561n = str;
        return this;
    }

    public b I(long j10) {
        this.f28563p = j10;
        return this;
    }

    public b J(String str) {
        this.f28505f = str;
        return this;
    }

    public b K(long j10) {
        this.f28562o = j10;
        return this;
    }

    public b L(String str) {
        this.f28560m = str;
        return this;
    }

    /* renamed from: M */
    public b m(int i10, Context context) {
        v(i10);
        this.f28508i = MimeTypeMap.getFileExtensionFromUrl(this.f28505f).toUpperCase();
        this.f28507h = MimeTypeMap.getSingleton().getMimeTypeFromExtension(this.f28508i.toLowerCase());
        c cVar = c.f17176a;
        cVar.a("ReUploadImageTaskBundle", "build: mImageUri: " + this.f28504e + " mImageTypeExtension = " + this.f28508i + " mImageContentType = " + this.f28507h);
        return this;
    }

    public String N() {
        return this.f28561n;
    }

    public long O() {
        return this.f28563p;
    }

    public String P() {
        return this.f28560m;
    }
}

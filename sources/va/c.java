package va;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import ib.k;
import s9.f0;
import ua.i;

public class c extends i {

    /* renamed from: k  reason: collision with root package name */
    private String f28532k;

    /* renamed from: l  reason: collision with root package name */
    private long f28533l;

    /* renamed from: m  reason: collision with root package name */
    private long f28534m;

    /* renamed from: A */
    public c i(f0 f0Var) {
        super.i(f0Var);
        return this;
    }

    public c B(long j10) {
        this.f28533l = j10;
        return this;
    }

    /* renamed from: C */
    public c j(k kVar) {
        super.j(kVar);
        return this;
    }

    /* renamed from: D */
    public c k(String str) {
        super.k(str);
        return this;
    }

    /* renamed from: E */
    public c l(String str) {
        super.l(str);
        return this;
    }

    /* renamed from: F */
    public c m(int i10, Context context) {
        String extensionFromMimeType;
        v(i10);
        this.f28505f = this.f28504e.toString();
        String scheme = this.f28504e.getScheme();
        if (scheme == null || !scheme.equals("content")) {
            String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(this.f28504e.toString());
            if (fileExtensionFromUrl != null) {
                this.f28508i = fileExtensionFromUrl.toUpperCase();
            }
            if (this.f28508i != null) {
                this.f28507h = MimeTypeMap.getSingleton().getMimeTypeFromExtension(this.f28508i.toLowerCase());
            }
        } else {
            ContentResolver contentResolver = context.getContentResolver();
            MimeTypeMap singleton = MimeTypeMap.getSingleton();
            String type = contentResolver.getType(this.f28504e);
            this.f28507h = type;
            if (!(type == null || (extensionFromMimeType = singleton.getExtensionFromMimeType(type)) == null)) {
                this.f28508i = extensionFromMimeType.toUpperCase();
            }
        }
        return this;
    }

    public String G() {
        return this.f28532k;
    }

    public long H() {
        return this.f28534m;
    }

    /* renamed from: w */
    public c g(String str) {
        super.g(str);
        return this;
    }

    public c x(String str) {
        this.f28532k = str;
        return this;
    }

    public c y(long j10) {
        this.f28534m = j10;
        return this;
    }

    /* renamed from: z */
    public c h(Uri uri) {
        super.h(uri);
        return this;
    }
}

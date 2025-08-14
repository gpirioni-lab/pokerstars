package wa;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import ib.k;
import s9.f0;
import s9.r;
import ua.i;

public class c extends i {

    /* renamed from: k  reason: collision with root package name */
    private boolean f28564k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f28565l;

    /* renamed from: A */
    public c i(f0 f0Var) {
        super.i(f0Var);
        return this;
    }

    /* renamed from: B */
    public c j(k kVar) {
        super.j(kVar);
        return this;
    }

    /* renamed from: C */
    public c k(String str) {
        super.k(str);
        return this;
    }

    /* renamed from: D */
    public c l(String str) {
        super.l(str);
        return this;
    }

    /* renamed from: E */
    public c m(int i10, Context context) {
        String extensionFromMimeType;
        v(i10);
        this.f28505f = r.l(context, this.f28504e);
        if ("content".equals(this.f28504e.getScheme())) {
            ContentResolver contentResolver = context.getContentResolver();
            MimeTypeMap singleton = MimeTypeMap.getSingleton();
            String type = contentResolver.getType(this.f28504e);
            this.f28507h = type;
            if (!(type == null || (extensionFromMimeType = singleton.getExtensionFromMimeType(type)) == null)) {
                this.f28508i = extensionFromMimeType.toUpperCase();
            }
        } else {
            String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(this.f28504e.toString());
            if (fileExtensionFromUrl != null) {
                this.f28508i = fileExtensionFromUrl.toUpperCase();
            }
            if (this.f28508i != null) {
                this.f28507h = MimeTypeMap.getSingleton().getMimeTypeFromExtension(this.f28508i.toLowerCase());
            }
        }
        if (!"jpg".equalsIgnoreCase(this.f28508i) && !"png".equalsIgnoreCase(this.f28508i)) {
            this.f28508i = "jpg".toUpperCase();
        }
        if ("image/gif".equals(this.f28507h)) {
            this.f28507h = "image/jpeg";
        }
        return this;
    }

    public boolean F() {
        return this.f28564k;
    }

    public boolean G() {
        return this.f28565l;
    }

    public c w(boolean z10) {
        this.f28565l = z10;
        return this;
    }

    /* renamed from: x */
    public c g(String str) {
        super.g(str);
        return this;
    }

    /* renamed from: y */
    public c h(Uri uri) {
        super.h(uri);
        return this;
    }

    public c z(boolean z10) {
        this.f28564k = z10;
        return this;
    }
}

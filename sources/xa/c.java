package xa;

import android.graphics.BitmapFactory;
import android.webkit.MimeTypeMap;
import fb.a;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import s9.r;
import sa.n0;
import ua.d;
import ua.i;
import za.o0;

public class c extends d {

    /* renamed from: i  reason: collision with root package name */
    protected i f28834i;

    /* renamed from: j  reason: collision with root package name */
    private String f28835j;

    /* renamed from: k  reason: collision with root package name */
    protected String f28836k;

    public c(i iVar, Integer num) throws a {
        super(num);
        if (iVar != null) {
            this.f28834i = iVar;
            File file = new File(this.f28834i.o());
            int length = (int) file.length();
            byte[] bArr = new byte[length];
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                bufferedInputStream.read(bArr, 0, length);
                bufferedInputStream.close();
                this.f28487f = bArr;
                F();
                E((String) null, iVar.o());
            } catch (IOException e10) {
                u7.c.f17176a.e("UploadVoiceTask", r7.a.ERR_000000B2, "UploadVoiceTask: cannot extract file byteArray. Aborting upload file", e10);
            }
        } else {
            throw new a("Params is null");
        }
    }

    private void F() {
        this.f28835j = r.b(BitmapFactory.decodeResource(s9.c.f(), x7.d.lp_messaging_dummy_file_thumbnal));
        this.f28836k = MimeTypeMap.getSingleton().getMimeTypeFromExtension("png");
    }

    /* access modifiers changed from: protected */
    public void E(String str, String str2) {
        this.f28482a = new o0(n0.b().a(), this.f28834i.f(), this.f28834i.e(), this.f28834i.n(), str, str2, this.f28834i.p(), this.f28834i.r(), this.f28836k);
        A();
    }

    /* access modifiers changed from: protected */
    public byte[] l() {
        return this.f28487f;
    }

    public int n() {
        return this.f28834i.u();
    }

    public String o() {
        return this.f28835j;
    }

    /* access modifiers changed from: protected */
    public i p() {
        return this.f28834i;
    }
}

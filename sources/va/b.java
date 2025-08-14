package va;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.google.android.exoplayer2.source.dash.DashMediaSource;
import fb.a;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import s9.l;
import s9.r;
import sa.n0;
import u7.c;
import ua.d;
import ua.i;
import za.m;
import za.y;

public class b extends d {

    /* renamed from: i  reason: collision with root package name */
    private c f28528i;

    /* renamed from: j  reason: collision with root package name */
    private String f28529j;

    /* renamed from: k  reason: collision with root package name */
    protected String f28530k;

    /* renamed from: l  reason: collision with root package name */
    private Context f28531l;

    public b(Context context, c cVar, Integer num, boolean z10) throws a {
        super(num);
        if (cVar != null) {
            this.f28531l = context;
            this.f28528i = cVar;
            G(cVar.q());
            String str = null;
            try {
                str = l.f(this.f28528i.q(), this.f28531l, this.f28528i.e(), this.f28487f);
            } catch (Exception e10) {
                c.f17176a.e("UploadDocumentTask", r7.a.ERR_000000B6, "Failed to copy file into app's local directory.", e10);
            }
            str = str == null ? cVar.o() : str;
            H();
            if (z10) {
                E(str);
            } else {
                F(str);
            }
        } else {
            throw new a("Params is null");
        }
    }

    private void E(String str) {
        this.f28482a = new m(n0.b().a(), this.f28528i.f(), this.f28528i.e(), this.f28528i.n(), (String) null, str, this.f28528i.p(), this.f28528i.r(), this.f28530k, this.f28528i.G(), this.f28528i.H());
        A();
    }

    private void F(String str) {
        this.f28482a = new y(n0.b().a(), this.f28528i.f(), this.f28528i.e(), this.f28528i.n(), (String) null, str, this.f28528i.p(), this.f28528i.r(), this.f28530k);
        A();
    }

    private void G(Uri uri) throws a {
        InputStream inputStream;
        try {
            int c10 = l.c(uri, this.f28531l);
            if (((long) c10) <= DashMediaSource.MIN_LIVE_DEFAULT_START_POSITION_US) {
                byte[] bArr = new byte[c10];
                String scheme = uri.getScheme();
                if (scheme == null || !scheme.equals("content")) {
                    inputStream = new FileInputStream(new File(uri.toString()));
                } else {
                    inputStream = this.f28531l.getContentResolver().openInputStream(uri);
                }
                BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
                bufferedInputStream.read(bArr, 0, c10);
                bufferedInputStream.close();
                this.f28487f = bArr;
                return;
            }
            throw new a("Unsupported file size");
        } catch (IOException e10) {
            c.f17176a.e("UploadDocumentTask", r7.a.ERR_000000B7, "Failed to generate document's byte array.", e10);
        }
    }

    private void H() {
        this.f28529j = r.b(BitmapFactory.decodeResource(s9.c.f(), x7.d.lp_messaging_dummy_file_thumbnal));
        this.f28530k = MimeTypeMap.getSingleton().getMimeTypeFromExtension("png");
    }

    /* access modifiers changed from: protected */
    public byte[] l() {
        return this.f28487f;
    }

    public int n() {
        return this.f28528i.u();
    }

    public String o() {
        return this.f28529j;
    }

    /* access modifiers changed from: protected */
    public i p() {
        return this.f28528i;
    }
}

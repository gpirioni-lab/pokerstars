package ib;

import android.net.Uri;
import com.liveperson.api.response.model.n;
import com.liveperson.infra.g;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import okhttp3.Response;
import v8.b;

public class c implements com.liveperson.infra.c {

    /* renamed from: a  reason: collision with root package name */
    private String f26121a;

    /* renamed from: b  reason: collision with root package name */
    private n f26122b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public g<byte[], Exception> f26123c;

    /* renamed from: d  reason: collision with root package name */
    private String f26124d;

    /* renamed from: e  reason: collision with root package name */
    private List<String> f26125e;

    class a implements g<Response, Exception> {
        a() {
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            c.this.f26123c.onError(exc);
        }

        /* renamed from: b */
        public void onSuccess(Response response) {
            ByteArrayOutputStream byteArrayOutputStream;
            InputStream byteStream = response.body().byteStream();
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                u7.c.f17176a.a("DownloadFileRequest", "Downloading file from swift....  ");
                byte[] bArr = new byte[16384];
                while (true) {
                    int read = byteStream.read(bArr, 0, 16384);
                    if (read != -1) {
                        byteArrayOutputStream.write(bArr, 0, read);
                    } else {
                        byteArrayOutputStream.flush();
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        u7.c cVar = u7.c.f17176a;
                        cVar.a("DownloadFileRequest", "Downloading file from swift - byteArray.length  = " + byteArray.length);
                        c.this.f26123c.onSuccess(byteArray);
                        byteArrayOutputStream.close();
                        return;
                    }
                }
            } catch (IOException e10) {
                c.this.f26123c.onError(e10);
                return;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public c(String str, String str2, n nVar, List<String> list, g<byte[], Exception> gVar) {
        this.f26121a = str2;
        this.f26122b = nVar;
        this.f26123c = gVar;
        this.f26124d = str;
        this.f26125e = list;
    }

    public void execute() {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("https");
        builder.path(this.f26124d + this.f26121a);
        this.f26122b.a(builder);
        b bVar = new b(builder.build().toString());
        bVar.p(30000);
        bVar.o(this.f26125e);
        u7.c.f17176a.a("DownloadFileRequest", "Downloading file from swift...");
        bVar.n(new a());
        s8.c.d(bVar);
    }
}

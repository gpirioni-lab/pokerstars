package s5;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.f;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import n6.c;
import r5.e;
import s5.d;
import y5.g;

public class j implements d<InputStream> {
    @VisibleForTesting

    /* renamed from: g  reason: collision with root package name */
    static final b f14898g = new a();

    /* renamed from: a  reason: collision with root package name */
    private final g f14899a;

    /* renamed from: b  reason: collision with root package name */
    private final int f14900b;

    /* renamed from: c  reason: collision with root package name */
    private final b f14901c;

    /* renamed from: d  reason: collision with root package name */
    private HttpURLConnection f14902d;

    /* renamed from: e  reason: collision with root package name */
    private InputStream f14903e;

    /* renamed from: f  reason: collision with root package name */
    private volatile boolean f14904f;

    private static class a implements b {
        a() {
        }

        public HttpURLConnection a(URL url) throws IOException {
            return (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
        }
    }

    interface b {
        HttpURLConnection a(URL url) throws IOException;
    }

    public j(g gVar, int i10) {
        this(gVar, i10, f14898g);
    }

    private InputStream c(HttpURLConnection httpURLConnection) throws IOException {
        if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
            this.f14903e = c.b(httpURLConnection.getInputStream(), (long) httpURLConnection.getContentLength());
        } else {
            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                Log.d("HttpUrlFetcher", "Got non empty content encoding: " + httpURLConnection.getContentEncoding());
            }
            this.f14903e = httpURLConnection.getInputStream();
        }
        return this.f14903e;
    }

    private static boolean f(int i10) {
        return i10 / 100 == 2;
    }

    private static boolean g(int i10) {
        return i10 / 100 == 3;
    }

    private InputStream h(URL url, int i10, URL url2, Map<String, String> map) throws IOException {
        if (i10 < 5) {
            if (url2 != null) {
                try {
                    if (url.toURI().equals(url2.toURI())) {
                        throw new e("In re-direct loop");
                    }
                } catch (URISyntaxException unused) {
                }
            }
            this.f14902d = this.f14901c.a(url);
            for (Map.Entry next : map.entrySet()) {
                this.f14902d.addRequestProperty((String) next.getKey(), (String) next.getValue());
            }
            this.f14902d.setConnectTimeout(this.f14900b);
            this.f14902d.setReadTimeout(this.f14900b);
            this.f14902d.setUseCaches(false);
            this.f14902d.setDoInput(true);
            this.f14902d.setInstanceFollowRedirects(false);
            this.f14902d.connect();
            this.f14903e = this.f14902d.getInputStream();
            if (this.f14904f) {
                return null;
            }
            int responseCode = this.f14902d.getResponseCode();
            if (f(responseCode)) {
                return c(this.f14902d);
            }
            if (g(responseCode)) {
                String headerField = this.f14902d.getHeaderField("Location");
                if (!TextUtils.isEmpty(headerField)) {
                    URL url3 = new URL(url, headerField);
                    b();
                    return h(url3, i10 + 1, url, map);
                }
                throw new e("Received empty or null redirect url");
            } else if (responseCode == -1) {
                throw new e(responseCode);
            } else {
                throw new e(this.f14902d.getResponseMessage(), responseCode);
            }
        } else {
            throw new e("Too many (> 5) redirects!");
        }
    }

    @NonNull
    public Class<InputStream> a() {
        return InputStream.class;
    }

    public void b() {
        InputStream inputStream = this.f14903e;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f14902d;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f14902d = null;
    }

    public void cancel() {
        this.f14904f = true;
    }

    public void d(@NonNull f fVar, @NonNull d.a<? super InputStream> aVar) {
        StringBuilder sb2;
        long b10 = n6.f.b();
        try {
            aVar.f(h(this.f14899a.h(), 0, (URL) null, this.f14899a.e()));
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                sb2 = new StringBuilder();
                sb2.append("Finished http url fetcher fetch in ");
                sb2.append(n6.f.a(b10));
                Log.v("HttpUrlFetcher", sb2.toString());
            }
        } catch (IOException e10) {
            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                Log.d("HttpUrlFetcher", "Failed to load data for url", e10);
            }
            aVar.c(e10);
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                sb2 = new StringBuilder();
            }
        } catch (Throwable th2) {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + n6.f.a(b10));
            }
            throw th2;
        }
    }

    @NonNull
    public r5.a e() {
        return r5.a.REMOTE;
    }

    @VisibleForTesting
    j(g gVar, int i10, b bVar) {
        this.f14899a = gVar;
        this.f14900b = i10;
        this.f14901c = bVar;
    }
}

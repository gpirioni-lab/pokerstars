package retrofit2;

import com.google.common.primitives.UnsignedBytes;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.io.IOException;
import java.util.regex.Pattern;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;
import okio.e;
import okio.f;

final class s {

    /* renamed from: l  reason: collision with root package name */
    private static final char[] f46050l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: m  reason: collision with root package name */
    private static final Pattern f46051m = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");

    /* renamed from: a  reason: collision with root package name */
    private final String f46052a;

    /* renamed from: b  reason: collision with root package name */
    private final HttpUrl f46053b;

    /* renamed from: c  reason: collision with root package name */
    private String f46054c;

    /* renamed from: d  reason: collision with root package name */
    private HttpUrl.Builder f46055d;

    /* renamed from: e  reason: collision with root package name */
    private final Request.Builder f46056e = new Request.Builder();

    /* renamed from: f  reason: collision with root package name */
    private final Headers.Builder f46057f;

    /* renamed from: g  reason: collision with root package name */
    private MediaType f46058g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f46059h;

    /* renamed from: i  reason: collision with root package name */
    private MultipartBody.Builder f46060i;

    /* renamed from: j  reason: collision with root package name */
    private FormBody.Builder f46061j;

    /* renamed from: k  reason: collision with root package name */
    private RequestBody f46062k;

    private static class a extends RequestBody {

        /* renamed from: a  reason: collision with root package name */
        private final RequestBody f46063a;

        /* renamed from: b  reason: collision with root package name */
        private final MediaType f46064b;

        a(RequestBody requestBody, MediaType mediaType) {
            this.f46063a = requestBody;
            this.f46064b = mediaType;
        }

        public long contentLength() throws IOException {
            return this.f46063a.contentLength();
        }

        public MediaType contentType() {
            return this.f46064b;
        }

        public void writeTo(f fVar) throws IOException {
            this.f46063a.writeTo(fVar);
        }
    }

    s(String str, HttpUrl httpUrl, String str2, Headers headers, MediaType mediaType, boolean z10, boolean z11, boolean z12) {
        this.f46052a = str;
        this.f46053b = httpUrl;
        this.f46054c = str2;
        this.f46058g = mediaType;
        this.f46059h = z10;
        if (headers != null) {
            this.f46057f = headers.newBuilder();
        } else {
            this.f46057f = new Headers.Builder();
        }
        if (z11) {
            this.f46061j = new FormBody.Builder();
        } else if (z12) {
            MultipartBody.Builder builder = new MultipartBody.Builder();
            this.f46060i = builder;
            builder.setType(MultipartBody.FORM);
        }
    }

    private static String i(String str, boolean z10) {
        int length = str.length();
        int i10 = 0;
        while (i10 < length) {
            int codePointAt = str.codePointAt(i10);
            if (codePointAt < 32 || codePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(codePointAt) != -1 || (!z10 && (codePointAt == 47 || codePointAt == 37))) {
                e eVar = new e();
                eVar.S(str, 0, i10);
                j(eVar, str, i10, length, z10);
                return eVar.h0();
            }
            i10 += Character.charCount(codePointAt);
        }
        return str;
    }

    private static void j(e eVar, String str, int i10, int i11, boolean z10) {
        e eVar2 = null;
        while (i10 < i11) {
            int codePointAt = str.codePointAt(i10);
            if (!z10 || !(codePointAt == 9 || codePointAt == 10 || codePointAt == 12 || codePointAt == 13)) {
                if (codePointAt < 32 || codePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(codePointAt) != -1 || (!z10 && (codePointAt == 47 || codePointAt == 37))) {
                    if (eVar2 == null) {
                        eVar2 = new e();
                    }
                    eVar2.n1(codePointAt);
                    while (!eVar2.u0()) {
                        byte readByte = eVar2.readByte() & UnsignedBytes.MAX_VALUE;
                        eVar.writeByte(37);
                        char[] cArr = f46050l;
                        eVar.writeByte(cArr[(readByte >> 4) & 15]);
                        eVar.writeByte(cArr[readByte & 15]);
                    }
                } else {
                    eVar.n1(codePointAt);
                }
            }
            i10 += Character.charCount(codePointAt);
        }
    }

    /* access modifiers changed from: package-private */
    public void a(String str, String str2, boolean z10) {
        if (z10) {
            this.f46061j.addEncoded(str, str2);
        } else {
            this.f46061j.add(str, str2);
        }
    }

    /* access modifiers changed from: package-private */
    public void b(String str, String str2) {
        if ("Content-Type".equalsIgnoreCase(str)) {
            try {
                this.f46058g = MediaType.get(str2);
            } catch (IllegalArgumentException e10) {
                throw new IllegalArgumentException("Malformed content type: " + str2, e10);
            }
        } else {
            this.f46057f.add(str, str2);
        }
    }

    /* access modifiers changed from: package-private */
    public void c(Headers headers) {
        this.f46057f.addAll(headers);
    }

    /* access modifiers changed from: package-private */
    public void d(Headers headers, RequestBody requestBody) {
        this.f46060i.addPart(headers, requestBody);
    }

    /* access modifiers changed from: package-private */
    public void e(MultipartBody.Part part) {
        this.f46060i.addPart(part);
    }

    /* access modifiers changed from: package-private */
    public void f(String str, String str2, boolean z10) {
        if (this.f46054c != null) {
            String i10 = i(str2, z10);
            String str3 = this.f46054c;
            String replace = str3.replace(StyleConstants.SpecialSymbols.PLACEHOLDER_START + str + StyleConstants.SpecialSymbols.PLACEHOLDER_END, i10);
            if (!f46051m.matcher(replace).matches()) {
                this.f46054c = replace;
                return;
            }
            throw new IllegalArgumentException("@Path parameters shouldn't perform path traversal ('.' or '..'): " + str2);
        }
        throw new AssertionError();
    }

    /* access modifiers changed from: package-private */
    public void g(String str, String str2, boolean z10) {
        String str3 = this.f46054c;
        if (str3 != null) {
            HttpUrl.Builder newBuilder = this.f46053b.newBuilder(str3);
            this.f46055d = newBuilder;
            if (newBuilder != null) {
                this.f46054c = null;
            } else {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.f46053b + ", Relative: " + this.f46054c);
            }
        }
        if (z10) {
            this.f46055d.addEncodedQueryParameter(str, str2);
        } else {
            this.f46055d.addQueryParameter(str, str2);
        }
    }

    /* access modifiers changed from: package-private */
    public <T> void h(Class<T> cls, T t10) {
        this.f46056e.tag(cls, t10);
    }

    /* access modifiers changed from: package-private */
    public Request.Builder k() {
        HttpUrl httpUrl;
        HttpUrl.Builder builder = this.f46055d;
        if (builder != null) {
            httpUrl = builder.build();
        } else {
            httpUrl = this.f46053b.resolve(this.f46054c);
            if (httpUrl == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.f46053b + ", Relative: " + this.f46054c);
            }
        }
        a aVar = this.f46062k;
        if (aVar == null) {
            FormBody.Builder builder2 = this.f46061j;
            if (builder2 != null) {
                aVar = builder2.build();
            } else {
                MultipartBody.Builder builder3 = this.f46060i;
                if (builder3 != null) {
                    aVar = builder3.build();
                } else if (this.f46059h) {
                    aVar = RequestBody.create((MediaType) null, new byte[0]);
                }
            }
        }
        MediaType mediaType = this.f46058g;
        if (mediaType != null) {
            if (aVar != null) {
                aVar = new a(aVar, mediaType);
            } else {
                this.f46057f.add("Content-Type", mediaType.toString());
            }
        }
        return this.f46056e.url(httpUrl).headers(this.f46057f.build()).method(this.f46052a, aVar);
    }

    /* access modifiers changed from: package-private */
    public void l(RequestBody requestBody) {
        this.f46062k = requestBody;
    }

    /* access modifiers changed from: package-private */
    public void m(Object obj) {
        this.f46054c = obj.toString();
    }
}

package okhttp3;

import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.internal.Util;
import okio.f;
import okio.h;
import org.jetbrains.annotations.NotNull;

public final class MultipartBody extends RequestBody {
    @NotNull
    public static final MediaType ALTERNATIVE;
    @NotNull
    private static final byte[] COLONSPACE = {58, 32};
    @NotNull
    private static final byte[] CRLF = {13, 10};
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull
    private static final byte[] DASHDASH = {45, 45};
    @NotNull
    public static final MediaType DIGEST;
    @NotNull
    public static final MediaType FORM;
    @NotNull
    public static final MediaType MIXED;
    @NotNull
    public static final MediaType PARALLEL;
    @NotNull
    private final h boundaryByteString;
    private long contentLength = -1;
    @NotNull
    private final MediaType contentType;
    @NotNull
    private final List<Part> parts;
    @NotNull
    private final MediaType type;

    public static final class Builder {
        @NotNull
        private final h boundary;
        @NotNull
        private final List<Part> parts;
        @NotNull
        private MediaType type;

        public Builder() {
            this((String) null, 1, (DefaultConstructorMarker) null);
        }

        public Builder(@NotNull String str) {
            this.boundary = h.f44232d.d(str);
            this.type = MultipartBody.MIXED;
            this.parts = new ArrayList();
        }

        @NotNull
        public final Builder addFormDataPart(@NotNull String str, @NotNull String str2) {
            addPart(Part.Companion.createFormData(str, str2));
            return this;
        }

        @NotNull
        public final Builder addPart(@NotNull RequestBody requestBody) {
            addPart(Part.Companion.create(requestBody));
            return this;
        }

        @NotNull
        public final MultipartBody build() {
            if (!this.parts.isEmpty()) {
                return new MultipartBody(this.boundary, this.type, Util.toImmutableList(this.parts));
            }
            throw new IllegalStateException("Multipart body must have at least one part.".toString());
        }

        @NotNull
        public final Builder setType(@NotNull MediaType mediaType) {
            if (Intrinsics.a(mediaType.type(), "multipart")) {
                this.type = mediaType;
                return this;
            }
            throw new IllegalArgumentException(("multipart != " + mediaType).toString());
        }

        @NotNull
        public final Builder addFormDataPart(@NotNull String str, String str2, @NotNull RequestBody requestBody) {
            addPart(Part.Companion.createFormData(str, str2, requestBody));
            return this;
        }

        @NotNull
        public final Builder addPart(Headers headers, @NotNull RequestBody requestBody) {
            addPart(Part.Companion.create(headers, requestBody));
            return this;
        }

        @NotNull
        public final Builder addPart(@NotNull Part part) {
            this.parts.add(part);
            return this;
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Builder(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? UUID.randomUUID().toString() : str);
        }
    }

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void appendQuotedString$okhttp(@NotNull StringBuilder sb2, @NotNull String str) {
            sb2.append('\"');
            int length = str.length();
            for (int i10 = 0; i10 < length; i10++) {
                char charAt = str.charAt(i10);
                if (charAt == 10) {
                    sb2.append("%0A");
                } else if (charAt == 13) {
                    sb2.append("%0D");
                } else if (charAt == '\"') {
                    sb2.append("%22");
                } else {
                    sb2.append(charAt);
                }
            }
            sb2.append('\"');
        }
    }

    public static final class Part {
        @NotNull
        public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
        @NotNull
        private final RequestBody body;
        private final Headers headers;

        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final Part create(@NotNull RequestBody requestBody) {
                return create((Headers) null, requestBody);
            }

            @NotNull
            public final Part createFormData(@NotNull String str, @NotNull String str2) {
                return createFormData(str, (String) null, RequestBody.Companion.create$default(RequestBody.Companion, str2, (MediaType) null, 1, (Object) null));
            }

            @NotNull
            public final Part create(Headers headers, @NotNull RequestBody requestBody) {
                boolean z10 = true;
                if ((headers != null ? headers.get("Content-Type") : null) == null) {
                    if ((headers != null ? headers.get("Content-Length") : null) != null) {
                        z10 = false;
                    }
                    if (z10) {
                        return new Part(headers, requestBody, (DefaultConstructorMarker) null);
                    }
                    throw new IllegalArgumentException("Unexpected header: Content-Length".toString());
                }
                throw new IllegalArgumentException("Unexpected header: Content-Type".toString());
            }

            @NotNull
            public final Part createFormData(@NotNull String str, String str2, @NotNull RequestBody requestBody) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("form-data; name=");
                Companion companion = MultipartBody.Companion;
                companion.appendQuotedString$okhttp(sb2, str);
                if (str2 != null) {
                    sb2.append("; filename=");
                    companion.appendQuotedString$okhttp(sb2, str2);
                }
                return create(new Headers.Builder().addUnsafeNonAscii(HttpHeaders.CONTENT_DISPOSITION, sb2.toString()).build(), requestBody);
            }
        }

        private Part(Headers headers2, RequestBody requestBody) {
            this.headers = headers2;
            this.body = requestBody;
        }

        public /* synthetic */ Part(Headers headers2, RequestBody requestBody, DefaultConstructorMarker defaultConstructorMarker) {
            this(headers2, requestBody);
        }

        @NotNull
        public static final Part create(Headers headers2, @NotNull RequestBody requestBody) {
            return Companion.create(headers2, requestBody);
        }

        @NotNull
        public static final Part create(@NotNull RequestBody requestBody) {
            return Companion.create(requestBody);
        }

        @NotNull
        public static final Part createFormData(@NotNull String str, @NotNull String str2) {
            return Companion.createFormData(str, str2);
        }

        @NotNull
        public static final Part createFormData(@NotNull String str, String str2, @NotNull RequestBody requestBody) {
            return Companion.createFormData(str, str2, requestBody);
        }

        @NotNull
        /* renamed from: -deprecated_body  reason: not valid java name */
        public final RequestBody m163deprecated_body() {
            return this.body;
        }

        /* renamed from: -deprecated_headers  reason: not valid java name */
        public final Headers m164deprecated_headers() {
            return this.headers;
        }

        @NotNull
        public final RequestBody body() {
            return this.body;
        }

        public final Headers headers() {
            return this.headers;
        }
    }

    static {
        MediaType.Companion companion = MediaType.Companion;
        MIXED = companion.get("multipart/mixed");
        ALTERNATIVE = companion.get("multipart/alternative");
        DIGEST = companion.get("multipart/digest");
        PARALLEL = companion.get("multipart/parallel");
        FORM = companion.get("multipart/form-data");
    }

    public MultipartBody(@NotNull h hVar, @NotNull MediaType mediaType, @NotNull List<Part> list) {
        this.boundaryByteString = hVar;
        this.type = mediaType;
        this.parts = list;
        MediaType.Companion companion = MediaType.Companion;
        this.contentType = companion.get(mediaType + "; boundary=" + boundary());
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v1, resolved type: okio.f} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v0, resolved type: okio.e} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: okio.e} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v3, resolved type: okio.f} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: okio.e} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final long writeOrCountBytes(okio.f r13, boolean r14) throws java.io.IOException {
        /*
            r12 = this;
            if (r14 == 0) goto L_0x0009
            okio.e r13 = new okio.e
            r13.<init>()
            r0 = r13
            goto L_0x000a
        L_0x0009:
            r0 = 0
        L_0x000a:
            java.util.List<okhttp3.MultipartBody$Part> r1 = r12.parts
            int r1 = r1.size()
            r2 = 0
            r3 = 0
            r5 = 0
        L_0x0014:
            if (r5 >= r1) goto L_0x00a8
            java.util.List<okhttp3.MultipartBody$Part> r6 = r12.parts
            java.lang.Object r6 = r6.get(r5)
            okhttp3.MultipartBody$Part r6 = (okhttp3.MultipartBody.Part) r6
            okhttp3.Headers r7 = r6.headers()
            okhttp3.RequestBody r6 = r6.body()
            byte[] r8 = DASHDASH
            r13.write(r8)
            okio.h r8 = r12.boundaryByteString
            r13.O0(r8)
            byte[] r8 = CRLF
            r13.write(r8)
            if (r7 == 0) goto L_0x005c
            int r8 = r7.size()
            r9 = 0
        L_0x003c:
            if (r9 >= r8) goto L_0x005c
            java.lang.String r10 = r7.name(r9)
            okio.f r10 = r13.O(r10)
            byte[] r11 = COLONSPACE
            okio.f r10 = r10.write(r11)
            java.lang.String r11 = r7.value(r9)
            okio.f r10 = r10.O(r11)
            byte[] r11 = CRLF
            r10.write(r11)
            int r9 = r9 + 1
            goto L_0x003c
        L_0x005c:
            okhttp3.MediaType r7 = r6.contentType()
            if (r7 == 0) goto L_0x0075
            java.lang.String r8 = "Content-Type: "
            okio.f r8 = r13.O(r8)
            java.lang.String r7 = r7.toString()
            okio.f r7 = r8.O(r7)
            byte[] r8 = CRLF
            r7.write(r8)
        L_0x0075:
            long r7 = r6.contentLength()
            r9 = -1
            int r11 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r11 == 0) goto L_0x008f
            java.lang.String r9 = "Content-Length: "
            okio.f r9 = r13.O(r9)
            okio.f r9 = r9.k0(r7)
            byte[] r10 = CRLF
            r9.write(r10)
            goto L_0x0095
        L_0x008f:
            if (r14 == 0) goto L_0x0095
            r0.a()
            return r9
        L_0x0095:
            byte[] r9 = CRLF
            r13.write(r9)
            if (r14 == 0) goto L_0x009e
            long r3 = r3 + r7
            goto L_0x00a1
        L_0x009e:
            r6.writeTo(r13)
        L_0x00a1:
            r13.write(r9)
            int r5 = r5 + 1
            goto L_0x0014
        L_0x00a8:
            byte[] r1 = DASHDASH
            r13.write(r1)
            okio.h r2 = r12.boundaryByteString
            r13.O0(r2)
            r13.write(r1)
            byte[] r1 = CRLF
            r13.write(r1)
            if (r14 == 0) goto L_0x00c4
            long r13 = r0.size()
            long r3 = r3 + r13
            r0.a()
        L_0x00c4:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.MultipartBody.writeOrCountBytes(okio.f, boolean):long");
    }

    @NotNull
    /* renamed from: -deprecated_boundary  reason: not valid java name */
    public final String m159deprecated_boundary() {
        return boundary();
    }

    @NotNull
    /* renamed from: -deprecated_parts  reason: not valid java name */
    public final List<Part> m160deprecated_parts() {
        return this.parts;
    }

    /* renamed from: -deprecated_size  reason: not valid java name */
    public final int m161deprecated_size() {
        return size();
    }

    @NotNull
    /* renamed from: -deprecated_type  reason: not valid java name */
    public final MediaType m162deprecated_type() {
        return this.type;
    }

    @NotNull
    public final String boundary() {
        return this.boundaryByteString.C();
    }

    public long contentLength() throws IOException {
        long j10 = this.contentLength;
        if (j10 != -1) {
            return j10;
        }
        long writeOrCountBytes = writeOrCountBytes((f) null, true);
        this.contentLength = writeOrCountBytes;
        return writeOrCountBytes;
    }

    @NotNull
    public MediaType contentType() {
        return this.contentType;
    }

    @NotNull
    public final Part part(int i10) {
        return this.parts.get(i10);
    }

    @NotNull
    public final List<Part> parts() {
        return this.parts;
    }

    public final int size() {
        return this.parts.size();
    }

    @NotNull
    public final MediaType type() {
        return this.type;
    }

    public void writeTo(@NotNull f fVar) throws IOException {
        writeOrCountBytes(fVar, false);
    }
}

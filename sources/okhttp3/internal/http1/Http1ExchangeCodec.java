package okhttp3.internal.http1;

import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.http.RequestLine;
import okhttp3.internal.http.StatusLine;
import okio.a0;
import okio.c0;
import okio.d0;
import okio.e;
import okio.f;
import okio.g;
import okio.l;
import org.jetbrains.annotations.NotNull;

public final class Http1ExchangeCodec implements ExchangeCodec {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    private static final long NO_CHUNK_YET = -1;
    private static final int STATE_CLOSED = 6;
    private static final int STATE_IDLE = 0;
    private static final int STATE_OPEN_REQUEST_BODY = 1;
    private static final int STATE_OPEN_RESPONSE_BODY = 4;
    private static final int STATE_READING_RESPONSE_BODY = 5;
    private static final int STATE_READ_RESPONSE_HEADERS = 3;
    private static final int STATE_WRITING_REQUEST_BODY = 2;
    /* access modifiers changed from: private */
    public final OkHttpClient client;
    @NotNull
    private final RealConnection connection;
    /* access modifiers changed from: private */
    @NotNull
    public final HeadersReader headersReader;
    /* access modifiers changed from: private */
    @NotNull
    public final f sink;
    /* access modifiers changed from: private */
    @NotNull
    public final g source;
    /* access modifiers changed from: private */
    public int state;
    /* access modifiers changed from: private */
    public Headers trailers;

    private abstract class AbstractSource implements c0 {
        private boolean closed;
        @NotNull
        private final l timeout;

        public AbstractSource() {
            this.timeout = new l(Http1ExchangeCodec.this.source.timeout());
        }

        public abstract /* synthetic */ void close() throws IOException;

        /* access modifiers changed from: protected */
        public final boolean getClosed() {
            return this.closed;
        }

        /* access modifiers changed from: protected */
        @NotNull
        public final l getTimeout() {
            return this.timeout;
        }

        public long read(@NotNull e eVar, long j10) {
            try {
                return Http1ExchangeCodec.this.source.read(eVar, j10);
            } catch (IOException e10) {
                Http1ExchangeCodec.this.getConnection().noNewExchanges$okhttp();
                responseBodyComplete();
                throw e10;
            }
        }

        public final void responseBodyComplete() {
            if (Http1ExchangeCodec.this.state != 6) {
                if (Http1ExchangeCodec.this.state == 5) {
                    Http1ExchangeCodec.this.detachTimeout(this.timeout);
                    Http1ExchangeCodec.this.state = 6;
                    return;
                }
                throw new IllegalStateException("state: " + Http1ExchangeCodec.this.state);
            }
        }

        /* access modifiers changed from: protected */
        public final void setClosed(boolean z10) {
            this.closed = z10;
        }

        @NotNull
        public d0 timeout() {
            return this.timeout;
        }
    }

    private final class ChunkedSink implements a0 {
        private boolean closed;
        @NotNull
        private final l timeout;

        public ChunkedSink() {
            this.timeout = new l(Http1ExchangeCodec.this.sink.timeout());
        }

        public synchronized void close() {
            if (!this.closed) {
                this.closed = true;
                Http1ExchangeCodec.this.sink.O("0\r\n\r\n");
                Http1ExchangeCodec.this.detachTimeout(this.timeout);
                Http1ExchangeCodec.this.state = 3;
            }
        }

        public synchronized void flush() {
            if (!this.closed) {
                Http1ExchangeCodec.this.sink.flush();
            }
        }

        @NotNull
        public d0 timeout() {
            return this.timeout;
        }

        public void write(@NotNull e eVar, long j10) {
            if (!(!this.closed)) {
                throw new IllegalStateException("closed".toString());
            } else if (j10 != 0) {
                Http1ExchangeCodec.this.sink.E0(j10);
                Http1ExchangeCodec.this.sink.O("\r\n");
                Http1ExchangeCodec.this.sink.write(eVar, j10);
                Http1ExchangeCodec.this.sink.O("\r\n");
            }
        }
    }

    private final class ChunkedSource extends AbstractSource {
        private long bytesRemainingInChunk = -1;
        private boolean hasMoreChunks = true;
        @NotNull
        private final HttpUrl url;

        public ChunkedSource(@NotNull HttpUrl httpUrl) {
            super();
            this.url = httpUrl;
        }

        private final void readChunkSize() {
            boolean z10;
            if (this.bytesRemainingInChunk != -1) {
                Http1ExchangeCodec.this.source.Z();
            }
            try {
                this.bytesRemainingInChunk = Http1ExchangeCodec.this.source.U0();
                String obj = s.n1(Http1ExchangeCodec.this.source.Z()).toString();
                if (this.bytesRemainingInChunk >= 0) {
                    if (obj.length() > 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!z10 || r.R(obj, ";", false, 2, (Object) null)) {
                        if (this.bytesRemainingInChunk == 0) {
                            this.hasMoreChunks = false;
                            Http1ExchangeCodec http1ExchangeCodec = Http1ExchangeCodec.this;
                            http1ExchangeCodec.trailers = http1ExchangeCodec.headersReader.readHeaders();
                            HttpHeaders.receiveHeaders(Http1ExchangeCodec.this.client.cookieJar(), this.url, Http1ExchangeCodec.this.trailers);
                            responseBodyComplete();
                            return;
                        }
                        return;
                    }
                }
                throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.bytesRemainingInChunk + obj + '\"');
            } catch (NumberFormatException e10) {
                throw new ProtocolException(e10.getMessage());
            }
        }

        public void close() {
            if (!getClosed()) {
                if (this.hasMoreChunks && !Util.discard(this, 100, TimeUnit.MILLISECONDS)) {
                    Http1ExchangeCodec.this.getConnection().noNewExchanges$okhttp();
                    responseBodyComplete();
                }
                setClosed(true);
            }
        }

        public long read(@NotNull e eVar, long j10) {
            boolean z10;
            if (j10 >= 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
            } else if (!(true ^ getClosed())) {
                throw new IllegalStateException("closed".toString());
            } else if (!this.hasMoreChunks) {
                return -1;
            } else {
                long j11 = this.bytesRemainingInChunk;
                if (j11 == 0 || j11 == -1) {
                    readChunkSize();
                    if (!this.hasMoreChunks) {
                        return -1;
                    }
                }
                long read = super.read(eVar, Math.min(j10, this.bytesRemainingInChunk));
                if (read != -1) {
                    this.bytesRemainingInChunk -= read;
                    return read;
                }
                Http1ExchangeCodec.this.getConnection().noNewExchanges$okhttp();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                responseBodyComplete();
                throw protocolException;
            }
        }
    }

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final class FixedLengthSource extends AbstractSource {
        private long bytesRemaining;

        public FixedLengthSource(long j10) {
            super();
            this.bytesRemaining = j10;
            if (j10 == 0) {
                responseBodyComplete();
            }
        }

        public void close() {
            if (!getClosed()) {
                if (this.bytesRemaining != 0 && !Util.discard(this, 100, TimeUnit.MILLISECONDS)) {
                    Http1ExchangeCodec.this.getConnection().noNewExchanges$okhttp();
                    responseBodyComplete();
                }
                setClosed(true);
            }
        }

        public long read(@NotNull e eVar, long j10) {
            boolean z10;
            if (j10 >= 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
            } else if (true ^ getClosed()) {
                long j11 = this.bytesRemaining;
                if (j11 == 0) {
                    return -1;
                }
                long read = super.read(eVar, Math.min(j11, j10));
                if (read != -1) {
                    long j12 = this.bytesRemaining - read;
                    this.bytesRemaining = j12;
                    if (j12 == 0) {
                        responseBodyComplete();
                    }
                    return read;
                }
                Http1ExchangeCodec.this.getConnection().noNewExchanges$okhttp();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                responseBodyComplete();
                throw protocolException;
            } else {
                throw new IllegalStateException("closed".toString());
            }
        }
    }

    private final class KnownLengthSink implements a0 {
        private boolean closed;
        @NotNull
        private final l timeout;

        public KnownLengthSink() {
            this.timeout = new l(Http1ExchangeCodec.this.sink.timeout());
        }

        public void close() {
            if (!this.closed) {
                this.closed = true;
                Http1ExchangeCodec.this.detachTimeout(this.timeout);
                Http1ExchangeCodec.this.state = 3;
            }
        }

        public void flush() {
            if (!this.closed) {
                Http1ExchangeCodec.this.sink.flush();
            }
        }

        @NotNull
        public d0 timeout() {
            return this.timeout;
        }

        public void write(@NotNull e eVar, long j10) {
            if (!this.closed) {
                Util.checkOffsetAndCount(eVar.size(), 0, j10);
                Http1ExchangeCodec.this.sink.write(eVar, j10);
                return;
            }
            throw new IllegalStateException("closed".toString());
        }
    }

    private final class UnknownLengthSource extends AbstractSource {
        private boolean inputExhausted;

        public UnknownLengthSource() {
            super();
        }

        public void close() {
            if (!getClosed()) {
                if (!this.inputExhausted) {
                    responseBodyComplete();
                }
                setClosed(true);
            }
        }

        public long read(@NotNull e eVar, long j10) {
            boolean z10;
            if (j10 >= 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
            } else if (!(!getClosed())) {
                throw new IllegalStateException("closed".toString());
            } else if (this.inputExhausted) {
                return -1;
            } else {
                long read = super.read(eVar, j10);
                if (read != -1) {
                    return read;
                }
                this.inputExhausted = true;
                responseBodyComplete();
                return -1;
            }
        }
    }

    public Http1ExchangeCodec(OkHttpClient okHttpClient, @NotNull RealConnection realConnection, @NotNull g gVar, @NotNull f fVar) {
        this.client = okHttpClient;
        this.connection = realConnection;
        this.source = gVar;
        this.sink = fVar;
        this.headersReader = new HeadersReader(gVar);
    }

    /* access modifiers changed from: private */
    public final void detachTimeout(l lVar) {
        d0 a10 = lVar.a();
        lVar.b(d0.NONE);
        a10.clearDeadline();
        a10.clearTimeout();
    }

    private final boolean isChunked(Response response) {
        return r.B("chunked", Response.header$default(response, com.google.common.net.HttpHeaders.TRANSFER_ENCODING, (String) null, 2, (Object) null), true);
    }

    private final a0 newChunkedSink() {
        boolean z10 = true;
        if (this.state != 1) {
            z10 = false;
        }
        if (z10) {
            this.state = 2;
            return new ChunkedSink();
        }
        throw new IllegalStateException(("state: " + this.state).toString());
    }

    private final c0 newChunkedSource(HttpUrl httpUrl) {
        boolean z10;
        if (this.state == 4) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            this.state = 5;
            return new ChunkedSource(httpUrl);
        }
        throw new IllegalStateException(("state: " + this.state).toString());
    }

    private final c0 newFixedLengthSource(long j10) {
        boolean z10;
        if (this.state == 4) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            this.state = 5;
            return new FixedLengthSource(j10);
        }
        throw new IllegalStateException(("state: " + this.state).toString());
    }

    private final a0 newKnownLengthSink() {
        boolean z10 = true;
        if (this.state != 1) {
            z10 = false;
        }
        if (z10) {
            this.state = 2;
            return new KnownLengthSink();
        }
        throw new IllegalStateException(("state: " + this.state).toString());
    }

    private final c0 newUnknownLengthSource() {
        boolean z10;
        if (this.state == 4) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            this.state = 5;
            getConnection().noNewExchanges$okhttp();
            return new UnknownLengthSource();
        }
        throw new IllegalStateException(("state: " + this.state).toString());
    }

    public void cancel() {
        getConnection().cancel();
    }

    @NotNull
    public a0 createRequestBody(@NotNull Request request, long j10) {
        if (request.body() != null && request.body().isDuplex()) {
            throw new ProtocolException("Duplex connections are not supported for HTTP/1");
        } else if (isChunked(request)) {
            return newChunkedSink();
        } else {
            if (j10 != -1) {
                return newKnownLengthSink();
            }
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        }
    }

    public void finishRequest() {
        this.sink.flush();
    }

    public void flushRequest() {
        this.sink.flush();
    }

    @NotNull
    public RealConnection getConnection() {
        return this.connection;
    }

    public final boolean isClosed() {
        return this.state == 6;
    }

    @NotNull
    public c0 openResponseBodySource(@NotNull Response response) {
        if (!HttpHeaders.promisesBody(response)) {
            return newFixedLengthSource(0);
        }
        if (isChunked(response)) {
            return newChunkedSource(response.request().url());
        }
        long headersContentLength = Util.headersContentLength(response);
        if (headersContentLength != -1) {
            return newFixedLengthSource(headersContentLength);
        }
        return newUnknownLengthSource();
    }

    public Response.Builder readResponseHeaders(boolean z10) {
        boolean z11;
        int i10 = this.state;
        boolean z12 = false;
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            try {
                StatusLine parse = StatusLine.Companion.parse(this.headersReader.readLine());
                Response.Builder headers = new Response.Builder().protocol(parse.protocol).code(parse.code).message(parse.message).headers(this.headersReader.readHeaders());
                if (z10 && parse.code == 100) {
                    return null;
                }
                int i11 = parse.code;
                if (i11 == 100) {
                    this.state = 3;
                    return headers;
                }
                if (102 <= i11 && i11 < 200) {
                    z12 = true;
                }
                if (z12) {
                    this.state = 3;
                    return headers;
                }
                this.state = 4;
                return headers;
            } catch (EOFException e10) {
                String redact = getConnection().route().address().url().redact();
                throw new IOException("unexpected end of stream on " + redact, e10);
            }
        } else {
            throw new IllegalStateException(("state: " + this.state).toString());
        }
    }

    public long reportedContentLength(@NotNull Response response) {
        if (!HttpHeaders.promisesBody(response)) {
            return 0;
        }
        if (isChunked(response)) {
            return -1;
        }
        return Util.headersContentLength(response);
    }

    public final void skipConnectBody(@NotNull Response response) {
        long headersContentLength = Util.headersContentLength(response);
        if (headersContentLength != -1) {
            c0 newFixedLengthSource = newFixedLengthSource(headersContentLength);
            Util.skipAll(newFixedLengthSource, Integer.MAX_VALUE, TimeUnit.MILLISECONDS);
            newFixedLengthSource.close();
        }
    }

    @NotNull
    public Headers trailers() {
        boolean z10;
        if (this.state == 6) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            Headers headers = this.trailers;
            if (headers == null) {
                return Util.EMPTY_HEADERS;
            }
            return headers;
        }
        throw new IllegalStateException("too early; can't read the trailers yet".toString());
    }

    public final void writeRequest(@NotNull Headers headers, @NotNull String str) {
        boolean z10;
        if (this.state == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            this.sink.O(str).O("\r\n");
            int size = headers.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.sink.O(headers.name(i10)).O(": ").O(headers.value(i10)).O("\r\n");
            }
            this.sink.O("\r\n");
            this.state = 1;
            return;
        }
        throw new IllegalStateException(("state: " + this.state).toString());
    }

    public void writeRequestHeaders(@NotNull Request request) {
        writeRequest(request.headers(), RequestLine.INSTANCE.get(request, getConnection().route().proxy().type()));
    }

    private final boolean isChunked(Request request) {
        return r.B("chunked", request.header(com.google.common.net.HttpHeaders.TRANSFER_ENCODING), true);
    }
}

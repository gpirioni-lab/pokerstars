package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.io.IOContext;
import com.fasterxml.jackson.core.io.c;
import com.fasterxml.jackson.core.io.g;
import com.fasterxml.jackson.core.json.ReaderBasedJsonParser;
import com.fasterxml.jackson.core.json.UTF8DataInputJsonParser;
import com.fasterxml.jackson.core.json.UTF8JsonGenerator;
import com.fasterxml.jackson.core.json.WriterBasedJsonGenerator;
import com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer;
import com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer;
import com.fasterxml.jackson.core.util.DefaultPrettyPrinter;
import com.fasterxml.jackson.core.util.b;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Serializable;
import java.io.StringReader;
import java.io.Writer;
import java.net.URL;

public class JsonFactory implements Serializable {

    /* renamed from: h  reason: collision with root package name */
    protected static final int f9018h = a.collectDefaults();

    /* renamed from: i  reason: collision with root package name */
    protected static final int f9019i = JsonParser.a.collectDefaults();

    /* renamed from: j  reason: collision with root package name */
    protected static final int f9020j = JsonGenerator.b.collectDefaults();

    /* renamed from: k  reason: collision with root package name */
    private static final k f9021k = DefaultPrettyPrinter.f9334h;
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    protected final transient CharsToNameCanonicalizer f9022a;

    /* renamed from: b  reason: collision with root package name */
    protected final transient ByteQuadsCanonicalizer f9023b;

    /* renamed from: c  reason: collision with root package name */
    protected i f9024c;

    /* renamed from: d  reason: collision with root package name */
    protected int f9025d;

    /* renamed from: e  reason: collision with root package name */
    protected int f9026e;

    /* renamed from: f  reason: collision with root package name */
    protected int f9027f;

    /* renamed from: g  reason: collision with root package name */
    protected k f9028g;

    public enum a {
        INTERN_FIELD_NAMES(true),
        CANONICALIZE_FIELD_NAMES(true),
        FAIL_ON_SYMBOL_HASH_OVERFLOW(true),
        USE_THREAD_LOCAL_FOR_BUFFER_RECYCLING(true);
        
        private final boolean _defaultState;

        private a(boolean z10) {
            this._defaultState = z10;
        }

        public static int collectDefaults() {
            int i10 = 0;
            for (a aVar : values()) {
                if (aVar.enabledByDefault()) {
                    i10 |= aVar.getMask();
                }
            }
            return i10;
        }

        public boolean enabledByDefault() {
            return this._defaultState;
        }

        public boolean enabledIn(int i10) {
            return (i10 & getMask()) != 0;
        }

        public int getMask() {
            return 1 << ordinal();
        }
    }

    public JsonFactory() {
        this((i) null);
    }

    private final boolean _isJSONFactory() {
        return h() == "JSON";
    }

    private final void _requireJSONFactory(String str) {
        if (!_isJSONFactory()) {
            throw new UnsupportedOperationException(String.format(str, new Object[]{h()}));
        }
    }

    /* access modifiers changed from: protected */
    public void _checkInvalidCopy(Class<?> cls) {
        if (getClass() != cls) {
            throw new IllegalStateException("Failed copy(): " + getClass().getName() + " (version: " + m() + ") does not override copy(); it has to");
        }
    }

    /* access modifiers changed from: protected */
    public IOContext _createContext(Object obj, boolean z10) {
        return new IOContext(_getBufferRecycler(), obj, z10);
    }

    /* access modifiers changed from: protected */
    public OutputStream _createDataOutputWrapper(DataOutput dataOutput) {
        return new c(dataOutput);
    }

    /* access modifiers changed from: protected */
    public JsonGenerator _createGenerator(Writer writer, IOContext iOContext) throws IOException {
        WriterBasedJsonGenerator writerBasedJsonGenerator = new WriterBasedJsonGenerator(iOContext, this.f9027f, this.f9024c, writer);
        k kVar = this.f9028g;
        if (kVar != f9021k) {
            writerBasedJsonGenerator.a0(kVar);
        }
        return writerBasedJsonGenerator;
    }

    /* access modifiers changed from: protected */
    public IOContext _createNonBlockingContext(Object obj) {
        return new IOContext(new com.fasterxml.jackson.core.util.a(), obj, false);
    }

    /* access modifiers changed from: protected */
    public JsonParser _createParser(InputStream inputStream, IOContext iOContext) throws IOException {
        return new com.fasterxml.jackson.core.json.a(iOContext, inputStream).c(this.f9026e, this.f9024c, this.f9023b, this.f9022a, this.f9025d);
    }

    /* access modifiers changed from: protected */
    public JsonGenerator _createUTF8Generator(OutputStream outputStream, IOContext iOContext) throws IOException {
        UTF8JsonGenerator uTF8JsonGenerator = new UTF8JsonGenerator(iOContext, this.f9027f, this.f9024c, outputStream);
        k kVar = this.f9028g;
        if (kVar != f9021k) {
            uTF8JsonGenerator.a0(kVar);
        }
        return uTF8JsonGenerator;
    }

    /* access modifiers changed from: protected */
    public Writer _createWriter(OutputStream outputStream, c cVar, IOContext iOContext) throws IOException {
        if (cVar == c.UTF8) {
            return new g(iOContext, outputStream);
        }
        return new OutputStreamWriter(outputStream, cVar.getJavaName());
    }

    /* access modifiers changed from: protected */
    public final DataInput _decorate(DataInput dataInput, IOContext iOContext) throws IOException {
        return dataInput;
    }

    /* access modifiers changed from: protected */
    public final InputStream _decorate(InputStream inputStream, IOContext iOContext) throws IOException {
        return inputStream;
    }

    /* access modifiers changed from: protected */
    public final OutputStream _decorate(OutputStream outputStream, IOContext iOContext) throws IOException {
        return outputStream;
    }

    /* access modifiers changed from: protected */
    public final Reader _decorate(Reader reader, IOContext iOContext) throws IOException {
        return reader;
    }

    /* access modifiers changed from: protected */
    public final Writer _decorate(Writer writer, IOContext iOContext) throws IOException {
        return writer;
    }

    public com.fasterxml.jackson.core.util.a _getBufferRecycler() {
        if (a.USE_THREAD_LOCAL_FOR_BUFFER_RECYCLING.enabledIn(this.f9025d)) {
            return b.b();
        }
        return new com.fasterxml.jackson.core.util.a();
    }

    /* access modifiers changed from: protected */
    public InputStream _optimizedStreamFromURL(URL url) throws IOException {
        String host;
        if (!"file".equals(url.getProtocol()) || (((host = url.getHost()) != null && host.length() != 0) || url.getPath().indexOf(37) >= 0)) {
            return FirebasePerfUrlConnection.openStream(url);
        }
        return new FileInputStream(url.getPath());
    }

    public boolean a() {
        return true;
    }

    public boolean b(b bVar) {
        String h10;
        if (bVar == null || (h10 = h()) == null || !h10.equals(bVar.a())) {
            return false;
        }
        return true;
    }

    public JsonParser c(InputStream inputStream) throws IOException, e {
        IOContext _createContext = _createContext(inputStream, false);
        return _createParser(_decorate(inputStream, _createContext), _createContext);
    }

    public JsonParser d(Reader reader) throws IOException, e {
        IOContext _createContext = _createContext(reader, false);
        return _createParser(_decorate(reader, _createContext), _createContext);
    }

    public JsonParser e(String str) throws IOException, e {
        int length = str.length();
        if (length > 32768 || !a()) {
            return d(new StringReader(str));
        }
        IOContext _createContext = _createContext(str, true);
        char[] f10 = _createContext.f(length);
        str.getChars(0, length, f10, 0);
        return _createParser(f10, 0, length, _createContext, true);
    }

    public JsonParser f(byte[] bArr, int i10, int i11) throws IOException, e {
        return _createParser(bArr, i10, i11, _createContext(bArr, true));
    }

    public i g() {
        return this.f9024c;
    }

    public String h() {
        if (getClass() == JsonFactory.class) {
            return "JSON";
        }
        return null;
    }

    public p6.a i(com.fasterxml.jackson.core.format.b bVar) throws IOException {
        if (getClass() == JsonFactory.class) {
            return j(bVar);
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public p6.a j(com.fasterxml.jackson.core.format.b bVar) throws IOException {
        return com.fasterxml.jackson.core.json.a.h(bVar);
    }

    public boolean k() {
        return false;
    }

    public JsonFactory l(i iVar) {
        this.f9024c = iVar;
        return this;
    }

    public n m() {
        return com.fasterxml.jackson.core.json.c.f9273a;
    }

    /* access modifiers changed from: protected */
    public Object readResolve() {
        return new JsonFactory(this, this.f9024c);
    }

    public JsonFactory(i iVar) {
        this.f9022a = CharsToNameCanonicalizer.h();
        this.f9023b = ByteQuadsCanonicalizer.m();
        this.f9025d = f9018h;
        this.f9026e = f9019i;
        this.f9027f = f9020j;
        this.f9028g = f9021k;
        this.f9024c = iVar;
    }

    /* access modifiers changed from: protected */
    public JsonParser _createParser(Reader reader, IOContext iOContext) throws IOException {
        return new ReaderBasedJsonParser(iOContext, this.f9026e, reader, this.f9024c, this.f9022a.l(this.f9025d));
    }

    /* access modifiers changed from: protected */
    public JsonParser _createParser(char[] cArr, int i10, int i11, IOContext iOContext, boolean z10) throws IOException {
        return new ReaderBasedJsonParser(iOContext, this.f9026e, (Reader) null, this.f9024c, this.f9022a.l(this.f9025d), cArr, i10, i10 + i11, z10);
    }

    /* access modifiers changed from: protected */
    public JsonParser _createParser(byte[] bArr, int i10, int i11, IOContext iOContext) throws IOException {
        return new com.fasterxml.jackson.core.json.a(iOContext, bArr, i10, i11).c(this.f9026e, this.f9024c, this.f9023b, this.f9022a, this.f9025d);
    }

    /* access modifiers changed from: protected */
    public JsonParser _createParser(DataInput dataInput, IOContext iOContext) throws IOException {
        _requireJSONFactory("InputData source not (yet?) support for this format (%s)");
        int l10 = com.fasterxml.jackson.core.json.a.l(dataInput);
        return new UTF8DataInputJsonParser(iOContext, this.f9026e, dataInput, this.f9024c, this.f9023b.s(this.f9025d), l10);
    }

    protected JsonFactory(JsonFactory jsonFactory, i iVar) {
        this.f9022a = CharsToNameCanonicalizer.h();
        this.f9023b = ByteQuadsCanonicalizer.m();
        this.f9025d = f9018h;
        this.f9026e = f9019i;
        this.f9027f = f9020j;
        this.f9028g = f9021k;
        this.f9024c = iVar;
        this.f9025d = jsonFactory.f9025d;
        this.f9026e = jsonFactory.f9026e;
        this.f9027f = jsonFactory.f9027f;
        this.f9028g = jsonFactory.f9028g;
    }
}

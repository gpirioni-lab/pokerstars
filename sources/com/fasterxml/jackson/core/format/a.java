package com.fasterxml.jackson.core.format;

import com.fasterxml.jackson.core.JsonFactory;
import java.io.InputStream;

public class a {

    /* renamed from: a  reason: collision with root package name */
    protected final InputStream f9108a;

    /* renamed from: b  reason: collision with root package name */
    protected final byte[] f9109b;

    /* renamed from: c  reason: collision with root package name */
    protected final int f9110c;

    /* renamed from: d  reason: collision with root package name */
    protected final int f9111d;

    /* renamed from: e  reason: collision with root package name */
    protected final JsonFactory f9112e;

    /* renamed from: f  reason: collision with root package name */
    protected final p6.a f9113f;

    protected a(InputStream inputStream, byte[] bArr, int i10, int i11, JsonFactory jsonFactory, p6.a aVar) {
        this.f9108a = inputStream;
        this.f9109b = bArr;
        this.f9110c = i10;
        this.f9111d = i11;
        this.f9112e = jsonFactory;
        this.f9113f = aVar;
        if ((i10 | i11) < 0 || i10 + i11 > bArr.length) {
            throw new IllegalArgumentException(String.format("Illegal start/length (%d/%d) wrt input array of %d bytes", new Object[]{Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(bArr.length)}));
        }
    }
}

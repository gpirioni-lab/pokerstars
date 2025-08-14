package com.fasterxml.jackson.databind.util;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

public class f extends OutputStream {

    /* renamed from: a  reason: collision with root package name */
    protected final ByteBuffer f10622a;

    public f(ByteBuffer byteBuffer) {
        this.f10622a = byteBuffer;
    }

    public void write(int i10) throws IOException {
        this.f10622a.put((byte) i10);
    }

    public void write(byte[] bArr, int i10, int i11) throws IOException {
        this.f10622a.put(bArr, i10, i11);
    }
}

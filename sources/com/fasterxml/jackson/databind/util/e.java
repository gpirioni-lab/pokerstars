package com.fasterxml.jackson.databind.util;

import com.google.common.primitives.UnsignedBytes;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public class e extends InputStream {

    /* renamed from: a  reason: collision with root package name */
    protected final ByteBuffer f10621a;

    public e(ByteBuffer byteBuffer) {
        this.f10621a = byteBuffer;
    }

    public int available() {
        return this.f10621a.remaining();
    }

    public int read() throws IOException {
        if (this.f10621a.hasRemaining()) {
            return this.f10621a.get() & UnsignedBytes.MAX_VALUE;
        }
        return -1;
    }

    public int read(byte[] bArr, int i10, int i11) throws IOException {
        if (!this.f10621a.hasRemaining()) {
            return -1;
        }
        int min = Math.min(i11, this.f10621a.remaining());
        this.f10621a.get(bArr, i10, min);
        return min;
    }
}

package com.fasterxml.jackson.core.io;

import java.io.DataOutput;
import java.io.IOException;
import java.io.OutputStream;

public class c extends OutputStream {

    /* renamed from: a  reason: collision with root package name */
    protected final DataOutput f9163a;

    public c(DataOutput dataOutput) {
        this.f9163a = dataOutput;
    }

    public void write(int i10) throws IOException {
        this.f9163a.write(i10);
    }

    public void write(byte[] bArr) throws IOException {
        this.f9163a.write(bArr, 0, bArr.length);
    }

    public void write(byte[] bArr, int i10, int i11) throws IOException {
        this.f9163a.write(bArr, i10, i11);
    }
}
